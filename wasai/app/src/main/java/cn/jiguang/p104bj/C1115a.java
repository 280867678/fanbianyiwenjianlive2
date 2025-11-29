package cn.jiguang.p104bj;

import android.annotation.TargetApi;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.os.Bundle;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.internal.JConstants;
import cn.jiguang.p097bc.C1037c;

@TargetApi(21)
/* renamed from: cn.jiguang.bj.a */
/* loaded from: classes.dex */
public class C1115a extends ConnectivityManager.NetworkCallback {

    /* renamed from: b */
    private static volatile C1115a f5876b;

    /* renamed from: a */
    private NetworkRequest f5877a;

    private C1115a() {
        try {
            this.f5877a = new NetworkRequest.Builder().addTransportType(0).addTransportType(1).build();
        } catch (Throwable th) {
            C1037c.m20337g("ConnectionStateMonitor", "init network request error, " + th.getMessage());
        }
    }

    /* renamed from: a */
    public static C1115a m19875a() {
        if (f5876b == null) {
            synchronized (C1115a.class) {
                if (f5876b == null) {
                    f5876b = new C1115a();
                }
            }
        }
        return f5876b;
    }

    /* renamed from: a */
    public void m19874a(Context context) {
        if (context != null && this.f5877a != null) {
            try {
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                if (connectivityManager != null) {
                    connectivityManager.registerNetworkCallback(this.f5877a, this);
                    C1037c.m20344c("ConnectionStateMonitor", "start network listen...");
                }
            } catch (Throwable th) {
                C1037c.m20337g("ConnectionStateMonitor", "enable connectivity error, " + th.getMessage());
            }
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(Network network) {
        String str = "";
        if (network != null) {
            try {
                str = network.toString();
            } catch (Throwable th) {
                C1037c.m20337g("ConnectionStateMonitor", "[onAvailable] error, " + th.getMessage());
                return;
            }
        }
        C1037c.m20344c("ConnectionStateMonitor", "[onAvailable] network is connected, netId: " + str);
        Context appContext = JConstants.getAppContext(null);
        if (appContext == null) {
            C1037c.m20344c("ConnectionStateMonitor", "[onAvailable] context is null, can not handle network change event");
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("connected", true);
        JCoreManager.onEvent(appContext, "", 80, null, bundle, new Object[0]);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(Network network) {
        String str = "";
        if (network != null) {
            try {
                str = network.toString();
            } catch (Throwable th) {
                C1037c.m20337g("ConnectionStateMonitor", "[onLost] error, " + th.getMessage());
                return;
            }
        }
        C1037c.m20336h("ConnectionStateMonitor", "[onLost] network is disconnected, netId: " + str);
        Context appContext = JConstants.getAppContext(null);
        if (appContext == null) {
            C1037c.m20344c("ConnectionStateMonitor", "[onLost] context is null, can not handle network change event");
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("connected", false);
        JCoreManager.onEvent(appContext, "", 80, null, bundle, new Object[0]);
    }
}
