package com.google.android.exoplayer2.audio;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2493ab;

/* renamed from: com.google.android.exoplayer2.audio.c */
/* loaded from: classes.dex */
public final class AudioCapabilitiesReceiver {

    /* renamed from: a */
    AudioCapabilities f13413a;

    /* renamed from: b */
    private final Context f13414b;

    /* renamed from: c */
    private final AbstractC2093b f13415c;

    /* renamed from: d */
    private final BroadcastReceiver f13416d;

    /* compiled from: AudioCapabilitiesReceiver.java */
    /* renamed from: com.google.android.exoplayer2.audio.c$b */
    /* loaded from: classes.dex */
    public interface AbstractC2093b {
        /* renamed from: a */
        void m23554a(AudioCapabilities bVar);
    }

    public AudioCapabilitiesReceiver(Context context, AbstractC2093b bVar) {
        this.f13414b = (Context) Assertions.m20406a(context);
        this.f13415c = (AbstractC2093b) Assertions.m20406a(bVar);
        this.f13416d = C2493ab.f18334a >= 21 ? new C2092a() : null;
    }

    /* renamed from: a */
    public AudioCapabilities m23557a() {
        BroadcastReceiver broadcastReceiver = this.f13416d;
        this.f13413a = AudioCapabilities.m23558a(broadcastReceiver == null ? null : this.f13414b.registerReceiver(broadcastReceiver, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")));
        return this.f13413a;
    }

    /* renamed from: b */
    public void m23555b() {
        BroadcastReceiver broadcastReceiver = this.f13416d;
        if (broadcastReceiver != null) {
            this.f13414b.unregisterReceiver(broadcastReceiver);
        }
    }

    /* compiled from: AudioCapabilitiesReceiver.java */
    /* renamed from: com.google.android.exoplayer2.audio.c$a */
    /* loaded from: classes.dex */
    private final class C2092a extends BroadcastReceiver {
        private C2092a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (!isInitialStickyBroadcast()) {
                AudioCapabilities a = AudioCapabilities.m23558a(intent);
                if (!a.equals(AudioCapabilitiesReceiver.this.f13413a)) {
                    AudioCapabilitiesReceiver cVar = AudioCapabilitiesReceiver.this;
                    cVar.f13413a = a;
                    cVar.f13415c.m23554a(a);
                }
            }
        }
    }
}
