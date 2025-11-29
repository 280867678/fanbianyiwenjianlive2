package cn.jpush.android.p147g;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import cn.jpush.android.p149i.C1386b;
import java.util.concurrent.LinkedBlockingQueue;

/* renamed from: cn.jpush.android.g.e */
/* loaded from: classes.dex */
final class ServiceConnectionC1369e implements ServiceConnection {

    /* renamed from: a */
    public final LinkedBlockingQueue<IBinder> f6776a;

    /* renamed from: b */
    final /* synthetic */ C1368d f6777b;

    private ServiceConnectionC1369e(C1368d dVar) {
        this.f6777b = dVar;
        this.f6776a = new LinkedBlockingQueue<>(1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ ServiceConnectionC1369e(C1368d dVar, byte b) {
        this(dVar);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            AbstractC1365a.f6774a.set(false);
            C1386b.m18314b("ServiceConnection", "onServiceConnected:" + componentName);
            if (iBinder != null) {
                this.f6776a.put(iBinder);
            } else {
                C1386b.m18309g("ServiceConnection", "onServiceConnected, but IBinder is null.");
            }
        } catch (Throwable unused) {
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        AbstractC1365a.f6774a.set(false);
        this.f6777b.f6775b = null;
        C1386b.m18309g("ServiceConnection", "onServiceDisconnected:" + componentName);
    }
}
