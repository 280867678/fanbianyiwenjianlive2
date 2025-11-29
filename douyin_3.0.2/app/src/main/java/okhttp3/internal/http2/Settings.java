package okhttp3.internal.http2;

import java.util.Arrays;

/* renamed from: okhttp3.internal.http2.k */
/* loaded from: classes2.dex */
public final class Settings {

    /* renamed from: a */
    static final int f33613a = 65535;

    /* renamed from: b */
    static final int f33614b = 1;

    /* renamed from: c */
    static final int f33615c = 2;

    /* renamed from: d */
    static final int f33616d = 4;

    /* renamed from: e */
    static final int f33617e = 5;

    /* renamed from: f */
    static final int f33618f = 6;

    /* renamed from: g */
    static final int f33619g = 7;

    /* renamed from: h */
    static final int f33620h = 10;

    /* renamed from: i */
    private int f33621i;

    /* renamed from: j */
    private final int[] f33622j = new int[10];

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m1250a() {
        this.f33621i = 0;
        Arrays.fill(this.f33622j, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public Settings m1248a(int i, int i2) {
        if (i >= 0) {
            int[] iArr = this.f33622j;
            if (i < iArr.length) {
                this.f33621i = (1 << i) | this.f33621i;
                iArr[i] = i2;
                return this;
            }
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m1249a(int i) {
        return ((1 << i) & this.f33621i) != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m1244b(int i) {
        return this.f33622j[i];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m1245b() {
        return Integer.bitCount(this.f33621i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m1243c() {
        if ((this.f33621i & 2) != 0) {
            return this.f33622j[1];
        }
        return -1;
    }

    /* renamed from: a */
    boolean m1246a(boolean z) {
        return ((this.f33621i & 4) != 0 ? this.f33622j[2] : z ? 1 : 0) == 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m1242c(int i) {
        return (this.f33621i & 16) != 0 ? this.f33622j[4] : i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public int m1240d(int i) {
        return (this.f33621i & 32) != 0 ? this.f33622j[5] : i;
    }

    /* renamed from: e */
    int m1239e(int i) {
        return (this.f33621i & 64) != 0 ? this.f33622j[6] : i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public int m1241d() {
        if ((this.f33621i & 128) != 0) {
            return this.f33622j[7];
        }
        return 65535;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m1247a(Settings kVar) {
        for (int i = 0; i < 10; i++) {
            if (kVar.m1249a(i)) {
                m1248a(i, kVar.m1244b(i));
            }
        }
    }
}
