package com.wilbur.clingdemo.p439d;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import com.wilbur.clingdemo.p437b.C16607a;
import com.wilbur.clingdemo.p437b.C16608b;
import com.wilbur.clingdemo.p438c.C16619e;
import java.util.ArrayList;
import java.util.List;
import org.fourthline.cling.android.AndroidUpnpService;
import org.fourthline.cling.controlpoint.ControlPoint;
import org.fourthline.cling.model.meta.Device;
import org.fourthline.cling.registry.DefaultRegistryListener;
import org.fourthline.cling.registry.RegistryListener;

/* renamed from: com.wilbur.clingdemo.d.a */
/* loaded from: classes5.dex */
public class C16620a {

    /* renamed from: c */
    private Context f52252c;

    /* renamed from: d */
    private List<C16608b> f52253d;

    /* renamed from: f */
    private List<C16607a> f52255f;

    /* renamed from: g */
    private RegistryListener f52256g;

    /* renamed from: a */
    private AndroidUpnpService f52250a = null;

    /* renamed from: b */
    private C16619e f52251b = null;

    /* renamed from: e */
    private boolean f52254e = false;

    /* renamed from: h */
    private ServiceConnection f52257h = null;

    /* renamed from: i */
    private ControlPoint f52258i = null;

    public C16620a(Context context, DefaultRegistryListener defaultRegistryListener) {
        this.f52253d = null;
        this.f52255f = null;
        this.f52256g = null;
        this.f52252c = context;
        this.f52253d = new ArrayList();
        this.f52255f = new ArrayList();
        this.f52256g = defaultRegistryListener;
    }

    /* renamed from: a */
    public ControlPoint m22195a() {
        return this.f52258i;
    }

    /* renamed from: a */
    public void m22189a(AndroidUpnpService androidUpnpService) {
        this.f52250a = androidUpnpService;
    }

    /* renamed from: b */
    public C16619e m22186b() {
        return this.f52251b;
    }

    /* renamed from: a */
    public void m22194a(C16619e eVar) {
        this.f52251b = eVar;
    }

    /* renamed from: c */
    public ServiceConnection m22183c() {
        return this.f52257h;
    }

    /* renamed from: d */
    public void m22181d() {
        this.f52257h = new ServiceConnection() { // from class: com.wilbur.clingdemo.d.a.1
            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                C16620a.this.m22189a((AndroidUpnpService) iBinder);
                if (C16620a.this.f52251b == null) {
                    try {
                        Log.i("ManagerDLNA", "onServiceConnected 1");
                        C16620a.this.f52251b = new C16619e(C16620a.this.f52252c);
                        Log.i("ManagerDLNA", "onServiceConnected 2");
                        C16620a.this.f52250a.getRegistry().addDevice(C16620a.this.f52251b.m22198a());
                        C16620a.this.m22188a(C16620a.this.f52251b.m22198a());
                        Log.i("ManagerDLNA", "onServiceConnected 3");
                        C16620a.this.f52250a.getRegistry().addListener(C16620a.this.f52256g);
                        C16620a.this.f52258i = C16620a.this.f52250a.getControlPoint();
                        C16620a.this.f52250a.getControlPoint().search();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName componentName) {
                C16620a.this.f52250a = null;
                C16620a.this.m22187a(false);
            }
        };
    }

    /* renamed from: a */
    public void m22188a(Device device) {
        C16608b bVar = new C16608b();
        bVar.m22242a(m22184b(device));
        bVar.m22241a(device);
        this.f52253d.add(bVar);
    }

    /* renamed from: b */
    public String m22184b(Device device) {
        if (device.getDetails() == null || device.getDetails().getFriendlyName() == null) {
            return device.getDisplayString();
        }
        return device.getDetails().getFriendlyName();
    }

    /* renamed from: e */
    public boolean m22179e() {
        return this.f52254e;
    }

    /* renamed from: a */
    public void m22187a(boolean z) {
        this.f52254e = z;
    }
}
