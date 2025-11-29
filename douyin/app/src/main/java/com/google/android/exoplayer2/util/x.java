package com.google.android.exoplayer2.util;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* compiled from: SystemHandlerWrapper.java */
/* loaded from: classes.dex */
final class x implements j {

    /* renamed from: a  reason: collision with root package name */
    private final Handler f5697a;

    public x(Handler handler) {
        this.f5697a = handler;
    }

    @Override // com.google.android.exoplayer2.util.j
    public Looper a() {
        return this.f5697a.getLooper();
    }

    @Override // com.google.android.exoplayer2.util.j
    public boolean b(int i) {
        return this.f5697a.sendEmptyMessage(i);
    }

    @Override // com.google.android.exoplayer2.util.j
    public void c(int i) {
        this.f5697a.removeMessages(i);
    }

    @Override // com.google.android.exoplayer2.util.j
    public boolean post(Runnable runnable) {
        return this.f5697a.post(runnable);
    }

    @Override // com.google.android.exoplayer2.util.j
    public Message a(int i) {
        return this.f5697a.obtainMessage(i);
    }

    @Override // com.google.android.exoplayer2.util.j
    public Message a(int i, Object obj) {
        return this.f5697a.obtainMessage(i, obj);
    }

    @Override // com.google.android.exoplayer2.util.j
    public Message a(int i, int i2, int i3) {
        return this.f5697a.obtainMessage(i, i2, i3);
    }

    @Override // com.google.android.exoplayer2.util.j
    public Message a(int i, int i2, int i3, Object obj) {
        return this.f5697a.obtainMessage(i, i2, i3, obj);
    }

    @Override // com.google.android.exoplayer2.util.j
    public boolean a(int i, long j) {
        return this.f5697a.sendEmptyMessageAtTime(i, j);
    }

    @Override // com.google.android.exoplayer2.util.j
    public void a(Object obj) {
        this.f5697a.removeCallbacksAndMessages(obj);
    }

    @Override // com.google.android.exoplayer2.util.j
    public boolean a(Runnable runnable, long j) {
        return this.f5697a.postDelayed(runnable, j);
    }
}
