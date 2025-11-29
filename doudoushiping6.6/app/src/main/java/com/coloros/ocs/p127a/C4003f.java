package com.coloros.ocs.p127a;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Binder;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.NonNull;
import com.coloros.ocs.base.common.p130a.AbstractC4077c;
import com.coloros.ocs.base.common.p130a.C4060a;
import com.coloros.ocs.base.common.p130a.C4083h;
import com.coloros.ocs.base.internal.C4098a;
import com.coloros.ocs.base.p129b.C4036j;
import com.coloros.ocs.p127a.AbstractC3996b;
import java.util.ArrayList;

/* renamed from: com.coloros.ocs.a.f */
/* loaded from: classes2.dex */
public final class C4003f extends AbstractC4077c<C4060a.AbstractC4064d.C4066b, C4003f> {

    /* renamed from: b */
    private static final String f11704b = "MediaUnitClientImpl";

    /* renamed from: c */
    private static final String f11705c = "com.coloros.opencapabilityservice";

    /* renamed from: d */
    private static final String f11706d = "com.coloros.ocs.opencapabilityservice";

    /* renamed from: e */
    private static final String f11707e = "com.coloros.ocs.opencapabilityservice.capability.karaoke.KaraokeService";

    /* renamed from: f */
    private static final C4060a.C4071g<C4000c> f11708f = new C4060a.C4071g<>();

    /* renamed from: g */
    private static final C4060a.AbstractC4061a<C4000c, C4060a.AbstractC4064d.C4066b> f11709g = new C4001d();

    /* renamed from: h */
    private static final C4060a<C4060a.AbstractC4064d.C4066b> f11710h = new C4060a<>("MediaClient.API", f11709g, f11708f);

    /* renamed from: m */
    private static C4003f f11711m;

    /* renamed from: i */
    private AbstractC3996b f11712i;

    /* renamed from: j */
    private final IBinder f11713j = new Binder();

    /* renamed from: k */
    private Context f11714k;

    /* renamed from: l */
    private ServiceConnection f11715l;

    @Override // com.coloros.ocs.base.common.p130a.AbstractC4077c
    /* renamed from: a */
    public boolean mo56973a(String str) {
        return true;
    }

    @Override // com.coloros.ocs.base.common.p130a.AbstractC4077c
    /* renamed from: i */
    public int mo56965i() {
        return 0;
    }

    @Override // com.coloros.ocs.base.common.p130a.AbstractC4077c
    /* renamed from: k */
    protected void mo56963k() {
    }

    private C4003f(@NonNull Context context) {
        super(context, f11710h, (C4060a.AbstractC4064d) null, new C4098a(context.getPackageName(), 1, new ArrayList()));
        this.f11714k = context;
        mo56963k();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static synchronized C4003f m57151a(@NonNull Context context) {
        synchronized (C4003f.class) {
            if (f11711m != null) {
                return f11711m;
            }
            m57148b(context);
            return f11711m;
        }
    }

    /* renamed from: b */
    private static void m57148b(@NonNull Context context) {
        f11711m = new C4003f(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public void m57141o() {
        this.f11715l = new ServiceConnection() { // from class: com.coloros.ocs.a.f.1
            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                C4003f.this.f11712i = AbstractC3996b.AbstractBinderC3998b.m57157a(iBinder);
                try {
                    C4003f.this.f11712i.mo57154a(C4003f.this.f11713j, C4003f.this.f11714k.getPackageName());
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName componentName) {
                C4003f.this.f11712i = null;
            }
        };
        Intent intent = new Intent(f11705c);
        intent.setComponent(new ComponentName(f11706d, f11707e));
        this.f11714k.bindService(intent, this.f11715l, 1);
    }

    /* renamed from: l */
    public int m57144l() {
        Log.i(f11704b, "requestAudioLoopback " + this.f11713j);
        m56979a(Looper.myLooper(), new C4083h.AbstractC4085b<Void>() { // from class: com.coloros.ocs.a.f.2
            @Override // com.coloros.ocs.base.common.p130a.C4083h.AbstractC4085b
            /* renamed from: a */
            public void mo56948a(C4036j<Void> jVar) {
                if (C4003f.this.f11712i == null) {
                    C4003f.this.m57141o();
                    return;
                }
                try {
                    C4003f.this.f11712i.mo57154a(C4003f.this.f11713j, C4003f.this.f11714k.getPackageName());
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
        }, new C4083h.AbstractC4084a<Void>() { // from class: com.coloros.ocs.a.f.3
            @Override // com.coloros.ocs.base.common.p130a.C4083h.AbstractC4084a
            /* renamed from: a */
            public void mo56949a(C4036j<Void> jVar, int i, String str) {
                Log.e(C4003f.f11704b, "errorCode -- " + i);
            }
        });
        return 0;
    }

    /* renamed from: m */
    public int m57143m() {
        m56979a(Looper.myLooper(), new C4083h.AbstractC4085b<Void>() { // from class: com.coloros.ocs.a.f.4
            @Override // com.coloros.ocs.base.common.p130a.C4083h.AbstractC4085b
            /* renamed from: a */
            public void mo56948a(C4036j<Void> jVar) {
                if (C4003f.this.f11712i != null) {
                    try {
                        C4003f.this.f11712i.mo57153a(C4003f.this.f11714k.getPackageName());
                    } catch (RemoteException e) {
                        e.printStackTrace();
                    }
                }
            }
        }, new C4083h.AbstractC4084a<Void>() { // from class: com.coloros.ocs.a.f.5
            @Override // com.coloros.ocs.base.common.p130a.C4083h.AbstractC4084a
            /* renamed from: a */
            public void mo56949a(C4036j<Void> jVar, int i, String str) {
                Log.e(C4003f.f11704b, "errorCode -- " + i);
            }
        });
        return 0;
    }

    /* renamed from: p */
    private void m57140p() {
        this.f11714k.unbindService(this.f11715l);
    }

    /* renamed from: n */
    public static void m57142n() {
        f11711m.m57140p();
    }
}
