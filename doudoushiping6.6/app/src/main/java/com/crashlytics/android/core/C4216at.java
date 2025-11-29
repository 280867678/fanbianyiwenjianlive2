package com.crashlytics.android.core;

import com.crashlytics.android.core.C4224c;
import io.fabric.sdk.android.services.common.CommonUtils;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

/* renamed from: com.crashlytics.android.core.at */
/* loaded from: classes2.dex */
class C4216at implements C4224c.AbstractC4225a {
    @Override // com.crashlytics.android.core.C4224c.AbstractC4225a
    /* renamed from: a */
    public String mo56489a(File file) throws IOException {
        return m56506a(file.getPath());
    }

    /* renamed from: a */
    private static String m56506a(String str) throws IOException {
        Throwable th;
        BufferedInputStream bufferedInputStream = null;
        try {
            BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(str));
            try {
                String b = CommonUtils.m17890b(bufferedInputStream2);
                CommonUtils.m17909a((Closeable) bufferedInputStream2);
                return b;
            } catch (Throwable th2) {
                th = th2;
                bufferedInputStream = bufferedInputStream2;
                CommonUtils.m17909a((Closeable) bufferedInputStream);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
