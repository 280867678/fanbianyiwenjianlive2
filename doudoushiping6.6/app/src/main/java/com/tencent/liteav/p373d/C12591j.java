package com.tencent.liteav.p373d;

import android.graphics.Bitmap;
import com.tencent.liteav.p378i.C12757a;

/* renamed from: com.tencent.liteav.d.j */
/* loaded from: classes5.dex */
public class C12591j {

    /* renamed from: a */
    private Bitmap f43461a;

    /* renamed from: b */
    private C12757a.C12764g f43462b;

    public C12591j(Bitmap bitmap, C12757a.C12764g gVar) {
        this.f43461a = bitmap;
        this.f43462b = gVar;
    }

    /* renamed from: c */
    public Bitmap m29298c() {
        return this.f43461a;
    }

    /* renamed from: d */
    public C12757a.C12764g m29297d() {
        return this.f43462b;
    }

    /* renamed from: b */
    public void mo29299b() {
        Bitmap bitmap = this.f43461a;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f43461a.recycle();
            this.f43461a = null;
        }
        this.f43462b = null;
    }
}
