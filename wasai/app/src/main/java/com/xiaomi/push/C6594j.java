package com.xiaomi.push;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import com.tencent.imsdk.BaseConstants;
import java.io.IOException;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* renamed from: com.xiaomi.push.j */
/* loaded from: classes2.dex */
final class C6594j {

    /* renamed from: com.xiaomi.push.j$a */
    /* loaded from: classes2.dex */
    static final class C6595a {

        /* renamed from: a */
        private final String f25706a;

        /* renamed from: a */
        private final boolean f25707a;

        C6595a(String str, boolean z) {
            this.f25706a = str;
            this.f25707a = z;
        }

        /* renamed from: a */
        public String m988a() {
            return this.f25706a;
        }
    }

    /* renamed from: com.xiaomi.push.j$b */
    /* loaded from: classes2.dex */
    private static final class ServiceConnectionC6596b implements ServiceConnection {

        /* renamed from: a */
        private final LinkedBlockingQueue<IBinder> f25708a;

        /* renamed from: a */
        boolean f25709a;

        private ServiceConnectionC6596b() {
            this.f25709a = false;
            this.f25708a = new LinkedBlockingQueue<>(1);
        }

        /* renamed from: a */
        public IBinder m987a() {
            if (!this.f25709a) {
                this.f25709a = true;
                return this.f25708a.poll(BaseConstants.DEFAULT_MSG_TIMEOUT, TimeUnit.MILLISECONDS);
            }
            throw new IllegalStateException();
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.f25708a.put(iBinder);
            } catch (InterruptedException unused) {
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    /* renamed from: com.xiaomi.push.j$c */
    /* loaded from: classes2.dex */
    private static final class C6597c implements IInterface {

        /* renamed from: a */
        private IBinder f25710a;

        public C6597c(IBinder iBinder) {
            this.f25710a = iBinder;
        }

        /* renamed from: a */
        public String m986a() {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                this.f25710a.transact(1, obtain, obtain2, 0);
                obtain2.readException();
                return obtain2.readString();
            } finally {
                obtain2.recycle();
                obtain.recycle();
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this.f25710a;
        }
    }

    /* renamed from: a */
    public static C6595a m989a(Context context) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            try {
                context.getPackageManager().getPackageInfo("com.android.vending", 0);
                ServiceConnectionC6596b bVar = new ServiceConnectionC6596b();
                Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
                intent.setPackage("com.google.android.gms");
                if (context.bindService(intent, bVar, 1)) {
                    try {
                        try {
                            IBinder a = bVar.m987a();
                            if (a != null) {
                                return new C6595a(new C6597c(a).m986a(), false);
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
