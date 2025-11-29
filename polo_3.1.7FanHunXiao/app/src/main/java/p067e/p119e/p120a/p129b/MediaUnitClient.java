package p067e.p119e.p120a.p129b;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Binder;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;
import p067e.p119e.p120a.p121a.p123d.p124c.AbstractC4281c;
import p067e.p119e.p120a.p121a.p123d.p124c.C4269a;
import p067e.p119e.p120a.p121a.p123d.p124c.C4285g;
import p067e.p119e.p120a.p121a.p126e.C4298a;
import p067e.p119e.p120a.p121a.p128f.C4301b;
import p067e.p119e.p120a.p129b.IKaraokeService;

/* renamed from: e.e.a.b.e */
/* loaded from: classes.dex */
public final class MediaUnitClient extends AbstractC4281c<Object, MediaUnitClient> {

    /* renamed from: j */
    public static final C4269a.C4276g<MediaClient> f13142j = new C4269a.C4276g<>();

    /* renamed from: k */
    public static final C4269a.AbstractC4270a<MediaClient, Object> f13143k = new MediaClientBuilder();

    /* renamed from: l */
    public static final C4269a<Object> f13144l = new C4269a<>("MediaClient.API", f13143k, f13142j);

    /* renamed from: m */
    public static MediaUnitClient f13145m;

    /* renamed from: f */
    public IKaraokeService f13146f;

    /* renamed from: g */
    public final IBinder f13147g = new Binder();

    /* renamed from: h */
    public Context f13148h;

    /* renamed from: i */
    public ServiceConnection f13149i;

    /* compiled from: MediaUnitClient.java */
    /* renamed from: e.e.a.b.e$a */
    /* loaded from: classes.dex */
    public class ServiceConnectionC4305a implements ServiceConnection {
        public ServiceConnectionC4305a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            MediaUnitClient.this.f13146f = IKaraokeService.AbstractBinderC4303a.m9267a(iBinder);
            try {
                MediaUnitClient.this.f13146f.mo9266a(MediaUnitClient.this.f13147g, MediaUnitClient.this.f13148h.getPackageName());
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            MediaUnitClient.this.f13146f = null;
        }
    }

    /* compiled from: MediaUnitClient.java */
    /* renamed from: e.e.a.b.e$b */
    /* loaded from: classes.dex */
    public class C4306b implements C4285g.AbstractC4287b<Void> {
        public C4306b() {
        }

        @Override // p067e.p119e.p120a.p121a.p123d.p124c.C4285g.AbstractC4287b
        /* renamed from: a */
        public void mo9248a(C4301b<Void> bVar) {
            if (MediaUnitClient.this.f13146f == null) {
                MediaUnitClient.this.m9254d();
                return;
            }
            try {
                MediaUnitClient.this.f13146f.mo9266a(MediaUnitClient.this.f13147g, MediaUnitClient.this.f13148h.getPackageName());
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    }

    /* compiled from: MediaUnitClient.java */
    /* renamed from: e.e.a.b.e$c */
    /* loaded from: classes.dex */
    public class C4307c implements C4285g.AbstractC4286a<Void> {
        public C4307c(MediaUnitClient eVar) {
        }

        @Override // p067e.p119e.p120a.p121a.p123d.p124c.C4285g.AbstractC4286a
        /* renamed from: a */
        public void mo9247a(C4301b<Void> bVar, int i, String str) {
            Log.e("MediaUnitClientImpl", "errorCode -- " + i);
        }
    }

    /* compiled from: MediaUnitClient.java */
    /* renamed from: e.e.a.b.e$d */
    /* loaded from: classes.dex */
    public class C4308d implements C4285g.AbstractC4287b<Void> {
        public C4308d() {
        }

        @Override // p067e.p119e.p120a.p121a.p123d.p124c.C4285g.AbstractC4287b
        /* renamed from: a */
        public void mo9248a(C4301b<Void> bVar) {
            if (MediaUnitClient.this.f13146f != null) {
                try {
                    MediaUnitClient.this.f13146f.mo9265d(MediaUnitClient.this.f13148h.getPackageName());
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /* compiled from: MediaUnitClient.java */
    /* renamed from: e.e.a.b.e$e */
    /* loaded from: classes.dex */
    public class C4309e implements C4285g.AbstractC4286a<Void> {
        public C4309e(MediaUnitClient eVar) {
        }

        @Override // p067e.p119e.p120a.p121a.p123d.p124c.C4285g.AbstractC4286a
        /* renamed from: a */
        public void mo9247a(C4301b<Void> bVar, int i, String str) {
            Log.e("MediaUnitClientImpl", "errorCode -- " + i);
        }
    }

    public MediaUnitClient(Context context) {
        super(context, f13144l, null, new C4298a(context.getPackageName(), 1, new ArrayList()));
        this.f13148h = context;
        m9251f();
    }

    /* renamed from: h */
    public static void m9249h() {
        f13145m.m9252e();
    }

    /* renamed from: e */
    public final void m9252e() {
        this.f13148h.unbindService(this.f13149i);
    }

    /* renamed from: f */
    public void m9251f() {
    }

    /* renamed from: g */
    public int m9250g() {
        Log.i("MediaUnitClientImpl", "requestAudioLoopback " + this.f13147g);
        m9297a(Looper.myLooper(), new C4306b(), new C4307c(this));
        return 0;
    }

    /* renamed from: b */
    public static synchronized MediaUnitClient m9258b(Context context) {
        synchronized (MediaUnitClient.class) {
            if (f13145m != null) {
                return f13145m;
            }
            m9261a(context);
            return f13145m;
        }
    }

    /* renamed from: c */
    public int m9256c() {
        m9297a(Looper.myLooper(), new C4308d(), new C4309e(this));
        return 0;
    }

    /* renamed from: d */
    public final void m9254d() {
        this.f13149i = new ServiceConnectionC4305a();
        Intent intent = new Intent("com.coloros.opencapabilityservice");
        intent.setComponent(new ComponentName("com.coloros.ocs.opencapabilityservice", "com.coloros.ocs.opencapabilityservice.capability.karaoke.KaraokeService"));
        this.f13148h.bindService(intent, this.f13149i, 1);
    }

    /* renamed from: a */
    public static void m9261a(Context context) {
        f13145m = new MediaUnitClient(context);
    }
}
