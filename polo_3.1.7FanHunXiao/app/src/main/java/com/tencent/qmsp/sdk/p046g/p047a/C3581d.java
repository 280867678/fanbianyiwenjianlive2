package com.tencent.qmsp.sdk.p046g.p047a;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.tencent.qmsp.sdk.base.C3503c;
import com.tencent.qmsp.sdk.p046g.p047a.AbstractC3576a;

/* renamed from: com.tencent.qmsp.sdk.g.a.d */
/* loaded from: classes2.dex */
public class C3581d {

    /* renamed from: b */
    public Context f10647b;

    /* renamed from: c */
    public AbstractC3576a f10648c;

    /* renamed from: d */
    public AbstractC3579b f10649d;

    /* renamed from: a */
    public boolean f10646a = false;

    /* renamed from: e */
    public ServiceConnection f10650e = new ServiceConnectionC3582a();

    /* renamed from: com.tencent.qmsp.sdk.g.a.d$a */
    /* loaded from: classes2.dex */
    public class ServiceConnectionC3582a implements ServiceConnection {
        public ServiceConnectionC3582a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            C3503c.m12337a("HSDID did service binded");
            C3581d.this.f10648c = AbstractC3576a.AbstractBinderC3577a.m12107a(iBinder);
            C3581d.this.m12098a(true);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            C3581d.this.m12098a(false);
        }
    }

    public C3581d(Context context) {
        this.f10647b = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m12098a(boolean z) {
        if (z) {
            try {
                this.f10649d.mo12103a(this.f10648c);
            } catch (Exception e) {
                C3503c.m12335b("HSDID notify did bind status error :" + e.getMessage());
            }
        } else {
            this.f10649d.mo12102g();
        }
    }

    /* renamed from: a */
    public void m12101a() {
        try {
            if (this.f10646a && this.f10650e != null && this.f10647b != null) {
                C3503c.m12337a("HSDID start to unbind did service");
                this.f10646a = false;
                this.f10647b.unbindService(this.f10650e);
            }
        } catch (Exception e) {
            C3503c.m12335b("HSDID error:" + e.getMessage());
        }
    }

    /* renamed from: a */
    public void m12100a(AbstractC3579b bVar) {
        try {
            this.f10649d = bVar;
            Intent intent = new Intent("com.asus.msa.action.ACCESS_DID");
            ComponentName componentName = new ComponentName("com.asus.msa.SupplementaryDID", "com.asus.msa.SupplementaryDID.SupplementaryDIDService");
            Intent intent2 = new Intent(intent);
            intent2.setComponent(componentName);
            C3503c.m12337a("HSDID start to bind did service");
            this.f10646a = this.f10647b.bindService(intent2, this.f10650e, 1);
            if (!this.f10646a) {
                this.f10649d.mo12102g();
            }
        } catch (Exception unused) {
            m12098a(false);
        }
    }
}
