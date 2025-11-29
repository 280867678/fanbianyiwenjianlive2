package com.kwad.sdk.pngencrypt;

/* loaded from: classes6.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    final k f3680a;

    /* renamed from: b  reason: collision with root package name */
    int f3681b;
    int c;
    int d;
    int e;
    int f;
    int g;
    private int j;
    private int k;
    private boolean o;
    private int i = 0;
    private int l = -1;
    private int m = -1;
    private int n = 0;
    int h = 0;

    public e(k kVar) {
        this.o = false;
        this.f3680a = kVar;
        this.o = false;
        b(1);
        a(0);
    }

    private void a(int i) {
        this.l = i;
        int i2 = (i * this.f3681b) + this.d;
        this.m = i2;
        if (i2 < 0 || i2 >= this.f3680a.f3684b) {
            throw new PngjException("bad row - this should not happen");
        }
    }

    private void b(int i) {
        int i2;
        int i3;
        if (this.i == i) {
            return;
        }
        this.i = i;
        byte[] c = c(i);
        this.c = c[0];
        this.f3681b = c[1];
        this.e = c[2];
        this.d = c[3];
        if (this.f3680a.f3684b > this.d) {
            int i4 = this.f3680a.f3684b;
            int i5 = this.f3681b;
            i2 = (((i4 + i5) - 1) - this.d) / i5;
        } else {
            i2 = 0;
        }
        this.j = i2;
        if (this.f3680a.f3683a > this.e) {
            int i6 = this.f3680a.f3683a;
            int i7 = this.c;
            i3 = (((i6 + i7) - 1) - this.e) / i7;
        } else {
            i3 = 0;
        }
        this.k = i3;
        if (i3 == 0) {
            this.j = 0;
        }
        this.g = this.c * this.f3680a.d;
        this.f = this.e * this.f3680a.d;
    }

    private static byte[] c(int i) {
        switch (i) {
            case 1:
                return new byte[]{8, 8, 0, 0};
            case 2:
                return new byte[]{8, 8, 4, 0};
            case 3:
                return new byte[]{4, 8, 0, 4};
            case 4:
                return new byte[]{4, 4, 2, 0};
            case 5:
                return new byte[]{2, 4, 0, 2};
            case 6:
                return new byte[]{2, 2, 1, 0};
            case 7:
                return new byte[]{1, 2, 0, 1};
            default:
                throw new PngjException("bad interlace pass" + i);
        }
    }

    private int h() {
        return f();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean a() {
        int i;
        while (true) {
            this.n++;
            int i2 = this.j;
            if (i2 != 0 && (i = this.l) < i2 - 1) {
                a(i + 1);
                break;
            }
            int i3 = this.i;
            if (i3 != 7) {
                b(i3 + 1);
                if (this.j != 0) {
                    a(0);
                    break;
                }
                this.n--;
            } else {
                this.o = true;
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int b() {
        return this.l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int c() {
        return this.m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int d() {
        return this.i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int e() {
        return this.j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int f() {
        return this.k;
    }

    public final int g() {
        return ((this.f3680a.i * h()) + 7) / 8;
    }
}
