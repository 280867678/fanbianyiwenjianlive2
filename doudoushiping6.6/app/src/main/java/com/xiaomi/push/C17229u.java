package com.xiaomi.push;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.u */
/* loaded from: classes3.dex */
public class C17229u implements AbstractC17233w {

    /* renamed from: a */
    private static boolean f54821a;

    /* renamed from: b */
    private Context f54822b;

    /* renamed from: c */
    private ServiceConnection f54823c;

    /* renamed from: d */
    private volatile int f54824d = 0;

    /* renamed from: e */
    private volatile String f54825e = null;

    /* renamed from: f */
    private volatile boolean f54826f = false;

    /* renamed from: g */
    private volatile String f54827g = null;

    /* renamed from: h */
    private final Object f54828h = new Object();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.xiaomi.push.u$a */
    /* loaded from: classes3.dex */
    public class ServiceConnectionC17230a implements ServiceConnection {
        private ServiceConnectionC17230a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                C17229u.this.f54825e = C17231b.m19063a(iBinder);
                C17229u.this.f54826f = C17231b.m19062b(iBinder);
                C17229u.this.m19064g();
                C17229u.this.f54824d = 2;
                synchronized (C17229u.this.f54828h) {
                    try {
                        C17229u.this.f54828h.notifyAll();
                    } catch (Exception unused) {
                    }
                }
            } catch (Exception unused2) {
                C17229u.this.m19064g();
                C17229u.this.f54824d = 2;
                synchronized (C17229u.this.f54828h) {
                    try {
                        C17229u.this.f54828h.notifyAll();
                    } catch (Exception unused3) {
                    }
                }
            } catch (Throwable th) {
                C17229u.this.m19064g();
                C17229u.this.f54824d = 2;
                synchronized (C17229u.this.f54828h) {
                    try {
                        C17229u.this.f54828h.notifyAll();
                    } catch (Exception unused4) {
                    }
                    throw th;
                }
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    /* renamed from: com.xiaomi.push.u$b */
    /* loaded from: classes3.dex */
    private static class C17231b {
        /* renamed from: a */
        static String m19063a(IBinder iBinder) {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
                iBinder.transact(1, obtain, obtain2, 0);
                obtain2.readException();
                return obtain2.readString();
            } finally {
                obtain2.recycle();
                obtain.recycle();
            }
        }

        /* renamed from: b */
        static boolean m19062b(IBinder iBinder) {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
                boolean z = false;
                iBinder.transact(2, obtain, obtain2, 0);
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

    public C17229u(Context context) {
        this.f54822b = context;
        m19065f();
    }

    /* renamed from: a */
    private void m19068a(String str) {
        if (this.f54824d == 1 && Looper.myLooper() != Looper.getMainLooper()) {
            synchronized (this.f54828h) {
                try {
                    AbstractC16662c.m22023a("huawei's " + str + " wait...");
                    this.f54828h.wait(3000L);
                } catch (Exception unused) {
                }
            }
        }
    }

    /* renamed from: a */
    public static boolean m19073a(Context context) {
        boolean z;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.huawei.hwid", 128);
            z = (packageInfo.applicationInfo.flags & 1) != 0;
            f54821a = packageInfo.versionCode >= 20602000;
        } catch (Exception unused) {
        }
        return z;
    }

    /* renamed from: b */
    private static String m19067b(Context context) {
        String str;
        String str2;
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                str2 = context.createDeviceProtectedStorageContext().getSharedPreferences("aaid", 0).getString("aaid", null);
                if (str2 != null) {
                    return str2;
                }
            } else {
                str2 = null;
            }
            try {
                str = context.getSharedPreferences("aaid", 0).getString("aaid", null);
            } catch (Exception unused) {
                str = str2;
            }
        } catch (Exception unused2) {
            str = null;
        }
        return str == null ? "" : str;
    }

    /* renamed from: f */
    private void m19065f() {
        boolean z;
        this.f54823c = new ServiceConnectionC17230a();
        Intent intent = new Intent("com.uodis.opendevice.OPENIDS_SERVICE");
        intent.setPackage("com.huawei.hwid");
        int i = 1;
        try {
            z = this.f54822b.bindService(intent, this.f54823c, 1);
        } catch (Exception unused) {
            z = false;
        }
        if (!z) {
            i = 2;
        }
        this.f54824d = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m19064g() {
        ServiceConnection serviceConnection = this.f54823c;
        if (serviceConnection != null) {
            try {
                this.f54822b.unbindService(serviceConnection);
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.xiaomi.push.AbstractC17233w
    /* renamed from: a */
    public boolean mo19061a() {
        return f54821a;
    }

    @Override // com.xiaomi.push.AbstractC17233w
    /* renamed from: b */
    public String mo19054b() {
        return null;
    }

    @Override // com.xiaomi.push.AbstractC17233w
    /* renamed from: c */
    public String mo19051c() {
        m19068a("getOAID");
        return this.f54825e;
    }

    @Override // com.xiaomi.push.AbstractC17233w
    /* renamed from: d */
    public String mo19050d() {
        return null;
    }

    @Override // com.xiaomi.push.AbstractC17233w
    /* renamed from: e */
    public String mo19049e() {
        if (this.f54827g == null) {
            synchronized (this) {
                if (this.f54827g == null) {
                    this.f54827g = m19067b(this.f54822b);
                }
            }
        }
        return this.f54827g;
    }
}
