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
/* loaded from: classes2.dex */
public class C7066a {

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.commonsdk.statistics.common.a$a */
    /* loaded from: classes2.dex */
    public static final class C7068a {

        /* renamed from: a */
        private final String f28747a;

        /* renamed from: b */
        private final boolean f28748b;

        C7068a(String str, boolean z) {
            this.f28747a = str;
            this.f28748b = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public String m3234b() {
            return this.f28747a;
        }

        /* renamed from: a */
        public boolean m3236a() {
            return this.f28748b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.commonsdk.statistics.common.a$b */
    /* loaded from: classes2.dex */
    public static final class ServiceConnectionC7069b implements ServiceConnection {

        /* renamed from: a */
        boolean f28749a;

        /* renamed from: b */
        private final LinkedBlockingQueue<IBinder> f28750b;

        private ServiceConnectionC7069b() {
            this.f28749a = false;
            this.f28750b = new LinkedBlockingQueue<>(1);
        }

        /* renamed from: a */
        public IBinder m3233a() {
            if (!this.f28749a) {
                this.f28749a = true;
                return this.f28750b.take();
            }
            throw new IllegalStateException();
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.f28750b.put(iBinder);
            } catch (InterruptedException unused) {
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.commonsdk.statistics.common.a$c */
    /* loaded from: classes2.dex */
    public static final class C7070c implements IInterface {

        /* renamed from: a */
        private IBinder f28751a;

        public C7070c(IBinder iBinder) {
            this.f28751a = iBinder;
        }

        /* renamed from: a */
        public String m3232a() {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                this.f28751a.transact(1, obtain, obtain2, 0);
                obtain2.readException();
                return obtain2.readString();
            } finally {
                obtain2.recycle();
                obtain.recycle();
            }
        }

        /* renamed from: a */
        public boolean m3231a(boolean z) {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                boolean z2 = true;
                obtain.writeInt(z ? 1 : 0);
                this.f28751a.transact(2, obtain, obtain2, 0);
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
            return this.f28751a;
        }
    }

    /* renamed from: a */
    public static String m3239a(Context context) {
        try {
            C7068a m3237c = m3237c(context);
            if (m3237c != null && !m3237c.m3236a()) {
                return m3237c.m3234b();
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* renamed from: b */
    public static String m3238b(Context context) {
        try {
            C7068a m3237c = m3237c(context);
            if (m3237c != null) {
                return m3237c.m3234b();
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: c */
    private static C7068a m3237c(Context context) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return null;
        }
        try {
            context.getPackageManager().getPackageInfo("com.android.vending", 0);
            ServiceConnectionC7069b serviceConnectionC7069b = new ServiceConnectionC7069b();
            Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
            intent.setPackage("com.google.android.gms");
            if (!context.bindService(intent, serviceConnectionC7069b, 1)) {
                throw new IOException("Google Play connection failed");
            }
            try {
                try {
                    C7070c c7070c = new C7070c(serviceConnectionC7069b.m3233a());
                    boolean m3231a = c7070c.m3231a(true);
                    String str = "";
                    if (!m3231a) {
                        str = c7070c.m3232a();
                    }
                    return new C7068a(str, m3231a);
                } catch (Exception e) {
                    throw e;
                }
            } finally {
                context.unbindService(serviceConnectionC7069b);
            }
        } catch (Exception e2) {
            throw e2;
        }
    }
}
