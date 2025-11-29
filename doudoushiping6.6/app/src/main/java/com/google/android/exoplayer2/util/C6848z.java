package com.google.android.exoplayer2.util;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* renamed from: com.google.android.exoplayer2.util.z */
/* loaded from: classes4.dex */
final class C6848z implements AbstractC6824j {

    /* renamed from: a */
    private final Handler f22665a;

    public C6848z(Handler handler) {
        this.f22665a = handler;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC6824j
    /* renamed from: a */
    public Looper mo47537a() {
        return this.f22665a.getLooper();
    }

    @Override // com.google.android.exoplayer2.util.AbstractC6824j
    /* renamed from: a */
    public Message mo47536a(int i) {
        return this.f22665a.obtainMessage(i);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC6824j
    /* renamed from: a */
    public Message mo47532a(int i, Object obj) {
        return this.f22665a.obtainMessage(i, obj);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC6824j
    /* renamed from: a */
    public Message mo47535a(int i, int i2, int i3) {
        return this.f22665a.obtainMessage(i, i2, i3);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC6824j
    /* renamed from: a */
    public Message mo47534a(int i, int i2, int i3, Object obj) {
        return this.f22665a.obtainMessage(i, i2, i3, obj);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC6824j
    /* renamed from: b */
    public boolean mo47528b(int i) {
        return this.f22665a.sendEmptyMessage(i);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC6824j
    /* renamed from: a */
    public boolean mo47533a(int i, long j) {
        return this.f22665a.sendEmptyMessageAtTime(i, j);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC6824j
    /* renamed from: c */
    public void mo47527c(int i) {
        this.f22665a.removeMessages(i);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC6824j
    /* renamed from: a */
    public void mo47531a(Object obj) {
        this.f22665a.removeCallbacksAndMessages(obj);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC6824j
    /* renamed from: a */
    public boolean mo47530a(Runnable runnable) {
        return this.f22665a.post(runnable);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC6824j
    /* renamed from: a */
    public boolean mo47529a(Runnable runnable, long j) {
        return this.f22665a.postDelayed(runnable, j);
    }
}
