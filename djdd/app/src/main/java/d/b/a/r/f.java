package d.b.a.r;

import a.b.a.g0;
import android.content.Context;
import android.util.Log;
import d.b.a.r.c;

/* compiled from: DefaultConnectivityMonitorFactory.java */
/* loaded from: classes.dex */
public class f implements d {

    /* renamed from: a  reason: collision with root package name */
    private static final String f7097a = "ConnectivityMonitor";

    /* renamed from: b  reason: collision with root package name */
    private static final String f7098b = "android.permission.ACCESS_NETWORK_STATE";

    @Override // d.b.a.r.d
    @g0
    public c a(@g0 Context context, @g0 c.a aVar) {
        boolean z = android.support.v4.content.c.a(context, f7098b) == 0;
        if (Log.isLoggable(f7097a, 3)) {
            Log.d(f7097a, z ? "ACCESS_NETWORK_STATE permission granted, registering connectivity monitor" : "ACCESS_NETWORK_STATE permission missing, cannot register connectivity monitor");
        }
        return z ? new e(context, aVar) : new j();
    }
}
