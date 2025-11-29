package com.google.android.exoplayer2.audio;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2855ab;

/* renamed from: com.google.android.exoplayer2.audio.c */
/* loaded from: classes.dex */
public final class AudioCapabilitiesReceiver {

    /* renamed from: a */
    AudioCapabilities f15439a;

    /* renamed from: b */
    private final Context f15440b;

    /* renamed from: c */
    private final AbstractC2455b f15441c;

    /* renamed from: d */
    private final BroadcastReceiver f15442d;

    /* compiled from: AudioCapabilitiesReceiver.java */
    /* renamed from: com.google.android.exoplayer2.audio.c$b */
    /* loaded from: classes.dex */
    public interface AbstractC2455b {
        /* renamed from: a */
        void m26139a(AudioCapabilities bVar);
    }

    public AudioCapabilitiesReceiver(Context context, AbstractC2455b bVar) {
        this.f15440b = (Context) Assertions.m22991a(context);
        this.f15441c = (AbstractC2455b) Assertions.m22991a(bVar);
        this.f15442d = C2855ab.f20360a >= 21 ? new C2454a() : null;
    }

    /* renamed from: a */
    public AudioCapabilities m26142a() {
        BroadcastReceiver broadcastReceiver = this.f15442d;
        this.f15439a = AudioCapabilities.m26143a(broadcastReceiver == null ? null : this.f15440b.registerReceiver(broadcastReceiver, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")));
        return this.f15439a;
    }

    /* renamed from: b */
    public void m26140b() {
        BroadcastReceiver broadcastReceiver = this.f15442d;
        if (broadcastReceiver != null) {
            this.f15440b.unregisterReceiver(broadcastReceiver);
        }
    }

    /* compiled from: AudioCapabilitiesReceiver.java */
    /* renamed from: com.google.android.exoplayer2.audio.c$a */
    /* loaded from: classes.dex */
    private final class C2454a extends BroadcastReceiver {
        private C2454a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (!isInitialStickyBroadcast()) {
                AudioCapabilities a = AudioCapabilities.m26143a(intent);
                if (!a.equals(AudioCapabilitiesReceiver.this.f15439a)) {
                    AudioCapabilitiesReceiver cVar = AudioCapabilitiesReceiver.this;
                    cVar.f15439a = a;
                    cVar.f15441c.m26139a(a);
                }
            }
        }
    }
}
