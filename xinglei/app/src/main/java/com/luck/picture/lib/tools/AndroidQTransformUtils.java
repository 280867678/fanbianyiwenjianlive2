package com.luck.picture.lib.tools;

import android.content.Context;
import android.net.Uri;
import java.io.File;

/* loaded from: classes6.dex */
public class AndroidQTransformUtils {
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0056, code lost:
        if (r2.isOpen() != false) goto L_0x006a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0068, code lost:
        if (r2.isOpen() != false) goto L_0x006a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006a, code lost:
        com.luck.picture.lib.tools.PictureFileUtils.close(r2);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String copyPathToAndroidQ(android.content.Context r2, java.lang.String r3, int r4, int r5, java.lang.String r6, java.lang.String r7) {
        /*
            com.luck.picture.lib.engine.CacheResourcesEngine r0 = com.luck.picture.lib.config.PictureSelectionConfig.cacheResourcesEngine
            if (r0 == 0) goto L_0x000f
            java.lang.String r0 = r0.onCachePath(r2, r3)
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 != 0) goto L_0x000f
            return r0
        L_0x000f:
            r0 = 0
            android.net.Uri r1 = android.net.Uri.parse(r3)     // Catch: all -> 0x005b, Exception -> 0x005d
            java.lang.String r3 = com.luck.picture.lib.tools.StringUtils.getEncryptionValue(r3, r4, r5)     // Catch: all -> 0x005b, Exception -> 0x005d
            java.lang.String r3 = com.luck.picture.lib.tools.PictureFileUtils.createFilePath(r2, r3, r6, r7)     // Catch: all -> 0x005b, Exception -> 0x005d
            java.io.File r4 = new java.io.File     // Catch: all -> 0x005b, Exception -> 0x005d
            r4.<init>(r3)     // Catch: all -> 0x005b, Exception -> 0x005d
            boolean r5 = r4.exists()     // Catch: all -> 0x005b, Exception -> 0x005d
            if (r5 == 0) goto L_0x0028
            return r3
        L_0x0028:
            android.content.ContentResolver r2 = r2.getContentResolver()     // Catch: all -> 0x005b, Exception -> 0x005d
            java.io.InputStream r2 = r2.openInputStream(r1)     // Catch: all -> 0x005b, Exception -> 0x005d
            java.lang.Object r2 = java.util.Objects.requireNonNull(r2)     // Catch: all -> 0x005b, Exception -> 0x005d
            java.io.InputStream r2 = (java.io.InputStream) r2     // Catch: all -> 0x005b, Exception -> 0x005d
            okio.Source r2 = okio.Okio.source(r2)     // Catch: all -> 0x005b, Exception -> 0x005d
            okio.BufferedSource r2 = okio.Okio.buffer(r2)     // Catch: all -> 0x005b, Exception -> 0x005d
            boolean r4 = com.luck.picture.lib.tools.PictureFileUtils.bufferCopy(r2, r4)     // Catch: Exception -> 0x0059, all -> 0x006e
            if (r4 == 0) goto L_0x0050
            if (r2 == 0) goto L_0x004f
            boolean r4 = r2.isOpen()
            if (r4 == 0) goto L_0x004f
            com.luck.picture.lib.tools.PictureFileUtils.close(r2)
        L_0x004f:
            return r3
        L_0x0050:
            if (r2 == 0) goto L_0x006d
            boolean r3 = r2.isOpen()
            if (r3 == 0) goto L_0x006d
            goto L_0x006a
        L_0x0059:
            r3 = move-exception
            goto L_0x005f
        L_0x005b:
            r3 = move-exception
            goto L_0x0070
        L_0x005d:
            r3 = move-exception
            r2 = r0
        L_0x005f:
            r3.printStackTrace()     // Catch: all -> 0x006e
            if (r2 == 0) goto L_0x006d
            boolean r3 = r2.isOpen()
            if (r3 == 0) goto L_0x006d
        L_0x006a:
            com.luck.picture.lib.tools.PictureFileUtils.close(r2)
        L_0x006d:
            return r0
        L_0x006e:
            r3 = move-exception
            r0 = r2
        L_0x0070:
            if (r0 == 0) goto L_0x007b
            boolean r2 = r0.isOpen()
            if (r2 == 0) goto L_0x007b
            com.luck.picture.lib.tools.PictureFileUtils.close(r0)
        L_0x007b:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luck.picture.lib.tools.AndroidQTransformUtils.copyPathToAndroidQ(android.content.Context, java.lang.String, int, int, java.lang.String, java.lang.String):java.lang.String");
    }

    public static boolean copyPathToDCIM(Context context, File file, Uri uri) {
        try {
            return PictureFileUtils.bufferCopy(file, context.getContentResolver().openOutputStream(uri));
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
