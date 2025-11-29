package com.tomato.ucrop.model;

import android.graphics.RectF;

/* compiled from: ImageState.java */
/* loaded from: classes2.dex */
public class c {
    private RectF a;
    private RectF b;
    private float c;
    private float d;

    public c(RectF rectF, RectF rectF2, float f, float f2) {
        this.a = rectF;
        this.b = rectF2;
        this.c = f;
        this.d = f2;
    }

    public RectF a() {
        return this.a;
    }

    public float b() {
        return this.d;
    }

    public RectF c() {
        return this.b;
    }

    public float d() {
        return this.c;
    }
}
