package p063c.p120j.p121a.p122a;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Handler;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p121a.p122a.p167p2.C2509u;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.j.a.a.x1 */
/* loaded from: classes.dex */
public final class C2557x1 {

    /* renamed from: a */
    private final Context f10820a;

    /* renamed from: b */
    private final Handler f10821b;

    /* renamed from: c */
    private final AbstractC2559b f10822c;

    /* renamed from: d */
    private final AudioManager f10823d;

    /* renamed from: e */
    private C2560c f10824e;

    /* renamed from: f */
    private int f10825f = 3;

    /* renamed from: g */
    private int f10826g;

    /* renamed from: h */
    private boolean f10827h;

    /* renamed from: c.j.a.a.x1$b */
    /* loaded from: classes.dex */
    public interface AbstractC2559b {
        /* renamed from: a */
        void mo17847a(int i);

        /* renamed from: e */
        void mo17846e(int i, boolean z);
    }

    /* renamed from: c.j.a.a.x1$c */
    /* loaded from: classes.dex */
    private final class C2560c extends BroadcastReceiver {
        private C2560c() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Handler handler = C2557x1.this.f10821b;
            final C2557x1 c2557x1 = C2557x1.this;
            handler.post(new Runnable() { // from class: c.j.a.a.c0
                @Override // java.lang.Runnable
                public final void run() {
                    C2557x1.this.m17848i();
                }
            });
        }
    }

    public C2557x1(Context context, Handler handler, AbstractC2559b abstractC2559b) {
        Context applicationContext = context.getApplicationContext();
        this.f10820a = applicationContext;
        this.f10821b = handler;
        this.f10822c = abstractC2559b;
        AudioManager audioManager = (AudioManager) C2469f.m18564h((AudioManager) applicationContext.getSystemService("audio"));
        this.f10823d = audioManager;
        this.f10826g = m17851f(audioManager, 3);
        this.f10827h = m17852e(audioManager, this.f10825f);
        C2560c c2560c = new C2560c();
        try {
            applicationContext.registerReceiver(c2560c, new IntentFilter("android.media.VOLUME_CHANGED_ACTION"));
            this.f10824e = c2560c;
        } catch (RuntimeException e) {
            C2509u.m18302i("StreamVolumeManager", "Error registering stream volume receiver", e);
        }
    }

    /* renamed from: e */
    private static boolean m17852e(AudioManager audioManager, int i) {
        return C2500p0.f10500a >= 23 ? audioManager.isStreamMute(i) : m17851f(audioManager, i) == 0;
    }

    /* renamed from: f */
    private static int m17851f(AudioManager audioManager, int i) {
        try {
            return audioManager.getStreamVolume(i);
        } catch (RuntimeException e) {
            StringBuilder sb = new StringBuilder(60);
            sb.append("Could not retrieve stream volume for stream type ");
            sb.append(i);
            C2509u.m18302i("StreamVolumeManager", sb.toString(), e);
            return audioManager.getStreamMaxVolume(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void m17848i() {
        int m17851f = m17851f(this.f10823d, this.f10825f);
        boolean m17852e = m17852e(this.f10823d, this.f10825f);
        if (this.f10826g == m17851f && this.f10827h == m17852e) {
            return;
        }
        this.f10826g = m17851f;
        this.f10827h = m17852e;
        this.f10822c.mo17846e(m17851f, m17852e);
    }

    /* renamed from: c */
    public int m17854c() {
        return this.f10823d.getStreamMaxVolume(this.f10825f);
    }

    /* renamed from: d */
    public int m17853d() {
        if (C2500p0.f10500a >= 28) {
            return this.f10823d.getStreamMinVolume(this.f10825f);
        }
        return 0;
    }

    /* renamed from: g */
    public void m17850g() {
        C2560c c2560c = this.f10824e;
        if (c2560c != null) {
            try {
                this.f10820a.unregisterReceiver(c2560c);
            } catch (RuntimeException e) {
                C2509u.m18302i("StreamVolumeManager", "Error unregistering stream volume receiver", e);
            }
            this.f10824e = null;
        }
    }

    /* renamed from: h */
    public void m17849h(int i) {
        if (this.f10825f == i) {
            return;
        }
        this.f10825f = i;
        m17848i();
        this.f10822c.mo17847a(i);
    }
}
