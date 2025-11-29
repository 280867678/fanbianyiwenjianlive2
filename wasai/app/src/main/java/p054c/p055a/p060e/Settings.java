package p054c.p055a.p060e;

import java.util.Arrays;

/* renamed from: c.a.e.n */
/* loaded from: classes.dex */
public final class Settings {

    /* renamed from: a */
    private int f4755a;

    /* renamed from: b */
    private final int[] f4756b = new int[10];

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m21261a() {
        this.f4755a = 0;
        Arrays.fill(this.f4756b, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public Settings m21259a(int i, int i2) {
        int[] iArr = this.f4756b;
        if (i >= iArr.length) {
            return this;
        }
        this.f4755a = (1 << i) | this.f4755a;
        iArr[i] = i2;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m21260a(int i) {
        return ((1 << i) & this.f4755a) != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m21256b(int i) {
        return this.f4756b[i];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m21257b() {
        return Integer.bitCount(this.f4755a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m21255c() {
        if ((this.f4755a & 2) != 0) {
            return this.f4756b[1];
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m21254c(int i) {
        return (this.f4755a & 16) != 0 ? this.f4756b[4] : i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public int m21252d(int i) {
        return (this.f4755a & 32) != 0 ? this.f4756b[5] : i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public int m21253d() {
        if ((this.f4755a & 128) != 0) {
            return this.f4756b[7];
        }
        return 65535;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m21258a(Settings nVar) {
        for (int i = 0; i < 10; i++) {
            if (nVar.m21260a(i)) {
                m21259a(i, nVar.m21256b(i));
            }
        }
    }
}
