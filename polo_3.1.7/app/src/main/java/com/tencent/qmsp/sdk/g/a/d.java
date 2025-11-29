package com.tencent.qmsp.sdk.g.a;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.tencent.qmsp.sdk.base.c;
import com.tencent.qmsp.sdk.g.a.a;

/* loaded from: classes2.dex */
public class d {

    /* renamed from: b  reason: collision with root package name */
    public Context f6630b;

    /* renamed from: c  reason: collision with root package name */
    public com.tencent.qmsp.sdk.g.a.a f6631c;

    /* renamed from: d  reason: collision with root package name */
    public b f6632d;

    /* renamed from: a  reason: collision with root package name */
    public boolean f6629a = false;

    /* renamed from: e  reason: collision with root package name */
    public ServiceConnection f6633e = new a();

    /* loaded from: classes2.dex */
    public class a implements ServiceConnection {
        public a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            c.a("HSDID did service binded");
            d.this.f6631c = a.AbstractBinderC0051a.a(iBinder);
            d.this.a(true);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            d.this.a(false);
        }
    }

    public d(Context context) {
        this.f6630b = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z) {
        if (z) {
            try {
                this.f6632d.a(this.f6631c);
            } catch (Exception e2) {
                c.b("HSDID notify did bind status error :" + e2.getMessage());
            }
        } else {
            this.f6632d.g();
        }
    }

    public void a() {
        try {
            if (this.f6629a && this.f6633e != null && this.f6630b != null) {
                c.a("HSDID start to unbind did service");
                this.f6629a = false;
                this.f6630b.unbindService(this.f6633e);
            }
        } catch (Exception e2) {
            c.b("HSDID error:" + e2.getMessage());
        }
    }

    public void a(b bVar) {
        try {
            this.f6632d = bVar;
            Intent intent = new Intent("com.asus.msa.action.ACCESS_DID");
            ComponentName componentName = new ComponentName("com.asus.msa.SupplementaryDID", "com.asus.msa.SupplementaryDID.SupplementaryDIDService");
            Intent intent2 = new Intent(intent);
            intent2.setComponent(componentName);
            c.a("HSDID start to bind did service");
            this.f6629a = this.f6630b.bindService(intent2, this.f6633e, 1);
            if (!this.f6629a) {
                this.f6632d.g();
            }
        } catch (Exception unused) {
            a(false);
        }
    }
}
