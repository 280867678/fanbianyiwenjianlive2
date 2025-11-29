package okhttp3.internal.http2;

import java.util.Arrays;

/* compiled from: Settings.java */
/* loaded from: classes2.dex */
public final class k {

    /* renamed from: c  reason: collision with root package name */
    static final int f10502c = 65535;

    /* renamed from: d  reason: collision with root package name */
    static final int f10503d = 1;
    static final int e = 2;
    static final int f = 4;
    static final int g = 5;
    static final int h = 6;
    static final int i = 7;
    static final int j = 10;

    /* renamed from: a  reason: collision with root package name */
    private int f10504a;

    /* renamed from: b  reason: collision with root package name */
    private final int[] f10505b = new int[10];

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        this.f10504a = 0;
        Arrays.fill(this.f10505b, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b() {
        if ((this.f10504a & 2) != 0) {
            return this.f10505b[1];
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int c(int i2) {
        return (this.f10504a & 32) != 0 ? this.f10505b[5] : i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int d() {
        return Integer.bitCount(this.f10504a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean e(int i2) {
        return ((1 << i2) & this.f10504a) != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b(int i2) {
        return (this.f10504a & 16) != 0 ? this.f10505b[4] : i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int c() {
        if ((this.f10504a & 128) != 0) {
            return this.f10505b[7];
        }
        return 65535;
    }

    int d(int i2) {
        return (this.f10504a & 64) != 0 ? this.f10505b[6] : i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public k a(int i2, int i3) {
        if (i2 >= 0) {
            int[] iArr = this.f10505b;
            if (i2 < iArr.length) {
                this.f10504a = (1 << i2) | this.f10504a;
                iArr[i2] = i3;
            }
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int a(int i2) {
        return this.f10505b[i2];
    }

    boolean a(boolean z) {
        return ((this.f10504a & 4) != 0 ? this.f10505b[2] : z ? 1 : 0) == 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(k kVar) {
        for (int i2 = 0; i2 < 10; i2++) {
            if (kVar.e(i2)) {
                a(i2, kVar.a(i2));
            }
        }
    }
}
