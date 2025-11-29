package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.C2554a;
import com.google.android.gms.common.api.C2554a.AbstractC2558d;
import com.google.android.gms.common.api.C2578h;
import com.google.android.gms.common.api.internal.C2695g;
import com.google.android.gms.common.internal.C2865f;
import com.google.android.gms.signin.AbstractC3788e;
import com.google.android.gms.signin.C3783a;

/* renamed from: com.google.android.gms.common.api.internal.dn */
/* loaded from: classes.dex */
public final class C2686dn<O extends C2554a.AbstractC2558d> extends C2578h<O> {

    /* renamed from: b */
    private final C2554a.AbstractC2566f f19142b;

    /* renamed from: c */
    private final C2680dh f19143c;

    /* renamed from: d */
    private final C2865f f19144d;

    /* renamed from: e */
    private final C2554a.AbstractC2555a<? extends AbstractC3788e, C3783a> f19145e;

    public C2686dn(@NonNull Context context, C2554a<O> aVar, Looper looper, @NonNull C2554a.AbstractC2566f fVar, @NonNull C2680dh dhVar, C2865f fVar2, C2554a.AbstractC2555a<? extends AbstractC3788e, C3783a> aVar2) {
        super(context, aVar, looper);
        this.f19142b = fVar;
        this.f19143c = dhVar;
        this.f19144d = fVar2;
        this.f19145e = aVar2;
        this.f18859a.m19496a(this);
    }

    /* renamed from: j */
    public final C2554a.AbstractC2566f m19542j() {
        return this.f19142b;
    }

    @Override // com.google.android.gms.common.api.C2578h
    /* renamed from: a */
    public final C2554a.AbstractC2566f mo19543a(Looper looper, C2695g.C2696a<O> aVar) {
        this.f19143c.m19569a(aVar);
        return this.f19142b;
    }

    @Override // com.google.android.gms.common.api.C2578h
    /* renamed from: a */
    public final BinderC2648cf mo19544a(Context context, Handler handler) {
        return new BinderC2648cf(context, handler, this.f19144d, this.f19145e);
    }
}
