package e.a.p;

/* compiled from: SimpleMetricType.java */
/* loaded from: classes.dex */
public abstract class j implements e {
    public final boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        return name().equals(((e) obj).name());
    }

    public final int hashCode() {
        return name().hashCode();
    }

    @Override // e.a.p.e
    public abstract String name();

    public final String toString() {
        return name();
    }
}
