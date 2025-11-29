package com.tencent.liteav.c;

import com.tencent.liteav.d.c;
import com.tencent.liteav.d.d;
import com.tencent.liteav.d.h;

/* compiled from: VideoPreProcessConfig.java */
/* loaded from: classes2.dex */
public class j {
    private static j b;
    public float a;
    private com.tencent.liteav.d.j c;
    private h d;
    private c e;
    private d f;
    private int g;

    private j() {
        g();
    }

    public static j a() {
        if (b == null) {
            b = new j();
        }
        return b;
    }

    private void g() {
        f();
    }

    public com.tencent.liteav.d.j b() {
        return this.c;
    }

    public c c() {
        return this.e;
    }

    public d d() {
        return this.f;
    }

    public int e() {
        return this.g;
    }

    public void f() {
        this.a = 1.0f;
        com.tencent.liteav.d.j jVar = this.c;
        if (jVar != null) {
            jVar.b();
        }
        this.c = null;
        h hVar = this.d;
        if (hVar != null) {
            hVar.a();
        }
        d dVar = this.f;
        if (dVar != null) {
            dVar.a();
        }
        this.d = null;
        this.e = null;
        this.g = 0;
    }

    public void a(com.tencent.liteav.d.j jVar) {
        this.c = jVar;
    }

    public void a(c cVar) {
        this.e = cVar;
    }

    public void a(d dVar) {
        this.f = dVar;
    }

    public void a(int i) {
        this.g = i;
    }
}
