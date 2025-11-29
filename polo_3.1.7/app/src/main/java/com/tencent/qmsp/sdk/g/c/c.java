package com.tencent.qmsp.sdk.g.c;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.slzhibo.library.utils.ConstantUtils;
import com.tencent.qmsp.sdk.g.c.a;

/* loaded from: classes2.dex */
public class c {

    /* renamed from: e  reason: collision with root package name */
    public static String f6648e = "LXOP";

    /* renamed from: a  reason: collision with root package name */
    public Context f6649a;

    /* renamed from: b  reason: collision with root package name */
    public com.tencent.qmsp.sdk.g.c.a f6650b;

    /* renamed from: c  reason: collision with root package name */
    public ServiceConnection f6651c;

    /* renamed from: d  reason: collision with root package name */
    public b f6652d;

    /* loaded from: classes2.dex */
    public class a implements ServiceConnection {
        public a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            synchronized (this) {
                c.this.f6650b = a.AbstractBinderC0055a.a(iBinder);
                if (c.this.f6652d != null) {
                    c.this.f6652d.a(c.this);
                }
                c.this.b("Service onServiceConnected");
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            c cVar = c.this;
            cVar.f6650b = null;
            cVar.b("Service onServiceDisconnected");
        }
    }

    /* loaded from: classes2.dex */
    public interface b {
        void a(c cVar);
    }

    public c(Context context, b bVar) {
        String str;
        this.f6649a = null;
        this.f6652d = null;
        if (context != null) {
            this.f6649a = context;
            this.f6652d = bVar;
            this.f6651c = new a();
            Intent intent = new Intent();
            intent.setClassName("com.zui.deviceidservice", "com.zui.deviceidservice.DeviceidService");
            if (this.f6649a.bindService(intent, this.f6651c, 1)) {
                str = "bindService Successful!";
            } else {
                b bVar2 = this.f6652d;
                if (bVar2 != null) {
                    bVar2.a(this);
                }
                str = "bindService Failed!!!";
            }
            b(str);
            return;
        }
        throw new NullPointerException("Context can not be null.");
    }

    private void a(String str) {
        com.tencent.qmsp.sdk.base.c.b(f6648e + ConstantUtils.PLACEHOLDER_STR_ONE + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str) {
        com.tencent.qmsp.sdk.base.c.a(f6648e + ConstantUtils.PLACEHOLDER_STR_ONE + str);
    }

    public String a() {
        if (this.f6649a != null) {
            try {
                if (this.f6650b != null) {
                    return this.f6650b.g();
                }
                return null;
            } catch (Exception e2) {
                a("getOAID error, RemoteException!");
                e2.printStackTrace();
                return null;
            }
        } else {
            a("Context is null.");
            throw new IllegalArgumentException("Context is null, must be new OpenDeviceId first");
        }
    }

    public boolean b() {
        try {
            if (this.f6650b == null) {
                return false;
            }
            b("Device support opendeviceid");
            return this.f6650b.c();
        } catch (Exception unused) {
            a("isSupport error, RemoteException!");
            return false;
        }
    }

    public String c() {
        Context context = this.f6649a;
        if (context != null) {
            String packageName = context.getPackageName();
            b("liufeng, getAAID package：" + packageName);
            if (packageName == null || packageName.equals("")) {
                b("input package is null!");
                return null;
            }
            try {
                if (this.f6650b != null) {
                    return this.f6650b.b(packageName);
                }
                return null;
            } catch (Exception unused) {
                a("getAAID error, RemoteException!");
                return null;
            }
        } else {
            b("Context is null.");
            throw new IllegalArgumentException("Context is null, must be new OpenDeviceId first");
        }
    }

    public void d() {
        try {
            this.f6649a.unbindService(this.f6651c);
            b("unBind Service successful");
        } catch (IllegalArgumentException unused) {
            a("unBind Service exception");
        }
        this.f6650b = null;
    }
}
