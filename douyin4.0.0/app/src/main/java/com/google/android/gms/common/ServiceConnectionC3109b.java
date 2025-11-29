package com.google.android.gms.common;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.C3156aa;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

@KeepForSdk
/* renamed from: com.google.android.gms.common.b */
/* loaded from: classes.dex */
public class ServiceConnectionC3109b implements ServiceConnection {

    /* renamed from: a */
    private boolean f21290a = false;

    /* renamed from: b */
    private final BlockingQueue<IBinder> f21291b = new LinkedBlockingQueue();

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f21291b.add(iBinder);
    }

    @KeepForSdk
    /* renamed from: a */
    public IBinder m21897a(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        C3156aa.m21624c("BlockingServiceConnection.getServiceWithTimeout() called on main thread");
        if (!this.f21290a) {
            this.f21290a = true;
            IBinder poll = this.f21291b.poll(j, timeUnit);
            if (poll != null) {
                return poll;
            }
            throw new TimeoutException("Timed out waiting for the service connection");
        }
        throw new IllegalStateException("Cannot call get on this connection more than once");
    }

    @KeepForSdk
    /* renamed from: a */
    public IBinder m21898a() throws InterruptedException {
        C3156aa.m21624c("BlockingServiceConnection.getService() called on main thread");
        if (!this.f21290a) {
            this.f21290a = true;
            return this.f21291b.take();
        }
        throw new IllegalStateException("Cannot call get on this connection more than once");
    }
}
