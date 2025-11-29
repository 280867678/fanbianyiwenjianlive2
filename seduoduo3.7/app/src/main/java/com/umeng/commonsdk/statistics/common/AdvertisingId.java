package com.umeng.commonsdk.statistics.common;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import java.io.IOException;
import java.util.concurrent.LinkedBlockingQueue;

/* renamed from: com.umeng.commonsdk.statistics.common.a */
/* loaded from: classes2.dex */
public class AdvertisingId {

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AdvertisingId.java */
    /* renamed from: com.umeng.commonsdk.statistics.common.a$a */
    /* loaded from: classes2.dex */
    public static final class C5058a {

        /* renamed from: a */
        public final String f34784a;

        /* renamed from: b */
        public final boolean f34785b;

        public C5058a(String str, boolean z) {
            this.f34784a = str;
            this.f34785b = z;
        }

        /* renamed from: a */
        public final String m6595a() {
            return this.f34784a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AdvertisingId.java */
    /* renamed from: com.umeng.commonsdk.statistics.common.a$b */
    /* loaded from: classes2.dex */
    public static final class ServiceConnectionC5059b implements ServiceConnection {

        /* renamed from: a */
        public boolean f34786a;

        /* renamed from: b */
        public final LinkedBlockingQueue<IBinder> f34787b;

        public ServiceConnectionC5059b() {
            this.f34786a = false;
            this.f34787b = new LinkedBlockingQueue<>(1);
        }

        /* renamed from: a */
        public IBinder m6593a() throws InterruptedException {
            if (!this.f34786a) {
                this.f34786a = true;
                return this.f34787b.take();
            }
            throw new IllegalStateException();
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.f34787b.put(iBinder);
            } catch (InterruptedException unused) {
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AdvertisingId.java */
    /* renamed from: com.umeng.commonsdk.statistics.common.a$c */
    /* loaded from: classes2.dex */
    public static final class C5060c implements IInterface {

        /* renamed from: a */
        public IBinder f34788a;

        public C5060c(IBinder iBinder) {
            this.f34788a = iBinder;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this.f34788a;
        }

        /* renamed from: f */
        public boolean m6592f(boolean z) throws RemoteException {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                boolean z2 = true;
                obtain.writeInt(z ? 1 : 0);
                this.f34788a.transact(2, obtain, obtain2, 0);
                obtain2.readException();
                if (obtain2.readInt() == 0) {
                    z2 = false;
                }
                return z2;
            } finally {
                obtain2.recycle();
                obtain.recycle();
            }
        }

        /* renamed from: t */
        public String m6591t() throws RemoteException {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                this.f34788a.transact(1, obtain, obtain2, 0);
                obtain2.readException();
                return obtain2.readString();
            } finally {
                obtain2.recycle();
                obtain.recycle();
            }
        }
    }

    /* renamed from: a */
    public static String m6597a(Context context) {
        try {
            C5058a b = m6596b(context);
            if (b == null) {
                return null;
            }
            return b.m6595a();
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static C5058a m6596b(Context context) throws Exception {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return null;
        }
        try {
            context.getPackageManager().getPackageInfo("com.android.vending", 0);
            ServiceConnectionC5059b bVar = new ServiceConnectionC5059b();
            Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
            intent.setPackage("com.google.android.gms");
            if (context.bindService(intent, bVar, 1)) {
                try {
                    try {
                        C5060c cVar = new C5060c(bVar.m6593a());
                        return new C5058a(cVar.m6591t(), cVar.m6592f(true));
                    } catch (Exception e) {
                        throw e;
                    }
                } finally {
                    context.unbindService(bVar);
                }
            } else {
                throw new IOException("Google Play connection failed");
            }
        } catch (Exception e2) {
            throw e2;
        }
    }
}
