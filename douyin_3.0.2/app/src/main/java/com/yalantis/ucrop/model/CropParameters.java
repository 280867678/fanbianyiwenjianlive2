package com.yalantis.ucrop.model;

import android.graphics.Bitmap;

/* renamed from: com.yalantis.ucrop.model.a */
/* loaded from: classes2.dex */
public class CropParameters {

    /* renamed from: a */
    private int f31425a;

    /* renamed from: b */
    private int f31426b;

    /* renamed from: c */
    private Bitmap.CompressFormat f31427c;

    /* renamed from: d */
    private int f31428d;

    /* renamed from: e */
    private String f31429e;

    /* renamed from: f */
    private String f31430f;

    /* renamed from: g */
    private ExifInfo f31431g;

    public CropParameters(int i, int i2, Bitmap.CompressFormat compressFormat, int i3, String str, String str2, ExifInfo bVar) {
        this.f31425a = i;
        this.f31426b = i2;
        this.f31427c = compressFormat;
        this.f31428d = i3;
        this.f31429e = str;
        this.f31430f = str2;
        this.f31431g = bVar;
    }

    /* renamed from: a */
    public int m4184a() {
        return this.f31425a;
    }

    /* renamed from: b */
    public int m4183b() {
        return this.f31426b;
    }

    /* renamed from: c */
    public Bitmap.CompressFormat m4182c() {
        return this.f31427c;
    }

    /* renamed from: d */
    public int m4181d() {
        return this.f31428d;
    }

    /* renamed from: e */
    public String m4180e() {
        return this.f31429e;
    }

    /* renamed from: f */
    public String m4179f() {
        return this.f31430f;
    }

    /* renamed from: g */
    public ExifInfo m4178g() {
        return this.f31431g;
    }
}
