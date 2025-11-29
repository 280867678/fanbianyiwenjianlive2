package com.tencent.qmsp.sdk.p046g.p053g;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import android.os.IBinder;
import android.text.TextUtils;
import com.flurry.android.Constants;
import com.tencent.qmsp.sdk.p046g.p053g.AbstractC3618d;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* renamed from: com.tencent.qmsp.sdk.g.g.e */
/* loaded from: classes2.dex */
public class C3621e {

    /* renamed from: f */
    public static final C3621e f10707f = new C3621e();

    /* renamed from: a */
    public AbstractC3618d f10708a;

    /* renamed from: b */
    public String f10709b;

    /* renamed from: c */
    public String f10710c;

    /* renamed from: d */
    public final Object f10711d = new Object();

    /* renamed from: e */
    public ServiceConnection f10712e = new ServiceConnectionC3622a();

    /* renamed from: com.tencent.qmsp.sdk.g.g.e$a */
    /* loaded from: classes2.dex */
    public class ServiceConnectionC3622a implements ServiceConnection {
        public ServiceConnectionC3622a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            C3621e.this.f10708a = AbstractC3618d.AbstractBinderC3619a.m12025a(iBinder);
            synchronized (C3621e.this.f10711d) {
                C3621e.this.f10711d.notify();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            C3621e.this.f10708a = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0045, code lost:
        if (r4.f10708a == null) goto L_0x0051;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String m12022a(android.content.Context r5, java.lang.String r6) {
        /*
            r4 = this;
            monitor-enter(r4)
            android.os.Looper r0 = android.os.Looper.myLooper()     // Catch: all -> 0x005d
            android.os.Looper r1 = android.os.Looper.getMainLooper()     // Catch: all -> 0x005d
            if (r0 == r1) goto L_0x0055
            com.tencent.qmsp.sdk.g.g.d r0 = r4.f10708a     // Catch: all -> 0x005d
            if (r0 != 0) goto L_0x0048
            android.content.Intent r0 = new android.content.Intent     // Catch: all -> 0x005d
            r0.<init>()     // Catch: all -> 0x005d
            android.content.ComponentName r1 = new android.content.ComponentName     // Catch: all -> 0x005d
            java.lang.String r2 = "com.heytap.openid"
            java.lang.String r3 = "com.heytap.openid.IdentifyService"
            r1.<init>(r2, r3)     // Catch: all -> 0x005d
            r0.setComponent(r1)     // Catch: all -> 0x005d
            java.lang.String r1 = "action.com.heytap.openid.OPEN_ID_SERVICE"
            r0.setAction(r1)     // Catch: all -> 0x005d
            android.content.ServiceConnection r1 = r4.f10712e     // Catch: all -> 0x005d
            r2 = 1
            boolean r0 = r5.bindService(r0, r1, r2)     // Catch: all -> 0x005d
            if (r0 == 0) goto L_0x0043
            java.lang.Object r0 = r4.f10711d     // Catch: all -> 0x005d
            monitor-enter(r0)     // Catch: all -> 0x005d
            java.lang.Object r1 = r4.f10711d     // Catch: all -> 0x0039, InterruptedException -> 0x003b
            r2 = 3000(0xbb8, double:1.482E-320)
            r1.wait(r2)     // Catch: all -> 0x0039, InterruptedException -> 0x003b
            goto L_0x003f
        L_0x0039:
            r5 = move-exception
            goto L_0x0041
        L_0x003b:
            r1 = move-exception
            r1.printStackTrace()     // Catch: all -> 0x0039
        L_0x003f:
            monitor-exit(r0)     // Catch: all -> 0x0039
            goto L_0x0043
        L_0x0041:
            monitor-exit(r0)     // Catch: all -> 0x0039
            throw r5     // Catch: all -> 0x005d
        L_0x0043:
            com.tencent.qmsp.sdk.g.g.d r0 = r4.f10708a     // Catch: all -> 0x005d
            if (r0 != 0) goto L_0x0048
            goto L_0x0051
        L_0x0048:
            java.lang.String r5 = r4.m12021b(r5, r6)     // Catch: Exception -> 0x004d, all -> 0x005d
            goto L_0x0053
        L_0x004d:
            r5 = move-exception
            r5.printStackTrace()     // Catch: all -> 0x005d
        L_0x0051:
            java.lang.String r5 = ""
        L_0x0053:
            monitor-exit(r4)     // Catch: all -> 0x005d
            return r5
        L_0x0055:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException     // Catch: all -> 0x005d
            java.lang.String r6 = "Cannot run on MainThread"
            r5.<init>(r6)     // Catch: all -> 0x005d
            throw r5     // Catch: all -> 0x005d
        L_0x005d:
            r5 = move-exception
            monitor-exit(r4)     // Catch: all -> 0x005d
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.qmsp.sdk.p046g.p053g.C3621e.m12022a(android.content.Context, java.lang.String):java.lang.String");
    }

    /* renamed from: a */
    public boolean m12023a(Context context) {
        boolean z = false;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.heytap.openid", 0);
            if (Build.VERSION.SDK_INT < 28 ? !(packageInfo == null || packageInfo.versionCode < 1) : !(packageInfo == null || packageInfo.getLongVersionCode() < 1)) {
                z = true;
            }
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }
        return z;
    }

    /* renamed from: b */
    public final String m12021b(Context context, String str) {
        Signature[] signatureArr;
        if (TextUtils.isEmpty(this.f10709b)) {
            this.f10709b = context.getPackageName();
        }
        if (TextUtils.isEmpty(this.f10710c)) {
            String str2 = null;
            try {
                signatureArr = context.getPackageManager().getPackageInfo(this.f10709b, 64).signatures;
            } catch (PackageManager.NameNotFoundException e) {
                e.printStackTrace();
                signatureArr = null;
            }
            if (signatureArr != null && signatureArr.length > 0) {
                byte[] byteArray = signatureArr[0].toByteArray();
                try {
                    MessageDigest instance = MessageDigest.getInstance("SHA1");
                    if (instance != null) {
                        byte[] digest = instance.digest(byteArray);
                        StringBuilder sb = new StringBuilder();
                        for (byte b : digest) {
                            sb.append(Integer.toHexString((b & Constants.UNKNOWN) | 256).substring(1, 3));
                        }
                        str2 = sb.toString();
                    }
                } catch (NoSuchAlgorithmException e2) {
                    e2.printStackTrace();
                }
            }
            this.f10710c = str2;
        }
        String a = ((AbstractC3618d.AbstractBinderC3619a.C3620a) this.f10708a).m12024a(this.f10709b, this.f10710c, str);
        return TextUtils.isEmpty(a) ? "" : a;
    }
}
