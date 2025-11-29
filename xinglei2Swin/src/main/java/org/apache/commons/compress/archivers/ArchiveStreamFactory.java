package org.apache.commons.compress.archivers;

import java.io.InputStream;
import java.io.OutputStream;
import org.apache.commons.compress.archivers.ar.ArArchiveInputStream;
import org.apache.commons.compress.archivers.ar.ArArchiveOutputStream;
import org.apache.commons.compress.archivers.arj.ArjArchiveInputStream;
import org.apache.commons.compress.archivers.cpio.CpioArchiveInputStream;
import org.apache.commons.compress.archivers.cpio.CpioArchiveOutputStream;
import org.apache.commons.compress.archivers.dump.DumpArchiveInputStream;
import org.apache.commons.compress.archivers.jar.JarArchiveInputStream;
import org.apache.commons.compress.archivers.jar.JarArchiveOutputStream;
import org.apache.commons.compress.archivers.tar.TarArchiveInputStream;
import org.apache.commons.compress.archivers.tar.TarArchiveOutputStream;
import org.apache.commons.compress.archivers.zip.ZipArchiveInputStream;
import org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream;

public class ArchiveStreamFactory {
    public static final String AR = "ar";
    public static final String ARJ = "arj";
    public static final String CPIO = "cpio";
    public static final String DUMP = "dump";
    public static final String JAR = "jar";
    public static final String SEVEN_Z = "7z";
    public static final String TAR = "tar";
    public static final String ZIP = "zip";
    private String entryEncoding = null;

    public String getEntryEncoding() {
        return this.entryEncoding;
    }

    public void setEntryEncoding(String str) {
        this.entryEncoding = str;
    }

    public ArchiveInputStream createArchiveInputStream(String str, InputStream inputStream) throws ArchiveException {
        if (str == null) {
            throw new IllegalArgumentException("Archivername must not be null.");
        } else if (inputStream == null) {
            throw new IllegalArgumentException("InputStream must not be null.");
        } else if (AR.equalsIgnoreCase(str)) {
            return new ArArchiveInputStream(inputStream);
        } else {
            if (ARJ.equalsIgnoreCase(str)) {
                str = this.entryEncoding;
                if (str != null) {
                    return new ArjArchiveInputStream(inputStream, str);
                }
                return new ArjArchiveInputStream(inputStream);
            } else if (ZIP.equalsIgnoreCase(str)) {
                str = this.entryEncoding;
                if (str != null) {
                    return new ZipArchiveInputStream(inputStream, str);
                }
                return new ZipArchiveInputStream(inputStream);
            } else if (TAR.equalsIgnoreCase(str)) {
                str = this.entryEncoding;
                if (str != null) {
                    return new TarArchiveInputStream(inputStream, str);
                }
                return new TarArchiveInputStream(inputStream);
            } else if ("jar".equalsIgnoreCase(str)) {
                return new JarArchiveInputStream(inputStream);
            } else {
                if (CPIO.equalsIgnoreCase(str)) {
                    str = this.entryEncoding;
                    if (str != null) {
                        return new CpioArchiveInputStream(inputStream, str);
                    }
                    return new CpioArchiveInputStream(inputStream);
                } else if (DUMP.equalsIgnoreCase(str)) {
                    str = this.entryEncoding;
                    if (str != null) {
                        return new DumpArchiveInputStream(inputStream, str);
                    }
                    return new DumpArchiveInputStream(inputStream);
                } else {
                    inputStream = SEVEN_Z;
                    if (inputStream.equalsIgnoreCase(str)) {
                        throw new StreamingNotSupportedException(inputStream);
                    }
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Archiver: ");
                    stringBuilder.append(str);
                    stringBuilder.append(" not found.");
                    throw new ArchiveException(stringBuilder.toString());
                }
            }
        }
    }

