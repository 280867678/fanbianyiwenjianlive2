package org.repackage.com.zui.opendeviceidlibrary;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import java.util.Objects;
import org.repackage.com.zui.deviceidservice.IDeviceidInterface;

/* loaded from: classes2.dex */
public class OpenDeviceId {

    /* renamed from: c */
    private static String f28084c = "OpenDeviceId library";

    /* renamed from: d */
    private static boolean f28085d = false;

    /* renamed from: b */
    private IDeviceidInterface f28087b;

    /* renamed from: e */
    private ServiceConnection f28088e;

    /* renamed from: a */
    private Context f28086a = null;

    /* renamed from: f */
    private CallBack f28089f = null;

    /* loaded from: classes2.dex */
    public interface CallBack<T> {
        /* renamed from: a */
        void mo26535a(T t, OpenDeviceId openDeviceId);
    }

    /* renamed from: a */
    public void m32871a(String str) {
        if (f28085d) {
            Log.i(f28084c, str);
        }
    }

    /* renamed from: b */
    private void m32873b(String str) {
        if (f28085d) {
            Log.e(f28084c, str);
        }
    }

    /* renamed from: a */
    public int mo26525a(Context context, CallBack<String> callBack) {
        Objects.requireNonNull(context, "Context can not be null.");
        this.f28086a = context;
        this.f28089f = callBack;
        this.f28088e = new ServiceConnection() { // from class: org.repackage.com.zui.opendeviceidlibrary.OpenDeviceId.1
            {
                OpenDeviceId.this = this;
            }

            @Override // android.content.ServiceConnection
            public synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                OpenDeviceId.this.f28087b = IDeviceidInterface.Stub.m32861a(iBinder);
                if (OpenDeviceId.this.f28089f != null) {
                    OpenDeviceId.this.f28089f.mo26535a("Deviceid Service Connected", OpenDeviceId.this);
                }
                OpenDeviceId.this.m32871a("Service onServiceConnected");
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName componentName) {
                OpenDeviceId.this.f28087b = null;
                OpenDeviceId.this.m32871a("Service onServiceDisconnected");
            }
        };
        Intent intent = new Intent();
        intent.setClassName("org.repackage.com.zui.deviceidservice", "org.repackage.com.zui.deviceidservice.DeviceidService");
        if (this.f28086a.bindService(intent, this.f28088e, 1)) {
            m32871a("bindService Successful!");
            return 1;
        }
        m32871a("bindService Failed!");
        return -1;
    }

    /* renamed from: a */
    public String mo26526a() {
        if (this.f28086a == null) {
            m32873b("Context is null.");
            throw new IllegalArgumentException("Context is null, must be new OpenDeviceId first");
        }
        try {
            IDeviceidInterface iDeviceidInterface = this.f28087b;
            if (iDeviceidInterface == null) {
                return null;
            }
            return iDeviceidInterface.mo26515a();
        } catch (RemoteException e) {
            m32873b("getOAID error, RemoteException!");
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public void mo26527a(boolean z) {
        f28085d = z;
    }

    /* renamed from: b */
    public String mo26528b() {
        if (this.f28086a == null) {
            m32873b("Context is null.");
            throw new IllegalArgumentException("Context is null, must be new OpenDeviceId first");
        }
        try {
            IDeviceidInterface iDeviceidInterface = this.f28087b;
            if (iDeviceidInterface == null) {
                return null;
            }
            return iDeviceidInterface.mo26517b();
        } catch (RemoteException e) {
            m32873b("getUDID error, RemoteException!");
            e.printStackTrace();
            return null;
        } catch (Exception e2) {
            m32873b("getUDID error, Exception!");
            e2.printStackTrace();
            return null;
        }
    }

    /* renamed from: c */
    public boolean mo26529c() {
        try {
            if (this.f28087b == null) {
                return false;
            }
            m32871a("Device support opendeviceid");
            return this.f28087b.mo26519c();
        } catch (RemoteException unused) {
            m32873b("isSupport error, RemoteException!");
            return false;
        }
    }

    /* renamed from: d */
    public String mo26530d() {
        Context context = this.f28086a;
        if (context == null) {
            m32871a("Context is null.");
            throw new IllegalArgumentException("Context is null, must be new OpenDeviceId first");
        }
        String packageName = context.getPackageName();
        m32871a("liufeng, getVAID package：" + packageName);
        if (packageName == null || packageName.equals("")) {
            m32871a("input package is null!");
            return null;
        }
        try {
            IDeviceidInterface iDeviceidInterface = this.f28087b;
            if (iDeviceidInterface == null) {
                return null;
            }
            return iDeviceidInterface.mo26516a(packageName);
        } catch (RemoteException e) {
            m32873b("getVAID error, RemoteException!");
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: e */
    public String mo26531e() {
        Context context = this.f28086a;
        if (context == null) {
            m32871a("Context is null.");
            throw new IllegalArgumentException("Context is null, must be new OpenDeviceId first");
        }
        String packageName = context.getPackageName();
        m32871a("liufeng, getAAID package：" + packageName);
        String str = null;
        if (packageName == null || packageName.equals("")) {
            m32871a("input package is null!");
            return null;
        }
        try {
            IDeviceidInterface iDeviceidInterface = this.f28087b;
            if (iDeviceidInterface == null) {
                return null;
            }
            str = iDeviceidInterface.mo26518b(packageName);
            return ((str == null || "".equals(str)) && this.f28087b.mo26520c(packageName)) ? this.f28087b.mo26518b(packageName) : str;
        } catch (RemoteException unused) {
            m32873b("getAAID error, RemoteException!");
            return str;
        }
    }

    /* renamed from: f */
    public void mo26532f() {
        try {
            this.f28086a.unbindService(this.f28088e);
            m32871a("unBind Service successful");
        } catch (IllegalArgumentException unused) {
            m32873b("unBind Service exception");
        }
        this.f28087b = null;
    }
}
