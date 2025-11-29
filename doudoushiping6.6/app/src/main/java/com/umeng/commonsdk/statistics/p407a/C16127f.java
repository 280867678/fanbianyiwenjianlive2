package com.umeng.commonsdk.statistics.p407a;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import io.fabric.sdk.android.services.common.C17612e;
import java.io.IOException;
import java.util.concurrent.LinkedBlockingQueue;

/* renamed from: com.umeng.commonsdk.statistics.a.f */
/* loaded from: classes3.dex */
public class C16127f {

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.commonsdk.statistics.a.f$a */
    /* loaded from: classes3.dex */
    public static final class C16129a {

        /* renamed from: a */
        private final String f50171a;

        /* renamed from: b */
        private final boolean f50172b;

        C16129a(String str, boolean z) {
            this.f50171a = str;
            this.f50172b = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public String m23932b() {
            return this.f50171a;
        }

        /* renamed from: a */
        public boolean m23934a() {
            return this.f50172b;
        }
    }

    /* renamed from: a */
    public static String m23936a(Context context) {
        try {
            C16129a b = m23935b(context);
            if (b == null) {
                return null;
            }
            return b.m23932b();
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    private static C16129a m23935b(Context context) throws Exception {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return null;
        }
        try {
            context.getPackageManager().getPackageInfo("com.android.vending", 0);
            ServiceConnectionC16130b bVar = new ServiceConnectionC16130b();
            Intent intent = new Intent(C17612e.f55937a);
            intent.setPackage(C17612e.f55938b);
            if (context.bindService(intent, bVar, 1)) {
                try {
                    try {
                        C16131c cVar = new C16131c(bVar.m23931a());
                        return new C16129a(cVar.m23930a(), cVar.m23929a(true));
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

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.commonsdk.statistics.a.f$b */
    /* loaded from: classes3.dex */
    public static final class ServiceConnectionC16130b implements ServiceConnection {

        /* renamed from: a */
        boolean f50173a;

        /* renamed from: b */
        private final LinkedBlockingQueue<IBinder> f50174b;

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }

        private ServiceConnectionC16130b() {
            this.f50173a = false;
            this.f50174b = new LinkedBlockingQueue<>(1);
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.f50174b.put(iBinder);
            } catch (InterruptedException unused) {
            }
        }

        /* renamed from: a */
        public IBinder m23931a() throws InterruptedException {
            if (!this.f50173a) {
                this.f50173a = true;
                return this.f50174b.take();
            }
            throw new IllegalStateException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.commonsdk.statistics.a.f$c */
    /* loaded from: classes3.dex */
    public static final class C16131c implements IInterface {

        /* renamed from: a */
        private IBinder f50175a;

        public C16131c(IBinder iBinder) {
            this.f50175a = iBinder;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this.f50175a;
        }

        /* renamed from: a */
        public String m23930a() throws RemoteException {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken(C17612e.C17615b.f55944a);
                this.f50175a.transact(1, obtain, obtain2, 0);
                obtain2.readException();
                return obtain2.readString();
            } finally {
                obtain2.recycle();
                obtain.recycle();
            }
        }

        /* renamed from: a */
        public boolean m23929a(boolean z) throws RemoteException {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken(C17612e.C17615b.f55944a);
                boolean z2 = true;
                obtain.writeInt(z ? 1 : 0);
                this.f50175a.transact(2, obtain, obtain2, 0);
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
