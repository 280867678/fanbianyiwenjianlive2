package okhttp3.internal.http2;

import java.util.Arrays;

/* loaded from: classes3.dex */
public final class Settings {

    /* renamed from: a */
    public int f42061a;

    /* renamed from: b */
    public final int[] f42062b = new int[10];

    /* renamed from: a */
    public void m2664a() {
        this.f42061a = 0;
        Arrays.fill(this.f42062b, 0);
    }

    /* renamed from: b */
    public int m2660b() {
        if ((this.f42061a & 2) != 0) {
            return this.f42062b[1];
        }
        return -1;
    }

    /* renamed from: c */
    public int m2657c(int i) {
        return (this.f42061a & 32) != 0 ? this.f42062b[5] : i;
    }

    /* renamed from: d */
    public boolean m2655d(int i) {
        return ((1 << i) & this.f42061a) != 0;
    }

    /* renamed from: b */
    public int m2659b(int i) {
        return (this.f42061a & 16) != 0 ? this.f42062b[4] : i;
    }

    /* renamed from: c */
    public int m2658c() {
        if ((this.f42061a & 128) != 0) {
            return this.f42062b[7];
        }
        return 65535;
    }

    /* renamed from: d */
    public int m2656d() {
        return Integer.bitCount(this.f42061a);
    }

    /* renamed from: a */
    public Settings m2662a(int i, int i2) {
        if (i >= 0) {
            int[] iArr = this.f42062b;
            if (i < iArr.length) {
                this.f42061a = (1 << i) | this.f42061a;
                iArr[i] = i2;
            }
        }
        return this;
    }

    /* renamed from: a */
    public int m2663a(int i) {
        return this.f42062b[i];
    }

    /* renamed from: a */
    public void m2661a(Settings settings) {
        for (int i = 0; i < 10; i++) {
            if (settings.m2655d(i)) {
                m2662a(i, settings.m2663a(i));
            }
        }
    }
}
