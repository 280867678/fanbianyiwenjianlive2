package com.google.android.exoplayer2.util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.Looper;
import android.telephony.PhoneStateListener;
import android.telephony.ServiceState;
import android.telephony.TelephonyManager;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.NetworkTypeObserver;
import com.lody.virtual.helper.memory.SKWinNTUtils;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public final class NetworkTypeObserver {
    @Nullable

    /* renamed from: a */
    public static NetworkTypeObserver f19515a;

    /* renamed from: b */
    public final Handler f19516b = new Handler(Looper.getMainLooper());

    /* renamed from: c */
    public final CopyOnWriteArrayList<WeakReference<Listener>> f19517c = new CopyOnWriteArrayList<>();

    /* renamed from: d */
    public final Object f19518d = new Object();

    /* renamed from: e */
    public int f19519e = 0;

    /* loaded from: classes.dex */
    public interface Listener {
        /* renamed from: a */
        void mo25541a(int i);
    }

    /* loaded from: classes.dex */
    private final class Receiver extends BroadcastReceiver {
        public Receiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int c = NetworkTypeObserver.m25542c(context);
            if (c == 5 && Util.f19577a >= 29) {
                try {
                    TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                    Assertions.m25717a(telephonyManager);
                    TelephonyManager telephonyManager2 = telephonyManager;
                    TelephonyManagerListener telephonyManagerListener = new TelephonyManagerListener();
                    if (Util.f19577a < 31) {
                        telephonyManager2.listen(telephonyManagerListener, 1);
                    } else {
                        telephonyManager2.listen(telephonyManagerListener, SKWinNTUtils.MEM_TOP_DOWN);
                    }
                    telephonyManager2.listen(telephonyManagerListener, 0);
                    return;
                } catch (RuntimeException unused) {
                }
            }
            NetworkTypeObserver.this.m25550a(c);
        }
    }

    /* loaded from: classes.dex */
    private class TelephonyManagerListener extends PhoneStateListener {
        public TelephonyManagerListener() {
        }

        @Override // android.telephony.PhoneStateListener
        public void onServiceStateChanged(@Nullable ServiceState serviceState) {
            String serviceState2 = serviceState == null ? "" : serviceState.toString();
            NetworkTypeObserver.this.m25550a(serviceState2.contains("nrState=CONNECTED") || serviceState2.contains("nrState=NOT_RESTRICTED") ? 10 : 5);
        }
    }

    public NetworkTypeObserver(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        context.registerReceiver(new Receiver(), intentFilter);
    }

    /* renamed from: b */
    public static synchronized NetworkTypeObserver m25544b(Context context) {
        NetworkTypeObserver networkTypeObserver;
        synchronized (NetworkTypeObserver.class) {
            if (f19515a == null) {
                f19515a = new NetworkTypeObserver(context);
            }
            networkTypeObserver = f19515a;
        }
        return networkTypeObserver;
    }

    /* renamed from: c */
    public static int m25542c(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        int i = 0;
        if (connectivityManager == null) {
            return 0;
        }
        try {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            i = 1;
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                int type = activeNetworkInfo.getType();
                if (type != 0) {
                    if (type == 1) {
                        return 2;
                    }
                    if (!(type == 4 || type == 5)) {
                        if (type != 6) {
                            return type != 9 ? 8 : 7;
                        }
                        return 5;
                    }
                }
                return m25548a(activeNetworkInfo);
            }
        } catch (SecurityException unused) {
        }
        return i;
    }

    /* renamed from: a */
    public /* synthetic */ void m25547a(Listener listener) {
        listener.mo25541a(m25551a());
    }

    /* renamed from: a */
    public int m25551a() {
        int i;
        synchronized (this.f19518d) {
            i = this.f19519e;
        }
        return i;
    }

    /* renamed from: b */
    public void m25543b(final Listener listener) {
        m25545b();
        this.f19517c.add(new WeakReference<>(listener));
        this.f19516b.post(new Runnable() { // from class: c.b.a.a.p.b
            @Override // java.lang.Runnable
            public final void run() {
                NetworkTypeObserver.this.m25547a(listener);
            }
        });
    }

    /* renamed from: a */
    public final void m25550a(int i) {
        synchronized (this.f19518d) {
            if (this.f19519e != i) {
                this.f19519e = i;
                Iterator<WeakReference<Listener>> it = this.f19517c.iterator();
                while (it.hasNext()) {
                    WeakReference<Listener> next = it.next();
                    Listener listener = next.get();
                    if (listener != null) {
                        listener.mo25541a(i);
                    } else {
                        this.f19517c.remove(next);
                    }
                }
            }
        }
    }

    /* renamed from: b */
    public final void m25545b() {
        Iterator<WeakReference<Listener>> it = this.f19517c.iterator();
        while (it.hasNext()) {
            WeakReference<Listener> next = it.next();
            if (next.get() == null) {
                this.f19517c.remove(next);
            }
        }
    }

    /* renamed from: a */
    public static int m25548a(NetworkInfo networkInfo) {
        switch (networkInfo.getSubtype()) {
            case 1:
            case 2:
                return 3;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 14:
            case 15:
            case 17:
                return 4;
            case 13:
                return 5;
            case 16:
            case 19:
            default:
                return 6;
            case 18:
                return 2;
            case 20:
                return Util.f19577a >= 29 ? 9 : 0;
        }
    }
}
