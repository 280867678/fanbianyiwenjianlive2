package tencent.p090c7;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* renamed from: tencent.c7.a */
/* loaded from: classes.dex */
public class ServiceConnectionC1253a implements ServiceConnection {

    /* renamed from: a */
    public boolean f6588a = false;

    /* renamed from: b */
    public final BlockingQueue<IBinder> f6589b = new LinkedBlockingQueue();

    /* renamed from: a */
    public IBinder m9503a(long j, TimeUnit timeUnit) {
        C5817h0.m2433o("BlockingServiceConnection.getServiceWithTimeout() called on main thread");
        if (!this.f6588a) {
            this.f6588a = true;
            IBinder poll = this.f6589b.poll(j, timeUnit);
            if (poll != null) {
                return poll;
            }
            throw new TimeoutException("Timed out waiting for the service connection");
        }
        throw new IllegalStateException("Cannot call get on this connection more than once");
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f6589b.add(iBinder);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
    }
}
