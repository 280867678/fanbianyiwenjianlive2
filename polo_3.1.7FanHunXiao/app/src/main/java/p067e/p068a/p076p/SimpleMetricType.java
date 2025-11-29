package p067e.p068a.p076p;

/* renamed from: e.a.p.j */
/* loaded from: classes.dex */
public abstract class SimpleMetricType implements MetricType {
    public final boolean equals(Object obj) {
        if (!(obj instanceof MetricType)) {
            return false;
        }
        return name().equals(((MetricType) obj).name());
    }

    public final int hashCode() {
        return name().hashCode();
    }

    @Override // p067e.p068a.p076p.MetricType
    public abstract String name();

    public final String toString() {
        return name();
    }
}
