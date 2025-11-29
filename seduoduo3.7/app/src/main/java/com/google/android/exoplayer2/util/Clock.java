package com.google.android.exoplayer2.util;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;

/* loaded from: classes.dex */
public interface Clock {

    /* renamed from: a */
    public static final Clock f19436a = new SystemClock();

    /* renamed from: a */
    long mo25418a();

    /* renamed from: a */
    HandlerWrapper mo25417a(Looper looper, @Nullable Handler.Callback callback);

    /* renamed from: b */
    long mo25416b();

    /* renamed from: c */
    void mo25415c();
}
