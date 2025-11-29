package com.google.android.gms.common;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.C2793aa;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

@KeepForSdk
/* renamed from: com.google.android.gms.common.b */
/* loaded from: classes.dex */
public class ServiceConnectionC2746b implements ServiceConnection {

    /* renamed from: a */
    private boolean f19264a = false;

    /* renamed from: b */
    private final BlockingQueue<IBinder> f19265b = new LinkedBlockingQueue();

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f19265b.add(iBinder);
    }

    @KeepForSdk
    /* renamed from: a */
    public IBinder m19312a(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        C2793aa.m19039c("BlockingServiceConnection.getServiceWithTimeout() called on main thread");
        if (!this.f19264a) {
            this.f19264a = true;
            IBinder poll = this.f19265b.poll(j, timeUnit);
            if (poll != null) {
                return poll;
            }
            throw new TimeoutException("Timed out waiting for the service connection");
        }
        throw new IllegalStateException("Cannot call get on this connection more than once");
    }

    @KeepForSdk
    /* renamed from: a */
    public IBinder m19313a() throws InterruptedException {
        C2793aa.m19039c("BlockingServiceConnection.getService() called on main thread");
        if (!this.f19264a) {
            this.f19264a = true;
            return this.f19265b.take();
        }
        throw new IllegalStateException("Cannot call get on this connection more than once");
    }
}
