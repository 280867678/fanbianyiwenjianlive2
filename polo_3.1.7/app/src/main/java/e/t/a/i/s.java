package e.t.a.i;

import android.annotation.SuppressLint;
import android.app.Application;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.slzhibo.library.SLLiveSDK;

/* compiled from: NetUtils.java */
/* loaded from: classes2.dex */
public class s {
    @SuppressLint({"MissingPermission"})
    public static NetworkInfo a() {
        ConnectivityManager connectivityManager;
        Application application = SLLiveSDK.getSingleton().getApplication();
        if (application == null || (connectivityManager = (ConnectivityManager) application.getSystemService("connectivity")) == null) {
            return null;
        }
        return connectivityManager.getActiveNetworkInfo();
    }

    public static int b() {
        NetworkInfo a2 = a();
        if (a2 == null || !a2.isConnected()) {
            return -1;
        }
        if (a2.getType() == 1) {
            return 1;
        }
        return a2.getType() == 0 ? 0 : -1;
    }

    public static boolean c() {
        NetworkInfo a2 = a();
        return a2 != null && a2.isAvailable() && a2.isConnected();
    }
}
