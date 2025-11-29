package com.tencent.liteav.beauty.a.a;

import android.view.Surface;

/* compiled from: WindowSurface.java */
/* loaded from: classes3.dex */
public class c extends b {

    /* renamed from: b  reason: collision with root package name */
    private Surface f873b;
    private boolean c;

    public c(a aVar, int i, int i2, boolean z) {
        super(aVar);
        a(i, i2);
        this.c = z;
    }

    public void c() {
        a();
        Surface surface = this.f873b;
        if (surface != null) {
            if (this.c) {
                surface.release();
            }
            this.f873b = null;
        }
    }
}
