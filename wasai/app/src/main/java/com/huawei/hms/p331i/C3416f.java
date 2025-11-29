package com.huawei.hms.p331i;

import com.huawei.hms.support.p344d.HMSLog;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* compiled from: IOUtils.java */
/* renamed from: com.huawei.hms.i.f */
/* loaded from: classes.dex */
public final class C3416f {
    /* renamed from: a */
    public static void m8270a(InputStream inputStream) {
        m8271a((Closeable) inputStream);
    }

    /* renamed from: a */
    public static void m8269a(OutputStream outputStream) {
        m8271a((Closeable) outputStream);
    }

    /* renamed from: a */
    public static void m8271a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
                HMSLog.m7975d("IOUtils", "An exception occurred while closing the 'Closeable' object.");
            }
        }
    }
}
