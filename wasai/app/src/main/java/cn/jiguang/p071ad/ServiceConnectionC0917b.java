package cn.jiguang.p071ad;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import cn.jiguang.p085ar.C0972a;
import java.util.concurrent.LinkedBlockingQueue;

/* renamed from: cn.jiguang.ad.b */
/* loaded from: classes.dex */
public class ServiceConnectionC0917b implements ServiceConnection {

    /* renamed from: a */
    public boolean f5211a;

    /* renamed from: b */
    public final LinkedBlockingQueue<IBinder> f5212b = new LinkedBlockingQueue<>(1);

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            this.f5212b.put(iBinder);
        } catch (Throwable th) {
            C0972a.m20675e("GoogleSericeConnection", "service is connect e: " + th.getMessage());
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
    }
}
