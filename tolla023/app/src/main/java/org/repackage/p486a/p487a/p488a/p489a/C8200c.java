package org.repackage.p486a.p487a.p488a.p489a;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import com.p385uc.crashsdk.export.LogType;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.repackage.p486a.p487a.p488a.AbstractC8195a;

/* renamed from: org.repackage.a.a.a.a.c */
/* loaded from: classes2.dex */
public class C8200c {

    /* renamed from: a */
    public AbstractC8195a f31728a = null;

    /* renamed from: b */
    public String f31729b = null;

    /* renamed from: c */
    public String f31730c = null;

    /* renamed from: d */
    public final Object f31731d = new Object();

    /* renamed from: e */
    public ServiceConnection f31732e = new ServiceConnectionC8199b(this);

    /* renamed from: org.repackage.a.a.a.a.c$a */
    /* loaded from: classes2.dex */
    public static class C8201a {

        /* renamed from: a */
        public static final C8200c f31733a = new C8200c(null);
    }

    public /* synthetic */ C8200c(ServiceConnectionC8199b serviceConnectionC8199b) {
    }

    /* renamed from: a */
    public synchronized String m102a(Context context, String str) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            if (this.f31728a != null) {
                try {
                    return m101b(context, str);
                } catch (RemoteException e) {
                    e.printStackTrace();
                    return "";
                }
            }
            Intent intent = new Intent();
            intent.setComponent(new ComponentName("com.heytap.openid", "com.heytap.openid.IdentifyService"));
            intent.setAction("action.com.heytap.openid.OPEN_ID_SERVICE");
            if (context.bindService(intent, this.f31732e, 1)) {
                synchronized (this.f31731d) {
                    try {
                        this.f31731d.wait(3000L);
                    } catch (InterruptedException e2) {
                        e2.printStackTrace();
                    }
                }
            }
            if (this.f31728a == null) {
                return "";
            }
            try {
                return m101b(context, str);
            } catch (RemoteException e3) {
                e3.printStackTrace();
                return "";
            }
        }
        throw new IllegalStateException("Cannot run on MainThread");
    }

    /* renamed from: a */
    public boolean m103a(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.heytap.openid", 0);
            return Build.VERSION.SDK_INT >= 28 ? packageInfo != null && packageInfo.getLongVersionCode() >= 1 : packageInfo != null && packageInfo.versionCode >= 1;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: b */
    public final String m101b(Context context, String str) {
        Signature[] signatureArr;
        if (TextUtils.isEmpty(this.f31729b)) {
            this.f31729b = context.getPackageName();
        }
        if (TextUtils.isEmpty(this.f31730c)) {
            String str2 = null;
            try {
                signatureArr = context.getPackageManager().getPackageInfo(this.f31729b, 64).signatures;
            } catch (PackageManager.NameNotFoundException e) {
                e.printStackTrace();
                signatureArr = null;
            }
            if (signatureArr != null && signatureArr.length > 0) {
                byte[] byteArray = signatureArr[0].toByteArray();
                try {
                    MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
                    if (messageDigest != null) {
                        byte[] digest = messageDigest.digest(byteArray);
                        StringBuilder sb = new StringBuilder();
                        for (byte b : digest) {
                            sb.append(Integer.toHexString((b & 255) | LogType.UNEXP).substring(1, 3));
                        }
                        str2 = sb.toString();
                    }
                } catch (NoSuchAlgorithmException e2) {
                    e2.printStackTrace();
                }
            }
            this.f31730c = str2;
        }
        String m104a = ((AbstractC8195a.AbstractBinderC8196a.C8197a) this.f31728a).m104a(this.f31729b, this.f31730c, str);
        return TextUtils.isEmpty(m104a) ? "" : m104a;
    }
}
