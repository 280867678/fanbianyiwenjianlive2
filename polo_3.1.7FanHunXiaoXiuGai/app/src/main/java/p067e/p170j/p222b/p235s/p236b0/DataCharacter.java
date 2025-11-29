package p067e.p170j.p222b.p235s.p236b0;

/* renamed from: e.j.b.s.b0.b */
/* loaded from: classes.dex */
public class DataCharacter {

    /* renamed from: a */
    public final int f16801a;

    /* renamed from: b */
    public final int f16802b;

    public DataCharacter(int i, int i2) {
        this.f16801a = i;
        this.f16802b = i2;
    }

    /* renamed from: a */
    public final int m5601a() {
        return this.f16802b;
    }

    /* renamed from: b */
    public final int m5600b() {
        return this.f16801a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof DataCharacter)) {
            return false;
        }
        DataCharacter bVar = (DataCharacter) obj;
        return this.f16801a == bVar.f16801a && this.f16802b == bVar.f16802b;
    }

    public final int hashCode() {
        return this.f16801a ^ this.f16802b;
    }

    public final String toString() {
        return this.f16801a + "(" + this.f16802b + ')';
    }
}
