package e.j.b;

/* compiled from: Dimension.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public final int f10995a;

    /* renamed from: b  reason: collision with root package name */
    public final int f10996b;

    public int a() {
        return this.f10996b;
    }

    public int b() {
        return this.f10995a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (this.f10995a == cVar.f10995a && this.f10996b == cVar.f10996b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.f10995a * 32713) + this.f10996b;
    }

    public String toString() {
        return this.f10995a + "x" + this.f10996b;
    }
}
