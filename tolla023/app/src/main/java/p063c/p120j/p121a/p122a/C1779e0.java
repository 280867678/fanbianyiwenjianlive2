package p063c.p120j.p121a.p122a;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;

/* renamed from: c.j.a.a.e0 */
/* loaded from: classes.dex */
final class C1779e0 {

    /* renamed from: a */
    private final Context f7713a;

    /* renamed from: b */
    private final RunnableC1780a f7714b;

    /* renamed from: c */
    private boolean f7715c;

    /* renamed from: c.j.a.a.e0$a */
    /* loaded from: classes.dex */
    private final class RunnableC1780a extends BroadcastReceiver implements Runnable {

        /* renamed from: a */
        private final AbstractC1781b f7716a;

        /* renamed from: b */
        private final Handler f7717b;

        public RunnableC1780a(Handler handler, AbstractC1781b abstractC1781b) {
            this.f7717b = handler;
            this.f7716a = abstractC1781b;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                this.f7717b.post(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C1779e0.this.f7715c) {
                this.f7716a.mo17859b();
            }
        }
    }

    /* renamed from: c.j.a.a.e0$b */
    /* loaded from: classes.dex */
    public interface AbstractC1781b {
        /* renamed from: b */
        void mo17859b();
    }

    public C1779e0(Context context, Handler handler, AbstractC1781b abstractC1781b) {
        this.f7713a = context.getApplicationContext();
        this.f7714b = new RunnableC1780a(handler, abstractC1781b);
    }

    /* renamed from: b */
    public void m20889b(boolean z) {
        boolean z2;
        if (z && !this.f7715c) {
            this.f7713a.registerReceiver(this.f7714b, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
            z2 = true;
        } else if (z || !this.f7715c) {
            return;
        } else {
            this.f7713a.unregisterReceiver(this.f7714b);
            z2 = false;
        }
        this.f7715c = z2;
    }
}
