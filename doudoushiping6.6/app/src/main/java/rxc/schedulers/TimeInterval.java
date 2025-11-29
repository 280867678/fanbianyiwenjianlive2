package rxc.schedulers;

import rxc.internal.operators.CryptoBox;

/* loaded from: classes6.dex */
public class TimeInterval<T> {
    private final long intervalInMilliseconds;
    private final T value;

    public TimeInterval(long j, T t) {
        this.value = t;
        this.intervalInMilliseconds = j;
    }

    public long getIntervalInMilliseconds() {
        return this.intervalInMilliseconds;
    }

    public T getValue() {
        return this.value;
    }

    public int hashCode() {
        long j = this.intervalInMilliseconds;
        int i = (((int) (j ^ (j >>> 32))) + 31) * 31;
        T t = this.value;
        return i + (t == null ? 0 : t.hashCode());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        TimeInterval timeInterval = (TimeInterval) obj;
        if (this.intervalInMilliseconds != timeInterval.intervalInMilliseconds) {
            return false;
        }
        T t = this.value;
        if (t == null) {
            if (timeInterval.value != null) {
                return false;
            }
        } else if (!t.equals(timeInterval.value)) {
            return false;
        }
        return true;
    }

    public String toString() {
        return CryptoBox.decrypt("4448A049AE388A7366C7D9D124E79EA5E69CB58FE9406CE924F3716CFC8BC78B07DE1E4E0CF5411C") + this.intervalInMilliseconds + CryptoBox.decrypt("D97C3C743B3A64826E56C00221390BEB") + this.value + CryptoBox.decrypt("AFC4242028B84ED7");
    }
}
