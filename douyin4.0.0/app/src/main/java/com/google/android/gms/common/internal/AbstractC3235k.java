package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.content.Context;
import android.os.Handler;
import android.os.IInterface;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.C3115d;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.AbstractC2944i;
import com.google.android.gms.common.api.C2917a;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.AbstractC3215e;
import com.google.android.gms.common.internal.C3236l;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.Set;

@KeepForSdk
/* renamed from: com.google.android.gms.common.internal.k */
/* loaded from: classes.dex */
public abstract class AbstractC3235k<T extends IInterface> extends AbstractC3215e<T> implements C2917a.AbstractC2929f, C3236l.AbstractC3237a {

    /* renamed from: j */
    private final C3228f f21589j;

    /* renamed from: k */
    private final Set<Scope> f21590k;

    /* renamed from: l */
    private final Account f21591l;

    @NonNull
    @KeepForSdk
    /* renamed from: a */
    protected Set<Scope> m21474a(@NonNull Set<Scope> set) {
        return set;
    }

    @VisibleForTesting
    @KeepForSdk
    protected AbstractC3235k(Context context, Handler handler, int i, C3228f fVar) {
        this(context, handler, AbstractC3238m.m21454a(context), C3115d.m21884a(), i, fVar, (AbstractC2944i.AbstractC2946b) null, (AbstractC2944i.AbstractC2947c) null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @KeepForSdk
    public AbstractC3235k(Context context, Looper looper, int i, C3228f fVar, AbstractC2944i.AbstractC2946b bVar, AbstractC2944i.AbstractC2947c cVar) {
        this(context, looper, AbstractC3238m.m21454a(context), C3115d.m21884a(), i, fVar, (AbstractC2944i.AbstractC2946b) C3156aa.m21635a(bVar), (AbstractC2944i.AbstractC2947c) C3156aa.m21635a(cVar));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @KeepForSdk
    public AbstractC3235k(Context context, Looper looper, int i, C3228f fVar) {
        this(context, looper, AbstractC3238m.m21454a(context), C3115d.m21884a(), i, fVar, (AbstractC2944i.AbstractC2946b) null, (AbstractC2944i.AbstractC2947c) null);
    }

    @VisibleForTesting
    protected AbstractC3235k(Context context, Looper looper, AbstractC3238m mVar, C3115d dVar, int i, C3228f fVar, AbstractC2944i.AbstractC2946b bVar, AbstractC2944i.AbstractC2947c cVar) {
        super(context, looper, mVar, dVar, i, m21476a(bVar), m21475a(cVar), fVar.m21507i());
        this.f21589j = fVar;
        this.f21591l = fVar.m21514b();
        this.f21590k = m21473b(fVar.m21510f());
    }

    @VisibleForTesting
    protected AbstractC3235k(Context context, Handler handler, AbstractC3238m mVar, C3115d dVar, int i, C3228f fVar, AbstractC2944i.AbstractC2946b bVar, AbstractC2944i.AbstractC2947c cVar) {
        super(context, handler, mVar, dVar, i, m21476a(bVar), m21475a(cVar));
        this.f21589j = (C3228f) C3156aa.m21635a(fVar);
        this.f21591l = fVar.m21514b();
        this.f21590k = m21473b(fVar.m21510f());
    }

    /* renamed from: b */
    private final Set<Scope> m21473b(@NonNull Set<Scope> set) {
        Set<Scope> a = m21474a(set);
        for (Scope scope : a) {
            if (!set.contains(scope)) {
                throw new IllegalStateException("Expanding scopes is not permitted, use implied scopes instead");
            }
        }
        return a;
    }

    @Override // com.google.android.gms.common.internal.AbstractC3215e
    /* renamed from: u */
    public final Account mo21471u() {
        return this.f21591l;
    }

    @KeepForSdk
    /* renamed from: B */
    protected final C3228f m21477B() {
        return this.f21589j;
    }

    @Override // com.google.android.gms.common.internal.AbstractC3215e
    /* renamed from: A */
    protected final Set<Scope> mo21478A() {
        return this.f21590k;
    }

    @Override // com.google.android.gms.common.api.C2917a.AbstractC2929f
    @KeepForSdk
    /* renamed from: j */
    public Feature[] mo21472j() {
        return new Feature[0];
    }

    @Nullable
    /* renamed from: a */
    private static AbstractC3215e.AbstractC3216a m21476a(AbstractC2944i.AbstractC2946b bVar) {
        if (bVar == null) {
            return null;
        }
        return new C3171am(bVar);
    }

    @Nullable
    /* renamed from: a */
    private static AbstractC3215e.AbstractC3217b m21475a(AbstractC2944i.AbstractC2947c cVar) {
        if (cVar == null) {
            return null;
        }
        return new C3172an(cVar);
    }

    @Override // com.google.android.gms.common.internal.AbstractC3215e, com.google.android.gms.common.api.C2917a.AbstractC2929f
    /* renamed from: l */
    public int mo18222l() {
        return super.mo18222l();
    }
}
