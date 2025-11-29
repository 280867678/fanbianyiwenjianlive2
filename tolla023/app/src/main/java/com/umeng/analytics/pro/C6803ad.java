package com.umeng.analytics.pro;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.umeng.analytics.pro.ad */
/* loaded from: classes2.dex */
public class C6803ad implements AbstractC6945z {

    /* renamed from: a */
    private static final String f26848a = "com.uodis.opendevice.aidl.OpenDeviceIdentifierService";

    /* renamed from: b */
    private static final int f26849b = 1;

    /* renamed from: c */
    private static final int f26850c = 2;

    /* renamed from: com.umeng.analytics.pro.ad$a */
    /* loaded from: classes2.dex */
    private static final class ServiceConnectionC6805a implements ServiceConnection {

        /* renamed from: a */
        boolean f26851a;

        /* renamed from: b */
        private final LinkedBlockingQueue<IBinder> f26852b;

        private ServiceConnectionC6805a() {
            this.f26851a = false;
            this.f26852b = new LinkedBlockingQueue<>();
        }

        /* renamed from: a */
        public IBinder m4131a() {
            if (!this.f26851a) {
                this.f26851a = true;
                return this.f26852b.poll(5L, TimeUnit.SECONDS);
            }
            throw new IllegalStateException();
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.f26852b.put(iBinder);
            } catch (InterruptedException unused) {
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    /* renamed from: com.umeng.analytics.pro.ad$b */
    /* loaded from: classes2.dex */
    private static final class C6806b implements IInterface {

        /* renamed from: a */
        private IBinder f26853a;

        public C6806b(IBinder iBinder) {
            this.f26853a = iBinder;
        }

        /* renamed from: a */
        public String m4130a() {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken(C6803ad.f26848a);
                this.f26853a.transact(1, obtain, obtain2, 0);
                obtain2.readException();
                return obtain2.readString();
            } finally {
                obtain2.recycle();
                obtain.recycle();
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this.f26853a;
        }

        /* renamed from: b */
        public boolean m4129b() {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken(C6803ad.f26848a);
                boolean z = false;
                this.f26853a.transact(2, obtain, obtain2, 0);
                obtain2.readException();
                if (obtain2.readInt() != 0) {
                    z = true;
                }
                return z;
            } finally {
                obtain2.recycle();
                obtain.recycle();
            }
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6945z
    /* renamed from: a */
    public String mo3596a(Context context) {
        ServiceConnectionC6805a serviceConnectionC6805a = new ServiceConnectionC6805a();
        Intent intent = new Intent("com.uodis.opendevice.OPENIDS_SERVICE");
        intent.setPackage("com.huawei.hwid");
        if (context.bindService(intent, serviceConnectionC6805a, 1)) {
            try {
                return new C6806b(serviceConnectionC6805a.m4131a()).m4130a();
            } catch (Exception unused) {
            } finally {
                context.unbindService(serviceConnectionC6805a);
            }
        }
        return null;
    }
}
