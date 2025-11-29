package com.yalantis.ucrop.model;

import android.graphics.Bitmap;

/* compiled from: CropParameters.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private int f9773a;

    /* renamed from: b  reason: collision with root package name */
    private int f9774b;

    /* renamed from: c  reason: collision with root package name */
    private Bitmap.CompressFormat f9775c;

    /* renamed from: d  reason: collision with root package name */
    private int f9776d;
    private String e;
    private String f;
    private b g;

    public a(int i, int i2, Bitmap.CompressFormat compressFormat, int i3, String str, String str2, b bVar) {
        this.f9773a = i;
        this.f9774b = i2;
        this.f9775c = compressFormat;
        this.f9776d = i3;
        this.e = str;
        this.f = str2;
        this.g = bVar;
    }

    public Bitmap.CompressFormat a() {
        return this.f9775c;
    }

    public int b() {
        return this.f9776d;
    }

    public b c() {
        return this.g;
    }

    public String d() {
        return this.e;
    }

    public String e() {
        return this.f;
    }

    public int f() {
        return this.f9773a;
    }

    public int g() {
        return this.f9774b;
    }
}
