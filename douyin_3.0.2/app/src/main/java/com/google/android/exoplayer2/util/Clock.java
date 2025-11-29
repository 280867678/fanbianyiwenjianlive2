package com.google.android.exoplayer2.util;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;

/* renamed from: com.google.android.exoplayer2.util.c */
/* loaded from: classes.dex */
public interface Clock {

    /* renamed from: a */
    public static final Clock f18350a = new SystemClock();

    /* renamed from: a */
    long mo20137a();

    /* renamed from: a */
    HandlerWrapper mo20135a(Looper looper, @Nullable Handler.Callback callback);

    /* renamed from: a */
    void mo20136a(long j);

    /* renamed from: b */
    long mo20134b();
}
