package com;

import android.util.Log;
import arm.q6;
import arm.t7;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* compiled from: ۖۢۢۢۢۢۖۖۖۢۢۢۢۖۖۢۖۖۖۢۢۖۖۢۢۖۖۖۖۖ */
/* renamed from: com.kk */
/* loaded from: classes6.dex */
public final class C8014kk implements t7<ByteBuffer> {

    /* renamed from: a */
    public final File f26153a;

    public C8014kk(File file) {
        this.f26153a = file;
    }

    /* renamed from: a */
    public Class<ByteBuffer> m43620a() {
        return ByteBuffer.class;
    }

    /* renamed from: a */
    public void m43619a(q6 q6Var, t7.a<? super ByteBuffer> aVar) {
        try {
            aVar.m68462a(C8511my.m42210a(this.f26153a));
        } catch (IOException e) {
            Log.isLoggable("ByteBufferFileLoader", 3);
            aVar.m68463a(e);
        }
    }

    /* renamed from: b */
    public void m43618b() {
    }

    /* renamed from: c */
    public void m43617c() {
    }

    /* renamed from: d */
    public EnumC4534do m43616d() {
        return EnumC4534do.LOCAL;
    }
}
