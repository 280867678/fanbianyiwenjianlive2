package p063c.p118i.p119a.p120a;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Handler;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p119a.p120a.p165p2.C2485u;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.a.a.x1 */
/* loaded from: classes.dex */
public final class C2533x1 {

    /* renamed from: a */
    private final Context f10792a;

    /* renamed from: b */
    private final Handler f10793b;

    /* renamed from: c */
    private final AbstractC2535b f10794c;

    /* renamed from: d */
    private final AudioManager f10795d;

    /* renamed from: e */
    private C2536c f10796e;

    /* renamed from: f */
    private int f10797f = 3;

    /* renamed from: g */
    private int f10798g;

    /* renamed from: h */
    private boolean f10799h;

    /* renamed from: c.i.a.a.x1$b */
    /* loaded from: classes.dex */
    public interface AbstractC2535b {
        /* renamed from: a */
        void mo16840a(int i);

        /* renamed from: e */
        void mo16839e(int i, boolean z);
    }

    /* renamed from: c.i.a.a.x1$c */
    /* loaded from: classes.dex */
    private final class C2536c extends BroadcastReceiver {
        private C2536c() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Handler handler = C2533x1.this.f10793b;
            final C2533x1 c2533x1 = C2533x1.this;
            handler.post(new Runnable() { // from class: c.i.a.a.c0
                @Override // java.lang.Runnable
                public final void run() {
                    C2533x1.this.m16841i();
                }
            });
        }
    }

    public C2533x1(Context context, Handler handler, AbstractC2535b abstractC2535b) {
        Context applicationContext = context.getApplicationContext();
        this.f10792a = applicationContext;
        this.f10793b = handler;
        this.f10794c = abstractC2535b;
        AudioManager audioManager = (AudioManager) C2445f.m17557h((AudioManager) applicationContext.getSystemService("audio"));
        this.f10795d = audioManager;
        this.f10798g = m16844f(audioManager, 3);
        this.f10799h = m16845e(audioManager, this.f10797f);
        C2536c c2536c = new C2536c();
        try {
            applicationContext.registerReceiver(c2536c, new IntentFilter("android.media.VOLUME_CHANGED_ACTION"));
            this.f10796e = c2536c;
        } catch (RuntimeException e) {
            C2485u.m17295i("StreamVolumeManager", "Error registering stream volume receiver", e);
        }
    }

    /* renamed from: e */
    private static boolean m16845e(AudioManager audioManager, int i) {
        return C2476p0.f10472a >= 23 ? audioManager.isStreamMute(i) : m16844f(audioManager, i) == 0;
    }

    /* renamed from: f */
    private static int m16844f(AudioManager audioManager, int i) {
        try {
            return audioManager.getStreamVolume(i);
        } catch (RuntimeException e) {
            StringBuilder sb = new StringBuilder(60);
            sb.append("Could not retrieve stream volume for stream type ");
            sb.append(i);
            C2485u.m17295i("StreamVolumeManager", sb.toString(), e);
            return audioManager.getStreamMaxVolume(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void m16841i() {
        int m16844f = m16844f(this.f10795d, this.f10797f);
        boolean m16845e = m16845e(this.f10795d, this.f10797f);
        if (this.f10798g == m16844f && this.f10799h == m16845e) {
            return;
        }
        this.f10798g = m16844f;
        this.f10799h = m16845e;
        this.f10794c.mo16839e(m16844f, m16845e);
    }

    /* renamed from: c */
    public int m16847c() {
        return this.f10795d.getStreamMaxVolume(this.f10797f);
    }

    /* renamed from: d */
    public int m16846d() {
        if (C2476p0.f10472a >= 28) {
            return this.f10795d.getStreamMinVolume(this.f10797f);
        }
        return 0;
    }

    /* renamed from: g */
    public void m16843g() {
        C2536c c2536c = this.f10796e;
        if (c2536c != null) {
            try {
                this.f10792a.unregisterReceiver(c2536c);
            } catch (RuntimeException e) {
                C2485u.m17295i("StreamVolumeManager", "Error unregistering stream volume receiver", e);
            }
            this.f10796e = null;
        }
    }

    /* renamed from: h */
    public void m16842h(int i) {
        if (this.f10797f == i) {
            return;
        }
        this.f10797f = i;
        m16841i();
        this.f10794c.mo16840a(i);
    }
}
