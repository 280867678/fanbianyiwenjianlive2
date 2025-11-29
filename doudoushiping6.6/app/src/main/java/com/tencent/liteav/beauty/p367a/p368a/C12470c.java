package com.tencent.liteav.beauty.p367a.p368a;

import android.view.Surface;

/* renamed from: com.tencent.liteav.beauty.a.a.c */
/* loaded from: classes5.dex */
public class C12470c extends C12469b {

    /* renamed from: b */
    private Surface f42773b;

    /* renamed from: c */
    private boolean f42774c;

    public C12470c(C12468a aVar, int i, int i2, boolean z) {
        super(aVar);
        m29851a(i, i2);
        this.f42774c = z;
    }

    /* renamed from: c */
    public void m29849c() {
        m29852a();
        Surface surface = this.f42773b;
        if (surface != null) {
            if (this.f42774c) {
                surface.release();
            }
            this.f42773b = null;
        }
    }
}
