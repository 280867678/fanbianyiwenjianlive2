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
import com.google.android.gms.auth.api.signin.internal.C2895b;
import com.google.android.gms.common.C3140g;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.AbstractC2944i;
import com.google.android.gms.common.internal.AbstractC3215e;
import com.google.android.gms.common.internal.AbstractC3235k;
import com.google.android.gms.common.internal.AbstractC3242p;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.internal.C3228f;
import com.google.android.gms.common.internal.ResolveAccountRequest;
import com.google.android.gms.signin.AbstractC4151e;
import com.google.android.gms.signin.C4146a;

@KeepForSdk
/* renamed from: com.google.android.gms.signin.internal.a */
/* loaded from: classes.dex */
public class C4152a extends AbstractC3235k<AbstractC4157f> implements AbstractC4151e {

    /* renamed from: j */
    private final boolean f23606j;

    /* renamed from: k */
    private final C3228f f23607k;

    /* renamed from: l */
    private final Bundle f23608l;

    /* renamed from: m */
    private Integer f23609m;

    private C4152a(Context context, Looper looper, boolean z, C3228f fVar, Bundle bundle, AbstractC2944i.AbstractC2946b bVar, AbstractC2944i.AbstractC2947c cVar) {
        super(context, looper, 44, fVar, bVar, cVar);
        this.f23606j = true;
        this.f23607k = fVar;
        this.f23608l = bundle;
        this.f23609m = fVar.m21504l();
    }

    @Override // com.google.android.gms.common.internal.AbstractC3235k, com.google.android.gms.common.internal.AbstractC3215e, com.google.android.gms.common.api.C2917a.AbstractC2929f
    /* renamed from: l */
    public int mo18222l() {
        return C3140g.f21362e;
    }

    @Override // com.google.android.gms.common.internal.AbstractC3215e
    /* renamed from: n */
    protected String mo18221n() {
        return "com.google.android.gms.signin.service.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC3215e
    /* renamed from: p */
    protected String mo18220p() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    public C4152a(Context context, Looper looper, boolean z, C3228f fVar, C4146a aVar, AbstractC2944i.AbstractC2946b bVar, AbstractC2944i.AbstractC2947c cVar) {
        this(context, looper, true, fVar, m18226a(fVar), bVar, cVar);
    }

    @Override // com.google.android.gms.common.internal.AbstractC3215e, com.google.android.gms.common.api.C2917a.AbstractC2929f
    /* renamed from: d */
    public boolean mo18223d() {
        return this.f23606j;
    }

    @Override // com.google.android.gms.signin.AbstractC4151e
    /* renamed from: a */
    public final void mo18225a(AbstractC3242p pVar, boolean z) {
        try {
            ((AbstractC4157f) m21531y()).mo18211a(pVar, this.f23609m.intValue(), z);
        } catch (RemoteException unused) {
            Log.w("SignInClientImpl", "Remote service probably died when saveDefaultAccount is called");
        }
    }

    @Override // com.google.android.gms.signin.AbstractC4151e
    /* renamed from: C */
    public final void mo18229C() {
        try {
            ((AbstractC4157f) m21531y()).mo18212a(this.f23609m.intValue());
        } catch (RemoteException unused) {
            Log.w("SignInClientImpl", "Remote service probably died when clearAccountFromSessionStore is called");
        }
    }

    @Override // com.google.android.gms.signin.AbstractC4151e
    /* renamed from: a */
    public final void mo18224a(AbstractC4155d dVar) {
        C3156aa.m21634a(dVar, "Expecting a valid ISignInCallbacks");
        try {
            Account c = this.f23607k.m21513c();
            GoogleSignInAccount googleSignInAccount = null;
            if ("<<default account>>".equals(c.name)) {
                googleSignInAccount = C2895b.m22517a(m21535s()).m22518a();
            }
            ((AbstractC4157f) m21531y()).mo18210a(new zah(new ResolveAccountRequest(c, this.f23609m.intValue(), googleSignInAccount)), dVar);
        } catch (RemoteException e) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                dVar.mo18215a(new zaj(8));
            } catch (RemoteException unused) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e);
            }
        }
    }

    @Override // com.google.android.gms.common.internal.AbstractC3215e
    /* renamed from: w */
    protected Bundle mo18219w() {
        if (!m21535s().getPackageName().equals(this.f23607k.m21508h())) {
            this.f23608l.putString("com.google.android.gms.signin.internal.realClientPackageName", this.f23607k.m21508h());
        }
        return this.f23608l;
    }

    @Override // com.google.android.gms.signin.AbstractC4151e
    /* renamed from: D */
    public final void mo18228D() {
        m21569a(new AbstractC3215e.C3219d());
    }

    @KeepForSdk
    /* renamed from: a */
    public static Bundle m18226a(C3228f fVar) {
        C4146a k = fVar.m21505k();
        Integer l = fVar.m21504l();
        Bundle bundle = new Bundle();
        bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", fVar.m21514b());
        if (l != null) {
            bundle.putInt(C3228f.f21560a, l.intValue());
        }
        if (k != null) {
            bundle.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", k.m18238a());
            bundle.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", k.m18237b());
            bundle.putString("com.google.android.gms.signin.internal.serverClientId", k.m18236c());
            bundle.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
            bundle.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", k.m18235d());
            bundle.putString("com.google.android.gms.signin.internal.hostedDomain", k.m18234e());
            bundle.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", k.m18233f());
            if (k.m18232g() != null) {
                bundle.putLong("com.google.android.gms.signin.internal.authApiSignInModuleVersion", k.m18232g().longValue());
            }
            if (k.m18231h() != null) {
                bundle.putLong("com.google.android.gms.signin.internal.realClientLibraryVersion", k.m18231h().longValue());
            }
        }
        return bundle;
    }

    @Override // com.google.android.gms.common.internal.AbstractC3215e
    /* renamed from: a */
    protected /* synthetic */ IInterface mo18227a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        if (queryLocalInterface instanceof AbstractC4157f) {
            return (AbstractC4157f) queryLocalInterface;
        }
        return new C4158g(iBinder);
    }
}
