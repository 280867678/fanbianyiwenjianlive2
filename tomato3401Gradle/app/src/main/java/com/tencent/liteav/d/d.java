package com.tencent.liteav.d;

import android.graphics.Bitmap;

/* compiled from: ComStaticFilter.java */
/* loaded from: classes3.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private float f997a;

    /* renamed from: b  reason: collision with root package name */
    private Bitmap f998b;
    private Bitmap c;
    private float d;
    private float e;

    public d() {
    }

    public d(float f, Bitmap bitmap, float f2, Bitmap bitmap2, float f3) {
        this.f997a = f;
        this.f998b = bitmap;
        this.c = bitmap2;
        this.d = f2;
        this.e = f3;
    }

    public void a() {
        Bitmap bitmap = this.f998b;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f998b.recycle();
            this.f998b = null;
        }
        Bitmap bitmap2 = this.c;
        if (bitmap2 != null && !bitmap2.isRecycled()) {
            this.c.recycle();
            this.c = null;
        }
    }

    public float b() {
        return this.d;
    }

    public float c() {
        return this.e;
    }

    public float d() {
        return this.f997a;
    }

    public Bitmap e() {
        return this.f998b;
    }

    public Bitmap f() {
        return this.c;
    }

    public void a(float f) {
        this.d = f;
    }

    public void b(float f) {
        this.e = f;
    }
}
