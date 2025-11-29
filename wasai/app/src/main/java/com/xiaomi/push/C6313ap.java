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
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;

/* renamed from: com.xiaomi.push.ap */
/* loaded from: classes2.dex */
class C6313ap implements AbstractC6317ar {

    /* renamed from: a */
    private static boolean f24011a;

    /* renamed from: a */
    private Context f24013a;

    /* renamed from: a */
    private ServiceConnection f24014a;

    /* renamed from: a */
    private volatile int f24012a = 0;

    /* renamed from: a */
    private volatile String f24016a = null;

    /* renamed from: b */
    private volatile boolean f24018b = false;

    /* renamed from: b */
    private volatile String f24017b = null;

    /* renamed from: a */
    private final Object f24015a = new Object();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.xiaomi.push.ap$a */
    /* loaded from: classes2.dex */
    public class ServiceConnectionC6314a implements ServiceConnection {
        private ServiceConnectionC6314a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                C6313ap.this.f24016a = C6315b.m2650a(iBinder);
                C6313ap.this.f24018b = C6315b.m2649a(iBinder);
                C6313ap.this.m2651b();
                C6313ap.this.f24012a = 2;
                synchronized (C6313ap.this.f24015a) {
                    try {
                        C6313ap.this.f24015a.notifyAll();
                    } catch (Exception unused) {
                    }
                }
            } catch (Exception unused2) {
                C6313ap.this.m2651b();
                C6313ap.this.f24012a = 2;
                synchronized (C6313ap.this.f24015a) {
                    try {
                        C6313ap.this.f24015a.notifyAll();
                    } catch (Exception unused3) {
                    }
                }
            } catch (Throwable th) {
                C6313ap.this.m2651b();
                C6313ap.this.f24012a = 2;
                synchronized (C6313ap.this.f24015a) {
                    try {
                        C6313ap.this.f24015a.notifyAll();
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

    /* renamed from: com.xiaomi.push.ap$b */
    /* loaded from: classes2.dex */
    private static class C6315b {
        /* renamed from: a */
        static String m2650a(IBinder iBinder) {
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

        /* renamed from: a */
        static boolean m2649a(IBinder iBinder) {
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

    public C6313ap(Context context) {
        this.f24013a = context;
        m2660a();
    }

    /* renamed from: a */
    private static String m2659a(Context context) {
        String str;
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                str = context.createDeviceProtectedStorageContext().getSharedPreferences("aaid", 0).getString("aaid", null);
                if (str != null) {
                    return str;
                }
            } else {
                str = null;
            }
            try {
                str = context.getSharedPreferences("aaid", 0).getString("aaid", null);
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            str = null;
        }
        return str == null ? "" : str;
    }

    /* renamed from: a */
    private void m2660a() {
        boolean z;
        this.f24014a = new ServiceConnectionC6314a();
        Intent intent = new Intent("com.uodis.opendevice.OPENIDS_SERVICE");
        intent.setPackage("com.huawei.hwid");
        int i = 1;
        try {
            z = this.f24013a.bindService(intent, this.f24014a, 1);
        } catch (Exception unused) {
            z = false;
        }
        if (!z) {
            i = 2;
        }
        this.f24012a = i;
    }

    /* renamed from: a */
    private void m2652a(String str) {
        if (this.f24012a == 1 && Looper.myLooper() != Looper.getMainLooper()) {
            synchronized (this.f24015a) {
                try {
                    AbstractC6188c.m3173a("huawei's " + str + " wait...");
                    this.f24015a.wait(3000L);
                } catch (Exception unused) {
                }
            }
        }
    }

    /* renamed from: a */
    public static boolean m2658a(Context context) {
        boolean z;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.huawei.hwid", 128);
            z = (packageInfo.applicationInfo.flags & 1) != 0;
            f24011a = packageInfo.versionCode >= 20602000;
        } catch (Exception unused) {
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m2651b() {
        ServiceConnection serviceConnection = this.f24014a;
        if (serviceConnection != null) {
            try {
                this.f24013a.unbindService(serviceConnection);
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.xiaomi.push.AbstractC6317ar
    /* renamed from: a */
    public String mo26295a() {
        return null;
    }

    @Override // com.xiaomi.push.AbstractC6317ar
    /* renamed from: a  reason: collision with other method in class */
    public boolean mo26295a() {
        return f24011a;
    }

    @Override // com.xiaomi.push.AbstractC6317ar
    /* renamed from: b */
    public String mo2584b() {
        m2652a("getOAID");
        return this.f24016a;
    }

    @Override // com.xiaomi.push.AbstractC6317ar
    /* renamed from: c */
    public String mo2583c() {
        return null;
    }

    @Override // com.xiaomi.push.AbstractC6317ar
    /* renamed from: d */
    public String mo2582d() {
        if (this.f24017b == null) {
            synchronized (this) {
                if (this.f24017b == null) {
                    this.f24017b = m2659a(this.f24013a);
                }
            }
        }
        return this.f24017b;
    }
}
