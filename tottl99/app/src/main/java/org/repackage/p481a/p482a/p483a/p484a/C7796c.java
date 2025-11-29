package org.repackage.p481a.p482a.p483a.p484a;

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
import com.p381uc.crashsdk.export.LogType;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.repackage.p481a.p482a.p483a.AbstractC7791a;

/* renamed from: org.repackage.a.a.a.a.c */
/* loaded from: classes2.dex */
public class C7796c {

    /* renamed from: a */
    public AbstractC7791a f27981a = null;

    /* renamed from: b */
    public String f27982b = null;

    /* renamed from: c */
    public String f27983c = null;

    /* renamed from: d */
    public final Object f27984d = new Object();

    /* renamed from: e */
    public ServiceConnection f27985e = new ServiceConnectionC7795b(this);

    /* renamed from: org.repackage.a.a.a.a.c$a */
    /* loaded from: classes2.dex */
    public static class C7797a {

        /* renamed from: a */
        public static final C7796c f27986a = new C7796c(null);
    }

    public /* synthetic */ C7796c(ServiceConnectionC7795b serviceConnectionC7795b) {
    }

    /* renamed from: a */
    public synchronized String mo26489a(Context context, String str) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            if (this.f27981a != null) {
                try {
                    return mo26491b(context, str);
                } catch (RemoteException e) {
                    e.printStackTrace();
                    return "";
                }
            }
            Intent intent = new Intent();
            intent.setComponent(new ComponentName("com.heytap.openid", "com.heytap.openid.IdentifyService"));
            intent.setAction("action.com.heytap.openid.OPEN_ID_SERVICE");
            if (context.bindService(intent, this.f27985e, 1)) {
                synchronized (this.f27984d) {
                    try {
                        this.f27984d.wait(3000L);
                    } catch (InterruptedException e2) {
                        e2.printStackTrace();
                    }
                }
            }
            if (this.f27981a == null) {
                return "";
            }
            try {
                return mo26491b(context, str);
            } catch (RemoteException e3) {
                e3.printStackTrace();
                return "";
            }
        }
        throw new IllegalStateException("Cannot run on MainThread");
    }

    /* renamed from: a */
    public boolean mo26490a(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.heytap.openid", 0);
            return Build.VERSION.SDK_INT >= 28 ? packageInfo != null && packageInfo.getLongVersionCode() >= 1 : packageInfo != null && packageInfo.versionCode >= 1;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: b */
    public final String mo26491b(Context context, String str) {
        Signature[] signatureArr;
        if (TextUtils.isEmpty(this.f27982b)) {
            this.f27982b = context.getPackageName();
        }
        if (TextUtils.isEmpty(this.f27983c)) {
            String str2 = null;
            try {
                signatureArr = context.getPackageManager().getPackageInfo(this.f27982b, 64).signatures;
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
            this.f27983c = str2;
        }
        String mo26485a = ((AbstractC7791a.AbstractBinderC7792a.C7793a) this.f27981a).mo26485a(this.f27982b, this.f27983c, str);
        return TextUtils.isEmpty(mo26485a) ? "" : mo26485a;
    }
}
