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
public class C6434ad implements AbstractC6576z {

    /* renamed from: a */
    private static final String f23929a = "com.uodis.opendevice.aidl.OpenDeviceIdentifierService";

    /* renamed from: b */
    private static final int f23930b = 1;

    /* renamed from: c */
    private static final int f23931c = 2;

    /* renamed from: com.umeng.analytics.pro.ad$a */
    /* loaded from: classes.dex */
    private static final class ServiceConnectionC6436a implements ServiceConnection {

        /* renamed from: a */
        boolean f23932a;

        /* renamed from: b */
        private final LinkedBlockingQueue<IBinder> f23933b;

        private ServiceConnectionC6436a() {
            this.f23932a = false;
            this.f23933b = new LinkedBlockingQueue<>();
        }

        /* renamed from: a */
        public IBinder mo23515a() {
            if (!this.f23932a) {
                this.f23932a = true;
                return this.f23933b.poll(5L, TimeUnit.SECONDS);
            }
            throw new IllegalStateException();
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.f23933b.put(iBinder);
            } catch (InterruptedException unused) {
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    /* renamed from: com.umeng.analytics.pro.ad$b */
    /* loaded from: classes.dex */
    private static final class C6437b implements IInterface {

        /* renamed from: a */
        private IBinder f23934a;

        public C6437b(IBinder iBinder) {
            this.f23934a = iBinder;
        }

        /* renamed from: a */
        public String mo23518a() {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken(C6434ad.f23929a);
                this.f23934a.transact(1, obtain, obtain2, 0);
                obtain2.readException();
                return obtain2.readString();
            } finally {
                obtain2.recycle();
                obtain.recycle();
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this.f23934a;
        }

        /* renamed from: b */
        public boolean mo23520b() {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken(C6434ad.f23929a);
                boolean z = false;
                this.f23934a.transact(2, obtain, obtain2, 0);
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

    @Override // com.umeng.analytics.pro.AbstractC6576z
    /* renamed from: a */
    public String mo23512a(Context context) {
        ServiceConnectionC6436a serviceConnectionC6436a = new ServiceConnectionC6436a();
        Intent intent = new Intent("com.uodis.opendevice.OPENIDS_SERVICE");
        intent.setPackage("com.huawei.hwid");
        if (context.bindService(intent, serviceConnectionC6436a, 1)) {
            try {
                return new C6437b(serviceConnectionC6436a.mo23515a()).mo23518a();
            } catch (Exception unused) {
            } finally {
                context.unbindService(serviceConnectionC6436a);
            }
        }
        return null;
    }
}
