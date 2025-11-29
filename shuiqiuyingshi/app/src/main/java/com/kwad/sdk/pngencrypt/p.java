package com.kwad.sdk.pngencrypt;

/* loaded from: classes6.dex */
final class p {

    /* renamed from: a  reason: collision with root package name */
    public final k f3692a;

    /* renamed from: b  reason: collision with root package name */
    public final e f3693b;
    public final boolean c;
    int d;
    int e;
    int f;
    int g;
    int h;
    int i;
    int j;
    int k;
    int l;
    int m;
    int n;
    byte[] o;
    int p;

    public p(k kVar, e eVar) {
        this.f3692a = kVar;
        this.f3693b = eVar;
        this.c = eVar != null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(int i) {
        int i2;
        this.h = i;
        if (this.c) {
            this.n = this.f3693b.d();
            this.e = this.f3693b.c;
            this.d = this.f3693b.f3681b;
            this.g = this.f3693b.e;
            this.f = this.f3693b.d;
            this.i = this.f3693b.c();
            this.j = this.f3693b.b();
            this.k = this.f3693b.e();
            this.l = this.f3693b.f();
            i2 = ((this.f3692a.i * this.l) + 7) / 8;
        } else {
            this.n = 1;
            this.d = 1;
            this.e = 1;
            this.f = 0;
            this.g = 0;
            this.j = i;
            this.i = i;
            this.k = this.f3692a.f3684b;
            this.l = this.f3692a.f3683a;
            i2 = this.f3692a.k;
        }
        this.m = i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(byte[] bArr, int i) {
        this.o = bArr;
        this.p = i;
    }
}
