package com.xiaomi.push;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import io.fabric.sdk.android.services.common.C17612e;
import java.io.IOException;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* renamed from: com.xiaomi.push.gx */
/* loaded from: classes3.dex */
final class C17010gx {

    /* renamed from: com.xiaomi.push.gx$a */
    /* loaded from: classes3.dex */
    static final class C17011a {

        /* renamed from: a */
        private final String f53531a;

        /* renamed from: b */
        private final boolean f53532b;

        C17011a(String str, boolean z) {
            this.f53531a = str;
            this.f53532b = z;
        }

        /* renamed from: a */
        public String m20317a() {
            return this.f53531a;
        }
    }

    /* renamed from: com.xiaomi.push.gx$b */
    /* loaded from: classes5.dex */
    private static final class ServiceConnectionC17012b implements ServiceConnection {

        /* renamed from: a */
        boolean f53533a;

        /* renamed from: b */
        private final LinkedBlockingQueue<IBinder> f53534b;

        private ServiceConnectionC17012b() {
            this.f53533a = false;
            this.f53534b = new LinkedBlockingQueue<>(1);
        }

        /* renamed from: a */
        public IBinder m20316a() {
            if (!this.f53533a) {
                this.f53533a = true;
                return this.f53534b.poll(30000L, TimeUnit.MILLISECONDS);
            }
            throw new IllegalStateException();
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.f53534b.put(iBinder);
            } catch (InterruptedException unused) {
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    /* renamed from: com.xiaomi.push.gx$c */
    /* loaded from: classes5.dex */
    private static final class C17013c implements IInterface {

        /* renamed from: a */
        private IBinder f53535a;

        public C17013c(IBinder iBinder) {
            this.f53535a = iBinder;
        }

        /* renamed from: a */
        public String m20315a() {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken(C17612e.C17615b.f55944a);
                this.f53535a.transact(1, obtain, obtain2, 0);
                obtain2.readException();
                return obtain2.readString();
            } finally {
                obtain2.recycle();
                obtain.recycle();
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this.f53535a;
        }
    }

    /* renamed from: a */
    public static C17011a m20318a(Context context) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            try {
                context.getPackageManager().getPackageInfo("com.android.vending", 0);
                ServiceConnectionC17012b bVar = new ServiceConnectionC17012b();
                Intent intent = new Intent(C17612e.f55937a);
                intent.setPackage(C17612e.f55938b);
                if (context.bindService(intent, bVar, 1)) {
                    try {
                        try {
                            IBinder a = bVar.m20316a();
                            if (a != null) {
                                return new C17011a(new C17013c(a).m20315a(), false);
                            }
                        } catch (Exception e) {
                            throw e;
                        }
                    } finally {
                        context.unbindService(bVar);
                    }
                }
                throw new IOException("Google Play connection failed");
            } catch (Exception e2) {
                throw e2;
            }
        } else {
            throw new IllegalStateException("Cannot be called from the main thread");
        }
    }
}
