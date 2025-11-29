package com.google.android.exoplayer2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;

/* loaded from: classes.dex */
public final class AudioBecomingNoisyManager {

    /* renamed from: a */
    public final Context f13698a;

    /* renamed from: b */
    public final AudioBecomingNoisyReceiver f13699b;

    /* renamed from: c */
    public boolean f13700c;

    /* loaded from: classes.dex */
    private final class AudioBecomingNoisyReceiver extends BroadcastReceiver implements Runnable {

        /* renamed from: a */
        public final EventListener f13701a;

        /* renamed from: b */
        public final Handler f13702b;

        public AudioBecomingNoisyReceiver(Handler handler, EventListener eventListener) {
            this.f13702b = handler;
            this.f13701a = eventListener;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                this.f13702b.post(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AudioBecomingNoisyManager.this.f13700c) {
                this.f13701a.mo30104b();
            }
        }
    }

    /* loaded from: classes.dex */
    public interface EventListener {
        /* renamed from: b */
        void mo30104b();
    }

    public AudioBecomingNoisyManager(Context context, Handler handler, EventListener eventListener) {
        this.f13698a = context.getApplicationContext();
        this.f13699b = new AudioBecomingNoisyReceiver(handler, eventListener);
    }

    /* renamed from: a */
    public void m30814a(boolean z) {
        if (z && !this.f13700c) {
            this.f13698a.registerReceiver(this.f13699b, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
            this.f13700c = true;
        } else if (!z && this.f13700c) {
            this.f13698a.unregisterReceiver(this.f13699b);
            this.f13700c = false;
        }
    }
}
