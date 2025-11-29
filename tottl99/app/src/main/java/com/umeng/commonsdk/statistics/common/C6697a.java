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
public class C6697a {

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.commonsdk.statistics.common.a$a */
    /* loaded from: classes.dex */
    public static final class C6699a {

        /* renamed from: a */
        private final String f25140a;

        /* renamed from: b */
        private final boolean f25141b;

        C6699a(String str, boolean z) {
            this.f25140a = str;
            this.f25141b = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public String m29160b() {
            return this.f25140a;
        }

        /* renamed from: a */
        public boolean mo24000a() {
            return this.f25141b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.commonsdk.statistics.common.a$b */
    /* loaded from: classes.dex */
    public static final class ServiceConnectionC6700b implements ServiceConnection {

        /* renamed from: a */
        boolean f25142a;

        /* renamed from: b */
        private final LinkedBlockingQueue<IBinder> f25143b;

        private ServiceConnectionC6700b() {
            this.f25142a = false;
            this.f25143b = new LinkedBlockingQueue<>(1);
        }

        /* renamed from: a */
        public IBinder mo24001a() {
            if (!this.f25142a) {
                this.f25142a = true;
                return this.f25143b.take();
            }
            throw new IllegalStateException();
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.f25143b.put(iBinder);
            } catch (InterruptedException unused) {
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.commonsdk.statistics.common.a$c */
    /* loaded from: classes.dex */
    public static final class C6701c implements IInterface {

        /* renamed from: a */
        private IBinder f25144a;

        public C6701c(IBinder iBinder) {
            this.f25144a = iBinder;
        }

        /* renamed from: a */
        public String mo24004a() {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                this.f25144a.transact(1, obtain, obtain2, 0);
                obtain2.readException();
                return obtain2.readString();
            } finally {
                obtain2.recycle();
                obtain.recycle();
            }
        }

        /* renamed from: a */
        public boolean mo24005a(boolean z) {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                boolean z2 = true;
                obtain.writeInt(z ? 1 : 0);
                this.f25144a.transact(2, obtain, obtain2, 0);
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

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this.f25144a;
        }
    }

    /* renamed from: a */
    public static String m29156a(Context context) {
        try {
            C6699a m29158c = m29158c(context);
            if (m29158c != null && !m29158c.mo24000a()) {
                return m29158c.m29160b();
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* renamed from: b */
    public static String m29157b(Context context) {
        try {
            C6699a m29158c = m29158c(context);
            if (m29158c != null) {
                return m29158c.m29160b();
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: c */
    private static C6699a m29158c(Context context) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return null;
        }
        try {
            context.getPackageManager().getPackageInfo("com.android.vending", 0);
            ServiceConnectionC6700b serviceConnectionC6700b = new ServiceConnectionC6700b();
            Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
            intent.setPackage("com.google.android.gms");
            if (!context.bindService(intent, serviceConnectionC6700b, 1)) {
                throw new IOException("Google Play connection failed");
            }
            try {
                try {
                    C6701c c6701c = new C6701c(serviceConnectionC6700b.mo24001a());
                    boolean mo24005a = c6701c.mo24005a(true);
                    String str = "";
                    if (!mo24005a) {
                        str = c6701c.mo24004a();
                    }
                    return new C6699a(str, mo24005a);
                } catch (Exception e) {
                    throw e;
                }
            } finally {
                context.unbindService(serviceConnectionC6700b);
            }
        } catch (Exception e2) {
            throw e2;
        }
    }
}
