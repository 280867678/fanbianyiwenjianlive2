package p006b.p028g.p029d;

import android.graphics.Insets;

/* renamed from: b.g.d.b */
/* loaded from: classes.dex */
public final class C1000b {

    /* renamed from: a */
    public static final C1000b f5500a = new C1000b(0, 0, 0, 0);

    /* renamed from: b */
    public final int f5501b;

    /* renamed from: c */
    public final int f5502c;

    /* renamed from: d */
    public final int f5503d;

    /* renamed from: e */
    public final int f5504e;

    private C1000b(int i, int i2, int i3, int i4) {
        this.f5501b = i;
        this.f5502c = i2;
        this.f5503d = i3;
        this.f5504e = i4;
    }

    /* renamed from: a */
    public static C1000b m5764a(int i, int i2, int i3, int i4) {
        return (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) ? f5500a : new C1000b(i, i2, i3, i4);
    }

    /* renamed from: b */
    public static C1000b m5765b(Insets insets) {
        return m5764a(insets.left, insets.top, insets.right, insets.bottom);
    }

    /* renamed from: c */
    public Insets mo5811c() {
        return Insets.of(this.f5501b, this.f5502c, this.f5503d, this.f5504e);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1000b.class != obj.getClass()) {
            return false;
        }
        C1000b c1000b = (C1000b) obj;
        return this.f5504e == c1000b.f5504e && this.f5501b == c1000b.f5501b && this.f5503d == c1000b.f5503d && this.f5502c == c1000b.f5502c;
    }

    public int hashCode() {
        return (((((this.f5501b * 31) + this.f5502c) * 31) + this.f5503d) * 31) + this.f5504e;
    }

    public String toString() {
        return "Insets{left=" + this.f5501b + ", top=" + this.f5502c + ", right=" + this.f5503d + ", bottom=" + this.f5504e + '}';
    }
}
