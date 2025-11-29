package rxc.schedulers;

import rxc.internal.operators.CryptoBox;

/* loaded from: classes6.dex */
public final class Timestamped<T> {
    private final long timestampMillis;
    private final T value;

    public Timestamped(long j, T t) {
        this.value = t;
        this.timestampMillis = j;
    }

    public long getTimestampMillis() {
        return this.timestampMillis;
    }

    public T getValue() {
        return this.value;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof Timestamped)) {
            return false;
        }
        Timestamped timestamped = (Timestamped) obj;
        if (this.timestampMillis == timestamped.timestampMillis) {
            T t = this.value;
            T t2 = timestamped.value;
            if (t == t2) {
                return true;
            }
            if (t != null && t.equals(t2)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j = this.timestampMillis;
        int i = (((int) (j ^ (j >>> 32))) + 31) * 31;
        T t = this.value;
        return i + (t == null ? 0 : t.hashCode());
    }

    public String toString() {
        return String.format(CryptoBox.decrypt("BA34B2B1D116FEE31C565180ED8196D01A6B0BC66165F667B189ACFC5A3D298DEE86722FF9DB16E11E69FBBDA5E47C7B"), Long.valueOf(this.timestampMillis), this.value.toString());
    }
}
