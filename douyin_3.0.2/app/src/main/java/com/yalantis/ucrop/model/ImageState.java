package com.yalantis.ucrop.model;

import android.graphics.RectF;

/* renamed from: com.yalantis.ucrop.model.c */
/* loaded from: classes2.dex */
public class ImageState {

    /* renamed from: a */
    private RectF f31435a;

    /* renamed from: b */
    private RectF f31436b;

    /* renamed from: c */
    private float f31437c;

    /* renamed from: d */
    private float f31438d;

    public ImageState(RectF rectF, RectF rectF2, float f, float f2) {
        this.f31435a = rectF;
        this.f31436b = rectF2;
        this.f31437c = f;
        this.f31438d = f2;
    }

    /* renamed from: a */
    public RectF m4171a() {
        return this.f31435a;
    }

    /* renamed from: b */
    public RectF m4170b() {
        return this.f31436b;
    }

    /* renamed from: c */
    public float m4169c() {
        return this.f31437c;
    }

    /* renamed from: d */
    public float m4168d() {
        return this.f31438d;
    }
}
