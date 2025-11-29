package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.content.Context;
import android.os.Handler;
import android.os.IInterface;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.C2752d;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.AbstractC2581i;
import com.google.android.gms.common.api.C2554a;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.AbstractC2852e;
import com.google.android.gms.common.internal.C2873l;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.Set;

@KeepForSdk
/* renamed from: com.google.android.gms.common.internal.k */
/* loaded from: classes.dex */
public abstract class AbstractC2872k<T extends IInterface> extends AbstractC2852e<T> implements C2554a.AbstractC2566f, C2873l.AbstractC2874a {

    /* renamed from: j */
    private final C2865f f19563j;

    /* renamed from: k */
    private final Set<Scope> f19564k;

    /* renamed from: l */
    private final Account f19565l;

    @NonNull
    @KeepForSdk
    /* renamed from: a */
    protected Set<Scope> m18889a(@NonNull Set<Scope> set) {
        return set;
    }

    @VisibleForTesting
    @KeepForSdk
    protected AbstractC2872k(Context context, Handler handler, int i, C2865f fVar) {
        this(context, handler, AbstractC2875m.m18869a(context), C2752d.m19299a(), i, fVar, (AbstractC2581i.AbstractC2583b) null, (AbstractC2581i.AbstractC2584c) null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @KeepForSdk
    public AbstractC2872k(Context context, Looper looper, int i, C2865f fVar, AbstractC2581i.AbstractC2583b bVar, AbstractC2581i.AbstractC2584c cVar) {
        this(context, looper, AbstractC2875m.m18869a(context), C2752d.m19299a(), i, fVar, (AbstractC2581i.AbstractC2583b) C2793aa.m19050a(bVar), (AbstractC2581i.AbstractC2584c) C2793aa.m19050a(cVar));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @KeepForSdk
    public AbstractC2872k(Context context, Looper looper, int i, C2865f fVar) {
        this(context, looper, AbstractC2875m.m18869a(context), C2752d.m19299a(), i, fVar, (AbstractC2581i.AbstractC2583b) null, (AbstractC2581i.AbstractC2584c) null);
    }

    @VisibleForTesting
    protected AbstractC2872k(Context context, Looper looper, AbstractC2875m mVar, C2752d dVar, int i, C2865f fVar, AbstractC2581i.AbstractC2583b bVar, AbstractC2581i.AbstractC2584c cVar) {
        super(context, looper, mVar, dVar, i, m18891a(bVar), m18890a(cVar), fVar.m18922i());
        this.f19563j = fVar;
        this.f19565l = fVar.m18929b();
        this.f19564k = m18888b(fVar.m18925f());
    }

    @VisibleForTesting
    protected AbstractC2872k(Context context, Handler handler, AbstractC2875m mVar, C2752d dVar, int i, C2865f fVar, AbstractC2581i.AbstractC2583b bVar, AbstractC2581i.AbstractC2584c cVar) {
        super(context, handler, mVar, dVar, i, m18891a(bVar), m18890a(cVar));
        this.f19563j = (C2865f) C2793aa.m19050a(fVar);
        this.f19565l = fVar.m18929b();
        this.f19564k = m18888b(fVar.m18925f());
    }

    /* renamed from: b */
    private final Set<Scope> m18888b(@NonNull Set<Scope> set) {
        Set<Scope> a = m18889a(set);
        for (Scope scope : a) {
            if (!set.contains(scope)) {
                throw new IllegalStateException("Expanding scopes is not permitted, use implied scopes instead");
            }
        }
        return a;
    }

    @Override // com.google.android.gms.common.internal.AbstractC2852e
    /* renamed from: u */
    public final Account mo18886u() {
        return this.f19565l;
    }

    @KeepForSdk
    /* renamed from: B */
    protected final C2865f m18892B() {
        return this.f19563j;
    }

    @Override // com.google.android.gms.common.internal.AbstractC2852e
    /* renamed from: A */
    protected final Set<Scope> mo18893A() {
        return this.f19564k;
    }

    @Override // com.google.android.gms.common.api.C2554a.AbstractC2566f
    @KeepForSdk
    /* renamed from: j */
    public Feature[] mo18887j() {
        return new Feature[0];
    }

    @Nullable
    /* renamed from: a */
    private static AbstractC2852e.AbstractC2853a m18891a(AbstractC2581i.AbstractC2583b bVar) {
        if (bVar == null) {
            return null;
        }
        return new C2808am(bVar);
    }

    @Nullable
    /* renamed from: a */
    private static AbstractC2852e.AbstractC2854b m18890a(AbstractC2581i.AbstractC2584c cVar) {
        if (cVar == null) {
            return null;
        }
        return new C2809an(cVar);
    }

    @Override // com.google.android.gms.common.internal.AbstractC2852e, com.google.android.gms.common.api.C2554a.AbstractC2566f
    /* renamed from: l */
    public int mo15637l() {
        return super.mo15637l();
    }
}
