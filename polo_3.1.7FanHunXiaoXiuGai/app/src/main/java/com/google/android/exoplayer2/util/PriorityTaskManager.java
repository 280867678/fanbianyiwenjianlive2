package com.google.android.exoplayer2.util;

import java.io.IOException;

/* loaded from: classes.dex */
public final class PriorityTaskManager {

    /* loaded from: classes.dex */
    public static class PriorityTooLowException extends IOException {
        public PriorityTooLowException(int i, int i2) {
            super("Priority too low [priority=" + i + ", highest=" + i2 + "]");
        }
    }

    /* renamed from: a */
    public void m18865a(int i) {
        throw null;
    }

    /* renamed from: b */
    public void m18864b(int i) {
        throw null;
    }
}
