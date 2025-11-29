package com.slzhibo.library.utils.tinypinyin.ahocorasick.interval;

public class Interval implements Intervalable {
    private final int end;
    private final int start;

    public Interval(int i, int i2) {
        this.start = i;
        this.end = i2;
    }

    public int getStart() {
        return this.start;
    }

    public int getEnd() {
        return this.end;
    }

    public int size() {
        return (this.end - this.start) + 1;
    }

    public boolean overlapsWith(Interval interval) {
        return (this.start > interval.getEnd() || this.end < interval.getStart()) ? null : true;
    }

    public boolean overlapsWith(int i) {
        return this.start <= i && i <= this.end;
    }

    public boolean equals(Object obj) {
        boolean z = false;
        if (!(obj instanceof Intervalable)) {
            return false;
        }
        Intervalable intervalable = (Intervalable) obj;
        if (this.start == intervalable.getStart() && this.end == intervalable.getEnd()) {
            z = true;
        }
        return z;
    }

    public int hashCode() {
        return (this.start % 100) + (this.end % 100);
    }

    public int compareTo(Object obj) {
        if (!(obj instanceof Intervalable)) {
            return -1;
        }
        Intervalable intervalable = (Intervalable) obj;
        int start = this.start - intervalable.getStart();
        if (start == 0) {
            start = this.end - intervalable.getEnd();
        }
        return start;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.start);
        stringBuilder.append(":");
        stringBuilder.append(this.end);
        return stringBuilder.toString();
    }
}
