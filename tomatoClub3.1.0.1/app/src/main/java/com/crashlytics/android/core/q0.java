package com.crashlytics.android.core;

import com.crashlytics.android.core.c;
import io.fabric.sdk.android.services.common.CommonUtils;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: Sha1FileIdStrategy.java */
/* loaded from: classes.dex */
class q0 implements c.a {
    @Override // com.crashlytics.android.core.c.a
    public String a(File file) throws IOException {
        return a(file.getPath());
    }

    private static String a(String str) throws IOException {
        Throwable th;
        BufferedInputStream bufferedInputStream = null;
        try {
            BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(str));
            try {
                String a = CommonUtils.a((InputStream) bufferedInputStream2);
                CommonUtils.a((Closeable) bufferedInputStream2);
                return a;
            } catch (Throwable th2) {
                th = th2;
                bufferedInputStream = bufferedInputStream2;
                CommonUtils.a((Closeable) bufferedInputStream);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
