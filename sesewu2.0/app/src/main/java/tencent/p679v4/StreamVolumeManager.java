package tencent.p679v4;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Handler;
import java.util.Iterator;
import tencent.p025a5.DeviceInfo;
import tencent.p025a5.DeviceListener;
import tencent.p679v4.SimpleExoPlayer;
import tencent.p681v6.C5817h0;
import tencent.p774y6.C6958m0;
import tencent.p774y6.Log;

/* renamed from: tencent.v4.y1 */
/* loaded from: classes.dex */
public final class StreamVolumeManager {

    /* renamed from: a */
    public final Context f22250a;

    /* renamed from: b */
    public final Handler f22251b;

    /* renamed from: c */
    public final AbstractC5786b f22252c;

    /* renamed from: d */
    public final AudioManager f22253d;

    /* renamed from: e */
    public C5787c f22254e;

    /* renamed from: f */
    public int f22255f = 3;

    /* renamed from: g */
    public int f22256g;

    /* renamed from: h */
    public boolean f22257h;

    /* compiled from: StreamVolumeManager.java */
    /* renamed from: tencent.v4.y1$b */
    /* loaded from: classes.dex */
    public interface AbstractC5786b {
    }

    /* compiled from: StreamVolumeManager.java */
    /* renamed from: tencent.v4.y1$c */
    /* loaded from: classes.dex */
    public final class C5787c extends BroadcastReceiver {
        public C5787c(C5785a aVar) {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            final StreamVolumeManager y1Var = StreamVolumeManager.this;
            y1Var.f22251b.post(new Runnable() { // from class: tencent.v4.c0
                @Override // java.lang.Runnable
                public final void run() {
                    StreamVolumeManager.this.m2574d();
                }
            });
        }
    }

    public StreamVolumeManager(Context context, Handler handler, AbstractC5786b bVar) {
        Context applicationContext = context.getApplicationContext();
        this.f22250a = applicationContext;
        this.f22251b = handler;
        this.f22252c = bVar;
        AudioManager audioManager = (AudioManager) applicationContext.getSystemService("audio");
        C5817h0.m2418v(audioManager);
        this.f22253d = audioManager;
        this.f22256g = m2576b(audioManager, 3);
        this.f22257h = m2577a(audioManager, this.f22255f);
        C5787c cVar = new C5787c(null);
        try {
            applicationContext.registerReceiver(cVar, new IntentFilter("android.media.VOLUME_CHANGED_ACTION"));
            this.f22254e = cVar;
        } catch (RuntimeException e) {
            Log.m583d("StreamVolumeManager", "Error registering stream volume receiver", e);
        }
    }

    /* renamed from: a */
    public static boolean m2577a(AudioManager audioManager, int i) {
        if (C6958m0.f26345a >= 23) {
            return audioManager.isStreamMute(i);
        }
        return m2576b(audioManager, i) == 0;
    }

    /* renamed from: b */
    public static int m2576b(AudioManager audioManager, int i) {
        try {
            return audioManager.getStreamVolume(i);
        } catch (RuntimeException e) {
            StringBuilder sb = new StringBuilder(60);
            sb.append("Could not retrieve stream volume for stream type ");
            sb.append(i);
            Log.m583d("StreamVolumeManager", sb.toString(), e);
            return audioManager.getStreamMaxVolume(i);
        }
    }

    /* renamed from: c */
    public void m2575c(int i) {
        if (this.f22255f != i) {
            this.f22255f = i;
            m2574d();
            SimpleExoPlayer.SurfaceHolder$CallbackC5780c cVar = (SimpleExoPlayer.SurfaceHolder$CallbackC5780c) this.f22252c;
            DeviceInfo U = SimpleExoPlayer.m2626U(SimpleExoPlayer.this.f22154p);
            if (!U.equals(SimpleExoPlayer.this.f22139L)) {
                SimpleExoPlayer x1Var = SimpleExoPlayer.this;
                x1Var.f22139L = U;
                Iterator<DeviceListener> it = x1Var.f22150l.iterator();
                while (it.hasNext()) {
                    it.next().onDeviceInfoChanged(U);
                }
            }
        }
    }

    /* renamed from: d */
    public final void m2574d() {
        int b = m2576b(this.f22253d, this.f22255f);
        boolean a = m2577a(this.f22253d, this.f22255f);
        if (this.f22256g != b || this.f22257h != a) {
            this.f22256g = b;
            this.f22257h = a;
            Iterator<DeviceListener> it = SimpleExoPlayer.this.f22150l.iterator();
            while (it.hasNext()) {
                it.next().onDeviceVolumeChanged(b, a);
            }
        }
    }
}
