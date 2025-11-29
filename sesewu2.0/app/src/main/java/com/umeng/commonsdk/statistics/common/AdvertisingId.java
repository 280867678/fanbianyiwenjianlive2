package com.umeng.commonsdk.statistics.common;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import java.io.IOException;
import java.util.concurrent.LinkedBlockingQueue;

/* renamed from: com.umeng.commonsdk.statistics.common.a */
/* loaded from: classes.dex */
public class AdvertisingId {

    /* compiled from: AdvertisingId.java */
    /* renamed from: com.umeng.commonsdk.statistics.common.a$a */
    /* loaded from: classes.dex */
    public static final class C0723a {

        /* renamed from: a */
        private final String f4600a;

        /* renamed from: b */
        private final boolean f4601b;

        public C0723a(String str, boolean z) {
            this.f4600a = str;
            this.f4601b = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public String m10306b() {
            return this.f4600a;
        }

        /* renamed from: a */
        public boolean m10308a() {
            return this.f4601b;
        }
    }

    /* compiled from: AdvertisingId.java */
    /* renamed from: com.umeng.commonsdk.statistics.common.a$b */
    /* loaded from: classes.dex */
    public static final class ServiceConnectionC0724b implements ServiceConnection {

        /* renamed from: a */
        public boolean f4602a;

        /* renamed from: b */
        private final LinkedBlockingQueue<IBinder> f4603b;

        private ServiceConnectionC0724b() {
            this.f4602a = false;
            this.f4603b = new LinkedBlockingQueue<>(1);
        }

        /* renamed from: a */
        public IBinder m10305a() {
            if (!this.f4602a) {
                this.f4602a = true;
                return this.f4603b.take();
            }
            throw new IllegalStateException();
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.f4603b.put(iBinder);
            } catch (InterruptedException unused) {
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    /* renamed from: a */
    public static String m10310a(Context context) {
        try {
            C0723a b = m10309b(context);
            if (b == null) {
                return null;
            }
            return b.m10306b();
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    private static C0723a m10309b(Context context) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return null;
        }
        try {
            context.getPackageManager().getPackageInfo("com.android.vending", 0);
            ServiceConnectionC0724b bVar = new ServiceConnectionC0724b();
            Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
            intent.setPackage("com.google.android.gms");
            if (context.bindService(intent, bVar, 1)) {
                try {
                    try {
                        C0725c cVar = new C0725c(bVar.m10305a());
                        return new C0723a(cVar.m10304a(), cVar.m10303a(true));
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

    /* compiled from: AdvertisingId.java */
    /* renamed from: com.umeng.commonsdk.statistics.common.a$c */
    /* loaded from: classes.dex */
    public static final class C0725c implements IInterface {

        /* renamed from: a */
        private IBinder f4604a;

        public C0725c(IBinder iBinder) {
            this.f4604a = iBinder;
        }

        /* renamed from: a */
        public String m10304a() {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                this.f4604a.transact(1, obtain, obtain2, 0);
                obtain2.readException();
                return obtain2.readString();
            } finally {
                obtain2.recycle();
                obtain.recycle();
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this.f4604a;
        }

        /* renamed from: a */
        public boolean m10303a(boolean z) {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                boolean z2 = true;
                obtain.writeInt(z ? 1 : 0);
                this.f4604a.transact(2, obtain, obtain2, 0);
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
    }
}
