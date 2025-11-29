package p067e.slzhibo.library.utils;

import android.annotation.SuppressLint;
import android.app.Application;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.slzhibo.library.SLLiveSDK;

/* compiled from: NetUtils.java */
/* renamed from: e.t.a.i.s */
/* loaded from: classes2.dex */
public class C6047s {
    @SuppressLint({"MissingPermission"})
    /* renamed from: a */
    public static NetworkInfo m1135a() {
        ConnectivityManager connectivityManager;
        Application application = SLLiveSDK.getSingleton().getApplication();
        if (application == null || (connectivityManager = (ConnectivityManager) application.getSystemService("connectivity")) == null) {
            return null;
        }
        return connectivityManager.getActiveNetworkInfo();
    }

    /* renamed from: b */
    public static int m1134b() {
        NetworkInfo a = m1135a();
        if (a == null || !a.isConnected()) {
            return -1;
        }
        if (a.getType() == 1) {
            return 1;
        }
        return a.getType() == 0 ? 0 : -1;
    }

    /* renamed from: c */
    public static boolean m1133c() {
        NetworkInfo a = m1135a();
        return a != null && a.isAvailable() && a.isConnected();
    }
}
