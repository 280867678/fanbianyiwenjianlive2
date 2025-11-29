package p006b.p028g.p029d;

import android.graphics.Insets;

/* renamed from: b.g.d.b */
/* loaded from: classes.dex */
public final class C1018b {

    /* renamed from: a */
    public static final C1018b f5506a = new C1018b(0, 0, 0, 0);

    /* renamed from: b */
    public final int f5507b;

    /* renamed from: c */
    public final int f5508c;

    /* renamed from: d */
    public final int f5509d;

    /* renamed from: e */
    public final int f5510e;

    private C1018b(int i, int i2, int i3, int i4) {
        this.f5507b = i;
        this.f5508c = i2;
        this.f5509d = i3;
        this.f5510e = i4;
    }

    /* renamed from: a */
    public static C1018b m22021a(int i, int i2, int i3, int i4) {
        return (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) ? f5506a : new C1018b(i, i2, i3, i4);
    }

    /* renamed from: b */
    public static C1018b m22020b(Insets insets) {
        return m22021a(insets.left, insets.top, insets.right, insets.bottom);
    }

    /* renamed from: c */
    public Insets m22019c() {
        return Insets.of(this.f5507b, this.f5508c, this.f5509d, this.f5510e);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1018b.class != obj.getClass()) {
            return false;
        }
        C1018b c1018b = (C1018b) obj;
        return this.f5510e == c1018b.f5510e && this.f5507b == c1018b.f5507b && this.f5509d == c1018b.f5509d && this.f5508c == c1018b.f5508c;
    }

    public int hashCode() {
        return (((((this.f5507b * 31) + this.f5508c) * 31) + this.f5509d) * 31) + this.f5510e;
    }

    public String toString() {
        return "Insets{left=" + this.f5507b + ", top=" + this.f5508c + ", right=" + this.f5509d + ", bottom=" + this.f5510e + '}';
    }
}
