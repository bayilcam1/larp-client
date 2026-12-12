package com.larpclient.packhub;

import net.minecraft.client.MinecraftClient;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.Locale;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;

public class PackHubManager {
    public static final String GENERATED_PACK_NAME = "LarpPackHub-Mix.zip";

    public File getHubFolder() {
        File runDir = MinecraftClient.getInstance().runDirectory;
        return new File(runDir, "larp_packhub");
    }

    public File getResourcePacksFolder() {
        File runDir = MinecraftClient.getInstance().runDirectory;
        return new File(runDir, "resourcepacks");
    }

    public void ensureFolders() {
        File hub = getHubFolder();
        if (!hub.exists()) {
            hub.mkdirs();
        }
        File rp = getResourcePacksFolder();
        if (!rp.exists()) {
            rp.mkdirs();
        }
    }

    public List<File> listHubPacks() {
        ensureFolders();
        List<File> result = new ArrayList<>();
        File[] files = getHubFolder().listFiles();
        if (files == null) return result;
        for (File f : files) {
            if (f.isFile() && f.getName().toLowerCase(Locale.ROOT).endsWith(".zip")) {
                result.add(f);
            }
        }
        return result;
    }

    public boolean matchesCategory(String entryPath, String category) {
        String p = entryPath.replace('\\', '/').toLowerCase(Locale.ROOT);
        if (!p.startsWith("assets/minecraft/")) {
            return false;
        }
        if ("Kilic".equals(category)) {
            return p.contains("/textures/item/") && p.contains("sword")
                    || p.contains("/textures/items/") && p.contains("sword")
                    || p.contains("/models/item/") && p.contains("sword");
        }
        if ("Enchant".equals(category)) {
            return p.contains("enchanted_item_glint")
                    || p.contains("/textures/misc/enchant");
        }
        if ("Gokyuzu".equals(category)) {
            return p.contains("/optifine/sky/") || p.contains("/mcpatcher/sky/");
        }
        if ("GUI".equals(category)) {
            return p.contains("/textures/gui/");
        }
        return false;
    }

    public int buildMixedPack(File swordPack, File enchantPack, File skyPack, File guiPack) throws IOException {
        ensureFolders();
        File outFile = new File(getResourcePacksFolder(), GENERATED_PACK_NAME);
        int copiedCount = 0;

        try (ZipOutputStream zos = new ZipOutputStream(new FileOutputStream(outFile))) {
            String mcmeta = "{\n  \"pack\": {\n    \"pack_format\": 6,\n    \"description\": \"Larp Client Pack Hub Karisimi\"\n  }\n}\n";
            zos.putNextEntry(new ZipEntry("pack.mcmeta"));
            zos.write(mcmeta.getBytes(StandardCharsets.UTF_8));
            zos.closeEntry();

            List<String> written = new ArrayList<>();
            copiedCount += copyCategory(swordPack, "Kilic", zos, written);
            copiedCount += copyCategory(enchantPack, "Enchant", zos, written);
            copiedCount += copyCategory(skyPack, "Gokyuzu", zos, written);
            copiedCount += copyCategory(guiPack, "GUI", zos, written);
        }
        return copiedCount;
    }

    private int copyCategory(File sourceZip, String category, ZipOutputStream zos, List<String> written) throws IOException {
        if (sourceZip == null || !sourceZip.isFile()) return 0;
        int count = 0;
        byte[] buffer = new byte[8192];
        try (ZipFile zf = new ZipFile(sourceZip)) {
            Enumeration<? extends ZipEntry> entries = zf.entries();
            while (entries.hasMoreElements()) {
                ZipEntry entry = entries.nextElement();
                if (entry.isDirectory()) continue;
                String name = entry.getName();
                if (!matchesCategory(name, category) || written.contains(name)) {
                    continue;
                }
                written.add(name);
                zos.putNextEntry(new ZipEntry(name));
                try (InputStream is = zf.getInputStream(entry)) {
                    int read;
                    while ((read = is.read(buffer)) != -1) {
                        zos.write(buffer, 0, read);
                    }
                }
                zos.closeEntry();
                count++;
            }
        }
        return count;
    }
}
