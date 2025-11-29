package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.content.Context;
import android.os.Handler;
import android.os.IInterface;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.d;
import com.google.android.gms.common.internal.e;
import com.google.android.gms.common.internal.l;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.Set;

@KeepForSdk
/* loaded from: classes.dex */
public abstract class k<T extends IInterface> extends e<T> implements a.f, l.a {
    private final f I;
    private final Set<Scope> J;
    private final Account K;

    @VisibleForTesting
    @KeepForSdk
    protected k(Context context, Handler handler, int i, f fVar) {
        this(context, handler, m.a(context), d.a(), i, fVar, (i.b) null, (i.c) null);
    }

    @Nullable
    private static e.a a(i.b bVar) {
        if (bVar == null) {
            return null;
        }
        return new o0(bVar);
    }

    private final Set<Scope> b(@NonNull Set<Scope> set) {
        Set<Scope> a2 = a(set);
        for (Scope scope : a2) {
            if (!set.contains(scope)) {
                throw new IllegalStateException("Expanding scopes is not permitted, use implied scopes instead");
            }
        }
        return a2;
    }

    @KeepForSdk
    protected final f B() {
        return this.I;
    }

    @NonNull
    @KeepForSdk
    protected Set<Scope> a(@NonNull Set<Scope> set) {
        return set;
    }

    @Override // com.google.android.gms.common.api.a.f
    @KeepForSdk
    public Feature[] f() {
        return new Feature[0];
    }

    @Override // com.google.android.gms.common.internal.e, com.google.android.gms.common.api.a.f
    public int h() {
        return super.h();
    }

    @Override // com.google.android.gms.common.internal.e
    public final Account q() {
        return this.K;
    }

    @Override // com.google.android.gms.common.internal.e
    protected final Set<Scope> w() {
        return this.J;
    }

    @Nullable
    private static e.b a(i.c cVar) {
        if (cVar == null) {
            return null;
        }
        return new p0(cVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @KeepForSdk
    public k(Context context, Looper looper, int i, f fVar, i.b bVar, i.c cVar) {
        this(context, looper, m.a(context), d.a(), i, fVar, (i.b) a0.a(bVar), (i.c) a0.a(cVar));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @KeepForSdk
    public k(Context context, Looper looper, int i, f fVar) {
        this(context, looper, m.a(context), d.a(), i, fVar, (i.b) null, (i.c) null);
    }

    @VisibleForTesting
    protected k(Context context, Looper looper, m mVar, d dVar, int i, f fVar, i.b bVar, i.c cVar) {
        super(context, looper, mVar, dVar, i, a(bVar), a(cVar), fVar.h());
        this.I = fVar;
        this.K = fVar.a();
        this.J = b(fVar.d());
    }

    @VisibleForTesting
    protected k(Context context, Handler handler, m mVar, d dVar, int i, f fVar, i.b bVar, i.c cVar) {
        super(context, handler, mVar, dVar, i, a(bVar), a(cVar));
        this.I = (f) a0.a(fVar);
        this.K = fVar.a();
        this.J = b(fVar.d());
    }
}
