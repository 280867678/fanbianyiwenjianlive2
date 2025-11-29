package com.google.android.gms.common;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.a0;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

@KeepForSdk
/* loaded from: classes.dex */
public class b implements ServiceConnection {
    private boolean o0 = false;
    private final BlockingQueue<IBinder> p0 = new LinkedBlockingQueue();

    @KeepForSdk
    public IBinder a(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        a0.c("BlockingServiceConnection.getServiceWithTimeout() called on main thread");
        if (!this.o0) {
            this.o0 = true;
            IBinder poll = this.p0.poll(j, timeUnit);
            if (poll != null) {
                return poll;
            }
            throw new TimeoutException("Timed out waiting for the service connection");
        }
        throw new IllegalStateException("Cannot call get on this connection more than once");
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.p0.add(iBinder);
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
    }

    @KeepForSdk
    public IBinder a() throws InterruptedException {
        a0.c("BlockingServiceConnection.getService() called on main thread");
        if (!this.o0) {
            this.o0 = true;
            return this.p0.take();
        }
        throw new IllegalStateException("Cannot call get on this connection more than once");
    }
}
