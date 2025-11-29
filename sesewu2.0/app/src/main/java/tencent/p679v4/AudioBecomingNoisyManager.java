package tencent.p679v4;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;

/* renamed from: tencent.v4.f0 */
/* loaded from: classes.dex */
public final class AudioBecomingNoisyManager {

    /* renamed from: a */
    public final Context f21823a;

    /* renamed from: b */
    public final RunnableC5730a f21824b;

    /* renamed from: c */
    public boolean f21825c;

    /* compiled from: AudioBecomingNoisyManager.java */
    /* renamed from: tencent.v4.f0$a */
    /* loaded from: classes.dex */
    public final class RunnableC5730a extends BroadcastReceiver implements Runnable {

        /* renamed from: a */
        public final AbstractC5731b f21826a;

        /* renamed from: b */
        public final Handler f21827b;

        public RunnableC5730a(Handler handler, AbstractC5731b bVar) {
            this.f21827b = handler;
            this.f21826a = bVar;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                this.f21827b.post(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AudioBecomingNoisyManager.this.f21825c) {
                SimpleExoPlayer.this.m2606h0(false, -1, 3);
            }
        }
    }

    /* compiled from: AudioBecomingNoisyManager.java */
    /* renamed from: tencent.v4.f0$b */
    /* loaded from: classes.dex */
    public interface AbstractC5731b {
    }

    public AudioBecomingNoisyManager(Context context, Handler handler, AbstractC5731b bVar) {
        this.f21823a = context.getApplicationContext();
        this.f21824b = new RunnableC5730a(handler, bVar);
    }

    /* renamed from: a */
    public void m2839a(boolean z) {
        if (z && !this.f21825c) {
            this.f21823a.registerReceiver(this.f21824b, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
            this.f21825c = true;
        } else if (!z && this.f21825c) {
            this.f21823a.unregisterReceiver(this.f21824b);
            this.f21825c = false;
        }
    }
}
