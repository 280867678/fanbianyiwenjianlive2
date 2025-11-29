package com.google.android.exoplayer2.util;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.Nullable;

/* compiled from: SystemClock.java */
/* loaded from: classes.dex */
final class w implements c {
    @Override // com.google.android.exoplayer2.util.c
    public long a() {
        return SystemClock.elapsedRealtime();
    }

    @Override // com.google.android.exoplayer2.util.c
    public long b() {
        return SystemClock.uptimeMillis();
    }

    @Override // com.google.android.exoplayer2.util.c
    public void a(long j) {
        SystemClock.sleep(j);
    }

    @Override // com.google.android.exoplayer2.util.c
    public j a(Looper looper, @Nullable Handler.Callback callback) {
        return new x(new Handler(looper, callback));
    }
}
