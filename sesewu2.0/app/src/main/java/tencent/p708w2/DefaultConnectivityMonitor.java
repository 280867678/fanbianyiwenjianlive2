package tencent.p708w2;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import tencent.p085c2.RequestManager;
import tencent.p118d3.C1479j;
import tencent.p583s1.outline;
import tencent.p708w2.ConnectivityMonitor;
import tencent.p801z2.AbstractC7120c;

/* renamed from: tencent.w2.e */
/* loaded from: classes.dex */
public final class DefaultConnectivityMonitor implements ConnectivityMonitor {

    /* renamed from: a */
    public final Context f23210a;

    /* renamed from: b */
    public final ConnectivityMonitor.AbstractC6039a f23211b;

    /* renamed from: c */
    public boolean f23212c;

    /* renamed from: d */
    public boolean f23213d;

    /* renamed from: e */
    public final BroadcastReceiver f23214e = new C6040a();

    /* compiled from: DefaultConnectivityMonitor.java */
    /* renamed from: tencent.w2.e$a */
    /* loaded from: classes.dex */
    public class C6040a extends BroadcastReceiver {
        public C6040a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            DefaultConnectivityMonitor eVar = DefaultConnectivityMonitor.this;
            boolean z = eVar.f23212c;
            eVar.f23212c = eVar.m1924l(context);
            if (z != DefaultConnectivityMonitor.this.f23212c) {
                if (Log.isLoggable("ConnectivityMonitor", 3)) {
                    StringBuilder T = outline.m3646T("connectivity changed, isConnected: ");
                    T.append(DefaultConnectivityMonitor.this.f23212c);
                    Log.d("ConnectivityMonitor", T.toString());
                }
                DefaultConnectivityMonitor eVar2 = DefaultConnectivityMonitor.this;
                ConnectivityMonitor.AbstractC6039a aVar = eVar2.f23211b;
                boolean z2 = eVar2.f23212c;
                RequestManager.C1239b bVar = (RequestManager.C1239b) aVar;
                Objects.requireNonNull(bVar);
                if (z2) {
                    synchronized (RequestManager.this) {
                        RequestTracker rVar = bVar.f6494a;
                        Iterator it = ((ArrayList) C1479j.m9252e(rVar.f23228a)).iterator();
                        while (it.hasNext()) {
                            AbstractC7120c cVar = (AbstractC7120c) it.next();
                            if (!cVar.mo385j() && !cVar.mo391d()) {
                                cVar.clear();
                                if (!rVar.f23230c) {
                                    cVar.mo387h();
                                } else {
                                    rVar.f23229b.add(cVar);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public DefaultConnectivityMonitor(Context context, ConnectivityMonitor.AbstractC6039a aVar) {
        this.f23210a = context.getApplicationContext();
        this.f23211b = aVar;
    }

    @Override // tencent.p708w2.LifecycleListener
    /* renamed from: d */
    public void mo1905d() {
        if (this.f23213d) {
            this.f23210a.unregisterReceiver(this.f23214e);
            this.f23213d = false;
        }
    }

    @Override // tencent.p708w2.LifecycleListener
    /* renamed from: i */
    public void mo1904i() {
        if (!this.f23213d) {
            this.f23212c = m1924l(this.f23210a);
            try {
                this.f23210a.registerReceiver(this.f23214e, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                this.f23213d = true;
            } catch (SecurityException e) {
                if (Log.isLoggable("ConnectivityMonitor", 5)) {
                    Log.w("ConnectivityMonitor", "Failed to register", e);
                }
            }
        }
    }

    @Override // tencent.p708w2.LifecycleListener
    /* renamed from: k */
    public void mo1903k() {
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: l */
    public boolean m1924l(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        Objects.requireNonNull(connectivityManager, "Argument must not be null");
        try {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            return activeNetworkInfo != null && activeNetworkInfo.isConnected();
        } catch (RuntimeException e) {
            if (Log.isLoggable("ConnectivityMonitor", 5)) {
                Log.w("ConnectivityMonitor", "Failed to determine connectivity status when connectivity changed", e);
            }
            return true;
        }
    }
}
