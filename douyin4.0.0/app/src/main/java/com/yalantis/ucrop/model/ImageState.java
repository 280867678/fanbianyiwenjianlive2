package com.yalantis.ucrop.model;

import android.graphics.RectF;

/* renamed from: com.yalantis.ucrop.model.c */
/* loaded from: classes2.dex */
public class ImageState {

    /* renamed from: a */
    private RectF f35061a;

    /* renamed from: b */
    private RectF f35062b;

    /* renamed from: c */
    private float f35063c;

    /* renamed from: d */
    private float f35064d;

    public ImageState(RectF rectF, RectF rectF2, float f, float f2) {
        this.f35061a = rectF;
        this.f35062b = rectF2;
        this.f35063c = f;
        this.f35064d = f2;
    }

    /* renamed from: a */
    public RectF m4098a() {
        return this.f35061a;
    }

    /* renamed from: b */
    public RectF m4097b() {
        return this.f35062b;
    }

    /* renamed from: c */
    public float m4096c() {
        return this.f35063c;
    }

    /* renamed from: d */
    public float m4095d() {
        return this.f35064d;
    }
}
