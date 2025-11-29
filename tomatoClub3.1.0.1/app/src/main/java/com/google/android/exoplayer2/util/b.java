package com.google.android.exoplayer2.util;

import android.os.Handler;
import android.os.Looper;
import android.support.annotation.Nullable;

/* compiled from: Clock.java */
/* loaded from: classes.dex */
public interface b {
    public static final b a = new v();

    long a();

    h a(Looper looper, @Nullable Handler.Callback callback);

    long b();
}
