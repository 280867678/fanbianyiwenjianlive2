package com;

import arm.pa;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;

/* compiled from: ۢۢۖۢۢۖۢۖۖۖۢۢۖۖۢۢۖۢۖۢۢۢۖۖۢۖۖۢۢۢ */
/* renamed from: com.lF */
/* loaded from: classes6.dex */
public class C8036lF implements pa.d<InputStream> {
    /* renamed from: a */
    public Class<InputStream> m43564a() {
        return InputStream.class;
    }

    /* renamed from: a */
    public void m43562a(Object obj) {
        ((InputStream) obj).close();
    }

    /* renamed from: a */
    public Object m43563a(File file) {
        return new FileInputStream(file);
    }
}
