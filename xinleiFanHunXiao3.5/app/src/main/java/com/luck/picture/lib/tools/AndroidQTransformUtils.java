package com.luck.picture.lib.tools;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.engine.CacheResourcesEngine;
import java.io.File;
import java.io.InputStream;
import java.util.Objects;
import okio.BufferedSource;
import okio.Okio;

/* loaded from: classes7.dex */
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
    */
    public static String copyPathToAndroidQ(Context context, String str, int i, int i2, String str2, String str3) {
        Throwable th;
        BufferedSource bufferedSource;
        Exception e;
        Uri parse;
        String createFilePath;
        File file;
        CacheResourcesEngine cacheResourcesEngine = PictureSelectionConfig.cacheResourcesEngine;
        if (cacheResourcesEngine != null) {
            String onCachePath = cacheResourcesEngine.onCachePath(context, str);
            if (!TextUtils.isEmpty(onCachePath)) {
                return onCachePath;
            }
        }
        BufferedSource bufferedSource2 = null;
        try {
            parse = Uri.parse(str);
            createFilePath = PictureFileUtils.createFilePath(context, StringUtils.getEncryptionValue(str, i, i2), str2, str3);
            file = new File(createFilePath);
        } catch (Exception e2) {
            e = e2;
            bufferedSource = null;
        } catch (Throwable th2) {
            th = th2;
            if (bufferedSource2 != null) {
                PictureFileUtils.close(bufferedSource2);
            }
            throw th;
        }
        if (file.exists()) {
            return createFilePath;
        }
        bufferedSource = Okio.buffer(Okio.source((InputStream) Objects.requireNonNull(context.getContentResolver().openInputStream(parse))));
        try {
            try {
            } catch (Exception e3) {
                e = e3;
                e.printStackTrace();
                if (bufferedSource != null) {
                }
                return null;
            }
            if (PictureFileUtils.bufferCopy(bufferedSource, file)) {
                if (bufferedSource != null && bufferedSource.isOpen()) {
                    PictureFileUtils.close(bufferedSource);
                }
                return createFilePath;
            }
            if (bufferedSource != null) {
            }
            return null;
        } catch (Throwable th3) {
            th = th3;
            bufferedSource2 = bufferedSource;
            if (bufferedSource2 != null && bufferedSource2.isOpen()) {
                PictureFileUtils.close(bufferedSource2);
            }
            throw th;
        }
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
