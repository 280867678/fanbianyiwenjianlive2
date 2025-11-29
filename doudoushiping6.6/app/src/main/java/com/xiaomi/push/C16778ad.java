package com.xiaomi.push;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.os.Build;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import java.security.MessageDigest;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.ad */
/* loaded from: classes3.dex */
public class C16778ad implements AbstractC17233w {

    /* renamed from: a */
    private static boolean f52714a;

    /* renamed from: b */
    private Context f52715b;

    /* renamed from: c */
    private ServiceConnection f52716c;

    /* renamed from: d */
    private volatile int f52717d = 0;

    /* renamed from: e */
    private volatile C16779a f52718e = null;

    /* renamed from: f */
    private final Object f52719f = new Object();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.xiaomi.push.ad$a */
    /* loaded from: classes3.dex */
    public class C16779a {

        /* renamed from: a */
        String f52720a;

        /* renamed from: b */
        String f52721b;

        /* renamed from: c */
        String f52722c;

        /* renamed from: d */
        String f52723d;

        private C16779a() {
            this.f52720a = null;
            this.f52721b = null;
            this.f52722c = null;
            this.f52723d = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.xiaomi.push.ad$b */
    /* loaded from: classes3.dex */
    public class ServiceConnectionC16780b implements ServiceConnection {
        private ServiceConnectionC16780b() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (C16778ad.this.f52718e == null) {
                new Thread(new RunnableC16784ag(this, iBinder)).start();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.xiaomi.push.ad$c */
    /* loaded from: classes5.dex */
    public static class C16781c {
        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public static String m21443a(IBinder iBinder, String str, String str2, String str3) {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("com.heytap.openid.IOpenID");
                obtain.writeString(str);
                obtain.writeString(str2);
                obtain.writeString(str3);
                iBinder.transact(1, obtain, obtain2, 0);
                obtain2.readException();
                return obtain2.readString();
            } finally {
                obtain2.recycle();
                obtain.recycle();
            }
        }
    }

    public C16778ad(Context context) {
        this.f52715b = context;
        m21446f();
    }

    /* renamed from: a */
    private void m21451a(String str) {
        if (this.f52717d == 1 && Looper.myLooper() != Looper.getMainLooper()) {
            synchronized (this.f52719f) {
                try {
                    AbstractC16662c.m22023a("oppo's " + str + " wait...");
                    this.f52719f.wait(3000L);
                } catch (Exception unused) {
                }
            }
        }
    }

    /* renamed from: a */
    public static boolean m21455a(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.heytap.openid", 128);
            if (packageInfo != null) {
                long longVersionCode = Build.VERSION.SDK_INT >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode;
                boolean z = (packageInfo.applicationInfo.flags & 1) != 0;
                f52714a = longVersionCode >= 1;
                if (z) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* renamed from: f */
    private void m21446f() {
        boolean z;
        this.f52716c = new ServiceConnectionC16780b();
        Intent intent = new Intent();
        intent.setClassName("com.heytap.openid", "com.heytap.openid.IdentifyService");
        intent.setAction("action.com.heytap.openid.OPEN_ID_SERVICE");
        int i = 1;
        try {
            z = this.f52715b.bindService(intent, this.f52716c, 1);
        } catch (Exception unused) {
            z = false;
        }
        if (!z) {
            i = 2;
        }
        this.f52717d = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m21445g() {
        ServiceConnection serviceConnection = this.f52716c;
        if (serviceConnection != null) {
            try {
                this.f52715b.unbindService(serviceConnection);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public String m21444h() {
        try {
            Signature[] signatureArr = this.f52715b.getPackageManager().getPackageInfo(this.f52715b.getPackageName(), 64).signatures;
            MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
            StringBuilder sb = new StringBuilder();
            for (byte b : messageDigest.digest(signatureArr[0].toByteArray())) {
                sb.append(Integer.toHexString((b & 255) | 256).substring(1, 3));
            }
            return sb.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    @Override // com.xiaomi.push.AbstractC17233w
    /* renamed from: a */
    public boolean mo19061a() {
        return f52714a;
    }

    @Override // com.xiaomi.push.AbstractC17233w
    /* renamed from: b */
    public String mo19054b() {
        m21451a("getUDID");
        if (this.f52718e == null) {
            return null;
        }
        return this.f52718e.f52720a;
    }

    @Override // com.xiaomi.push.AbstractC17233w
    /* renamed from: c */
    public String mo19051c() {
        m21451a("getOAID");
        if (this.f52718e == null) {
            return null;
        }
        return this.f52718e.f52721b;
    }

    @Override // com.xiaomi.push.AbstractC17233w
    /* renamed from: d */
    public String mo19050d() {
        m21451a("getVAID");
        if (this.f52718e == null) {
            return null;
        }
        return this.f52718e.f52722c;
    }

    @Override // com.xiaomi.push.AbstractC17233w
    /* renamed from: e */
    public String mo19049e() {
        m21451a("getAAID");
        if (this.f52718e == null) {
            return null;
        }
        return this.f52718e.f52723d;
    }
}
