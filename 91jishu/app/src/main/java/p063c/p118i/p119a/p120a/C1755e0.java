package p063c.p118i.p119a.p120a;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;

/* renamed from: c.i.a.a.e0 */
/* loaded from: classes.dex */
final class C1755e0 {

    /* renamed from: a */
    private final Context f7685a;

    /* renamed from: b */
    private final RunnableC1756a f7686b;

    /* renamed from: c */
    private boolean f7687c;

    /* renamed from: c.i.a.a.e0$a */
    /* loaded from: classes.dex */
    private final class RunnableC1756a extends BroadcastReceiver implements Runnable {

        /* renamed from: a */
        private final AbstractC1757b f7688a;

        /* renamed from: b */
        private final Handler f7689b;

        public RunnableC1756a(Handler handler, AbstractC1757b abstractC1757b) {
            this.f7689b = handler;
            this.f7688a = abstractC1757b;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                this.f7689b.post(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C1755e0.this.f7687c) {
                this.f7688a.mo16852b();
            }
        }
    }

    /* renamed from: c.i.a.a.e0$b */
    /* loaded from: classes.dex */
    public interface AbstractC1757b {
        /* renamed from: b */
        void mo16852b();
    }

    public C1755e0(Context context, Handler handler, AbstractC1757b abstractC1757b) {
        this.f7685a = context.getApplicationContext();
        this.f7686b = new RunnableC1756a(handler, abstractC1757b);
    }

    /* renamed from: b */
    public void m19882b(boolean z) {
        boolean z2;
        if (z && !this.f7687c) {
            this.f7685a.registerReceiver(this.f7686b, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
            z2 = true;
        } else if (z || !this.f7687c) {
            return;
        } else {
            this.f7685a.unregisterReceiver(this.f7686b);
            z2 = false;
        }
        this.f7687c = z2;
    }
}
