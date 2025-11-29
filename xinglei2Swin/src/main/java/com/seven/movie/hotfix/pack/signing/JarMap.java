package com.seven.movie.hotfix.pack.signing;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Collections;
import java.util.Enumeration;
import java.util.LinkedHashMap;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.jar.JarInputStream;
import java.util.jar.Manifest;
import java.util.zip.ZipEntry;

public abstract class JarMap implements Closeable {
    LinkedHashMap<String, JarEntry> entryMap = new LinkedHashMap();

    private static class FileMap extends JarMap {
        private JarFile jarFile;

        FileMap(File file, boolean z, int i) throws IOException {
            this.jarFile = new JarFile(file, z, i);
        }

        public File getFile() {
            return new File(this.jarFile.getName());
        }

        public Manifest getManifest() throws IOException {
            return this.jarFile.getManifest();
        }

        public InputStream getInputStream(ZipEntry zipEntry) throws IOException {
            InputStream inputStream = super.getInputStream(zipEntry);
            return inputStream != null ? inputStream : this.jarFile.getInputStream(zipEntry);
        }

        public byte[] getRawData(ZipEntry zipEntry) throws IOException {
            byte[] rawData = super.getRawData(zipEntry);
            if (rawData != null) {
                return rawData;
            }
            ByteArrayOutputStream byteArrayStream = new ByteArrayStream();
            byteArrayStream.readFrom(this.jarFile.getInputStream(zipEntry));
            return byteArrayStream.toByteArray();
        }

        public Enumeration<JarEntry> entries() {
            return this.jarFile.entries();
        }

        public JarEntry getJarEntry(String str) {
            JarEntry mapEntry = getMapEntry(str);
            return mapEntry != null ? mapEntry : this.jarFile.getJarEntry(str);
        }

        public void close() throws IOException {
            this.jarFile.close();
        }
    }

    private static class JarMapEntry extends JarEntry {
        ByteArrayStream data = new ByteArrayStream();

        JarMapEntry(JarEntry jarEntry, InputStream inputStream) {
            super(jarEntry);
            this.data.readFrom(inputStream);
        }

        JarMapEntry(String str) {
            super(str);
        }
    }

    private static class StreamMap extends JarMap {
        private JarInputStream jis;

        StreamMap(InputStream inputStream, boolean z) throws IOException {
            this.jis = new JarInputStream(inputStream, z);
            while (true) {
                inputStream = this.jis.getNextJarEntry();
                if (inputStream != null) {
                    this.entryMap.put(inputStream.getName(), new JarMapEntry(inputStream, this.jis));
                } else {
                    return;
                }
            }
        }

        public Manifest getManifest() {
            return this.jis.getManifest();
        }

        public Enumeration<JarEntry> entries() {
            return Collections.enumeration(this.entryMap.values());
        }

        public void close() throws IOException {
            this.jis.close();
        }
    }

    public abstract Enumeration<JarEntry> entries();

    public File getFile() {
        return null;
    }

    public abstract Manifest getManifest() throws IOException;

    public static JarMap open(File file, boolean z) throws IOException {
        return new FileMap(file, z, 1);
    }

    public static JarMap open(InputStream inputStream, boolean z) throws IOException {
        return new StreamMap(inputStream, z);
    }

    public InputStream getInputStream(ZipEntry zipEntry) throws IOException {
        zipEntry = getMapEntry(zipEntry.getName());
        return zipEntry != null ? zipEntry.data.getInputStream() : null;
    }

    public OutputStream getOutputStream(ZipEntry zipEntry) {
        if (this.entryMap == null) {
            this.entryMap = new LinkedHashMap();
        }
        JarMapEntry jarMapEntry = new JarMapEntry(zipEntry.getName());
        this.entryMap.put(zipEntry.getName(), jarMapEntry);
        return jarMapEntry.data;
    }

    public byte[] getRawData(ZipEntry zipEntry) throws IOException {
        zipEntry = getMapEntry(zipEntry.getName());
        return zipEntry != null ? zipEntry.data.toByteArray() : null;
    }

    public final ZipEntry getEntry(String str) {
        return getJarEntry(str);
    }

    public JarEntry getJarEntry(String str) {
        return getMapEntry(str);
    }

    JarMapEntry getMapEntry(String str) {
        LinkedHashMap linkedHashMap = this.entryMap;
        return linkedHashMap != null ? (JarMapEntry) linkedHashMap.get(str) : null;
    }
}
