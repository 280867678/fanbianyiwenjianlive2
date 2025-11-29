package io.fabric.sdk.android.services.common;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import io.fabric.sdk.android.C17558d;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: io.fabric.sdk.android.services.common.e */
/* loaded from: classes.dex */
public class C17612e implements AbstractC17616f {

    /* renamed from: a */
    public static final String f55937a = "com.google.android.gms.ads.identifier.service.START";

    /* renamed from: b */
    public static final String f55938b = "com.google.android.gms";

    /* renamed from: c */
    private static final String f55939c = "com.android.vending";

    /* renamed from: d */
    private final Context f55940d;

    public C17612e(Context context) {
        this.f55940d = context.getApplicationContext();
    }

    @Override // io.fabric.sdk.android.services.common.AbstractC17616f
    /* renamed from: a */
    public C17608b mo17819a() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            C17558d.m18063i().mo18001a(C17558d.f55732a, "AdvertisingInfoServiceStrategy cannot be called on the main thread");
            return null;
        }
        try {
            this.f55940d.getPackageManager().getPackageInfo(f55939c, 0);
            ServiceConnectionC17614a aVar = new ServiceConnectionC17614a();
            Intent intent = new Intent(f55937a);
            intent.setPackage(f55938b);
            try {
                if (this.f55940d.bindService(intent, aVar, 1)) {
                    try {
                        C17615b bVar = new C17615b(aVar.m17822a());
                        C17608b bVar2 = new C17608b(bVar.m17821a(), bVar.m17820b());
                        this.f55940d.unbindService(aVar);
                        return bVar2;
                    } catch (Exception e) {
                        C17558d.m18063i().mo17994d(C17558d.f55732a, "Exception in binding to Google Play Service to capture AdvertisingId", e);
                        this.f55940d.unbindService(aVar);
                    }
                } else {
                    C17558d.m18063i().mo18001a(C17558d.f55732a, "Could not bind to Google Play Service to capture AdvertisingId");
                }
            } catch (Throwable th) {
                C17558d.m18063i().mo18000a(C17558d.f55732a, "Could not bind to Google Play Service to capture AdvertisingId", th);
            }
            return null;
        } catch (PackageManager.NameNotFoundException unused) {
            C17558d.m18063i().mo18001a(C17558d.f55732a, "Unable to find Google Play Services package name");
            return null;
        } catch (Exception e2) {
            C17558d.m18063i().mo18000a(C17558d.f55732a, "Unable to determine if Google Play Services is available", e2);
            return null;
        }
    }

    /* renamed from: io.fabric.sdk.android.services.common.e$a */
    /* loaded from: classes.dex */
    private static final class ServiceConnectionC17614a implements ServiceConnection {

        /* renamed from: a */
        private static final int f55941a = 200;

        /* renamed from: b */
        private boolean f55942b;

        /* renamed from: c */
        private final LinkedBlockingQueue<IBinder> f55943c;

        private ServiceConnectionC17614a() {
            this.f55942b = false;
            this.f55943c = new LinkedBlockingQueue<>(1);
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.f55943c.put(iBinder);
            } catch (InterruptedException unused) {
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            this.f55943c.clear();
        }

        /* renamed from: a */
        public IBinder m17822a() {
            if (this.f55942b) {
                C17558d.m18063i().mo17993e(C17558d.f55732a, "getBinder already called");
            }
            this.f55942b = true;
            try {
                return this.f55943c.poll(200L, TimeUnit.MILLISECONDS);
            } catch (InterruptedException unused) {
                return null;
            }
        }
    }

    /* renamed from: io.fabric.sdk.android.services.common.e$b */
    /* loaded from: classes.dex */
    private static final class C17615b implements IInterface {

        /* renamed from: a */
        public static final String f55944a = "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService";

        /* renamed from: b */
        private static final int f55945b = 0;

        /* renamed from: c */
        private static final int f55946c = 1;

        /* renamed from: d */
        private static final int f55947d = 2;

        /* renamed from: e */
        private final IBinder f55948e;

        public C17615b(IBinder iBinder) {
            this.f55948e = iBinder;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this.f55948e;
        }

        /* JADX WARN: Finally extract failed */
        /* renamed from: a */
        public String m17821a() throws RemoteException {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                try {
                    obtain.writeInterfaceToken(f55944a);
                    this.f55948e.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    String readString = obtain2.readString();
                    obtain2.recycle();
                    obtain.recycle();
                    return readString;
                } catch (Exception unused) {
                    C17558d.m18063i().mo18001a(C17558d.f55732a, "Could not get parcel from Google Play Service to capture AdvertisingId");
                    obtain2.recycle();
                    obtain.recycle();
                    return null;
                }
            } catch (Throwable th) {
                obtain2.recycle();
                obtain.recycle();
                throw th;
            }
        }

        /* renamed from: b */
        public boolean m17820b() throws RemoteException {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            boolean z = false;
            try {
                try {
                    obtain.writeInterfaceToken(f55944a);
                    obtain.writeInt(1);
                    this.f55948e.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        z = true;
                    }
                } catch (Exception unused) {
                    C17558d.m18063i().mo18001a(C17558d.f55732a, "Could not get parcel from Google Play Service to capture Advertising limitAdTracking");
                }
                return z;
            } finally {
                obtain2.recycle();
                obtain.recycle();
            }
        }
    }
}
