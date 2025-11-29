package a.h.d;

import android.graphics.Insets;
import b.a.a.a.a;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: e  reason: collision with root package name */
    public static final b f790e = new b(0, 0, 0, 0);

    /* renamed from: a  reason: collision with root package name */
    public final int f791a;

    /* renamed from: b  reason: collision with root package name */
    public final int f792b;

    /* renamed from: c  reason: collision with root package name */
    public final int f793c;

    /* renamed from: d  reason: collision with root package name */
    public final int f794d;

    public b(int i, int i2, int i3, int i4) {
        this.f791a = i;
        this.f792b = i2;
        this.f793c = i3;
        this.f794d = i4;
    }

    public static b a(Insets insets) {
        int i = insets.left;
        int i2 = insets.top;
        int i3 = insets.right;
        int i4 = insets.bottom;
        return (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) ? f790e : new b(i, i2, i3, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.f794d == bVar.f794d && this.f791a == bVar.f791a && this.f793c == bVar.f793c && this.f792b == bVar.f792b;
    }

    public int hashCode() {
        return (((((this.f791a * 31) + this.f792b) * 31) + this.f793c) * 31) + this.f794d;
    }

    public String toString() {
        StringBuilder i = a.i("Insets{left=");
        i.append(this.f791a);
        i.append(", top=");
        i.append(this.f792b);
        i.append(", right=");
        i.append(this.f793c);
        i.append(", bottom=");
        i.append(this.f794d);
        i.append('}');
        return i.toString();
    }
}
