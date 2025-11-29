package com.google.zxing.s.c0.g.e;

import com.google.zxing.FormatException;

/* compiled from: DecodedNumeric.java */
/* loaded from: classes2.dex */
final class p extends q {

    /* renamed from: d  reason: collision with root package name */
    static final int f7596d = 10;

    /* renamed from: b  reason: collision with root package name */
    private final int f7597b;

    /* renamed from: c  reason: collision with root package name */
    private final int f7598c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public p(int i, int i2, int i3) throws FormatException {
        super(i);
        if (i2 < 0 || i2 > 10 || i3 < 0 || i3 > 10) {
            throw FormatException.getFormatInstance();
        }
        this.f7597b = i2;
        this.f7598c = i3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b() {
        return this.f7597b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int c() {
        return this.f7598c;
    }

    int d() {
        return (this.f7597b * 10) + this.f7598c;
    }

    boolean e() {
        return this.f7597b == 10 || this.f7598c == 10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean f() {
        return this.f7597b == 10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean g() {
        return this.f7598c == 10;
    }
}
