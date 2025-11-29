package com.tencent.liteav.beauty.b;

import android.opengl.GLES20;
import com.tencent.liteav.basic.e.h;

/* compiled from: TXCGPUGreenScreenFilter.java */
/* loaded from: classes3.dex */
public class m {
    private static String i = "GPUGreenScreen";

    /* renamed from: a  reason: collision with root package name */
    private int f912a;

    /* renamed from: b  reason: collision with root package name */
    private int f913b;
    private boolean c;
    private af d;
    private boolean e;
    private h f;
    private g g;
    private boolean h;

    public int a(int i2) {
        return i2;
    }

    private void b() {
        af afVar = this.d;
        if (afVar != null) {
            afVar.a();
        }
        this.d = null;
        this.e = false;
        this.h = false;
    }

    public void a() {
        b();
        c();
        h hVar = this.f;
        if (hVar != null) {
            hVar.e();
            this.f = null;
        }
        g gVar = this.g;
        if (gVar != null) {
            gVar.e();
            this.g = null;
        }
        this.c = false;
    }

    private void c() {
        int i2 = this.f913b;
        if (!(i2 == -1 || i2 == this.f912a)) {
            GLES20.glDeleteTextures(1, new int[]{i2}, 0);
            this.f913b = -1;
        }
        int i3 = this.f912a;
        if (i3 != -1) {
            GLES20.glDeleteTextures(1, new int[]{i3}, 0);
            this.f912a = -1;
        }
    }
}
