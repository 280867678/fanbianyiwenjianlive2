package com.soundcloud.android.crop;

import android.graphics.Bitmap;
import android.graphics.Matrix;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.soundcloud.android.crop.f */
/* loaded from: classes5.dex */
public class C11803f {

    /* renamed from: a */
    private Bitmap f40070a;

    /* renamed from: b */
    private int f40071b;

    public C11803f(Bitmap bitmap, int i) {
        this.f40070a = bitmap;
        this.f40071b = i % 360;
    }

    /* renamed from: a */
    public void m32778a(int i) {
        this.f40071b = i;
    }

    /* renamed from: a */
    public int m32779a() {
        return this.f40071b;
    }

    /* renamed from: b */
    public Bitmap m32776b() {
        return this.f40070a;
    }

    /* renamed from: a */
    public void m32777a(Bitmap bitmap) {
        this.f40070a = bitmap;
    }

    /* renamed from: c */
    public Matrix m32775c() {
        Matrix matrix = new Matrix();
        Bitmap bitmap = this.f40070a;
        if (!(bitmap == null || this.f40071b == 0)) {
            matrix.preTranslate(-(bitmap.getWidth() / 2), -(this.f40070a.getHeight() / 2));
            matrix.postRotate(this.f40071b);
            matrix.postTranslate(m32772f() / 2, m32773e() / 2);
        }
        return matrix;
    }

    /* renamed from: d */
    public boolean m32774d() {
        return (this.f40071b / 90) % 2 != 0;
    }

    /* renamed from: e */
    public int m32773e() {
        if (this.f40070a == null) {
            return 0;
        }
        if (m32774d()) {
            return this.f40070a.getWidth();
        }
        return this.f40070a.getHeight();
    }

    /* renamed from: f */
    public int m32772f() {
        if (this.f40070a == null) {
            return 0;
        }
        if (m32774d()) {
            return this.f40070a.getHeight();
        }
        return this.f40070a.getWidth();
    }

    /* renamed from: g */
    public void m32771g() {
        Bitmap bitmap = this.f40070a;
        if (bitmap != null) {
            bitmap.recycle();
            this.f40070a = null;
        }
    }
}
