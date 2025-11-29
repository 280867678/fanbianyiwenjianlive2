package com.huawei.hms.p313c;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.view.KeyEvent;
import com.huawei.hms.activity.IBridgeActivityDelegate;
import com.huawei.hms.p330h.AbstractDialog;
import com.huawei.hms.p330h.AbstractPromptDialog;
import com.huawei.hms.p331i.C3419n;
import com.huawei.hms.p331i.HMSPackageManager;
import com.huawei.hms.p331i.ResourceLoaderUtil;
import com.huawei.hms.support.p344d.HMSLog;

/* renamed from: com.huawei.hms.c.b */
/* loaded from: classes.dex */
public class BindingFailedResolution implements ServiceConnection, IBridgeActivityDelegate {

    /* renamed from: a */
    private static final Object f15398a = new Object();

    /* renamed from: b */
    private Activity f15399b;

    /* renamed from: d */
    private C3236a f15401d;

    /* renamed from: c */
    private boolean f15400c = true;

    /* renamed from: e */
    private Handler f15402e = null;

    /* renamed from: f */
    private Handler f15403f = null;

    /* renamed from: c */
    public int m9267c() {
        return 2003;
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    /* renamed from: a */
    public void mo7833a(Activity activity) {
        this.f15399b = activity;
        BindingFailedResolveMgr.f15457a.m9203a(this.f15399b);
        m9265e();
        m9269b(activity);
    }

    /* renamed from: e */
    private void m9265e() {
        Handler handler = this.f15403f;
        if (handler != null) {
            handler.removeMessages(3);
        } else {
            this.f15403f = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.huawei.hms.c.b.1
                @Override // android.os.Handler.Callback
                public boolean handleMessage(Message message) {
                    if (message == null || message.what != 3) {
                        return false;
                    }
                    BindingFailedResolution.this.m9274a(8);
                    return true;
                }
            });
        }
        this.f15403f.sendEmptyMessageDelayed(3, 2000L);
    }

    /* renamed from: b */
    private void m9269b(Activity activity) {
        Intent intent = new Intent();
        intent.setClassName(HMSPackageManager.m8279a(activity.getApplicationContext()).m8277b(), "com.huawei.hms.core.activity.JumpActivity");
        HMSLog.m7977b("BindingFailedResolution", "onBridgeActivityCreate：try to start HMS");
        try {
            activity.startActivityForResult(intent, m9267c());
        } catch (Throwable th) {
            HMSLog.m7975d("BindingFailedResolution", "ActivityNotFoundException：" + th.getMessage());
            Handler handler = this.f15403f;
            if (handler != null) {
                handler.removeMessages(3);
                this.f15403f = null;
            }
            m9264f();
        }
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    /* renamed from: a */
    public void mo7838a() {
        m9262h();
        BindingFailedResolveMgr.f15457a.m9202b(this.f15399b);
        this.f15399b = null;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    /* renamed from: a */
    public boolean mo7836a(int i, int i2, Intent intent) {
        if (i != m9267c()) {
            return false;
        }
        HMSLog.m7977b("BindingFailedResolution", "onBridgeActivityResult");
        Handler handler = this.f15403f;
        if (handler != null) {
            handler.removeMessages(3);
            this.f15403f = null;
        }
        m9264f();
        return true;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    /* renamed from: b */
    public void mo7849b() {
        if (this.f15401d != null) {
            HMSLog.m7977b("BindingFailedResolution", "re show prompt dialog");
            m9261i();
        }
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    /* renamed from: a */
    public void mo7835a(int i, KeyEvent keyEvent) {
        HMSLog.m7977b("BindingFailedResolution", "On key up when resolve conn error");
    }

    /* renamed from: d */
    protected Activity m9266d() {
        return this.f15399b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m9268b(boolean z) {
        if (this.f15400c) {
            this.f15400c = false;
            m9270a(z);
        }
    }

    /* renamed from: a */
    protected void m9270a(boolean z) {
        if (m9266d() != null) {
            if (z) {
                m9274a(0);
            } else {
                m9261i();
            }
        }
    }

    /* renamed from: f */
    private void m9264f() {
        Activity d = m9266d();
        if (d == null) {
            HMSLog.m7975d("BindingFailedResolution", "In connect, bind core try fail");
            m9268b(false);
            return;
        }
        Intent intent = new Intent("com.huawei.hms.core.aidlservice");
        intent.setPackage(HMSPackageManager.m8279a(d.getApplicationContext()).m8277b());
        synchronized (f15398a) {
            if (d.bindService(intent, this, 1)) {
                m9263g();
                return;
            }
            HMSLog.m7975d("BindingFailedResolution", "In connect, bind core try fail");
            m9268b(false);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        m9262h();
        m9268b(true);
        Activity d = m9266d();
        if (d != null) {
            C3419n.m8223a(d, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m9274a(int i) {
        Activity d = m9266d();
        if (d != null && !d.isFinishing()) {
            HMSLog.m7977b("BindingFailedResolution", "finishBridgeActivity：" + i);
            Intent intent = new Intent();
            intent.putExtra("intent.extra.RESULT", i);
            d.setResult(-1, intent);
            d.finish();
        }
    }

    /* renamed from: g */
    private void m9263g() {
        Handler handler = this.f15402e;
        if (handler != null) {
            handler.removeMessages(2);
        } else {
            this.f15402e = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.huawei.hms.c.b.2
                @Override // android.os.Handler.Callback
                public boolean handleMessage(Message message) {
                    if (message == null || message.what != 2) {
                        return false;
                    }
                    HMSLog.m7975d("BindingFailedResolution", "In connect, bind core try timeout");
                    BindingFailedResolution.this.m9268b(false);
                    return true;
                }
            });
        }
        this.f15402e.sendEmptyMessageDelayed(2, 5000L);
    }

    /* renamed from: h */
    private void m9262h() {
        synchronized (f15398a) {
            if (this.f15402e != null) {
                this.f15402e.removeMessages(2);
                this.f15402e = null;
            }
        }
    }

    /* renamed from: i */
    private void m9261i() {
        Activity d = m9266d();
        if (d != null && !d.isFinishing()) {
            C3236a aVar = this.f15401d;
            if (aVar == null) {
                this.f15401d = new C3236a();
            } else {
                aVar.m8331b();
            }
            HMSLog.m7975d("BindingFailedResolution", "showPromptdlg to resolve conn error");
            this.f15401d.m8333a(d, new AbstractDialog.AbstractC3412a() { // from class: com.huawei.hms.c.b.3
                @Override // com.huawei.hms.p330h.AbstractDialog.AbstractC3412a
                /* renamed from: a */
                public void mo8324a(AbstractDialog aVar2) {
                    BindingFailedResolution.this.f15401d = null;
                    BindingFailedResolution.this.m9274a(8);
                }

                @Override // com.huawei.hms.p330h.AbstractDialog.AbstractC3412a
                /* renamed from: b */
                public void mo8323b(AbstractDialog aVar2) {
                    BindingFailedResolution.this.f15401d = null;
                    BindingFailedResolution.this.m9274a(8);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: BindingFailedResolution.java */
    /* renamed from: com.huawei.hms.c.b$a */
    /* loaded from: classes.dex */
    public static class C3236a extends AbstractPromptDialog {
        private C3236a() {
        }

        @Override // com.huawei.hms.p330h.AbstractDialog
        /* renamed from: a */
        protected String mo8332a(Context context) {
            return ResourceLoaderUtil.m8239a("hms_bindfaildlg_message", C3419n.m8222a(context, (String) null), C3419n.m8222a(context, HMSPackageManager.m8279a(context).m8277b()));
        }

        @Override // com.huawei.hms.p330h.AbstractDialog
        /* renamed from: b */
        protected String mo8330b(Context context) {
            return ResourceLoaderUtil.m8236d("hms_confirm");
        }
    }
}
