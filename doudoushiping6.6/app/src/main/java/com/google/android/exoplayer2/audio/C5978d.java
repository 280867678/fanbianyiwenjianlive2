package com.google.android.exoplayer2.audio;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6812ad;

/* renamed from: com.google.android.exoplayer2.audio.d */
/* loaded from: classes4.dex */
public final class C5978d {

    /* renamed from: a */
    C5977c f17422a;

    /* renamed from: b */
    private final Context f17423b;

    /* renamed from: c */
    private final AbstractC5981b f17424c;

    /* renamed from: d */
    private final BroadcastReceiver f17425d;

    /* renamed from: com.google.android.exoplayer2.audio.d$b */
    /* loaded from: classes4.dex */
    public interface AbstractC5981b {
        /* renamed from: a */
        void m50920a(C5977c cVar);
    }

    public C5978d(Context context, AbstractC5981b bVar) {
        this.f17423b = (Context) C6808a.m47828a(context);
        this.f17424c = (AbstractC5981b) C6808a.m47828a(bVar);
        this.f17425d = C6812ad.f22479a >= 21 ? new C5980a() : null;
    }

    /* renamed from: a */
    public C5977c m50923a() {
        BroadcastReceiver broadcastReceiver = this.f17425d;
        this.f17422a = C5977c.m50924a(broadcastReceiver == null ? null : this.f17423b.registerReceiver(broadcastReceiver, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")));
        return this.f17422a;
    }

    /* renamed from: b */
    public void m50921b() {
        BroadcastReceiver broadcastReceiver = this.f17425d;
        if (broadcastReceiver != null) {
            this.f17423b.unregisterReceiver(broadcastReceiver);
        }
    }

    /* renamed from: com.google.android.exoplayer2.audio.d$a */
    /* loaded from: classes4.dex */
    private final class C5980a extends BroadcastReceiver {
        private C5980a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (!isInitialStickyBroadcast()) {
                C5977c a = C5977c.m50924a(intent);
                if (!a.equals(C5978d.this.f17422a)) {
                    C5978d dVar = C5978d.this;
                    dVar.f17422a = a;
                    dVar.f17424c.m50920a(a);
                }
            }
        }
    }
}
