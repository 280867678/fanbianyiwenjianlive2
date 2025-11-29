package org.apache.commons.compress.compressors.pack200;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.jar.JarFile;
import java.util.jar.JarOutputStream;
import java.util.jar.Pack200;
import java.util.jar.Pack200.Packer;

public class Pack200Utils {
    private Pack200Utils() {
    }

    public static void normalize(File file) throws IOException {
        normalize(file, file, null);
    }

    public static void normalize(File file, Map<String, String> map) throws IOException {
        normalize(file, file, map);
    }

    public static void normalize(File file, File file2) throws IOException {
        normalize(file, file2, null);
    }

    public static void normalize(File file, File file2, Map<String, String> map) throws IOException {
        if (map == null) {
            map = new HashMap();
        }
        map.put("pack.segment.limit", "-1");
        File createTempFile = File.createTempFile("commons-compress", "pack200normalize");
        createTempFile.deleteOnExit();
        try {
            OutputStream fileOutputStream = new FileOutputStream(createTempFile);
            JarFile jarFile = null;
            try {
                Packer newPacker = Pack200.newPacker();
                newPacker.properties().putAll(map);
                map = new JarFile(file);
                try {
                    newPacker.pack(map, fileOutputStream);
                    fileOutputStream.close();
                } catch (Throwable th) {
                    file = th;
                    jarFile = map;
                    if (jarFile != null) {
                        jarFile.close();
                    }
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                    throw file;
                }
                try {
                    file = Pack200.newUnpacker();
                    fileOutputStream = new JarOutputStream(new FileOutputStream(file2));
                    file.unpack(createTempFile, fileOutputStream);
                    fileOutputStream.close();
                } catch (Throwable th2) {
                    file = th2;
                    fileOutputStream = null;
                    if (jarFile != null) {
                        jarFile.close();
                    }
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                    throw file;
                }
            } catch (Throwable th3) {
                file = th3;
                if (jarFile != null) {
                    jarFile.close();
                }
                if (fileOutputStream != null) {
                    fileOutputStream.close();
                }
                throw file;
            }
        } finally {
            createTempFile.delete();
        }
    }
}
