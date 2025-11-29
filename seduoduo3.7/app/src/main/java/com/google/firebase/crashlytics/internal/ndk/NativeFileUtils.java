package com.google.firebase.crashlytics.internal.ndk;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

/* loaded from: classes2.dex */
public final class NativeFileUtils {
    @NonNull
    /* renamed from: a */
    public static byte[] m15885a(@Nullable File file, @NonNull Context context) throws IOException {
        Throwable th;
        if (file == null || !file.exists()) {
            return new byte[0];
        }
        BufferedReader bufferedReader = null;
        try {
            bufferedReader = new BufferedReader(new FileReader(file));
            try {
                byte[] a = new BinaryImagesConverter(context, new Sha1FileIdStrategy()).m15892a(bufferedReader);
                CommonUtils.m16483a(bufferedReader);
                return a;
            } catch (Throwable th2) {
                th = th2;
                CommonUtils.m16483a(bufferedReader);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
