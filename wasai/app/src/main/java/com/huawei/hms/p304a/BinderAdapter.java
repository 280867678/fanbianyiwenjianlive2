package com.huawei.hms.p304a;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.huawei.hms.p313c.BindingFailedResolution;
import com.huawei.hms.p331i.C3419n;
import com.huawei.hms.support.p344d.HMSLog;

/* renamed from: com.huawei.hms.a.c */
/* loaded from: classes.dex */
public class BinderAdapter implements ServiceConnection {

    /* renamed from: e */
    private static final Object f15331e = new Object();

    /* renamed from: a */
    private Context f15332a;

    /* renamed from: b */
    private String f15333b;

    /* renamed from: c */
    private String f15334c;

    /* renamed from: d */
    private AbstractC3225a f15335d;

    /* renamed from: f */
    private Handler f15336f = null;

    /* compiled from: BinderAdapter.java */
    /* renamed from: com.huawei.hms.a.c$a */
    /* loaded from: classes.dex */
    public interface AbstractC3225a {
        /* renamed from: a */
        void mo9144a(int i);

        /* renamed from: a */
        void mo9143a(int i, PendingIntent pendingIntent);

        /* renamed from: a */
        void mo9142a(ComponentName componentName);

        /* renamed from: a */
        void mo9141a(ComponentName componentName, IBinder iBinder);
    }

    public BinderAdapter(Context context, String str, String str2) {
        this.f15332a = context;
        this.f15333b = str;
        this.f15334c = str2;
    }

    /* renamed from: a */
    public void m9345a() {
        C3419n.m8223a(this.f15332a, this);
    }

    /* renamed from: a */
    public void m9344a(AbstractC3225a aVar) {
        if (aVar != null) {
            this.f15335d = aVar;
            m9340d();
        }
    }

    /* renamed from: b */
    private void m9342b() {
        Handler handler = this.f15336f;
        if (handler != null) {
            handler.removeMessages(1001);
        } else {
            this.f15336f = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.huawei.hms.a.c.1
                @Override // android.os.Handler.Callback
                public boolean handleMessage(Message message) {
                    if (message == null || message.what != 1001) {
                        return false;
                    }
                    HMSLog.m7975d("BinderAdapter", "In connect, bind core service time out");
                    BinderAdapter.this.m9341c();
                    return true;
                }
            });
        }
        this.f15336f.sendEmptyMessageDelayed(1001, 5000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m9341c() {
        AbstractC3225a g = m9337g();
        if (g != null) {
            g.mo9144a(-1);
        }
    }

    /* renamed from: d */
    private void m9340d() {
        if (TextUtils.isEmpty(this.f15333b) || TextUtils.isEmpty(this.f15334c)) {
            m9339e();
        }
        Intent intent = new Intent(this.f15333b);
        intent.setPackage(this.f15334c);
        synchronized (f15331e) {
            if (this.f15332a.bindService(intent, this, 1)) {
                m9342b();
            } else {
                m9339e();
            }
        }
    }

    /* renamed from: e */
    private void m9339e() {
        HMSLog.m7975d("BinderAdapter", "In connect, bind core service fail");
        ComponentName componentName = new ComponentName(this.f15332a.getApplicationInfo().packageName, "com.huawei.hms.activity.BridgeActivity");
        Intent intent = new Intent();
        intent.setComponent(componentName);
        intent.putExtra("intent.extra.DELEGATE_CLASS_OBJECT", BindingFailedResolution.class.getName());
        this.f15335d.mo9143a(-1, PendingIntent.getActivity(this.f15332a, 11, intent, 134217728));
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        HMSLog.m7977b("BinderAdapter", "Enter onServiceConnected.");
        m9338f();
        AbstractC3225a g = m9337g();
        if (g != null) {
            g.mo9141a(componentName, iBinder);
        }
    }

    /* renamed from: f */
    private void m9338f() {
        synchronized (f15331e) {
            if (this.f15336f != null) {
                this.f15336f.removeMessages(1001);
                this.f15336f = null;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        HMSLog.m7977b("BinderAdapter", "Enter onServiceDisconnected.");
        AbstractC3225a g = m9337g();
        if (g != null) {
            g.mo9142a(componentName);
        }
    }

    /* renamed from: g */
    private AbstractC3225a m9337g() {
        return this.f15335d;
    }
}
