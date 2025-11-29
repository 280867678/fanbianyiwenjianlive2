package com.airbnb.lottie.network;

import android.content.Context;
import androidx.annotation.Nullable;
import com.airbnb.lottie.L;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

class NetworkCache {
    private final Context appContext;
    private final String url;

    NetworkCache(Context context, String str) {
        this.appContext = context.getApplicationContext();
        this.url = str;
    }

    @androidx.annotation.WorkerThread
    @androidx.annotation.Nullable
    androidx.core.util.Pair<com.airbnb.lottie.network.FileExtension, java.io.InputStream> fetch() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r5 = this;
        r0 = 0;
        r1 = r5.url;	 Catch:{ FileNotFoundException -> 0x0048 }
        r1 = r5.getCachedFile(r1);	 Catch:{ FileNotFoundException -> 0x0048 }
        if (r1 != 0) goto L_0x000a;
    L_0x0009:
        return r0;
    L_0x000a:
        r2 = new java.io.FileInputStream;	 Catch:{ FileNotFoundException -> 0x0048 }
        r2.<init>(r1);	 Catch:{ FileNotFoundException -> 0x0048 }
        r0 = r1.getAbsolutePath();
        r3 = ".zip";
        r0 = r0.endsWith(r3);
        if (r0 == 0) goto L_0x001e;
    L_0x001b:
        r0 = com.airbnb.lottie.network.FileExtension.Zip;
        goto L_0x0020;
    L_0x001e:
        r0 = com.airbnb.lottie.network.FileExtension.Json;
    L_0x0020:
        r3 = new java.lang.StringBuilder;
        r3.<init>();
        r4 = "Cache hit for ";
        r3.append(r4);
        r4 = r5.url;
        r3.append(r4);
        r4 = " at ";
        r3.append(r4);
        r1 = r1.getAbsolutePath();
        r3.append(r1);
        r1 = r3.toString();
        com.airbnb.lottie.L.debug(r1);
        r1 = new androidx.core.util.Pair;
        r1.<init>(r0, r2);
        return r1;
    L_0x0048:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.network.NetworkCache.fetch():androidx.core.util.Pair<com.airbnb.lottie.network.FileExtension, java.io.InputStream>");
    }

    File writeTempCacheFile(InputStream inputStream, FileExtension fileExtension) throws IOException {
        File file = new File(this.appContext.getCacheDir(), filenameForUrl(this.url, fileExtension, true));
        try {
            fileExtension = new FileOutputStream(file);
            byte[] bArr = new byte[1024];
            while (true) {
                int read = inputStream.read(bArr);
                if (read != -1) {
                    fileExtension.write(bArr, 0, read);
                } else {
                    fileExtension.flush();
                    fileExtension.close();
                    inputStream.close();
                    return file;
                }
            }
        } catch (Throwable th) {
            inputStream.close();
        }
    }

    void renameTempFile(FileExtension fileExtension) {
        File file = new File(this.appContext.getCacheDir(), filenameForUrl(this.url, fileExtension, true));
        File file2 = new File(file.getAbsolutePath().replace(".temp", ""));
        fileExtension = file.renameTo(file2);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Copying temp file to real file (");
        stringBuilder.append(file2);
        stringBuilder.append(")");
        L.debug(stringBuilder.toString());
        if (fileExtension == null) {
            fileExtension = new StringBuilder();
            fileExtension.append("Unable to rename cache file ");
            fileExtension.append(file.getAbsolutePath());
            fileExtension.append(" to ");
            fileExtension.append(file2.getAbsolutePath());
            fileExtension.append(".");
            L.warn(fileExtension.toString());
        }
    }

    @Nullable
    private File getCachedFile(String str) throws FileNotFoundException {
        File file = new File(this.appContext.getCacheDir(), filenameForUrl(str, FileExtension.Json, false));
        if (file.exists()) {
            return file;
        }
        file = new File(this.appContext.getCacheDir(), filenameForUrl(str, FileExtension.Zip, false));
        return file.exists() != null ? file : null;
    }

    private static String filenameForUrl(String str, FileExtension fileExtension, boolean z) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("lottie_cache_");
        stringBuilder.append(str.replaceAll("\\W+", ""));
        stringBuilder.append(z ? fileExtension.extension : fileExtension.tempExtension());
        return stringBuilder.toString();
    }
}
