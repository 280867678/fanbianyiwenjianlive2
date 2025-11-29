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
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import java.security.MessageDigest;
import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;

/* renamed from: com.xiaomi.push.ay */
/* loaded from: classes2.dex */
class C6325ay implements AbstractC6317ar {

    /* renamed from: a */
    private static boolean f24053a;

    /* renamed from: a */
    private Context f24055a;

    /* renamed from: a */
    private ServiceConnection f24056a;

    /* renamed from: a */
    private volatile int f24054a = 0;

    /* renamed from: a */
    private volatile C6326a f24057a = null;

    /* renamed from: a */
    private final Object f24058a = new Object();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.xiaomi.push.ay$a */
    /* loaded from: classes2.dex */
    public class C6326a {

        /* renamed from: a */
        String f24060a;

        /* renamed from: b */
        String f24061b;

        /* renamed from: c */
        String f24062c;

        /* renamed from: d */
        String f24063d;

        private C6326a() {
            this.f24060a = null;
            this.f24061b = null;
            this.f24062c = null;
            this.f24063d = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.xiaomi.push.ay$b */
    /* loaded from: classes2.dex */
    public class ServiceConnectionC6327b implements ServiceConnection {
        private ServiceConnectionC6327b() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (C6325ay.this.f24057a == null) {
                new Thread(new RunnableC6331ba(this, iBinder)).start();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.xiaomi.push.ay$c */
    /* loaded from: classes2.dex */
    public static class C6328c {
        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public static String m2614a(IBinder iBinder, String str, String str2, String str3) {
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

    public C6325ay(Context context) {
        this.f24055a = context;
        m2626a();
    }

    /* renamed from: a */
    private void m2626a() {
        boolean z;
        this.f24056a = new ServiceConnectionC6327b();
        Intent intent = new Intent();
        intent.setClassName("com.heytap.openid", "com.heytap.openid.IdentifyService");
        intent.setAction("action.com.heytap.openid.OPEN_ID_SERVICE");
        int i = 1;
        try {
            z = this.f24055a.bindService(intent, this.f24056a, 1);
        } catch (Exception unused) {
            z = false;
        }
        if (!z) {
            i = 2;
        }
        this.f24054a = i;
    }

    /* renamed from: a */
    private void m2617a(String str) {
        if (this.f24054a == 1 && Looper.myLooper() != Looper.getMainLooper()) {
            synchronized (this.f24058a) {
                try {
                    AbstractC6188c.m3173a("oppo's " + str + " wait...");
                    this.f24058a.wait(3000L);
                } catch (Exception unused) {
                }
            }
        }
    }

    /* renamed from: a */
    public static boolean m2625a(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.heytap.openid", 128);
            if (packageInfo != null) {
                long longVersionCode = Build.VERSION.SDK_INT >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode;
                boolean z = (packageInfo.applicationInfo.flags & 1) != 0;
                f24053a = longVersionCode >= 1;
                if (z) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m2616b() {
        ServiceConnection serviceConnection = this.f24056a;
        if (serviceConnection != null) {
            try {
                this.f24055a.unbindService(serviceConnection);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public String m2615e() {
        try {
            Signature[] signatureArr = this.f24055a.getPackageManager().getPackageInfo(this.f24055a.getPackageName(), 64).signatures;
            MessageDigest instance = MessageDigest.getInstance("SHA1");
            StringBuilder sb = new StringBuilder();
            for (byte b : instance.digest(signatureArr[0].toByteArray())) {
                sb.append(Integer.toHexString((b & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD) | 256).substring(1, 3));
            }
            return sb.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    @Override // com.xiaomi.push.AbstractC6317ar
    /* renamed from: a */
    public String mo26295a() {
        m2617a("getUDID");
        if (this.f24057a == null) {
            return null;
        }
        return this.f24057a.f24060a;
    }

    @Override // com.xiaomi.push.AbstractC6317ar
    /* renamed from: a  reason: collision with other method in class */
    public boolean mo26295a() {
        return f24053a;
    }

    @Override // com.xiaomi.push.AbstractC6317ar
    /* renamed from: b */
    public String mo2584b() {
        m2617a("getOAID");
        if (this.f24057a == null) {
            return null;
        }
        return this.f24057a.f24061b;
    }

    @Override // com.xiaomi.push.AbstractC6317ar
    /* renamed from: c */
    public String mo2583c() {
        m2617a("getVAID");
        if (this.f24057a == null) {
            return null;
        }
        return this.f24057a.f24062c;
    }

    @Override // com.xiaomi.push.AbstractC6317ar
    /* renamed from: d */
    public String mo2582d() {
        m2617a("getAAID");
        if (this.f24057a == null) {
            return null;
        }
        return this.f24057a.f24063d;
    }
}
