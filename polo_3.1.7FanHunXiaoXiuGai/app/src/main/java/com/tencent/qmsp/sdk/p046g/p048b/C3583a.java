package com.tencent.qmsp.sdk.p046g.p048b;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import com.tencent.qmsp.sdk.base.C3503c;
import com.tencent.qmsp.sdk.p046g.p048b.AbstractC3588d;

/* renamed from: com.tencent.qmsp.sdk.g.b.a */
/* loaded from: classes2.dex */
public class C3583a {

    /* renamed from: com.tencent.qmsp.sdk.g.b.a$a */
    /* loaded from: classes2.dex */
    public static final class C3584a {

        /* renamed from: a */
        public final String f10652a;

        /* renamed from: b */
        public final boolean f10653b;

        public C3584a(String str, boolean z) {
            this.f10652a = str;
            this.f10653b = z;
        }

        /* renamed from: a */
        public final String m12095a() {
            return this.f10652a;
        }

        /* renamed from: b */
        public final boolean m12094b() {
            return this.f10653b;
        }
    }

    /* renamed from: a */
    public static C3584a m12096a(Context context) {
        String str;
        ServiceConnectionC3585b bVar;
        Intent intent;
        String str2;
        String a = m12097a();
        Log.i(a, "getAdvertisingIdInfo " + System.currentTimeMillis());
        if (Looper.myLooper() != Looper.getMainLooper()) {
            try {
                context.getPackageManager().getPackageInfo("com.huawei.hwid", 0);
                bVar = new ServiceConnectionC3585b();
                intent = new Intent("com.uodis.opendevice.OPENIDS_SERVICE");
                intent.setPackage("com.huawei.hwid");
            } catch (PackageManager.NameNotFoundException unused) {
                str = "HMS not found";
            }
            if (context.bindService(intent, bVar, 1)) {
                Log.i(m12097a(), "bind ok");
                try {
                    try {
                        if (!bVar.f10654a) {
                            bVar.f10654a = true;
                            AbstractC3588d a2 = AbstractC3588d.AbstractBinderC3589a.m12084a((IBinder) bVar.f10655b.take());
                            return new C3584a(a2.mo12082i(), a2.mo12083f());
                        }
                        throw new IllegalStateException();
                    } finally {
                        context.unbindService(bVar);
                    }
                } catch (RemoteException unused2) {
                    str2 = "bind hms service RemoteException";
                    C3503c.m12335b(str2);
                    return null;
                } catch (InterruptedException unused3) {
                    str2 = "bind hms service InterruptedException";
                    C3503c.m12335b(str2);
                    return null;
                }
            } else {
                str = "bind failed";
                C3503c.m12335b(str);
                return null;
            }
        } else {
            C3503c.m12335b("Cannot be called from the main thread");
            throw new IllegalStateException("Cannot be called from the main thread");
        }
    }

    /* renamed from: a */
    public static String m12097a() {
        return "AdId";
    }
}
