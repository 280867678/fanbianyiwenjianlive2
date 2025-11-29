package com.tencent.qmsp.sdk.p046g.p049c;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.slzhibo.library.utils.ConstantUtils;
import com.tencent.qmsp.sdk.base.C3503c;
import com.tencent.qmsp.sdk.p046g.p049c.AbstractC3591a;

/* renamed from: com.tencent.qmsp.sdk.g.c.c */
/* loaded from: classes2.dex */
public class C3595c {

    /* renamed from: e */
    public static String f10665e = "LXOP";

    /* renamed from: a */
    public Context f10666a;

    /* renamed from: b */
    public AbstractC3591a f10667b;

    /* renamed from: c */
    public ServiceConnection f10668c;

    /* renamed from: d */
    public AbstractC3597b f10669d;

    /* renamed from: com.tencent.qmsp.sdk.g.c.c$a */
    /* loaded from: classes2.dex */
    public class ServiceConnectionC3596a implements ServiceConnection {
        public ServiceConnectionC3596a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            synchronized (this) {
                C3595c.this.f10667b = AbstractC3591a.AbstractBinderC3592a.m12081a(iBinder);
                if (C3595c.this.f10669d != null) {
                    C3595c.this.f10669d.mo12070a(C3595c.this);
                }
                C3595c.this.m12073b("Service onServiceConnected");
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            C3595c cVar = C3595c.this;
            cVar.f10667b = null;
            cVar.m12073b("Service onServiceDisconnected");
        }
    }

    /* renamed from: com.tencent.qmsp.sdk.g.c.c$b */
    /* loaded from: classes2.dex */
    public interface AbstractC3597b {
        /* renamed from: a */
        void mo12070a(C3595c cVar);
    }

    public C3595c(Context context, AbstractC3597b bVar) {
        String str;
        this.f10666a = null;
        this.f10669d = null;
        if (context != null) {
            this.f10666a = context;
            this.f10669d = bVar;
            this.f10668c = new ServiceConnectionC3596a();
            Intent intent = new Intent();
            intent.setClassName("com.zui.deviceidservice", "com.zui.deviceidservice.DeviceidService");
            if (this.f10666a.bindService(intent, this.f10668c, 1)) {
                str = "bindService Successful!";
            } else {
                AbstractC3597b bVar2 = this.f10669d;
                if (bVar2 != null) {
                    bVar2.mo12070a(this);
                }
                str = "bindService Failed!!!";
            }
            m12073b(str);
            return;
        }
        throw new NullPointerException("Context can not be null.");
    }

    /* renamed from: a */
    private void m12075a(String str) {
        C3503c.m12335b(f10665e + ConstantUtils.PLACEHOLDER_STR_ONE + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m12073b(String str) {
        C3503c.m12337a(f10665e + ConstantUtils.PLACEHOLDER_STR_ONE + str);
    }

    /* renamed from: a */
    public String m12077a() {
        if (this.f10666a != null) {
            try {
                if (this.f10667b != null) {
                    return this.f10667b.mo12078g();
                }
                return null;
            } catch (Exception e) {
                m12075a("getOAID error, RemoteException!");
                e.printStackTrace();
                return null;
            }
        } else {
            m12075a("Context is null.");
            throw new IllegalArgumentException("Context is null, must be new OpenDeviceId first");
        }
    }

    /* renamed from: b */
    public boolean m12074b() {
        try {
            if (this.f10667b == null) {
                return false;
            }
            m12073b("Device support opendeviceid");
            return this.f10667b.mo12079c();
        } catch (Exception unused) {
            m12075a("isSupport error, RemoteException!");
            return false;
        }
    }

    /* renamed from: c */
    public String m12072c() {
        Context context = this.f10666a;
        if (context != null) {
            String packageName = context.getPackageName();
            m12073b("liufeng, getAAID package：" + packageName);
            if (packageName == null || packageName.equals("")) {
                m12073b("input package is null!");
                return null;
            }
            try {
                if (this.f10667b != null) {
                    return this.f10667b.mo12080b(packageName);
                }
                return null;
            } catch (Exception unused) {
                m12075a("getAAID error, RemoteException!");
                return null;
            }
        } else {
            m12073b("Context is null.");
            throw new IllegalArgumentException("Context is null, must be new OpenDeviceId first");
        }
    }

    /* renamed from: d */
    public void m12071d() {
        try {
            this.f10666a.unbindService(this.f10668c);
            m12073b("unBind Service successful");
        } catch (IllegalArgumentException unused) {
            m12075a("unBind Service exception");
        }
        this.f10667b = null;
    }
}
