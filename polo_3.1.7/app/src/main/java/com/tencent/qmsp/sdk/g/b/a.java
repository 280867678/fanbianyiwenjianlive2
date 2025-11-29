package com.tencent.qmsp.sdk.g.b;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import com.tencent.qmsp.sdk.base.c;
import com.tencent.qmsp.sdk.g.b.d;

/* loaded from: classes2.dex */
public class a {

    /* renamed from: com.tencent.qmsp.sdk.g.b.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0053a {

        /* renamed from: a  reason: collision with root package name */
        public final String f6635a;

        /* renamed from: b  reason: collision with root package name */
        public final boolean f6636b;

        public C0053a(String str, boolean z) {
            this.f6635a = str;
            this.f6636b = z;
        }

        public final String a() {
            return this.f6635a;
        }

        public final boolean b() {
            return this.f6636b;
        }
    }

    public static C0053a a(Context context) {
        String str;
        b bVar;
        Intent intent;
        String str2;
        String a2 = a();
        Log.i(a2, "getAdvertisingIdInfo " + System.currentTimeMillis());
        if (Looper.myLooper() != Looper.getMainLooper()) {
            try {
                context.getPackageManager().getPackageInfo("com.huawei.hwid", 0);
                bVar = new b();
                intent = new Intent("com.uodis.opendevice.OPENIDS_SERVICE");
                intent.setPackage("com.huawei.hwid");
            } catch (PackageManager.NameNotFoundException unused) {
                str = "HMS not found";
            }
            if (context.bindService(intent, bVar, 1)) {
                Log.i(a(), "bind ok");
                try {
                    try {
                        if (!bVar.f6637a) {
                            bVar.f6637a = true;
                            d a3 = d.a.a((IBinder) bVar.f6638b.take());
                            return new C0053a(a3.i(), a3.f());
                        }
                        throw new IllegalStateException();
                    } finally {
                        context.unbindService(bVar);
                    }
                } catch (RemoteException unused2) {
                    str2 = "bind hms service RemoteException";
                    c.b(str2);
                    return null;
                } catch (InterruptedException unused3) {
                    str2 = "bind hms service InterruptedException";
                    c.b(str2);
                    return null;
                }
            } else {
                str = "bind failed";
                c.b(str);
                return null;
            }
        } else {
            c.b("Cannot be called from the main thread");
            throw new IllegalStateException("Cannot be called from the main thread");
        }
    }

    public static String a() {
        return "AdId";
    }
}