    public ArchiveOutputStream createArchiveOutputStream(String str, OutputStream outputStream) throws ArchiveException {
        if (str == null) {
            throw new IllegalArgumentException("Archivername must not be null.");
        } else if (outputStream == null) {
            throw new IllegalArgumentException("OutputStream must not be null.");
        } else if (AR.equalsIgnoreCase(str)) {
            return new ArArchiveOutputStream(outputStream);
        } else {
            if (ZIP.equalsIgnoreCase(str)) {
                str = new ZipArchiveOutputStream(outputStream);
                outputStream = this.entryEncoding;
                if (outputStream != null) {
                    str.setEncoding(outputStream);
                }
                return str;
            } else if (TAR.equalsIgnoreCase(str)) {
                str = this.entryEncoding;
                if (str != null) {
                    return new TarArchiveOutputStream(outputStream, str);
                }
                return new TarArchiveOutputStream(outputStream);
            } else if ("jar".equalsIgnoreCase(str)) {
                return new JarArchiveOutputStream(outputStream);
            } else {
                if (CPIO.equalsIgnoreCase(str)) {
                    str = this.entryEncoding;
                    if (str != null) {
                        return new CpioArchiveOutputStream(outputStream, str);
                    }
                    return new CpioArchiveOutputStream(outputStream);
                }
                outputStream = SEVEN_Z;
                if (outputStream.equalsIgnoreCase(str)) {
                    throw new StreamingNotSupportedException(outputStream);
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Archiver: ");
                stringBuilder.append(str);
                stringBuilder.append(" not found.");
                throw new ArchiveException(stringBuilder.toString());
            }
        }
    }

    public org.apache.commons.compress.archivers.ArchiveInputStream createArchiveInputStream(java.io.InputStream r5) throws org.apache.commons.compress.archivers.ArchiveException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r4 = this;
        if (r5 == 0) goto L_0x00f9;
    L_0x0002:
        r0 = r5.markSupported();
        if (r0 == 0) goto L_0x00f1;
    L_0x0008:
        r0 = 12;
        r0 = new byte[r0];
        r1 = r0.length;
        r5.mark(r1);
        r1 = org.apache.commons.compress.utils.IOUtils.readFully(r5, r0);	 Catch:{ IOException -> 0x00e8 }
        r5.reset();	 Catch:{ IOException -> 0x00e8 }
        r2 = org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.matches(r0, r1);	 Catch:{ IOException -> 0x00e8 }
        if (r2 == 0) goto L_0x002f;	 Catch:{ IOException -> 0x00e8 }
    L_0x001d:
        r0 = r4.entryEncoding;	 Catch:{ IOException -> 0x00e8 }
        if (r0 == 0) goto L_0x0029;	 Catch:{ IOException -> 0x00e8 }
    L_0x0021:
        r0 = new org.apache.commons.compress.archivers.zip.ZipArchiveInputStream;	 Catch:{ IOException -> 0x00e8 }
        r1 = r4.entryEncoding;	 Catch:{ IOException -> 0x00e8 }
        r0.<init>(r5, r1);	 Catch:{ IOException -> 0x00e8 }
        return r0;	 Catch:{ IOException -> 0x00e8 }
    L_0x0029:
        r0 = new org.apache.commons.compress.archivers.zip.ZipArchiveInputStream;	 Catch:{ IOException -> 0x00e8 }
        r0.<init>(r5);	 Catch:{ IOException -> 0x00e8 }
        return r0;	 Catch:{ IOException -> 0x00e8 }
    L_0x002f:
        r2 = org.apache.commons.compress.archivers.jar.JarArchiveInputStream.matches(r0, r1);	 Catch:{ IOException -> 0x00e8 }
        if (r2 == 0) goto L_0x003b;	 Catch:{ IOException -> 0x00e8 }
    L_0x0035:
        r0 = new org.apache.commons.compress.archivers.jar.JarArchiveInputStream;	 Catch:{ IOException -> 0x00e8 }
        r0.<init>(r5);	 Catch:{ IOException -> 0x00e8 }
        return r0;	 Catch:{ IOException -> 0x00e8 }
    L_0x003b:
        r2 = org.apache.commons.compress.archivers.ar.ArArchiveInputStream.matches(r0, r1);	 Catch:{ IOException -> 0x00e8 }
        if (r2 == 0) goto L_0x0047;	 Catch:{ IOException -> 0x00e8 }
    L_0x0041:
        r0 = new org.apache.commons.compress.archivers.ar.ArArchiveInputStream;	 Catch:{ IOException -> 0x00e8 }
        r0.<init>(r5);	 Catch:{ IOException -> 0x00e8 }
        return r0;	 Catch:{ IOException -> 0x00e8 }
    L_0x0047:
        r2 = org.apache.commons.compress.archivers.cpio.CpioArchiveInputStream.matches(r0, r1);	 Catch:{ IOException -> 0x00e8 }
        if (r2 == 0) goto L_0x0053;	 Catch:{ IOException -> 0x00e8 }
    L_0x004d:
        r0 = new org.apache.commons.compress.archivers.cpio.CpioArchiveInputStream;	 Catch:{ IOException -> 0x00e8 }
        r0.<init>(r5);	 Catch:{ IOException -> 0x00e8 }
        return r0;	 Catch:{ IOException -> 0x00e8 }
    L_0x0053:
        r2 = org.apache.commons.compress.archivers.arj.ArjArchiveInputStream.matches(r0, r1);	 Catch:{ IOException -> 0x00e8 }
        if (r2 == 0) goto L_0x005f;	 Catch:{ IOException -> 0x00e8 }
    L_0x0059:
        r0 = new org.apache.commons.compress.archivers.arj.ArjArchiveInputStream;	 Catch:{ IOException -> 0x00e8 }
        r0.<init>(r5);	 Catch:{ IOException -> 0x00e8 }
        return r0;	 Catch:{ IOException -> 0x00e8 }
    L_0x005f:
        r0 = org.apache.commons.compress.archivers.sevenz.SevenZFile.matches(r0, r1);	 Catch:{ IOException -> 0x00e8 }
        if (r0 != 0) goto L_0x00e0;	 Catch:{ IOException -> 0x00e8 }
    L_0x0065:
        r0 = 32;	 Catch:{ IOException -> 0x00e8 }
        r0 = new byte[r0];	 Catch:{ IOException -> 0x00e8 }
        r1 = r0.length;	 Catch:{ IOException -> 0x00e8 }
        r5.mark(r1);	 Catch:{ IOException -> 0x00e8 }
        r1 = org.apache.commons.compress.utils.IOUtils.readFully(r5, r0);	 Catch:{ IOException -> 0x00e8 }
        r5.reset();	 Catch:{ IOException -> 0x00e8 }
        r0 = org.apache.commons.compress.archivers.dump.DumpArchiveInputStream.matches(r0, r1);	 Catch:{ IOException -> 0x00e8 }
        if (r0 == 0) goto L_0x0080;	 Catch:{ IOException -> 0x00e8 }
    L_0x007a:
        r0 = new org.apache.commons.compress.archivers.dump.DumpArchiveInputStream;	 Catch:{ IOException -> 0x00e8 }
        r0.<init>(r5);	 Catch:{ IOException -> 0x00e8 }
        return r0;	 Catch:{ IOException -> 0x00e8 }
    L_0x0080:
        r0 = 512; // 0x200 float:7.175E-43 double:2.53E-321;	 Catch:{ IOException -> 0x00e8 }
        r1 = new byte[r0];	 Catch:{ IOException -> 0x00e8 }
        r2 = r1.length;	 Catch:{ IOException -> 0x00e8 }
        r5.mark(r2);	 Catch:{ IOException -> 0x00e8 }
        r2 = org.apache.commons.compress.utils.IOUtils.readFully(r5, r1);	 Catch:{ IOException -> 0x00e8 }
        r5.reset();	 Catch:{ IOException -> 0x00e8 }
        r3 = org.apache.commons.compress.archivers.tar.TarArchiveInputStream.matches(r1, r2);	 Catch:{ IOException -> 0x00e8 }
        if (r3 == 0) goto L_0x00a7;	 Catch:{ IOException -> 0x00e8 }
    L_0x0095:
        r0 = r4.entryEncoding;	 Catch:{ IOException -> 0x00e8 }
        if (r0 == 0) goto L_0x00a1;	 Catch:{ IOException -> 0x00e8 }
    L_0x0099:
        r0 = new org.apache.commons.compress.archivers.tar.TarArchiveInputStream;	 Catch:{ IOException -> 0x00e8 }
        r1 = r4.entryEncoding;	 Catch:{ IOException -> 0x00e8 }
        r0.<init>(r5, r1);	 Catch:{ IOException -> 0x00e8 }
        return r0;	 Catch:{ IOException -> 0x00e8 }
    L_0x00a1:
        r0 = new org.apache.commons.compress.archivers.tar.TarArchiveInputStream;	 Catch:{ IOException -> 0x00e8 }
        r0.<init>(r5);	 Catch:{ IOException -> 0x00e8 }
        return r0;
    L_0x00a7:
        if (r2 < r0) goto L_0x00d8;
    L_0x00a9:
        r0 = 0;
        r2 = new org.apache.commons.compress.archivers.tar.TarArchiveInputStream;	 Catch:{ Exception -> 0x00d5, all -> 0x00d0 }
        r3 = new java.io.ByteArrayInputStream;	 Catch:{ Exception -> 0x00d5, all -> 0x00d0 }
        r3.<init>(r1);	 Catch:{ Exception -> 0x00d5, all -> 0x00d0 }
        r2.<init>(r3);	 Catch:{ Exception -> 0x00d5, all -> 0x00d0 }
        r0 = r2.getNextTarEntry();	 Catch:{ Exception -> 0x00ce, all -> 0x00cb }
        r0 = r0.isCheckSumOK();	 Catch:{ Exception -> 0x00ce, all -> 0x00cb }
        if (r0 == 0) goto L_0x00c7;	 Catch:{ Exception -> 0x00ce, all -> 0x00cb }
    L_0x00be:
        r0 = new org.apache.commons.compress.archivers.tar.TarArchiveInputStream;	 Catch:{ Exception -> 0x00ce, all -> 0x00cb }
        r0.<init>(r5);	 Catch:{ Exception -> 0x00ce, all -> 0x00cb }
        org.apache.commons.compress.utils.IOUtils.closeQuietly(r2);	 Catch:{ IOException -> 0x00e8 }
        return r0;	 Catch:{ IOException -> 0x00e8 }
    L_0x00c7:
        org.apache.commons.compress.utils.IOUtils.closeQuietly(r2);	 Catch:{ IOException -> 0x00e8 }
        goto L_0x00d8;	 Catch:{ IOException -> 0x00e8 }
    L_0x00cb:
        r5 = move-exception;	 Catch:{ IOException -> 0x00e8 }
        r0 = r2;	 Catch:{ IOException -> 0x00e8 }
        goto L_0x00d1;	 Catch:{ IOException -> 0x00e8 }
    L_0x00ce:
        r0 = r2;	 Catch:{ IOException -> 0x00e8 }
        goto L_0x00d5;	 Catch:{ IOException -> 0x00e8 }
    L_0x00d0:
        r5 = move-exception;	 Catch:{ IOException -> 0x00e8 }
    L_0x00d1:
        org.apache.commons.compress.utils.IOUtils.closeQuietly(r0);	 Catch:{ IOException -> 0x00e8 }
        throw r5;	 Catch:{ IOException -> 0x00e8 }
    L_0x00d5:
        org.apache.commons.compress.utils.IOUtils.closeQuietly(r0);	 Catch:{ IOException -> 0x00e8 }
    L_0x00d8:
        r5 = new org.apache.commons.compress.archivers.ArchiveException;
        r0 = "No Archiver found for the stream signature";
        r5.<init>(r0);
        throw r5;
    L_0x00e0:
        r5 = new org.apache.commons.compress.archivers.StreamingNotSupportedException;	 Catch:{ IOException -> 0x00e8 }
        r0 = "7z";	 Catch:{ IOException -> 0x00e8 }
        r5.<init>(r0);	 Catch:{ IOException -> 0x00e8 }
        throw r5;	 Catch:{ IOException -> 0x00e8 }
    L_0x00e8:
        r5 = move-exception;
        r0 = new org.apache.commons.compress.archivers.ArchiveException;
        r1 = "Could not use reset and mark operations.";
        r0.<init>(r1, r5);
        throw r0;
    L_0x00f1:
        r5 = new java.lang.IllegalArgumentException;
        r0 = "Mark is not supported.";
        r5.<init>(r0);
        throw r5;
    L_0x00f9:
        r5 = new java.lang.IllegalArgumentException;
        r0 = "Stream must not be null.";
        r5.<init>(r0);
        throw r5;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.compress.archivers.ArchiveStreamFactory.createArchiveInputStream(java.io.InputStream):org.apache.commons.compress.archivers.ArchiveInputStream");
    }
}
