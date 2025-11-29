package com.seven.movie.hotfix.tk.ziputil;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class TinkerZipUtil {
    private static final int BUFFER_SIZE = 16384;

    public static void extractTinkerEntry(TinkerZipFile tinkerZipFile, TinkerZipEntry tinkerZipEntry, TinkerZipOutputStream tinkerZipOutputStream) throws IOException {
        try {
            tinkerZipFile = tinkerZipFile.getInputStream(tinkerZipEntry);
            try {
                tinkerZipOutputStream.putNextEntry(new TinkerZipEntry(tinkerZipEntry));
                tinkerZipEntry = new byte[16384];
                while (true) {
                    int read = tinkerZipFile.read(tinkerZipEntry);
                    if (read == -1) {
                        break;
                    }
                    tinkerZipOutputStream.write(tinkerZipEntry, 0, read);
                }
                tinkerZipOutputStream.closeEntry();
                if (tinkerZipFile != null) {
                    tinkerZipFile.close();
                }
            } catch (Throwable th) {
                tinkerZipEntry = th;
                if (tinkerZipFile != null) {
                    tinkerZipFile.close();
                }
                throw tinkerZipEntry;
            }
        } catch (Throwable th2) {
            tinkerZipEntry = th2;
            tinkerZipFile = null;
            if (tinkerZipFile != null) {
                tinkerZipFile.close();
            }
            throw tinkerZipEntry;
        }
    }

    public static void extractLargeModifyFile(TinkerZipEntry tinkerZipEntry, File file, long j, TinkerZipOutputStream tinkerZipOutputStream) throws IOException {
        TinkerZipEntry tinkerZipEntry2 = new TinkerZipEntry(tinkerZipEntry);
        tinkerZipEntry2.setMethod(0);
        tinkerZipEntry2.setSize(file.length());
        tinkerZipEntry2.setCompressedSize(file.length());
        tinkerZipEntry2.setCrc(j);
        BufferedInputStream bufferedInputStream;
        try {
            bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            try {
                tinkerZipOutputStream.putNextEntry(new TinkerZipEntry(tinkerZipEntry2));
                file = new byte[16384];
                while (true) {
                    j = bufferedInputStream.read(file);
                    if (j != -1) {
                        tinkerZipOutputStream.write(file, 0, j);
                    } else {
                        tinkerZipOutputStream.closeEntry();
                        bufferedInputStream.close();
                        return;
                    }
                }
            } catch (Throwable th) {
                tinkerZipEntry = th;
                if (bufferedInputStream != null) {
                    bufferedInputStream.close();
                }
                throw tinkerZipEntry;
            }
        } catch (Throwable th2) {
            tinkerZipEntry = th2;
            bufferedInputStream = 0;
            if (bufferedInputStream != null) {
                bufferedInputStream.close();
            }
            throw tinkerZipEntry;
        }
    }

    public static boolean validateZipEntryName(java.io.File r2, java.lang.String r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = 0;
        if (r3 == 0) goto L_0x0034;
    L_0x0003:
        r1 = r3.isEmpty();
        if (r1 == 0) goto L_0x000a;
    L_0x0009:
        goto L_0x0034;
    L_0x000a:
        r1 = r2.getCanonicalPath();	 Catch:{ all -> 0x0034 }
        r2 = r2.toPath();	 Catch:{ all -> 0x0034 }
        r2 = r2.resolve(r3);	 Catch:{ all -> 0x0034 }
        r2 = r2.toFile();	 Catch:{ all -> 0x0034 }
        r2 = r2.getCanonicalPath();	 Catch:{ all -> 0x0034 }
        r3 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0034 }
        r3.<init>();	 Catch:{ all -> 0x0034 }
        r3.append(r1);	 Catch:{ all -> 0x0034 }
        r1 = java.io.File.separator;	 Catch:{ all -> 0x0034 }
        r3.append(r1);	 Catch:{ all -> 0x0034 }
        r3 = r3.toString();	 Catch:{ all -> 0x0034 }
        r2 = r2.startsWith(r3);	 Catch:{ all -> 0x0034 }
        return r2;
    L_0x0034:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.hotfix.tk.ziputil.TinkerZipUtil.validateZipEntryName(java.io.File, java.lang.String):boolean");
    }
}
