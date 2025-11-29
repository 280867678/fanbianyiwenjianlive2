package e.e.a.b;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Binder;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import e.e.a.a.d.c.a;
import e.e.a.a.d.c.g;
import e.e.a.b.a;
import java.util.ArrayList;

/* compiled from: MediaUnitClient.java */
/* loaded from: classes.dex */
public final class e extends e.e.a.a.d.c.c<Object, e> {
    public static final a.g<e.e.a.b.b> j = new a.g<>();
    public static final a.AbstractC0082a<e.e.a.b.b, Object> k = new e.e.a.b.c();
    public static final e.e.a.a.d.c.a<Object> l = new e.e.a.a.d.c.a<>("MediaClient.API", k, j);
    public static e m;

    /* renamed from: f  reason: collision with root package name */
    public e.e.a.b.a f8673f;

    /* renamed from: g  reason: collision with root package name */
    public final IBinder f8674g = new Binder();

    /* renamed from: h  reason: collision with root package name */
    public Context f8675h;

    /* renamed from: i  reason: collision with root package name */
    public ServiceConnection f8676i;

    /* compiled from: MediaUnitClient.java */
    /* loaded from: classes.dex */
    public class a implements ServiceConnection {
        public a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            e.this.f8673f = a.AbstractBinderC0084a.a(iBinder);
            try {
                e.this.f8673f.a(e.this.f8674g, e.this.f8675h.getPackageName());
            } catch (RemoteException e2) {
                e2.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            e.this.f8673f = null;
        }
    }

    /* compiled from: MediaUnitClient.java */
    /* loaded from: classes.dex */
    public class b implements g.b<Void> {
        public b() {
        }

        @Override // e.e.a.a.d.c.g.b
        public void a(e.e.a.a.f.b<Void> bVar) {
            if (e.this.f8673f == null) {
                e.this.d();
                return;
            }
            try {
                e.this.f8673f.a(e.this.f8674g, e.this.f8675h.getPackageName());
            } catch (RemoteException e2) {
                e2.printStackTrace();
            }
        }
    }

    /* compiled from: MediaUnitClient.java */
    /* loaded from: classes.dex */
    public class c implements g.a<Void> {
        public c(e eVar) {
        }

        @Override // e.e.a.a.d.c.g.a
        public void a(e.e.a.a.f.b<Void> bVar, int i2, String str) {
            Log.e("MediaUnitClientImpl", "errorCode -- " + i2);
        }
    }

    /* compiled from: MediaUnitClient.java */
    /* loaded from: classes.dex */
    public class d implements g.b<Void> {
        public d() {
        }

        @Override // e.e.a.a.d.c.g.b
        public void a(e.e.a.a.f.b<Void> bVar) {
            if (e.this.f8673f != null) {
                try {
                    e.this.f8673f.d(e.this.f8675h.getPackageName());
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    /* compiled from: MediaUnitClient.java */
    /* renamed from: e.e.a.b.e$e  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0086e implements g.a<Void> {
        public C0086e(e eVar) {
        }

        @Override // e.e.a.a.d.c.g.a
        public void a(e.e.a.a.f.b<Void> bVar, int i2, String str) {
            Log.e("MediaUnitClientImpl", "errorCode -- " + i2);
        }
    }

    public e(Context context) {
        super(context, l, null, new e.e.a.a.e.a(context.getPackageName(), 1, new ArrayList()));
        this.f8675h = context;
        f();
    }

    public static void h() {
        m.e();
    }

    public final void e() {
        this.f8675h.unbindService(this.f8676i);
    }

    public void f() {
    }

    public int g() {
        Log.i("MediaUnitClientImpl", "requestAudioLoopback " + this.f8674g);
        a(Looper.myLooper(), new b(), new c(this));
        return 0;
    }

    public static synchronized e b(Context context) {
        synchronized (e.class) {
            if (m != null) {
                return m;
            }
            a(context);
            return m;
        }
    }

    public int c() {
        a(Looper.myLooper(), new d(), new C0086e(this));
        return 0;
    }

    public final void d() {
        this.f8676i = new a();
        Intent intent = new Intent("com.coloros.opencapabilityservice");
        intent.setComponent(new ComponentName("com.coloros.ocs.opencapabilityservice", "com.coloros.ocs.opencapabilityservice.capability.karaoke.KaraokeService"));
        this.f8675h.bindService(intent, this.f8676i, 1);
    }

    public static void a(Context context) {
        m = new e(context);
    }
}
