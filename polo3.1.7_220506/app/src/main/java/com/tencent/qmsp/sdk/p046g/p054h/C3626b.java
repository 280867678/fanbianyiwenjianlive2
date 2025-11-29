package com.tencent.qmsp.sdk.p046g.p054h;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.tencent.qmsp.sdk.base.C3503c;
import com.tencent.qmsp.sdk.p046g.p054h.AbstractC3623a;

/* renamed from: com.tencent.qmsp.sdk.g.h.b */
/* loaded from: classes2.dex */
public class C3626b {

    /* renamed from: e */
    public static String f10715e = "SDI";

    /* renamed from: f */
    public static String f10716f = "SI";

    /* renamed from: a */
    public AbstractC3628b f10717a;

    /* renamed from: b */
    public ServiceConnection f10718b;

    /* renamed from: c */
    public Context f10719c;

    /* renamed from: d */
    public AbstractC3623a f10720d;

    /* renamed from: com.tencent.qmsp.sdk.g.h.b$a */
    /* loaded from: classes2.dex */
    public class ServiceConnectionC3627a implements ServiceConnection {
        public ServiceConnectionC3627a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            synchronized (this) {
                C3626b.this.f10720d = AbstractC3623a.AbstractBinderC3624a.m12020a(iBinder);
                if (C3626b.this.f10717a != null) {
                    C3626b.this.f10717a.mo12012a(C3626b.this);
                }
                StringBuilder sb = new StringBuilder();
                sb.append(C3626b.f10716f);
                sb.append(" Service onServiceConnected");
                C3503c.m12334c(sb.toString());
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            C3626b.this.f10720d = null;
            C3503c.m12334c(C3626b.f10716f + " Service onServiceDisconnected");
        }
    }

    /* renamed from: com.tencent.qmsp.sdk.g.h.b$b */
    /* loaded from: classes2.dex */
    public interface AbstractC3628b {
        /* renamed from: a */
        void mo12012a(C3626b bVar);
    }

    public C3626b(Context context, AbstractC3628b bVar) {
        this.f10717a = null;
        this.f10719c = null;
        if (context != null) {
            this.f10719c = context;
            this.f10717a = bVar;
            this.f10718b = new ServiceConnectionC3627a();
            return;
        }
        throw new NullPointerException("Context can not be null.");
    }

    /* renamed from: a */
    public String m12017a() {
        String str;
        StringBuilder sb;
        Context context = this.f10719c;
        if (context != null) {
            String packageName = context.getPackageName();
            C3503c.m12337a(f10716f + "apackage：" + packageName);
            if (packageName == null || packageName.equals("")) {
                sb = new StringBuilder();
                sb.append(f10716f);
                str = " input package is null!";
            } else {
                try {
                    if (this.f10720d == null) {
                        return null;
                    }
                    String a = this.f10720d.mo12018a(packageName);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(f10716f);
                    sb2.append(" getAAID Package: ");
                    sb2.append(packageName);
                    C3503c.m12337a(sb2.toString());
                    return a;
                } catch (Exception unused) {
                    sb = new StringBuilder();
                    sb.append(f10716f);
                    str = " geta error, RemoteException!";
                }
            }
            sb.append(str);
            C3503c.m12334c(sb.toString());
            return null;
        }
        C3503c.m12334c(f10716f + " Context is null.");
        throw new IllegalArgumentException("Context is null, must be new SxCore first");
    }

    /* renamed from: b */
    public String m12016b() {
        if (this.f10719c != null) {
            try {
                if (this.f10720d == null) {
                    return null;
                }
                String a = this.f10720d.mo12019a();
                StringBuilder sb = new StringBuilder();
                sb.append(f10715e);
                sb.append(" geto call");
                C3503c.m12334c(sb.toString());
                return a;
            } catch (Exception e) {
                C3503c.m12334c(f10716f + " geto error, RemoteException!");
                e.printStackTrace();
                return null;
            }
        } else {
            C3503c.m12334c(f10716f + " Context is null.");
            throw new IllegalArgumentException("Context is null, must be new SxCore first");
        }
    }

    /* renamed from: c */
    public void m12015c() {
        StringBuilder sb;
        String str;
        Intent intent = new Intent();
        intent.setClassName("com.samsung.android.deviceidservice", "com.samsung.android.deviceidservice.DeviceIdService");
        if (this.f10719c.bindService(intent, this.f10718b, 1)) {
            sb = new StringBuilder();
            sb.append(f10716f);
            str = " bindService Successful!";
        } else {
            this.f10717a.mo12012a(this);
            sb = new StringBuilder();
            sb.append(f10716f);
            str = " bindService Failed!";
        }
        sb.append(str);
        C3503c.m12334c(sb.toString());
    }

    /* renamed from: d */
    public boolean m12014d() {
        try {
            if (this.f10720d == null) {
                StringBuilder sb = new StringBuilder();
                sb.append(f10716f);
                sb.append(" Device not support opendeviceid");
                C3503c.m12334c(sb.toString());
                return false;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(f10716f);
            sb2.append(" Device support opendeviceid");
            C3503c.m12334c(sb2.toString());
            return true;
        } catch (Exception unused) {
            C3503c.m12334c(f10716f + " isSupport error, RemoteException!");
            return false;
        }
    }

    /* renamed from: e */
    public void m12013e() {
        try {
            this.f10719c.unbindService(this.f10718b);
            StringBuilder sb = new StringBuilder();
            sb.append(f10716f);
            sb.append(" unBind Service successful");
            C3503c.m12334c(sb.toString());
        } catch (IllegalArgumentException unused) {
            C3503c.m12334c(f10716f + " unBind Service exception");
        }
        this.f10720d = null;
    }
}
