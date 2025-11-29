package p006b.p028g.p029d;

import android.graphics.Insets;

/* renamed from: b.g.d.b */
/* loaded from: classes.dex */
public final class C1026b {

    /* renamed from: a */
    public static final C1026b f5491a = new C1026b(0, 0, 0, 0);

    /* renamed from: b */
    public final int f5492b;

    /* renamed from: c */
    public final int f5493c;

    /* renamed from: d */
    public final int f5494d;

    /* renamed from: e */
    public final int f5495e;

    private C1026b(int i, int i2, int i3, int i4) {
        this.f5492b = i;
        this.f5493c = i2;
        this.f5494d = i3;
        this.f5495e = i4;
    }

    /* renamed from: a */
    public static C1026b m23066a(int i, int i2, int i3, int i4) {
        return (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) ? f5491a : new C1026b(i, i2, i3, i4);
    }

    /* renamed from: b */
    public static C1026b m23065b(Insets insets) {
        return m23066a(insets.left, insets.top, insets.right, insets.bottom);
    }

    /* renamed from: c */
    public Insets m23064c() {
        return Insets.of(this.f5492b, this.f5493c, this.f5494d, this.f5495e);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1026b.class != obj.getClass()) {
            return false;
        }
        C1026b c1026b = (C1026b) obj;
        return this.f5495e == c1026b.f5495e && this.f5492b == c1026b.f5492b && this.f5494d == c1026b.f5494d && this.f5493c == c1026b.f5493c;
    }

    public int hashCode() {
        return (((((this.f5492b * 31) + this.f5493c) * 31) + this.f5494d) * 31) + this.f5495e;
    }

    public String toString() {
        return "Insets{left=" + this.f5492b + ", top=" + this.f5493c + ", right=" + this.f5494d + ", bottom=" + this.f5495e + '}';
    }
}
