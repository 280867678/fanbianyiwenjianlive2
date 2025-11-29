package com.google.android.exoplayer2.util;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;

/* compiled from: Clock.java */
/* loaded from: classes.dex */
public interface c {

    /* renamed from: a  reason: collision with root package name */
    public static final c f5641a = new w();

    long a();

    j a(Looper looper, @Nullable Handler.Callback callback);

    void a(long j);

    long b();
}
