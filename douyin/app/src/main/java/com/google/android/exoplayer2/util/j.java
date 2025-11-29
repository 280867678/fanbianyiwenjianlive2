package com.google.android.exoplayer2.util;

import android.os.Looper;
import android.os.Message;

/* compiled from: HandlerWrapper.java */
/* loaded from: classes.dex */
public interface j {
    Looper a();

    Message a(int i);

    Message a(int i, int i2, int i3);

    Message a(int i, int i2, int i3, Object obj);

    Message a(int i, Object obj);

    void a(Object obj);

    boolean a(int i, long j);

    boolean a(Runnable runnable, long j);

    boolean b(int i);

    void c(int i);

    boolean post(Runnable runnable);
}
