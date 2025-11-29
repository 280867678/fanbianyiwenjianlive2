package com.google.zxing.u.c;

import com.google.zxing.l;

/* compiled from: FinderPattern.java */
/* loaded from: classes2.dex */
public final class d extends l {

    /* renamed from: c  reason: collision with root package name */
    private final float f7710c;

    /* renamed from: d  reason: collision with root package name */
    private final int f7711d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(float f, float f2, float f3) {
        this(f, f2, f3, 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a(float f, float f2, float f3) {
        if (Math.abs(f2 - b()) > f || Math.abs(f3 - a()) > f) {
            return false;
        }
        float abs = Math.abs(f - this.f7710c);
        return abs <= 1.0f || abs <= this.f7710c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d b(float f, float f2, float f3) {
        int i = this.f7711d;
        int i2 = i + 1;
        float a2 = (i * a()) + f2;
        float f4 = i2;
        return new d(a2 / f4, ((this.f7711d * b()) + f) / f4, ((this.f7711d * this.f7710c) + f3) / f4, i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int c() {
        return this.f7711d;
    }

    public float d() {
        return this.f7710c;
    }

    private d(float f, float f2, float f3, int i) {
        super(f, f2);
        this.f7710c = f3;
        this.f7711d = i;
    }
}
