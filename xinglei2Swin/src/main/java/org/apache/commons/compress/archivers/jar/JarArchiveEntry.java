package org.apache.commons.compress.archivers.jar;

import java.security.cert.Certificate;
import java.util.jar.Attributes;
import java.util.jar.JarEntry;
import java.util.zip.ZipEntry;
import java.util.zip.ZipException;
import org.apache.commons.compress.archivers.zip.ZipArchiveEntry;

public class JarArchiveEntry extends ZipArchiveEntry {
    private final Certificate[] certificates = null;
    private final Attributes manifestAttributes = null;

    public JarArchiveEntry(ZipEntry zipEntry) throws ZipException {
        super(zipEntry);
    }

    public JarArchiveEntry(String str) {
        super(str);
    }

    public JarArchiveEntry(ZipArchiveEntry zipArchiveEntry) throws ZipException {
        super(zipArchiveEntry);
    }

    public JarArchiveEntry(JarEntry jarEntry) throws ZipException {
        super((ZipEntry) jarEntry);
    }

    @Deprecated
    public Attributes getManifestAttributes() {
        return this.manifestAttributes;
    }

    @Deprecated
    public Certificate[] getCertificates() {
        Object obj = this.certificates;
        if (obj == null) {
            return null;
        }
        Object obj2 = new Certificate[obj.length];
        System.arraycopy(obj, 0, obj2, 0, obj2.length);
        return obj2;
    }
}
