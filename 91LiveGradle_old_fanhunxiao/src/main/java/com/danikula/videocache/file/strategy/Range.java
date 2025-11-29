package com.danikula.videocache.file.strategy;

import java.lang.Comparable;

public final class Range<T extends Comparable<? super T>> {
    private T mLower;
    private T mUpper;

    public Range(T t, T t2) {
        if (t.compareTo(t2) <= 0) {
            this.mLower = t;
            this.mUpper = t2;
            return;
        }
        throw new IllegalArgumentException("lower must be less than or equal to upper");
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Range)) {
            return false;
        }
        Range range = (Range) obj;
        if (!this.mLower.equals(range.mLower) || !this.mUpper.equals(range.mUpper)) {
            return false;
        }
        return true;
    }

    public String toString() {
        return String.format("[%s, %s]", this.mLower, this.mUpper);
    }
}
