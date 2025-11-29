package p063c.p118i.p119a.p120a;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Handler;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p119a.p120a.p165p2.C2467u;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.a.a.x1 */
/* loaded from: classes.dex */
public final class C2515x1 {

    /* renamed from: a */
    private final Context f10786a;

    /* renamed from: b */
    private final Handler f10787b;

    /* renamed from: c */
    private final AbstractC2517b f10788c;

    /* renamed from: d */
    private final AudioManager f10789d;

    /* renamed from: e */
    private C2518c f10790e;

    /* renamed from: f */
    private int f10791f = 3;

    /* renamed from: g */
    private int f10792g;

    /* renamed from: h */
    private boolean f10793h;

    /* renamed from: c.i.a.a.x1$b */
    /* loaded from: classes.dex */
    public interface AbstractC2517b {
        /* renamed from: a */
        void mo9100a(int i);

        /* renamed from: e */
        void mo9101e(int i, boolean z);
    }

    /* renamed from: c.i.a.a.x1$c */
    /* loaded from: classes.dex */
    private final class C2518c extends BroadcastReceiver {
        private C2518c() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Handler handler = C2515x1.this.f10787b;
            final C2515x1 c2515x1 = C2515x1.this;
            handler.post(new Runnable() { // from class: c.i.a.a.c0
                @Override // java.lang.Runnable
                public final void run() {
                    C2515x1.this.m12554i();
                }
            });
        }
    }

    public C2515x1(Context context, Handler handler, AbstractC2517b abstractC2517b) {
        Context applicationContext = context.getApplicationContext();
        this.f10786a = applicationContext;
        this.f10787b = handler;
        this.f10788c = abstractC2517b;
        AudioManager audioManager = (AudioManager) C2427f.m11769h((AudioManager) applicationContext.getSystemService("audio"));
        this.f10789d = audioManager;
        this.f10792g = m12553f(audioManager, 3);
        this.f10793h = m12552e(audioManager, this.f10791f);
        C2518c c2518c = new C2518c();
        try {
            applicationContext.registerReceiver(c2518c, new IntentFilter("android.media.VOLUME_CHANGED_ACTION"));
            this.f10790e = c2518c;
        } catch (RuntimeException e) {
            C2467u.m12055i("StreamVolumeManager", "Error registering stream volume receiver", e);
        }
    }

    /* renamed from: e */
    private static boolean m12552e(AudioManager audioManager, int i) {
        return C2458p0.f10466a >= 23 ? audioManager.isStreamMute(i) : m12553f(audioManager, i) == 0;
    }

    /* renamed from: f */
    private static int m12553f(AudioManager audioManager, int i) {
        try {
            return audioManager.getStreamVolume(i);
        } catch (RuntimeException e) {
            StringBuilder sb = new StringBuilder(60);
            sb.append("Could not retrieve stream volume for stream type ");
            sb.append(i);
            C2467u.m12055i("StreamVolumeManager", sb.toString(), e);
            return audioManager.getStreamMaxVolume(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void m12554i() {
        int m12553f = m12553f(this.f10789d, this.f10791f);
        boolean m12552e = m12552e(this.f10789d, this.f10791f);
        if (this.f10792g == m12553f && this.f10793h == m12552e) {
            return;
        }
        this.f10792g = m12553f;
        this.f10793h = m12552e;
        this.f10788c.mo9101e(m12553f, m12552e);
    }

    /* renamed from: c */
    public int mo9109c() {
        return this.f10789d.getStreamMaxVolume(this.f10791f);
    }

    /* renamed from: d */
    public int mo9110d() {
        if (C2458p0.f10466a >= 28) {
            return this.f10789d.getStreamMinVolume(this.f10791f);
        }
        return 0;
    }

    /* renamed from: g */
    public void mo9111g() {
        C2518c c2518c = this.f10790e;
        if (c2518c != null) {
            try {
                this.f10786a.unregisterReceiver(c2518c);
            } catch (RuntimeException e) {
                C2467u.m12055i("StreamVolumeManager", "Error unregistering stream volume receiver", e);
            }
            this.f10790e = null;
        }
    }

    /* renamed from: h */
    public void mo9112h(int i) {
        if (this.f10791f == i) {
            return;
        }
        this.f10791f = i;
        m12554i();
        this.f10788c.mo9100a(i);
    }
}
