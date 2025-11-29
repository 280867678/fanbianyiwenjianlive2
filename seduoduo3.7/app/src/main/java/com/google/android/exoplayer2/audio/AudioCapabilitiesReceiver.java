package com.google.android.exoplayer2.audio;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.database.ContentObserver;
import androidx.annotation.Nullable;

/* loaded from: classes.dex */
public final class AudioCapabilitiesReceiver {

    /* renamed from: a */
    public final Context f14557a;

    /* renamed from: b */
    public final Listener f14558b;
    @Nullable

    /* renamed from: c */
    public AudioCapabilities f14559c;

    /* renamed from: d */
    public boolean f14560d;

    /* loaded from: classes.dex */
    private final class ExternalSurroundSoundSettingObserver extends ContentObserver {
        public final /* synthetic */ AudioCapabilitiesReceiver this$0;

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            AudioCapabilitiesReceiver audioCapabilitiesReceiver = this.this$0;
            audioCapabilitiesReceiver.m29880a(AudioCapabilities.m29885a(audioCapabilitiesReceiver.f14557a));
        }
    }

    /* loaded from: classes.dex */
    private final class HdmiAudioPlugBroadcastReceiver extends BroadcastReceiver {
        public final /* synthetic */ AudioCapabilitiesReceiver this$0;

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (!isInitialStickyBroadcast()) {
                this.this$0.m29880a(AudioCapabilities.m29884a(context, intent));
            }
        }
    }

    /* loaded from: classes.dex */
    public interface Listener {
        /* renamed from: a */
        void m29877a(AudioCapabilities audioCapabilities);
    }

    /* renamed from: a */
    public final void m29880a(AudioCapabilities audioCapabilities) {
        if (this.f14560d && !audioCapabilities.equals(this.f14559c)) {
            this.f14559c = audioCapabilities;
            this.f14558b.m29877a(audioCapabilities);
        }
    }
}
