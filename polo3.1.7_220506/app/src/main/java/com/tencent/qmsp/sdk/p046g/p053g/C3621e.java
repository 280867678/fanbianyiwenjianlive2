package com.tencent.qmsp.sdk.p046g.p053g;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import android.os.IBinder;
import android.os.Looper;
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
    */
    public String m12022a(Context context, String str) {
        String b;
        synchronized (this) {
            if (Looper.myLooper() != Looper.getMainLooper()) {
                if (this.f10708a == null) {
                    Intent intent = new Intent();
                    intent.setComponent(new ComponentName("com.heytap.openid", "com.heytap.openid.IdentifyService"));
                    intent.setAction("action.com.heytap.openid.OPEN_ID_SERVICE");
                    if (context.bindService(intent, this.f10712e, 1)) {
                        synchronized (this.f10711d) {
                            try {
                                this.f10711d.wait(3000L);
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            }
                        }
                    }
                }
                try {
                    b = m12021b(context, str);
                } catch (Exception e2) {
                    e2.printStackTrace();
                    b = "";
                    return b;
                }
            } else {
                throw new IllegalStateException("Cannot run on MainThread");
            }
        }
        return b;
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
