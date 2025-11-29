package com.amap.api.p213a.p214a;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.ShortBuffer;

/* renamed from: com.amap.api.a.a.eb */
/* loaded from: classes.dex */
public class NativeBufferAbstractPool extends AbstractPool<C2042a> {

    /* renamed from: b */
    private C2042a f9422b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: NativeBufferAbstractPool.java */
    /* renamed from: com.amap.api.a.a.eb$a */
    /* loaded from: classes.dex */
    public static final class C2042a extends Inlist<C2042a> {

        /* renamed from: a */
        ByteBuffer f9423a;

        /* renamed from: b */
        ShortBuffer f9424b;

        /* renamed from: c */
        FloatBuffer f9425c;

        /* renamed from: d */
        IntBuffer f9426d;

        /* renamed from: e */
        int f9427e;

        C2042a() {
        }

        /* renamed from: a */
        void m15494a(int i) {
            if (i < 32768) {
                i = 32768;
            }
            this.f9423a = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
            this.f9427e = i;
            this.f9424b = null;
            this.f9426d = null;
            this.f9425c = null;
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T extends com.amap.api.a.a.ev<T>, T extends com.amap.api.a.a.ev<?>] */
    /* renamed from: a */
    public C2042a m15497a(int i) {
        C2042a aVar = (C2042a) this.f9494a;
        if (aVar == null) {
            aVar = new C2042a();
        } else {
            this.f9494a = aVar.f9495f;
            aVar.f9495f = null;
        }
        if (aVar.f9427e < i) {
            aVar.m15494a(i);
        }
        this.f9422b = (C2042a) Inlist.m15293a(this.f9422b, aVar);
        return aVar;
    }

    /* renamed from: a */
    public void m15498a() {
        this.f9422b = m15294b((NativeBufferAbstractPool) this.f9422b);
    }

    /* renamed from: b */
    public ShortBuffer m15496b(int i) {
        C2042a a = m15497a(i * 2);
        if (a.f9424b == null) {
            a.f9423a.clear();
            a.f9424b = a.f9423a.asShortBuffer();
        } else {
            a.f9424b.clear();
        }
        return a.f9424b;
    }

    /* renamed from: c */
    public FloatBuffer m15495c(int i) {
        C2042a a = m15497a(i * 4);
        if (a.f9425c == null) {
            a.f9423a.clear();
            a.f9425c = a.f9423a.asFloatBuffer();
        } else {
            a.f9425c.clear();
        }
        a.f9425c.clear();
        return a.f9425c;
    }
}
