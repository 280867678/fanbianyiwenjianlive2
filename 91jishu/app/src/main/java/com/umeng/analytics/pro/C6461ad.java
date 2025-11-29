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
/* loaded from: classes.dex */
public class C6461ad implements AbstractC6603z {

    /* renamed from: a */
    private static final String f26090a = "com.uodis.opendevice.aidl.OpenDeviceIdentifierService";

    /* renamed from: b */
    private static final int f26091b = 1;

    /* renamed from: c */
    private static final int f26092c = 2;

    /* renamed from: com.umeng.analytics.pro.ad$a */
    /* loaded from: classes.dex */
    private static final class ServiceConnectionC6463a implements ServiceConnection {

        /* renamed from: a */
        boolean f26093a;

        /* renamed from: b */
        private final LinkedBlockingQueue<IBinder> f26094b;

        private ServiceConnectionC6463a() {
            this.f26093a = false;
            this.f26094b = new LinkedBlockingQueue<>();
        }

        /* renamed from: a */
        public IBinder m4002a() {
            if (!this.f26093a) {
                this.f26093a = true;
                return this.f26094b.poll(5L, TimeUnit.SECONDS);
            }
            throw new IllegalStateException();
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.f26094b.put(iBinder);
            } catch (InterruptedException unused) {
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    /* renamed from: com.umeng.analytics.pro.ad$b */
    /* loaded from: classes.dex */
    private static final class C6464b implements IInterface {

        /* renamed from: a */
        private IBinder f26095a;

        public C6464b(IBinder iBinder) {
            this.f26095a = iBinder;
        }

        /* renamed from: a */
        public String m4001a() {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken(C6461ad.f26090a);
                this.f26095a.transact(1, obtain, obtain2, 0);
                obtain2.readException();
                return obtain2.readString();
            } finally {
                obtain2.recycle();
                obtain.recycle();
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this.f26095a;
        }

        /* renamed from: b */
        public boolean m4000b() {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken(C6461ad.f26090a);
                boolean z = false;
                this.f26095a.transact(2, obtain, obtain2, 0);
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

    @Override // com.umeng.analytics.pro.AbstractC6603z
    /* renamed from: a */
    public String mo3467a(Context context) {
        ServiceConnectionC6463a serviceConnectionC6463a = new ServiceConnectionC6463a();
        Intent intent = new Intent("com.uodis.opendevice.OPENIDS_SERVICE");
        intent.setPackage("com.huawei.hwid");
        if (context.bindService(intent, serviceConnectionC6463a, 1)) {
            try {
                return new C6464b(serviceConnectionC6463a.m4002a()).m4001a();
            } catch (Exception unused) {
            } finally {
                context.unbindService(serviceConnectionC6463a);
            }
        }
        return null;
    }
}
