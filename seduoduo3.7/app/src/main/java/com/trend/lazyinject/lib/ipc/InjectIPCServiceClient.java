package com.trend.lazyinject.lib.ipc;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import java.io.Serializable;
import java.util.concurrent.LinkedBlockingQueue;

/* loaded from: classes2.dex */
public class InjectIPCServiceClient implements LazyInjectIPC {

    /* renamed from: a */
    public Class<? extends IPCService> f33986a;

    /* renamed from: b */
    public Context f33987b;

    /* renamed from: c */
    public volatile IBinder f33988c;

    /* renamed from: com.trend.lazyinject.lib.ipc.InjectIPCServiceClient$1 */
    /* loaded from: classes2.dex */
    public class RunnableC49371 implements Runnable {
        public final /* synthetic */ InjectIPCServiceClient this$0;

        @Override // java.lang.Runnable
        public void run() {
            this.this$0.m7414a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.trend.lazyinject.lib.ipc.LazyInjectIPC
    /* renamed from: b */
    public Serializable mo7411b(Class cls, String str, Object[] objArr) {
        IBinder a = m7414a();
        if (a == null) {
            return null;
        }
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        Bundle bundle = new Bundle();
        bundle.putSerializable("CTYPE", cls);
        bundle.putString("PKEY", str);
        bundle.putSerializable("ARGS", objArr);
        obtain.writeBundle(bundle);
        try {
            a.transact(2, obtain, obtain2, 0);
            return obtain2.readSerializable();
        } catch (RemoteException unused) {
            return null;
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.trend.lazyinject.lib.ipc.LazyInjectIPC
    /* renamed from: a */
    public Serializable mo7412a(Class cls, String str, Object[] objArr) {
        IBinder a = m7414a();
        if (a == null) {
            return null;
        }
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        Bundle bundle = new Bundle();
        bundle.putSerializable("CTYPE", cls);
        bundle.putString("PKEY", str);
        bundle.putSerializable("ARGS", objArr);
        obtain.writeBundle(bundle);
        try {
            a.transact(1, obtain, obtain2, 0);
            return obtain2.readSerializable();
        } catch (RemoteException unused) {
            return null;
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }

    /* renamed from: a */
    public final IBinder m7414a() {
        if (this.f33988c != null && this.f33988c.isBinderAlive()) {
            return this.f33988c;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return null;
        }
        synchronized (this) {
            if (this.f33988c == null || !this.f33988c.isBinderAlive()) {
                final LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue(1);
                this.f33987b.bindService(new Intent(this.f33987b, this.f33986a), new ServiceConnection() { // from class: com.trend.lazyinject.lib.ipc.InjectIPCServiceClient.2
                    @Override // android.content.ServiceConnection
                    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                        InjectIPCServiceClient.this.f33988c = iBinder;
                        try {
                            linkedBlockingQueue.put(1);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }

                    @Override // android.content.ServiceConnection
                    public void onServiceDisconnected(ComponentName componentName) {
                    }
                }, 1);
                try {
                    linkedBlockingQueue.take();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                if (this.f33988c == null || !this.f33988c.isBinderAlive()) {
                    return null;
                }
                return this.f33988c;
            }
            return this.f33988c;
        }
    }
}
