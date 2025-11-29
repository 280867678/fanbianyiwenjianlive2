package com.tencent.liteav.beauty.p369b;

import android.opengl.GLES20;
import com.tencent.liteav.basic.p363e.C12440h;

/* renamed from: com.tencent.liteav.beauty.b.m */
/* loaded from: classes5.dex */
public class C12523m {

    /* renamed from: i */
    private static String f43074i = "GPUGreenScreen";

    /* renamed from: a */
    private int f43075a;

    /* renamed from: b */
    private int f43076b;

    /* renamed from: c */
    private boolean f43077c;

    /* renamed from: d */
    private C12498af f43078d;

    /* renamed from: e */
    private boolean f43079e;

    /* renamed from: f */
    private C12440h f43080f;

    /* renamed from: g */
    private C12513g f43081g;

    /* renamed from: h */
    private boolean f43082h;

    /* renamed from: a */
    public int m29685a(int i) {
        return i;
    }

    /* renamed from: b */
    private void m29684b() {
        C12498af afVar = this.f43078d;
        if (afVar != null) {
            afVar.m29740a();
        }
        this.f43078d = null;
        this.f43079e = false;
        this.f43082h = false;
    }

    /* renamed from: a */
    public void m29686a() {
        m29684b();
        m29683c();
        C12440h hVar = this.f43080f;
        if (hVar != null) {
            hVar.mo28353e();
            this.f43080f = null;
        }
        C12513g gVar = this.f43081g;
        if (gVar != null) {
            gVar.mo28353e();
            this.f43081g = null;
        }
        this.f43077c = false;
    }

    /* renamed from: c */
    private void m29683c() {
        int i = this.f43076b;
        if (!(i == -1 || i == this.f43075a)) {
            GLES20.glDeleteTextures(1, new int[]{i}, 0);
            this.f43076b = -1;
        }
        int i2 = this.f43075a;
        if (i2 != -1) {
            GLES20.glDeleteTextures(1, new int[]{i2}, 0);
            this.f43075a = -1;
        }
    }
}
