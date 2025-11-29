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
    private static String f31831c = "OpenDeviceId library";

    /* renamed from: d */
    private static boolean f31832d = false;

    /* renamed from: b */
    private IDeviceidInterface f31834b;

    /* renamed from: e */
    private ServiceConnection f31835e;

    /* renamed from: a */
    private Context f31833a = null;

    /* renamed from: f */
    private CallBack f31836f = null;

    /* loaded from: classes2.dex */
    public interface CallBack<T> {
        /* renamed from: a */
        void m19a(T t, OpenDeviceId openDeviceId);
    }

    /* renamed from: a */
    public void m30a(String str) {
        if (f31832d) {
            Log.i(f31831c, str);
        }
    }

    /* renamed from: b */
    private void m24b(String str) {
        if (f31832d) {
            Log.e(f31831c, str);
        }
    }

    /* renamed from: a */
    public int m31a(Context context, CallBack<String> callBack) {
        Objects.requireNonNull(context, "Context can not be null.");
        this.f31833a = context;
        this.f31836f = callBack;
        this.f31835e = new ServiceConnection() { // from class: org.repackage.com.zui.opendeviceidlibrary.OpenDeviceId.1
            {
                OpenDeviceId.this = this;
            }

            @Override // android.content.ServiceConnection
            public synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                OpenDeviceId.this.f31834b = IDeviceidInterface.Stub.m40a(iBinder);
                if (OpenDeviceId.this.f31836f != null) {
                    OpenDeviceId.this.f31836f.m19a("Deviceid Service Connected", OpenDeviceId.this);
                }
                OpenDeviceId.this.m30a("Service onServiceConnected");
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName componentName) {
                OpenDeviceId.this.f31834b = null;
                OpenDeviceId.this.m30a("Service onServiceDisconnected");
            }
        };
        Intent intent = new Intent();
        intent.setClassName("org.repackage.com.zui.deviceidservice", "org.repackage.com.zui.deviceidservice.DeviceidService");
        if (this.f31833a.bindService(intent, this.f31835e, 1)) {
            m30a("bindService Successful!");
            return 1;
        }
        m30a("bindService Failed!");
        return -1;
    }

    /* renamed from: a */
    public String m32a() {
        if (this.f31833a == null) {
            m24b("Context is null.");
            throw new IllegalArgumentException("Context is null, must be new OpenDeviceId first");
        }
        try {
            IDeviceidInterface iDeviceidInterface = this.f31834b;
            if (iDeviceidInterface == null) {
                return null;
            }
            return iDeviceidInterface.mo39a();
        } catch (RemoteException e) {
            m24b("getOAID error, RemoteException!");
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public void m26a(boolean z) {
        f31832d = z;
    }

    /* renamed from: b */
    public String m25b() {
        if (this.f31833a == null) {
            m24b("Context is null.");
            throw new IllegalArgumentException("Context is null, must be new OpenDeviceId first");
        }
        try {
            IDeviceidInterface iDeviceidInterface = this.f31834b;
            if (iDeviceidInterface == null) {
                return null;
            }
            return iDeviceidInterface.mo37b();
        } catch (RemoteException e) {
            m24b("getUDID error, RemoteException!");
            e.printStackTrace();
            return null;
        } catch (Exception e2) {
            m24b("getUDID error, Exception!");
            e2.printStackTrace();
            return null;
        }
    }

    /* renamed from: c */
    public boolean m23c() {
        try {
            if (this.f31834b == null) {
                return false;
            }
            m30a("Device support opendeviceid");
            return this.f31834b.mo35c();
        } catch (RemoteException unused) {
            m24b("isSupport error, RemoteException!");
            return false;
        }
    }

    /* renamed from: d */
    public String m22d() {
        Context context = this.f31833a;
        if (context == null) {
            m30a("Context is null.");
            throw new IllegalArgumentException("Context is null, must be new OpenDeviceId first");
        }
        String packageName = context.getPackageName();
        m30a("liufeng, getVAID package：" + packageName);
        if (packageName == null || packageName.equals("")) {
            m30a("input package is null!");
            return null;
        }
        try {
            IDeviceidInterface iDeviceidInterface = this.f31834b;
            if (iDeviceidInterface == null) {
                return null;
            }
            return iDeviceidInterface.mo38a(packageName);
        } catch (RemoteException e) {
            m24b("getVAID error, RemoteException!");
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: e */
    public String m21e() {
        Context context = this.f31833a;
        if (context == null) {
            m30a("Context is null.");
            throw new IllegalArgumentException("Context is null, must be new OpenDeviceId first");
        }
        String packageName = context.getPackageName();
        m30a("liufeng, getAAID package：" + packageName);
        String str = null;
        if (packageName == null || packageName.equals("")) {
            m30a("input package is null!");
            return null;
        }
        try {
            IDeviceidInterface iDeviceidInterface = this.f31834b;
            if (iDeviceidInterface == null) {
                return null;
            }
            str = iDeviceidInterface.mo36b(packageName);
            return ((str == null || "".equals(str)) && this.f31834b.mo34c(packageName)) ? this.f31834b.mo36b(packageName) : str;
        } catch (RemoteException unused) {
            m24b("getAAID error, RemoteException!");
            return str;
        }
    }

    /* renamed from: f */
    public void m20f() {
        try {
            this.f31833a.unbindService(this.f31835e);
            m30a("unBind Service successful");
        } catch (IllegalArgumentException unused) {
            m24b("unBind Service exception");
        }
        this.f31834b = null;
    }
}
