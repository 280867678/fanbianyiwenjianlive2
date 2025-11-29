package com.google.android.exoplayer2.util;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* renamed from: com.google.android.exoplayer2.util.x */
/* loaded from: classes.dex */
final class SystemHandlerWrapper implements HandlerWrapper {

    /* renamed from: a */
    private final Handler f20537a;

    public SystemHandlerWrapper(Handler handler) {
        this.f20537a = handler;
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    /* renamed from: a */
    public Looper mo22718a() {
        return this.f20537a.getLooper();
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    /* renamed from: a */
    public Message mo22717a(int i) {
        return this.f20537a.obtainMessage(i);
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    /* renamed from: a */
    public Message mo22713a(int i, Object obj) {
        return this.f20537a.obtainMessage(i, obj);
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    /* renamed from: a */
    public Message mo22716a(int i, int i2, int i3) {
        return this.f20537a.obtainMessage(i, i2, i3);
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    /* renamed from: a */
    public Message mo22715a(int i, int i2, int i3, Object obj) {
        return this.f20537a.obtainMessage(i, i2, i3, obj);
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    /* renamed from: b */
    public boolean mo22709b(int i) {
        return this.f20537a.sendEmptyMessage(i);
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    /* renamed from: a */
    public boolean mo22714a(int i, long j) {
        return this.f20537a.sendEmptyMessageAtTime(i, j);
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    /* renamed from: c */
    public void mo22708c(int i) {
        this.f20537a.removeMessages(i);
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    /* renamed from: a */
    public void mo22712a(Object obj) {
        this.f20537a.removeCallbacksAndMessages(obj);
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    /* renamed from: a */
    public boolean mo22711a(Runnable runnable) {
        return this.f20537a.post(runnable);
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    /* renamed from: a */
    public boolean mo22710a(Runnable runnable, long j) {
        return this.f20537a.postDelayed(runnable, j);
    }
}
