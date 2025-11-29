package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.C2917a;
import com.google.android.gms.common.api.C2917a.AbstractC2921d;
import com.google.android.gms.common.api.C2941h;
import com.google.android.gms.common.api.internal.C3058g;
import com.google.android.gms.common.internal.C3228f;
import com.google.android.gms.signin.AbstractC4151e;
import com.google.android.gms.signin.C4146a;

/* renamed from: com.google.android.gms.common.api.internal.dn */
/* loaded from: classes.dex */
public final class C3049dn<O extends C2917a.AbstractC2921d> extends C2941h<O> {

    /* renamed from: b */
    private final C2917a.AbstractC2929f f21168b;

    /* renamed from: c */
    private final C3043dh f21169c;

    /* renamed from: d */
    private final C3228f f21170d;

    /* renamed from: e */
    private final C2917a.AbstractC2918a<? extends AbstractC4151e, C4146a> f21171e;

    public C3049dn(@NonNull Context context, C2917a<O> aVar, Looper looper, @NonNull C2917a.AbstractC2929f fVar, @NonNull C3043dh dhVar, C3228f fVar2, C2917a.AbstractC2918a<? extends AbstractC4151e, C4146a> aVar2) {
        super(context, aVar, looper);
        this.f21168b = fVar;
        this.f21169c = dhVar;
        this.f21170d = fVar2;
        this.f21171e = aVar2;
        this.f20885a.m22081a(this);
    }

    /* renamed from: j */
    public final C2917a.AbstractC2929f m22127j() {
        return this.f21168b;
    }

    @Override // com.google.android.gms.common.api.C2941h
    /* renamed from: a */
    public final C2917a.AbstractC2929f mo22128a(Looper looper, C3058g.C3059a<O> aVar) {
        this.f21169c.m22154a(aVar);
        return this.f21168b;
    }

    @Override // com.google.android.gms.common.api.C2941h
    /* renamed from: a */
    public final BinderC3011cf mo22129a(Context context, Handler handler) {
        return new BinderC3011cf(context, handler, this.f21170d, this.f21171e);
    }
}
