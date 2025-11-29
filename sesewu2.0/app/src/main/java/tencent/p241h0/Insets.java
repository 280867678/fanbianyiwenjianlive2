package tencent.p241h0;

import tencent.p583s1.outline;

/* renamed from: tencent.h0.b */
/* loaded from: classes.dex */
public final class Insets {

    /* renamed from: e */
    public static final Insets f10029e = new Insets(0, 0, 0, 0);

    /* renamed from: a */
    public final int f10030a;

    /* renamed from: b */
    public final int f10031b;

    /* renamed from: c */
    public final int f10032c;

    /* renamed from: d */
    public final int f10033d;

    public Insets(int i, int i2, int i3, int i4) {
        this.f10030a = i;
        this.f10031b = i2;
        this.f10032c = i3;
        this.f10033d = i4;
    }

    /* renamed from: a */
    public static Insets m8381a(int i, int i2, int i3, int i4) {
        if (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return f10029e;
        }
        return new Insets(i, i2, i3, i4);
    }

    /* renamed from: b */
    public android.graphics.Insets m8380b() {
        return android.graphics.Insets.of(this.f10030a, this.f10031b, this.f10032c, this.f10033d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Insets.class != obj.getClass()) {
            return false;
        }
        Insets bVar = (Insets) obj;
        return this.f10033d == bVar.f10033d && this.f10030a == bVar.f10030a && this.f10032c == bVar.f10032c && this.f10031b == bVar.f10031b;
    }

    public int hashCode() {
        return (((((this.f10030a * 31) + this.f10031b) * 31) + this.f10032c) * 31) + this.f10033d;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("Insets{left=");
        T.append(this.f10030a);
        T.append(", top=");
        T.append(this.f10031b);
        T.append(", right=");
        T.append(this.f10032c);
        T.append(", bottom=");
        return outline.m3658H(T, this.f10033d, '}');
    }
}
