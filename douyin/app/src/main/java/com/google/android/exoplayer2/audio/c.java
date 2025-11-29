package com.google.android.exoplayer2.audio;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.google.android.exoplayer2.util.b0;

/* compiled from: AudioCapabilitiesReceiver.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private final Context f4482a;

    /* renamed from: b  reason: collision with root package name */
    private final AbstractC0176c f4483b;

    /* renamed from: c  reason: collision with root package name */
    private final BroadcastReceiver f4484c;

    /* renamed from: d  reason: collision with root package name */
    com.google.android.exoplayer2.audio.b f4485d;

    /* compiled from: AudioCapabilitiesReceiver.java */
    /* loaded from: classes.dex */
    private final class b extends BroadcastReceiver {
        private b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (!isInitialStickyBroadcast()) {
                com.google.android.exoplayer2.audio.b a2 = com.google.android.exoplayer2.audio.b.a(intent);
                if (!a2.equals(c.this.f4485d)) {
                    c cVar = c.this;
                    cVar.f4485d = a2;
                    cVar.f4483b.a(a2);
                }
            }
        }
    }

    /* compiled from: AudioCapabilitiesReceiver.java */
    /* renamed from: com.google.android.exoplayer2.audio.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0176c {
        void a(com.google.android.exoplayer2.audio.b bVar);
    }

    public c(Context context, AbstractC0176c cVar) {
        this.f4482a = (Context) com.google.android.exoplayer2.util.a.a(context);
        this.f4483b = (AbstractC0176c) com.google.android.exoplayer2.util.a.a(cVar);
        this.f4484c = b0.f5637a >= 21 ? new b() : null;
    }

    public void b() {
        BroadcastReceiver broadcastReceiver = this.f4484c;
        if (broadcastReceiver != null) {
            this.f4482a.unregisterReceiver(broadcastReceiver);
        }
    }

    public com.google.android.exoplayer2.audio.b a() {
        BroadcastReceiver broadcastReceiver = this.f4484c;
        this.f4485d = com.google.android.exoplayer2.audio.b.a(broadcastReceiver == null ? null : this.f4482a.registerReceiver(broadcastReceiver, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")));
        return this.f4485d;
    }
}
