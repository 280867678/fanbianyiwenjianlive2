package com.vivo.push;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.text.TextUtils;
import com.tencent.imsdk.BaseConstants;
import com.vivo.p417a.IPCInvoke;
import com.vivo.push.p424g.C4596ad;
import com.vivo.push.p424g.C4598s;
import com.vivo.push.p424g.PushPackageUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.vivo.push.e */
/* loaded from: classes2.dex */
public final class IPCManager implements ServiceConnection {

    /* renamed from: a */
    private static final Object f19145a = new Object();

    /* renamed from: b */
    private static Map<String, IPCManager> f19146b = new HashMap();

    /* renamed from: c */
    private boolean f19147c;

    /* renamed from: d */
    private String f19148d;

    /* renamed from: e */
    private Context f19149e;

    /* renamed from: g */
    private volatile IPCInvoke f19151g;

    /* renamed from: i */
    private String f19153i;

    /* renamed from: j */
    private Handler f19154j;

    /* renamed from: h */
    private Object f19152h = new Object();

    /* renamed from: f */
    private AtomicInteger f19150f = new AtomicInteger(1);

    private IPCManager(Context context, String str) {
        this.f19148d = null;
        this.f19154j = null;
        this.f19149e = context;
        this.f19153i = str;
        boolean z = true;
        this.f19154j = new Handler(Looper.getMainLooper(), new C4595f(this));
        this.f19148d = PushPackageUtils.m5112b(context);
        if (TextUtils.isEmpty(this.f19148d) || TextUtils.isEmpty(this.f19153i)) {
            Context context2 = this.f19149e;
            C4598s.m5124c(context2, "init error : push pkgname is " + this.f19148d + " ; action is " + this.f19153i);
            this.f19147c = false;
            return;
        }
        this.f19147c = C4596ad.m5215a(context, this.f19148d) < 1260 ? false : z;
        m5287b();
    }

    /* renamed from: a */
    public static IPCManager m5290a(Context context, String str) {
        IPCManager eVar = f19146b.get(str);
        if (eVar == null) {
            synchronized (f19145a) {
                eVar = f19146b.get(str);
                if (eVar == null) {
                    eVar = new IPCManager(context, str);
                    f19146b.put(str, eVar);
                }
            }
        }
        return eVar;
    }

    /* renamed from: a */
    public final boolean m5292a() {
        this.f19148d = PushPackageUtils.m5112b(this.f19149e);
        boolean z = false;
        if (TextUtils.isEmpty(this.f19148d)) {
            C4598s.m5124c(this.f19149e, "push pkgname is null");
            return false;
        }
        if (C4596ad.m5215a(this.f19149e, this.f19148d) >= 1260) {
            z = true;
        }
        this.f19147c = z;
        return this.f19147c;
    }

    /* renamed from: b */
    private void m5287b() {
        int i = this.f19150f.get();
        C4598s.m5122d("AidlManager", "Enter connect, Connection Status: ".concat(String.valueOf(i)));
        if (i != 4 && i != 2 && i != 3 && i != 5 && this.f19147c) {
            m5291a(2);
            if (!m5285c()) {
                m5291a(1);
                C4598s.m5133a("AidlManager", "bind core service fail");
                return;
            }
            m5283d();
        }
    }

    /* renamed from: c */
    private boolean m5285c() {
        Intent intent = new Intent(this.f19153i);
        intent.setPackage(this.f19148d);
        try {
            return this.f19149e.bindService(intent, this, 1);
        } catch (Exception e) {
            C4598s.m5132a("AidlManager", "bind core error", e);
            return false;
        }
    }

    /* renamed from: d */
    private void m5283d() {
        this.f19154j.removeMessages(1);
        this.f19154j.sendEmptyMessageDelayed(1, 3000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m5291a(int i) {
        this.f19150f.set(i);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        m5282e();
        this.f19151g = IPCInvoke.AbstractBinderC4578a.m5402a(iBinder);
        if (this.f19151g == null) {
            C4598s.m5122d("AidlManager", "onServiceConnected error : aidl must not be null.");
            m5281f();
            this.f19150f.set(1);
            return;
        }
        if (this.f19150f.get() == 2) {
            m5291a(4);
        } else if (this.f19150f.get() != 4) {
            m5281f();
        }
        synchronized (this.f19152h) {
            this.f19152h.notifyAll();
        }
    }

    /* renamed from: e */
    private void m5282e() {
        this.f19154j.removeMessages(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m5281f() {
        try {
            this.f19149e.unbindService(this);
        } catch (Exception e) {
            C4598s.m5133a("AidlManager", "On unBindServiceException:" + e.getMessage());
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f19151g = null;
        m5291a(1);
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        C4598s.m5126b("AidlManager", "onBindingDied : ".concat(String.valueOf(componentName)));
    }

    /* renamed from: a */
    public final boolean m5289a(Bundle bundle) {
        m5287b();
        if (this.f19150f.get() == 2) {
            synchronized (this.f19152h) {
                try {
                    this.f19152h.wait(2000L);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
        try {
            int i = this.f19150f.get();
            if (i == 4) {
                this.f19154j.removeMessages(2);
                this.f19154j.sendEmptyMessageDelayed(2, BaseConstants.DEFAULT_MSG_TIMEOUT);
                this.f19151g.mo5401a(bundle, null);
                return true;
            }
            C4598s.m5122d("AidlManager", "invoke error : connect status = ".concat(String.valueOf(i)));
            return false;
        } catch (Exception e2) {
            C4598s.m5132a("AidlManager", "invoke error ", e2);
            int i2 = this.f19150f.get();
            C4598s.m5122d("AidlManager", "Enter disconnect, Connection Status: ".concat(String.valueOf(i2)));
            switch (i2) {
                case 1:
                default:
                    return false;
                case 2:
                    m5282e();
                    m5291a(1);
                    return false;
                case 3:
                    m5291a(1);
                    return false;
                case 4:
                    m5291a(1);
                    m5281f();
                    return false;
            }
        }
    }
}
