package external.org.apache.commons.lang3.builder;

/* loaded from: classes2.dex */
public final class IDKey {

    /* renamed from: a */
    public final Object f35300a;

    /* renamed from: b */
    public final int f35301b;

    public boolean equals(Object obj) {
        if (!(obj instanceof IDKey)) {
            return false;
        }
        IDKey iDKey = (IDKey) obj;
        return this.f35301b == iDKey.f35301b && this.f35300a == iDKey.f35300a;
    }

    public int hashCode() {
        return this.f35301b;
    }
}
