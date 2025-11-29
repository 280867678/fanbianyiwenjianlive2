package com.coloros.ocs.base.common.p130a;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import com.coloros.ocs.base.AbstractC4009a;
import com.coloros.ocs.base.AbstractC4019b;
import com.coloros.ocs.base.p128a.C4014b;

/* renamed from: com.coloros.ocs.base.common.a.e */
/* loaded from: classes2.dex */
public class C4079e {

    /* renamed from: b */
    private static final String f11837b = "com.coloros.opencapabilityservice";

    /* renamed from: c */
    private static final String f11838c = "com.coloros.ocs.opencapabilityservice";

    /* renamed from: d */
    private static final String f11839d = "com.coloros.ocs.opencapabilityservice.service.ColorOcsService";

    /* renamed from: a */
    private final String f11840a = C4079e.class.getSimpleName();

    /* renamed from: e */
    private Context f11841e;

    /* renamed from: f */
    private ServiceConnectionC4080a f11842f;

    /* renamed from: g */
    private String f11843g;

    /* renamed from: h */
    private AbstractC4009a f11844h;

    /* renamed from: b */
    private Intent m56959b() {
        Intent intent = new Intent(f11837b);
        C4014b.m57133a(this.f11840a, "packageName = ".concat(f11838c));
        intent.setComponent(new ComponentName(f11838c, f11839d));
        return intent;
    }

    /* renamed from: a */
    public void m56961a(Context context, String str, AbstractC4009a aVar) {
        if (this.f11841e == null) {
            this.f11841e = context;
        }
        if (TextUtils.isEmpty(this.f11843g)) {
            this.f11843g = str;
        }
        if (this.f11844h == null) {
            this.f11844h = aVar;
        }
        this.f11842f = new ServiceConnectionC4080a(this, (byte) 0);
        if (!this.f11841e.getApplicationContext().bindService(m56959b(), this.f11842f, 1)) {
            C4014b.m57133a(this.f11840a, "connection client bindService failed");
        }
    }

    /* renamed from: a */
    public void m56962a() {
        Context context = this.f11841e;
        if (context != null && this.f11842f != null) {
            context.getApplicationContext().unbindService(this.f11842f);
            this.f11842f = null;
        }
    }

    /* renamed from: com.coloros.ocs.base.common.a.e$a */
    /* loaded from: classes2.dex */
    class ServiceConnectionC4080a implements ServiceConnection {
        private ServiceConnectionC4080a() {
        }

        /* synthetic */ ServiceConnectionC4080a(C4079e eVar, byte b) {
            this();
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            C4014b.m57132b(C4079e.this.f11840a, "onServiceConnected");
            try {
                AbstractC4019b.AbstractBinderC4021b.m57117a(iBinder).mo57113a(C4079e.this.f11843g, "1.0.1", C4079e.this.f11844h);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            C4014b.m57130d(C4079e.this.f11840a, "onServiceDisconnected()");
        }
    }
}
