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
public class C6724a {

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.commonsdk.statistics.common.a$a */
    /* loaded from: classes.dex */
    public static final class C6726a {

        /* renamed from: a */
        private final String f27989a;

        /* renamed from: b */
        private final boolean f27990b;

        C6726a(String str, boolean z) {
            this.f27989a = str;
            this.f27990b = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public String m3105b() {
            return this.f27989a;
        }

        /* renamed from: a */
        public boolean m3107a() {
            return this.f27990b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.commonsdk.statistics.common.a$b */
    /* loaded from: classes.dex */
    public static final class ServiceConnectionC6727b implements ServiceConnection {

        /* renamed from: a */
        boolean f27991a;

        /* renamed from: b */
        private final LinkedBlockingQueue<IBinder> f27992b;

        private ServiceConnectionC6727b() {
            this.f27991a = false;
            this.f27992b = new LinkedBlockingQueue<>(1);
        }

        /* renamed from: a */
        public IBinder m3104a() {
            if (!this.f27991a) {
                this.f27991a = true;
                return this.f27992b.take();
            }
            throw new IllegalStateException();
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.f27992b.put(iBinder);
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
    public static final class C6728c implements IInterface {

        /* renamed from: a */
        private IBinder f27993a;

        public C6728c(IBinder iBinder) {
            this.f27993a = iBinder;
        }

        /* renamed from: a */
        public String m3103a() {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                this.f27993a.transact(1, obtain, obtain2, 0);
                obtain2.readException();
                return obtain2.readString();
            } finally {
                obtain2.recycle();
                obtain.recycle();
            }
        }

        /* renamed from: a */
        public boolean m3102a(boolean z) {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                boolean z2 = true;
                obtain.writeInt(z ? 1 : 0);
                this.f27993a.transact(2, obtain, obtain2, 0);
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
            return this.f27993a;
        }
    }

    /* renamed from: a */
    public static String m3110a(Context context) {
        try {
            C6726a m3108c = m3108c(context);
            if (m3108c != null && !m3108c.m3107a()) {
                return m3108c.m3105b();
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* renamed from: b */
    public static String m3109b(Context context) {
        try {
            C6726a m3108c = m3108c(context);
            if (m3108c != null) {
                return m3108c.m3105b();
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: c */
    private static C6726a m3108c(Context context) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return null;
        }
        try {
            context.getPackageManager().getPackageInfo("com.android.vending", 0);
            ServiceConnectionC6727b serviceConnectionC6727b = new ServiceConnectionC6727b();
            Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
            intent.setPackage("com.google.android.gms");
            if (!context.bindService(intent, serviceConnectionC6727b, 1)) {
                throw new IOException("Google Play connection failed");
            }
            try {
                try {
                    C6728c c6728c = new C6728c(serviceConnectionC6727b.m3104a());
                    boolean m3102a = c6728c.m3102a(true);
                    String str = "";
                    if (!m3102a) {
                        str = c6728c.m3103a();
                    }
                    return new C6726a(str, m3102a);
                } catch (Exception e) {
                    throw e;
                }
            } finally {
                context.unbindService(serviceConnectionC6727b);
            }
        } catch (Exception e2) {
            throw e2;
        }
    }
}
