package com.google.android.gms.signin.internal;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.internal.C2532b;
import com.google.android.gms.common.C2777g;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.AbstractC2581i;
import com.google.android.gms.common.internal.AbstractC2852e;
import com.google.android.gms.common.internal.AbstractC2872k;
import com.google.android.gms.common.internal.AbstractC2879p;
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.internal.C2865f;
import com.google.android.gms.common.internal.ResolveAccountRequest;
import com.google.android.gms.signin.AbstractC3788e;
import com.google.android.gms.signin.C3783a;

@KeepForSdk
/* renamed from: com.google.android.gms.signin.internal.a */
/* loaded from: classes.dex */
public class C3789a extends AbstractC2872k<AbstractC3794f> implements AbstractC3788e {

    /* renamed from: j */
    private final boolean f21580j;

    /* renamed from: k */
    private final C2865f f21581k;

    /* renamed from: l */
    private final Bundle f21582l;

    /* renamed from: m */
    private Integer f21583m;

    private C3789a(Context context, Looper looper, boolean z, C2865f fVar, Bundle bundle, AbstractC2581i.AbstractC2583b bVar, AbstractC2581i.AbstractC2584c cVar) {
        super(context, looper, 44, fVar, bVar, cVar);
        this.f21580j = true;
        this.f21581k = fVar;
        this.f21582l = bundle;
        this.f21583m = fVar.m18919l();
    }

    @Override // com.google.android.gms.common.internal.AbstractC2872k, com.google.android.gms.common.internal.AbstractC2852e, com.google.android.gms.common.api.C2554a.AbstractC2566f
    /* renamed from: l */
    public int mo15637l() {
        return C2777g.f19336e;
    }

    @Override // com.google.android.gms.common.internal.AbstractC2852e
    /* renamed from: n */
    protected String mo15636n() {
        return "com.google.android.gms.signin.service.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC2852e
    /* renamed from: p */
    protected String mo15635p() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    public C3789a(Context context, Looper looper, boolean z, C2865f fVar, C3783a aVar, AbstractC2581i.AbstractC2583b bVar, AbstractC2581i.AbstractC2584c cVar) {
        this(context, looper, true, fVar, m15641a(fVar), bVar, cVar);
    }

    @Override // com.google.android.gms.common.internal.AbstractC2852e, com.google.android.gms.common.api.C2554a.AbstractC2566f
    /* renamed from: d */
    public boolean mo15638d() {
        return this.f21580j;
    }

    @Override // com.google.android.gms.signin.AbstractC3788e
    /* renamed from: a */
    public final void mo15640a(AbstractC2879p pVar, boolean z) {
        try {
            ((AbstractC3794f) m18946y()).mo15626a(pVar, this.f21583m.intValue(), z);
        } catch (RemoteException unused) {
            Log.w("SignInClientImpl", "Remote service probably died when saveDefaultAccount is called");
        }
    }

    @Override // com.google.android.gms.signin.AbstractC3788e
    /* renamed from: C */
    public final void mo15644C() {
        try {
            ((AbstractC3794f) m18946y()).mo15627a(this.f21583m.intValue());
        } catch (RemoteException unused) {
            Log.w("SignInClientImpl", "Remote service probably died when clearAccountFromSessionStore is called");
        }
    }

    @Override // com.google.android.gms.signin.AbstractC3788e
    /* renamed from: a */
    public final void mo15639a(AbstractC3792d dVar) {
        C2793aa.m19049a(dVar, "Expecting a valid ISignInCallbacks");
        try {
            Account c = this.f21581k.m18928c();
            GoogleSignInAccount googleSignInAccount = null;
            if ("<<default account>>".equals(c.name)) {
                googleSignInAccount = C2532b.m19932a(m18950s()).m19933a();
            }
            ((AbstractC3794f) m18946y()).mo15625a(new zah(new ResolveAccountRequest(c, this.f21583m.intValue(), googleSignInAccount)), dVar);
        } catch (RemoteException e) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                dVar.mo15630a(new zaj(8));
            } catch (RemoteException unused) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e);
            }
        }
    }

    @Override // com.google.android.gms.common.internal.AbstractC2852e
    /* renamed from: w */
    protected Bundle mo15634w() {
        if (!m18950s().getPackageName().equals(this.f21581k.m18923h())) {
            this.f21582l.putString("com.google.android.gms.signin.internal.realClientPackageName", this.f21581k.m18923h());
        }
        return this.f21582l;
    }

    @Override // com.google.android.gms.signin.AbstractC3788e
    /* renamed from: D */
    public final void mo15643D() {
        m18984a(new AbstractC2852e.C2856d());
    }

    @KeepForSdk
    /* renamed from: a */
    public static Bundle m15641a(C2865f fVar) {
        C3783a k = fVar.m18920k();
        Integer l = fVar.m18919l();
        Bundle bundle = new Bundle();
        bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", fVar.m18929b());
        if (l != null) {
            bundle.putInt(C2865f.f19534a, l.intValue());
        }
        if (k != null) {
            bundle.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", k.m15653a());
            bundle.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", k.m15652b());
            bundle.putString("com.google.android.gms.signin.internal.serverClientId", k.m15651c());
            bundle.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
            bundle.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", k.m15650d());
            bundle.putString("com.google.android.gms.signin.internal.hostedDomain", k.m15649e());
            bundle.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", k.m15648f());
            if (k.m15647g() != null) {
                bundle.putLong("com.google.android.gms.signin.internal.authApiSignInModuleVersion", k.m15647g().longValue());
            }
            if (k.m15646h() != null) {
                bundle.putLong("com.google.android.gms.signin.internal.realClientLibraryVersion", k.m15646h().longValue());
            }
        }
        return bundle;
    }

    @Override // com.google.android.gms.common.internal.AbstractC2852e
    /* renamed from: a */
    protected /* synthetic */ IInterface mo15642a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        if (queryLocalInterface instanceof AbstractC3794f) {
            return (AbstractC3794f) queryLocalInterface;
        }
        return new C3795g(iBinder);
    }
}
