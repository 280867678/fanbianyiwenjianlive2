package com.google.android.exoplayer2;

public abstract class Timeline {

    public static final class Period {
    }

    public static final class Window {
    }

    public abstract Window getWindow(int i, Window window, boolean z, long j);

    public abstract int getWindowCount();

    static {
        new Timeline() {
            /* class com.google.android.exoplayer2.Timeline.C18751 */

            @Override // com.google.android.exoplayer2.Timeline
            public int getWindowCount() {
                return 0;
            }

            @Override // com.google.android.exoplayer2.Timeline
            public Window getWindow(int i, Window window, boolean z, long j) {
                throw new IndexOutOfBoundsException();
            }
        };
    }

    public final boolean isEmpty() {
        return getWindowCount() == 0;
    }

    public final Window getWindow(int i, Window window) {
        getWindow(i, window, false);
        throw null;
    }

    public final Window getWindow(int i, Window window, boolean z) {
        getWindow(i, window, z, 0);
        throw null;
    }
}
