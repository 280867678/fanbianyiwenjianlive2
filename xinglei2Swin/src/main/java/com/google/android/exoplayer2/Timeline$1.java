package com.google.android.exoplayer2;

import com.google.android.exoplayer2.Timeline.Period;
import com.google.android.exoplayer2.Timeline.Window;

class Timeline$1 extends Timeline {
    public int getIndexOfPeriod(Object obj) {
        return -1;
    }

    public int getPeriodCount() {
        return 0;
    }

    public int getWindowCount() {
        return 0;
    }

    Timeline$1() {
    }

    public Window getWindow(int i, Window window, boolean z, long j) {
        throw new IndexOutOfBoundsException();
    }

    public Period getPeriod(int i, Period period, boolean z) {
        throw new IndexOutOfBoundsException();
    }
}
