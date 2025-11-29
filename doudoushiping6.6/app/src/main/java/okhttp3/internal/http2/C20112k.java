package okhttp3.internal.http2;

import java.util.Arrays;

/* renamed from: okhttp3.internal.http2.k */
/* loaded from: classes.dex */
public final class C20112k {

    /* renamed from: a */
    static final int f62067a = 65535;

    /* renamed from: b */
    static final int f62068b = 1;

    /* renamed from: c */
    static final int f62069c = 2;

    /* renamed from: d */
    static final int f62070d = 4;

    /* renamed from: e */
    static final int f62071e = 5;

    /* renamed from: f */
    static final int f62072f = 6;

    /* renamed from: g */
    static final int f62073g = 7;

    /* renamed from: h */
    static final int f62074h = 10;

    /* renamed from: i */
    private int f62075i;

    /* renamed from: j */
    private final int[] f62076j = new int[10];

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m7957a() {
        this.f62075i = 0;
        Arrays.fill(this.f62076j, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public C20112k m7955a(int i, int i2) {
        if (i >= 0) {
            int[] iArr = this.f62076j;
            if (i < iArr.length) {
                this.f62075i = (1 << i) | this.f62075i;
                iArr[i] = i2;
            }
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m7956a(int i) {
        return ((1 << i) & this.f62075i) != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m7951b(int i) {
        return this.f62076j[i];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m7952b() {
        return Integer.bitCount(this.f62075i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m7950c() {
        if ((this.f62075i & 2) != 0) {
            return this.f62076j[1];
        }
        return -1;
    }

    /* renamed from: a */
    boolean m7953a(boolean z) {
        return ((this.f62075i & 4) != 0 ? this.f62076j[2] : z ? 1 : 0) == 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m7949c(int i) {
        return (this.f62075i & 16) != 0 ? this.f62076j[4] : i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public int m7947d(int i) {
        return (this.f62075i & 32) != 0 ? this.f62076j[5] : i;
    }

    /* renamed from: e */
    int m7946e(int i) {
        return (this.f62075i & 64) != 0 ? this.f62076j[6] : i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public int m7948d() {
        if ((this.f62075i & 128) != 0) {
            return this.f62076j[7];
        }
        return 65535;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m7954a(C20112k kVar) {
        for (int i = 0; i < 10; i++) {
            if (kVar.m7956a(i)) {
                m7955a(i, kVar.m7951b(i));
            }
        }
    }
}
