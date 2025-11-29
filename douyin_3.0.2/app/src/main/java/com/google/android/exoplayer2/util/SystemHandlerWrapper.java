package com.google.android.exoplayer2.util;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* renamed from: com.google.android.exoplayer2.util.x */
/* loaded from: classes.dex */
final class SystemHandlerWrapper implements HandlerWrapper {

    /* renamed from: a */
    private final Handler f18511a;

    public SystemHandlerWrapper(Handler handler) {
        this.f18511a = handler;
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    /* renamed from: a */
    public Looper mo20133a() {
        return this.f18511a.getLooper();
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    /* renamed from: a */
    public Message mo20132a(int i) {
        return this.f18511a.obtainMessage(i);
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    /* renamed from: a */
    public Message mo20128a(int i, Object obj) {
        return this.f18511a.obtainMessage(i, obj);
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    /* renamed from: a */
    public Message mo20131a(int i, int i2, int i3) {
        return this.f18511a.obtainMessage(i, i2, i3);
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    /* renamed from: a */
    public Message mo20130a(int i, int i2, int i3, Object obj) {
        return this.f18511a.obtainMessage(i, i2, i3, obj);
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    /* renamed from: b */
    public boolean mo20124b(int i) {
        return this.f18511a.sendEmptyMessage(i);
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    /* renamed from: a */
    public boolean mo20129a(int i, long j) {
        return this.f18511a.sendEmptyMessageAtTime(i, j);
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    /* renamed from: c */
    public void mo20123c(int i) {
        this.f18511a.removeMessages(i);
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    /* renamed from: a */
    public void mo20127a(Object obj) {
        this.f18511a.removeCallbacksAndMessages(obj);
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    /* renamed from: a */
    public boolean mo20126a(Runnable runnable) {
        return this.f18511a.post(runnable);
    }

    @Override // com.google.android.exoplayer2.util.HandlerWrapper
    /* renamed from: a */
    public boolean mo20125a(Runnable runnable, long j) {
        return this.f18511a.postDelayed(runnable, j);
    }
}
