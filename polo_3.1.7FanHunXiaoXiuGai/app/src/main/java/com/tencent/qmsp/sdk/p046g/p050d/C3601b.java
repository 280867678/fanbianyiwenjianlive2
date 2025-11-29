package com.tencent.qmsp.sdk.p046g.p050d;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.os.AsyncTask;
import android.os.IBinder;
import com.tencent.qmsp.sdk.p046g.p050d.AbstractC3598a;

/* renamed from: com.tencent.qmsp.sdk.g.d.b */
/* loaded from: classes2.dex */
public class C3601b {

    /* renamed from: e */
    public static String f10672e = "com.mdid.msa";

    /* renamed from: a */
    public AbstractC3603c f10673a;

    /* renamed from: b */
    public ServiceConnection f10674b;

    /* renamed from: c */
    public Context f10675c;

    /* renamed from: d */
    public AbstractC3598a f10676d;

    /* renamed from: com.tencent.qmsp.sdk.g.d.b$a */
    /* loaded from: classes2.dex */
    public class ServiceConnectionC3602a implements ServiceConnection {

        /* renamed from: b */
        public AbstractC3603c f10677b;

        public ServiceConnectionC3602a(C3601b bVar, AbstractC3603c cVar) {
            this.f10677b = cVar;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            synchronized (this) {
                C3601b.this.f10676d = AbstractC3598a.AbstractBinderC3599a.m12069a(iBinder);
                new AsyncTaskC3604d(C3601b.this.f10676d, this.f10677b).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            C3601b.this.f10676d = null;
            C3601b.this.f10676d = null;
        }
    }

    public C3601b(Context context, AbstractC3603c cVar) {
        if (context != null) {
            this.f10675c = context;
            this.f10673a = cVar;
            this.f10674b = new ServiceConnectionC3602a(this, cVar);
            return;
        }
        throw new NullPointerException("Context can not be null.");
    }

    /* renamed from: a */
    public static void m12061a(Context context, String str) {
        Intent intent = new Intent();
        intent.setClassName(f10672e, "com.mdid.msa.service.MsaKlService");
        intent.setAction("com.bun.msa.action.start.service");
        intent.putExtra("com.bun.msa.param.pkgname", str);
        try {
            intent.putExtra("com.bun.msa.param.runinset", true);
            if (context.startService(intent) != null) {
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public static boolean m12062a(Context context) {
        try {
            context.getPackageManager().getPackageInfo(f10672e, 0);
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    /* renamed from: a */
    public String m12063a() {
        try {
            return this.f10676d == null ? "" : this.f10676d.mo12067b();
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: a */
    public void m12058a(String str) {
        AbstractC3603c cVar;
        Intent intent = new Intent();
        intent.setClassName("com.mdid.msa", "com.mdid.msa.service.MsaIdService");
        intent.setAction("com.bun.msa.action.bindto.service");
        intent.putExtra("com.bun.msa.param.pkgname", str);
        if (!this.f10675c.bindService(intent, this.f10674b, 1) && (cVar = this.f10673a) != null) {
            cVar.mo12051g();
        }
    }

    /* renamed from: b */
    public String m12057b() {
        try {
            return this.f10676d == null ? "" : this.f10676d.mo12068a();
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: c */
    public boolean m12056c() {
        try {
            if (this.f10676d == null) {
                return false;
            }
            return this.f10676d.mo12065d();
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: d */
    public void m12055d() {
        AbstractC3598a aVar = this.f10676d;
        if (aVar != null) {
            try {
                aVar.mo12064e();
                if (this.f10674b != null) {
                    this.f10675c.unbindService(this.f10674b);
                }
            } catch (Exception unused) {
            }
            this.f10674b = null;
            this.f10676d = null;
        }
    }
}
