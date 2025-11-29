package com.google.zxing.t.e;

/* compiled from: Codeword.java */
/* loaded from: classes2.dex */
final class d {
    private static final int f = -1;

    /* renamed from: a  reason: collision with root package name */
    private final int f7665a;

    /* renamed from: b  reason: collision with root package name */
    private final int f7666b;

    /* renamed from: c  reason: collision with root package name */
    private final int f7667c;

    /* renamed from: d  reason: collision with root package name */
    private final int f7668d;
    private int e = -1;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(int i, int i2, int i3, int i4) {
        this.f7665a = i;
        this.f7666b = i2;
        this.f7667c = i3;
        this.f7668d = i4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a(int i) {
        return i != -1 && this.f7667c == (i % 3) * 3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b() {
        return this.f7666b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int c() {
        return this.e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int d() {
        return this.f7665a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int e() {
        return this.f7668d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int f() {
        return this.f7666b - this.f7665a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean g() {
        return a(this.e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h() {
        this.e = ((this.f7668d / 30) * 3) + (this.f7667c / 3);
    }

    public String toString() {
        return this.e + "|" + this.f7668d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int a() {
        return this.f7667c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(int i) {
        this.e = i;
    }
}
