package e.j.b.s.b0;

/* compiled from: DataCharacter.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public final int f11173a;

    /* renamed from: b  reason: collision with root package name */
    public final int f11174b;

    public b(int i2, int i3) {
        this.f11173a = i2;
        this.f11174b = i3;
    }

    public final int a() {
        return this.f11174b;
    }

    public final int b() {
        return this.f11173a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f11173a == bVar.f11173a && this.f11174b == bVar.f11174b;
    }

    public final int hashCode() {
        return this.f11173a ^ this.f11174b;
    }

    public final String toString() {
        return this.f11173a + "(" + this.f11174b + ')';
    }
}
