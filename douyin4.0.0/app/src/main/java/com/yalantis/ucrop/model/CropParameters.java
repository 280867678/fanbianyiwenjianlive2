package com.yalantis.ucrop.model;

import android.graphics.Bitmap;

/* renamed from: com.yalantis.ucrop.model.a */
/* loaded from: classes2.dex */
public class CropParameters {

    /* renamed from: a */
    private int f35051a;

    /* renamed from: b */
    private int f35052b;

    /* renamed from: c */
    private Bitmap.CompressFormat f35053c;

    /* renamed from: d */
    private int f35054d;

    /* renamed from: e */
    private String f35055e;

    /* renamed from: f */
    private String f35056f;

    /* renamed from: g */
    private ExifInfo f35057g;

    public CropParameters(int i, int i2, Bitmap.CompressFormat compressFormat, int i3, String str, String str2, ExifInfo bVar) {
        this.f35051a = i;
        this.f35052b = i2;
        this.f35053c = compressFormat;
        this.f35054d = i3;
        this.f35055e = str;
        this.f35056f = str2;
        this.f35057g = bVar;
    }

    /* renamed from: a */
    public int m4111a() {
        return this.f35051a;
    }

    /* renamed from: b */
    public int m4110b() {
        return this.f35052b;
    }

    /* renamed from: c */
    public Bitmap.CompressFormat m4109c() {
        return this.f35053c;
    }

    /* renamed from: d */
    public int m4108d() {
        return this.f35054d;
    }

    /* renamed from: e */
    public String m4107e() {
        return this.f35055e;
    }

    /* renamed from: f */
    public String m4106f() {
        return this.f35056f;
    }

    /* renamed from: g */
    public ExifInfo m4105g() {
        return this.f35057g;
    }
}
