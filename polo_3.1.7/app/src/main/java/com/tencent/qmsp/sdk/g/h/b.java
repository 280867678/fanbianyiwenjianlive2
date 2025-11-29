package com.tencent.qmsp.sdk.g.h;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.tencent.qmsp.sdk.base.c;
import com.tencent.qmsp.sdk.g.h.a;

/* loaded from: classes2.dex */
public class b {

    /* renamed from: e  reason: collision with root package name */
    public static String f6698e = "SDI";

    /* renamed from: f  reason: collision with root package name */
    public static String f6699f = "SI";

    /* renamed from: a  reason: collision with root package name */
    public AbstractC0062b f6700a;

    /* renamed from: b  reason: collision with root package name */
    public ServiceConnection f6701b;

    /* renamed from: c  reason: collision with root package name */
    public Context f6702c;

    /* renamed from: d  reason: collision with root package name */
    public com.tencent.qmsp.sdk.g.h.a f6703d;

    /* loaded from: classes2.dex */
    public class a implements ServiceConnection {
        public a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            synchronized (this) {
                b.this.f6703d = a.AbstractBinderC0060a.a(iBinder);
                if (b.this.f6700a != null) {
                    b.this.f6700a.a(b.this);
                }
                StringBuilder sb = new StringBuilder();
                sb.append(b.f6699f);
                sb.append(" Service onServiceConnected");
                c.c(sb.toString());
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            b.this.f6703d = null;
            c.c(b.f6699f + " Service onServiceDisconnected");
        }
    }

    /* renamed from: com.tencent.qmsp.sdk.g.h.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public interface AbstractC0062b {
        void a(b bVar);
    }

    public b(Context context, AbstractC0062b bVar) {
        this.f6700a = null;
        this.f6702c = null;
        if (context != null) {
            this.f6702c = context;
            this.f6700a = bVar;
            this.f6701b = new a();
            return;
        }
        throw new NullPointerException("Context can not be null.");
    }

    public String a() {
        String str;
        StringBuilder sb;
        Context context = this.f6702c;
        if (context != null) {
            String packageName = context.getPackageName();
            c.a(f6699f + "apackage：" + packageName);
            if (packageName == null || packageName.equals("")) {
                sb = new StringBuilder();
                sb.append(f6699f);
                str = " input package is null!";
            } else {
                try {
                    if (this.f6703d == null) {
                        return null;
                    }
                    String a2 = this.f6703d.a(packageName);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(f6699f);
                    sb2.append(" getAAID Package: ");
                    sb2.append(packageName);
                    c.a(sb2.toString());
                    return a2;
                } catch (Exception unused) {
                    sb = new StringBuilder();
                    sb.append(f6699f);
                    str = " geta error, RemoteException!";
                }
            }
            sb.append(str);
            c.c(sb.toString());
            return null;
        }
        c.c(f6699f + " Context is null.");
        throw new IllegalArgumentException("Context is null, must be new SxCore first");
    }

    public String b() {
        if (this.f6702c != null) {
            try {
                if (this.f6703d == null) {
                    return null;
                }
                String a2 = this.f6703d.a();
                StringBuilder sb = new StringBuilder();
                sb.append(f6698e);
                sb.append(" geto call");
                c.c(sb.toString());
                return a2;
            } catch (Exception e2) {
                c.c(f6699f + " geto error, RemoteException!");
                e2.printStackTrace();
                return null;
            }
        } else {
            c.c(f6699f + " Context is null.");
            throw new IllegalArgumentException("Context is null, must be new SxCore first");
        }
    }

    public void c() {
        StringBuilder sb;
        String str;
        Intent intent = new Intent();
        intent.setClassName("com.samsung.android.deviceidservice", "com.samsung.android.deviceidservice.DeviceIdService");
        if (this.f6702c.bindService(intent, this.f6701b, 1)) {
            sb = new StringBuilder();
            sb.append(f6699f);
            str = " bindService Successful!";
        } else {
            this.f6700a.a(this);
            sb = new StringBuilder();
            sb.append(f6699f);
            str = " bindService Failed!";
        }
        sb.append(str);
        c.c(sb.toString());
    }

    public boolean d() {
        try {
            if (this.f6703d == null) {
                StringBuilder sb = new StringBuilder();
                sb.append(f6699f);
                sb.append(" Device not support opendeviceid");
                c.c(sb.toString());
                return false;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(f6699f);
            sb2.append(" Device support opendeviceid");
            c.c(sb2.toString());
            return true;
        } catch (Exception unused) {
            c.c(f6699f + " isSupport error, RemoteException!");
            return false;
        }
    }

    public void e() {
        try {
            this.f6702c.unbindService(this.f6701b);
            StringBuilder sb = new StringBuilder();
            sb.append(f6699f);
            sb.append(" unBind Service successful");
            c.c(sb.toString());
        } catch (IllegalArgumentException unused) {
            c.c(f6699f + " unBind Service exception");
        }
        this.f6703d = null;
    }
}
