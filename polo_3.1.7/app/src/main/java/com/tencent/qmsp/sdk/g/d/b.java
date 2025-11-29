package com.tencent.qmsp.sdk.g.d;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.os.AsyncTask;
import android.os.IBinder;
import com.tencent.qmsp.sdk.g.d.a;

/* loaded from: classes2.dex */
public class b {

    /* renamed from: e  reason: collision with root package name */
    public static String f6655e = "com.mdid.msa";

    /* renamed from: a  reason: collision with root package name */
    public c f6656a;

    /* renamed from: b  reason: collision with root package name */
    public ServiceConnection f6657b;

    /* renamed from: c  reason: collision with root package name */
    public Context f6658c;

    /* renamed from: d  reason: collision with root package name */
    public com.tencent.qmsp.sdk.g.d.a f6659d;

    /* loaded from: classes2.dex */
    public class a implements ServiceConnection {

        /* renamed from: b  reason: collision with root package name */
        public c f6660b;

        public a(b bVar, c cVar) {
            this.f6660b = cVar;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            synchronized (this) {
                b.this.f6659d = a.AbstractBinderC0057a.a(iBinder);
                new d(b.this.f6659d, this.f6660b).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            b.this.f6659d = null;
            b.this.f6659d = null;
        }
    }

    public b(Context context, c cVar) {
        if (context != null) {
            this.f6658c = context;
            this.f6656a = cVar;
            this.f6657b = new a(this, cVar);
            return;
        }
        throw new NullPointerException("Context can not be null.");
    }

    public static void a(Context context, String str) {
        Intent intent = new Intent();
        intent.setClassName(f6655e, "com.mdid.msa.service.MsaKlService");
        intent.setAction("com.bun.msa.action.start.service");
        intent.putExtra("com.bun.msa.param.pkgname", str);
        try {
            intent.putExtra("com.bun.msa.param.runinset", true);
            if (context.startService(intent) != null) {
            }
        } catch (Exception unused) {
        }
    }

    public static boolean a(Context context) {
        try {
            context.getPackageManager().getPackageInfo(f6655e, 0);
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    public String a() {
        try {
            return this.f6659d == null ? "" : this.f6659d.b();
        } catch (Exception unused) {
            return "";
        }
    }

    public void a(String str) {
        c cVar;
        Intent intent = new Intent();
        intent.setClassName("com.mdid.msa", "com.mdid.msa.service.MsaIdService");
        intent.setAction("com.bun.msa.action.bindto.service");
        intent.putExtra("com.bun.msa.param.pkgname", str);
        if (!this.f6658c.bindService(intent, this.f6657b, 1) && (cVar = this.f6656a) != null) {
            cVar.g();
        }
    }

    public String b() {
        try {
            return this.f6659d == null ? "" : this.f6659d.a();
        } catch (Exception e2) {
            e2.printStackTrace();
            return "";
        }
    }

    public boolean c() {
        try {
            if (this.f6659d == null) {
                return false;
            }
            return this.f6659d.d();
        } catch (Exception unused) {
            return false;
        }
    }

    public void d() {
        com.tencent.qmsp.sdk.g.d.a aVar = this.f6659d;
        if (aVar != null) {
            try {
                aVar.e();
                if (this.f6657b != null) {
                    this.f6658c.unbindService(this.f6657b);
                }
            } catch (Exception unused) {
            }
            this.f6657b = null;
            this.f6659d = null;
        }
    }
}
