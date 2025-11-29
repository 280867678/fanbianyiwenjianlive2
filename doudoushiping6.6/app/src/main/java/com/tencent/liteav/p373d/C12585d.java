package com.tencent.liteav.p373d;

import android.graphics.Bitmap;

/* renamed from: com.tencent.liteav.d.d */
/* loaded from: classes5.dex */
public class C12585d {

    /* renamed from: a */
    private float f43447a;

    /* renamed from: b */
    private Bitmap f43448b;

    /* renamed from: c */
    private Bitmap f43449c;

    /* renamed from: d */
    private float f43450d;

    /* renamed from: e */
    private float f43451e;

    public C12585d() {
    }

    public C12585d(float f, Bitmap bitmap, float f2, Bitmap bitmap2, float f3) {
        this.f43447a = f;
        this.f43448b = bitmap;
        this.f43449c = bitmap2;
        this.f43450d = f2;
        this.f43451e = f3;
    }

    /* renamed from: a */
    public void m29356a() {
        Bitmap bitmap = this.f43448b;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f43448b.recycle();
            this.f43448b = null;
        }
        Bitmap bitmap2 = this.f43449c;
        if (bitmap2 != null && !bitmap2.isRecycled()) {
            this.f43449c.recycle();
            this.f43449c = null;
        }
    }

    /* renamed from: b */
    public float m29354b() {
        return this.f43450d;
    }

    /* renamed from: c */
    public float m29352c() {
        return this.f43451e;
    }

    /* renamed from: d */
    public float m29351d() {
        return this.f43447a;
    }

    /* renamed from: e */
    public Bitmap m29350e() {
        return this.f43448b;
    }

    /* renamed from: f */
    public Bitmap m29349f() {
        return this.f43449c;
    }

    /* renamed from: a */
    public void m29355a(float f) {
        this.f43450d = f;
    }

    /* renamed from: b */
    public void m29353b(float f) {
        this.f43451e = f;
    }
}
