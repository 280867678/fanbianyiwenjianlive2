package com.tencent.liteav.c;

import com.tencent.liteav.d.c;
import com.tencent.liteav.d.d;
import com.tencent.liteav.d.h;

/* compiled from: VideoPreProcessConfig.java */
/* loaded from: classes3.dex */
public class j {

    /* renamed from: b  reason: collision with root package name */
    private static j f976b;

    /* renamed from: a  reason: collision with root package name */
    public float f977a;
    private com.tencent.liteav.d.j c;
    private h d;
    private c e;
    private d f;
    private int g;

    public static j a() {
        if (f976b == null) {
            f976b = new j();
        }
        return f976b;
    }

    private j() {
        g();
    }

    private void g() {
        f();
    }

    public void a(com.tencent.liteav.d.j jVar) {
        this.c = jVar;
    }

    public com.tencent.liteav.d.j b() {
        return this.c;
    }

    public void a(c cVar) {
        this.e = cVar;
    }

    public c c() {
        return this.e;
    }

    public d d() {
        return this.f;
    }

    public void a(d dVar) {
        this.f = dVar;
    }

    public int e() {
        return this.g;
    }

    public void a(int i) {
        this.g = i;
    }

    public void f() {
        this.f977a = 1.0f;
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
}
