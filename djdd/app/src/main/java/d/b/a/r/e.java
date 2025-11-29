package d.b.a.r;

import a.b.a.g0;
import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.Log;
import com.stub.StubApp;
import d.b.a.r.c;
import d.b.a.w.j;

/* compiled from: DefaultConnectivityMonitor.java */
/* loaded from: classes.dex */
final class e implements c {

    /* renamed from: f  reason: collision with root package name */
    private static final String f7090f = "ConnectivityMonitor";

    /* renamed from: a  reason: collision with root package name */
    private final Context f7091a;

    /* renamed from: b  reason: collision with root package name */
    final c.a f7092b;

    /* renamed from: c  reason: collision with root package name */
    boolean f7093c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f7094d;

    /* renamed from: e  reason: collision with root package name */
    private final BroadcastReceiver f7095e = new a();

    /* compiled from: DefaultConnectivityMonitor.java */
    /* loaded from: classes.dex */
    class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(@g0 Context context, Intent intent) {
            e eVar = e.this;
            boolean z = eVar.f7093c;
            eVar.f7093c = eVar.a(context);
            if (z != e.this.f7093c) {
                if (Log.isLoggable(e.f7090f, 3)) {
                    Log.d(e.f7090f, "connectivity changed, isConnected: " + e.this.f7093c);
                }
                e eVar2 = e.this;
                eVar2.f7092b.a(eVar2.f7093c);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(@g0 Context context, @g0 c.a aVar) {
        this.f7091a = StubApp.getOrigApplicationContext(context.getApplicationContext());
        this.f7092b = aVar;
    }

    private void c() {
        if (!this.f7094d) {
            this.f7093c = a(this.f7091a);
            try {
                this.f7091a.registerReceiver(this.f7095e, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                this.f7094d = true;
            } catch (SecurityException e2) {
                if (Log.isLoggable(f7090f, 5)) {
                    Log.w(f7090f, "Failed to register", e2);
                }
            }
        }
    }

    private void d() {
        if (this.f7094d) {
            this.f7091a.unregisterReceiver(this.f7095e);
            this.f7094d = false;
        }
    }

    @SuppressLint({"MissingPermission"})
    boolean a(@g0 Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) j.a((ConnectivityManager) context.getSystemService("connectivity"))).getActiveNetworkInfo();
            return activeNetworkInfo != null && activeNetworkInfo.isConnected();
        } catch (RuntimeException e2) {
            if (Log.isLoggable(f7090f, 5)) {
                Log.w(f7090f, "Failed to determine connectivity status when connectivity changed", e2);
            }
            return true;
        }
    }

    @Override // d.b.a.r.i
    public void b() {
        c();
    }

    @Override // d.b.a.r.i
    public void onDestroy() {
    }

    @Override // d.b.a.r.i
    public void a() {
        d();
    }
}
