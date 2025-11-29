package p063c.p118i.p119a.p120a;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;

/* renamed from: c.i.a.a.e0 */
/* loaded from: classes.dex */
final class C1737e0 {

    /* renamed from: a */
    private final Context f7679a;

    /* renamed from: b */
    private final RunnableC1738a f7680b;

    /* renamed from: c */
    private boolean f7681c;

    /* renamed from: c.i.a.a.e0$a */
    /* loaded from: classes.dex */
    private final class RunnableC1738a extends BroadcastReceiver implements Runnable {

        /* renamed from: a */
        private final AbstractC1739b f7682a;

        /* renamed from: b */
        private final Handler f7683b;

        public RunnableC1738a(Handler handler, AbstractC1739b abstractC1739b) {
            this.f7683b = handler;
            this.f7682a = abstractC1739b;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                this.f7683b.post(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C1737e0.this.f7681c) {
                this.f7682a.mo7357b();
            }
        }
    }

    /* renamed from: c.i.a.a.e0$b */
    /* loaded from: classes.dex */
    public interface AbstractC1739b {
        /* renamed from: b */
        void mo7357b();
    }

    public C1737e0(Context context, Handler handler, AbstractC1739b abstractC1739b) {
        this.f7679a = context.getApplicationContext();
        this.f7680b = new RunnableC1738a(handler, abstractC1739b);
    }

    /* renamed from: b */
    public void mo7354b(boolean z) {
        boolean z2;
        if (z && !this.f7681c) {
            this.f7679a.registerReceiver(this.f7680b, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
            z2 = true;
        } else if (z || !this.f7681c) {
            return;
        } else {
            this.f7679a.unregisterReceiver(this.f7680b);
            z2 = false;
        }
        this.f7681c = z2;
    }
}
