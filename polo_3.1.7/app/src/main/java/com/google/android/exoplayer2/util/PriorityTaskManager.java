package com.google.android.exoplayer2.util;

import java.io.IOException;

/* loaded from: classes.dex */
public final class PriorityTaskManager {

    /* loaded from: classes.dex */
    public static class PriorityTooLowException extends IOException {
        public PriorityTooLowException(int i2, int i3) {
            super("Priority too low [priority=" + i2 + ", highest=" + i3 + "]");
        }
    }

    public void a(int i2) {
        throw null;
    }

    public void b(int i2) {
        throw null;
    }
}
