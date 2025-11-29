package com.slzhibo.library.utils.tinypinyin.ahocorasick.interval;

import com.microsoft.appcenter.Constants;

public class Interval implements Intervalable {
    private final int end;
    private final int start;

    public Interval(int i, int i2) {
        this.start = i;
        this.end = i2;
    }

    @Override // com.slzhibo.library.utils.tinypinyin.ahocorasick.interval.Intervalable
    public int getStart() {
        return this.start;
    }

    @Override // com.slzhibo.library.utils.tinypinyin.ahocorasick.interval.Intervalable
    public int getEnd() {
        return this.end;
    }

    @Override // com.slzhibo.library.utils.tinypinyin.ahocorasick.interval.Intervalable
    public int size() {
        return (this.end - this.start) + 1;
    }

    public boolean overlapsWith(Interval interval) {
        return this.start <= interval.getEnd() && this.end >= interval.getStart();
    }

    public boolean overlapsWith(int i) {
        return this.start <= i && i <= this.end;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Intervalable)) {
            return false;
        }
        Intervalable intervalable = (Intervalable) obj;
        if (this.start == intervalable.getStart() && this.end == intervalable.getEnd()) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (this.start % 100) + (this.end % 100);
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        if (!(obj instanceof Intervalable)) {
            return -1;
        }
        Intervalable intervalable = (Intervalable) obj;
        int start2 = this.start - intervalable.getStart();
        return start2 != 0 ? start2 : this.end - intervalable.getEnd();
    }

    public String toString() {
        return this.start + Constants.COMMON_SCHEMA_PREFIX_SEPARATOR + this.end;
    }
}
