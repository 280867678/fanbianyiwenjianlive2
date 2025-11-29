package com.kwad.sdk.core;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import androidx.core.content.ContextCompat;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes6.dex */
public final class NetworkMonitor {

    /* renamed from: a  reason: collision with root package name */
    private static volatile boolean f3151a;

    /* renamed from: b  reason: collision with root package name */
    private final List<WeakReference<a>> f3152b;
    private boolean c;
    private final BroadcastReceiver d;

    /* loaded from: classes6.dex */
    enum Holder {
        INSTANCE;
        
        private NetworkMonitor mInstance = new NetworkMonitor((byte) 0);

        Holder() {
        }

        final NetworkMonitor getInstance() {
            return this.mInstance;
        }
    }

    /* loaded from: classes6.dex */
    public enum NetworkState {
        NETWORK_NONE,
        NETWORK_MOBILE,
        NETWORK_WIFI
    }

    /* loaded from: classes6.dex */
    public interface a {
        void a(NetworkState networkState);
    }

    private NetworkMonitor() {
        this.f3152b = Collections.synchronizedList(new LinkedList());
        this.c = false;
        this.d = new BroadcastReceiver() { // from class: com.kwad.sdk.core.NetworkMonitor.1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                ConnectivityManager connectivityManager;
                NetworkMonitor networkMonitor;
                NetworkState networkState;
                try {
                    if (!(ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_NETWORK_STATE") == 0) || (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) == null) {
                        return;
                    }
                    NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                    if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                        NetworkMonitor.this.a(NetworkState.NETWORK_NONE);
                        return;
                    }
                    if (1 == activeNetworkInfo.getType()) {
                        networkMonitor = NetworkMonitor.this;
                        networkState = NetworkState.NETWORK_WIFI;
                    } else if (activeNetworkInfo.getType() == 0) {
                        networkMonitor = NetworkMonitor.this;
                        networkState = NetworkState.NETWORK_MOBILE;
                    } else {
                        networkMonitor = NetworkMonitor.this;
                        networkState = NetworkState.NETWORK_NONE;
                    }
                    networkMonitor.a(networkState);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        };
    }

    /* synthetic */ NetworkMonitor(byte b2) {
        this();
    }

    public static NetworkMonitor a() {
        return Holder.INSTANCE.getInstance();
    }

    private synchronized void a(Context context) {
        if (f3151a) {
            return;
        }
        if (context == null) {
            return;
        }
        context.getApplicationContext().registerReceiver(this.d, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        f3151a = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(NetworkState networkState) {
        a aVar;
        synchronized (this.f3152b) {
            Iterator<WeakReference<a>> it = this.f3152b.iterator();
            while (it.hasNext()) {
                WeakReference<a> next = it.next();
                if (next != null && (aVar = next.get()) != null) {
                    aVar.a(networkState);
                }
                it.remove();
            }
        }
    }

    public final void a(Context context, a aVar) {
        a(context);
        this.f3152b.add(new WeakReference<>(aVar));
    }

    public final void a(a aVar) {
        a aVar2;
        synchronized (this.f3152b) {
            Iterator<WeakReference<a>> it = this.f3152b.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                WeakReference<a> next = it.next();
                if (next != null && (aVar2 = next.get()) != null) {
                    if (aVar == aVar2) {
                        it.remove();
                        break;
                    }
                }
                it.remove();
            }
        }
    }
}
