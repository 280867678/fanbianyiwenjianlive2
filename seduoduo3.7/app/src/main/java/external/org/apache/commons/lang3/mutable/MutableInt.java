package external.org.apache.commons.lang3.mutable;

/* loaded from: classes2.dex */
public class MutableInt extends Number implements Comparable<MutableInt>, Mutable<Number> {

    /* renamed from: a */
    public int f35336a;

    /* renamed from: a */
    public int compareTo(MutableInt mutableInt) {
        int i = mutableInt.f35336a;
        int i2 = this.f35336a;
        if (i2 < i) {
            return -1;
        }
        return i2 == i ? 0 : 1;
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return this.f35336a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof MutableInt) && this.f35336a == ((MutableInt) obj).intValue();
    }

    @Override // java.lang.Number
    public float floatValue() {
        return this.f35336a;
    }

    public int hashCode() {
        return this.f35336a;
    }

    @Override // java.lang.Number
    public int intValue() {
        return this.f35336a;
    }

    @Override // java.lang.Number
    public long longValue() {
        return this.f35336a;
    }

    public String toString() {
        return String.valueOf(this.f35336a);
    }
}
