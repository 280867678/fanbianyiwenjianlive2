package g.k0.k;

import e.a.a.c.b;
import java.util.Arrays;

/* compiled from: Settings.java */
/* loaded from: classes.dex */
public final class m {

    /* renamed from: c  reason: collision with root package name */
    static final int f12225c = 65535;

    /* renamed from: d  reason: collision with root package name */
    static final int f12226d = 1;

    /* renamed from: e  reason: collision with root package name */
    static final int f12227e = 2;

    /* renamed from: f  reason: collision with root package name */
    static final int f12228f = 4;

    /* renamed from: g  reason: collision with root package name */
    static final int f12229g = 5;

    /* renamed from: h  reason: collision with root package name */
    static final int f12230h = 6;

    /* renamed from: i  reason: collision with root package name */
    static final int f12231i = 7;

    /* renamed from: j  reason: collision with root package name */
    static final int f12232j = 10;

    /* renamed from: a  reason: collision with root package name */
    private int f12233a;

    /* renamed from: b  reason: collision with root package name */
    private final int[] f12234b = new int[10];

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        this.f12233a = 0;
        Arrays.fill(this.f12234b, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b() {
        if ((this.f12233a & 2) != 0) {
            return this.f12234b[1];
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int c(int i2) {
        return (this.f12233a & 32) != 0 ? this.f12234b[5] : i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int d() {
        return Integer.bitCount(this.f12233a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean e(int i2) {
        return ((1 << i2) & this.f12233a) != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b(int i2) {
        return (this.f12233a & 16) != 0 ? this.f12234b[4] : i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int c() {
        if ((this.f12233a & b.FILTER_TYPE_DUPLICATE_MERGE) != 0) {
            return this.f12234b[7];
        }
        return 65535;
    }

    int d(int i2) {
        return (this.f12233a & 64) != 0 ? this.f12234b[6] : i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public m a(int i2, int i3) {
        if (i2 >= 0) {
            int[] iArr = this.f12234b;
            if (i2 < iArr.length) {
                this.f12233a = (1 << i2) | this.f12233a;
                iArr[i2] = i3;
            }
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int a(int i2) {
        return this.f12234b[i2];
    }

    boolean a(boolean z) {
        return ((this.f12233a & 4) != 0 ? this.f12234b[2] : z ? 1 : 0) == 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(m mVar) {
        for (int i2 = 0; i2 < 10; i2++) {
            if (mVar.e(i2)) {
                a(i2, mVar.a(i2));
            }
        }
    }
}
