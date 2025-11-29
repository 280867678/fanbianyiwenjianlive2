package com.google.android.exoplayer2.util;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.support.annotation.AbstractC0209ag;

/* renamed from: com.google.android.exoplayer2.util.y */
/* loaded from: classes4.dex */
final class C6847y implements AbstractC6817c {
    @Override // com.google.android.exoplayer2.util.AbstractC6817c
    /* renamed from: a */
    public long mo47541a() {
        return SystemClock.elapsedRealtime();
    }

    @Override // com.google.android.exoplayer2.util.AbstractC6817c
    /* renamed from: b */
    public long mo47538b() {
        return SystemClock.uptimeMillis();
    }

    @Override // com.google.android.exoplayer2.util.AbstractC6817c
    /* renamed from: a */
    public void mo47540a(long j) {
        SystemClock.sleep(j);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC6817c
    /* renamed from: a */
    public AbstractC6824j mo47539a(Looper looper, @AbstractC0209ag Handler.Callback callback) {
        return new C6848z(new Handler(looper, callback));
    }
}
