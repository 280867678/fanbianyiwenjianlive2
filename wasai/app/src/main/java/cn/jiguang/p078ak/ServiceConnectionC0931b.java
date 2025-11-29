package cn.jiguang.p078ak;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import cn.jiguang.p085ar.C0972a;
import java.util.concurrent.LinkedBlockingQueue;

/* renamed from: cn.jiguang.ak.b */
/* loaded from: classes.dex */
public class ServiceConnectionC0931b implements ServiceConnection {

    /* renamed from: a */
    public final LinkedBlockingQueue<IBinder> f5246a = new LinkedBlockingQueue<>(1);

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            this.f5246a.put(iBinder);
        } catch (Throwable th) {
            C0972a.m20675e("SumsungSericeConnection", "service connect error: " + th.getMessage());
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
    }
}
