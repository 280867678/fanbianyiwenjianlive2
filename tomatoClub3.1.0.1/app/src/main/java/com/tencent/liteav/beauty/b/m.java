package com.tencent.liteav.beauty.b;

import android.opengl.GLES20;
import com.tencent.liteav.basic.e.h;

/* compiled from: TXCGPUGreenScreenFilter.java */
/* loaded from: classes2.dex */
public class m {
    private static String i = "GPUGreenScreen";
    private int a;
    private int b;
    private boolean c;
    private af d;
    private boolean e;
    private h f;
    private g g;
    private boolean h;

    private void b() {
        af afVar = this.d;
        if (afVar != null) {
            afVar.a();
        }
        this.d = null;
        this.e = false;
        this.h = false;
    }

    private void c() {
        int i2 = this.b;
        if (!(i2 == -1 || i2 == this.a)) {
            GLES20.glDeleteTextures(1, new int[]{i2}, 0);
            this.b = -1;
        }
        int i3 = this.a;
        if (i3 != -1) {
            GLES20.glDeleteTextures(1, new int[]{i3}, 0);
            this.a = -1;
        }
    }

    public int a(int i2) {
        return i2;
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
}
