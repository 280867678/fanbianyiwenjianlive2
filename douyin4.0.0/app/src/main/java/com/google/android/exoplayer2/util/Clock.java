package com.google.android.exoplayer2.util;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;

/* renamed from: com.google.android.exoplayer2.util.c */
/* loaded from: classes.dex */
public interface Clock {

    /* renamed from: a */
    public static final Clock f20376a = new SystemClock();

    /* renamed from: a */
    long mo22722a();

    /* renamed from: a */
    HandlerWrapper mo22720a(Looper looper, @Nullable Handler.Callback callback);

    /* renamed from: a */
    void mo22721a(long j);

    /* renamed from: b */
    long mo22719b();
}
