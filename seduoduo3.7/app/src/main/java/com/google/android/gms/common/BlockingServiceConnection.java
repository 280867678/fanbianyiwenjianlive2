package com.google.android.gms.common;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

@KeepForSdk
/* loaded from: classes.dex */
public class BlockingServiceConnection implements ServiceConnection {

    /* renamed from: a */
    public boolean f19871a = false;

    /* renamed from: b */
    public final BlockingQueue<IBinder> f19872b = new LinkedBlockingQueue();

    @KeepForSdk
    /* renamed from: a */
    public IBinder m24993a(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        Preconditions.m24848c("BlockingServiceConnection.getServiceWithTimeout() called on main thread");
        if (!this.f19871a) {
            this.f19871a = true;
            IBinder poll = this.f19872b.poll(j, timeUnit);
            if (poll != null) {
                return poll;
            }
            throw new TimeoutException("Timed out waiting for the service connection");
        }
        throw new IllegalStateException("Cannot call get on this connection more than once");
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f19872b.add(iBinder);
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
    }
}
