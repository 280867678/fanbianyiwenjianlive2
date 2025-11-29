package cn.jiguang.p077aj;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import cn.jiguang.p085ar.C0972a;
import java.util.concurrent.LinkedBlockingQueue;

/* renamed from: cn.jiguang.aj.b */
/* loaded from: classes.dex */
public class ServiceConnectionC0929b implements ServiceConnection {

    /* renamed from: a */
    public final LinkedBlockingQueue<IBinder> f5243a = new LinkedBlockingQueue<>(1);

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            this.f5243a.put(iBinder);
        } catch (Throwable th) {
            C0972a.m20675e("OppoSericeConnection", "service connect error: " + th.getMessage());
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
    }
}
