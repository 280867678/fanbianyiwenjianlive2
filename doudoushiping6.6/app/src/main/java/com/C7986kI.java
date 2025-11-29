package com;

import android.content.Context;
import android.content.ContextWrapper;
import arm.hf;
import arm.m6;
import arm.m9;
import arm.s6;
import arm.u8;
import arm.v6;
import arm.ye;
import java.util.List;
import java.util.Map;

/* compiled from: ۢۢۖۖۢۖۖۢۖۢۢۢۢۖۖۖۖۖۖۖۖۖۖۢۖۢۖۖۖۖ */
/* renamed from: com.kI */
/* loaded from: classes6.dex */
public class C7986kI extends ContextWrapper {

    /* renamed from: k */
    public static final v6<?, ?> f26079k = new C7636iB();

    /* renamed from: a */
    public final AbstractC7969js f26080a;

    /* renamed from: b */
    public final C8528nO f26081b;

    /* renamed from: c */
    public final C4670fL f26082c;

    /* renamed from: d */
    public final AbstractC7965jo f26083d;

    /* renamed from: e */
    public final List<ye<Object>> f26084e;

    /* renamed from: f */
    public final Map<Class<?>, v6<?, ?>> f26085f;

    /* renamed from: g */
    public final C11364px f26086g;

    /* renamed from: h */
    public final boolean f26087h;

    /* renamed from: i */
    public final int f26088i;

    /* renamed from: j */
    public C12063tF f26089j;

    public C7986kI(Context context, m9 m9Var, s6 s6Var, hf hfVar, m6.a aVar, Map<Class<?>, v6<?, ?>> map, List<ye<Object>> list, u8 u8Var, boolean z, int i) {
        super(context.getApplicationContext());
        this.f26080a = m9Var;
        this.f26081b = s6Var;
        this.f26082c = hfVar;
        this.f26083d = aVar;
        this.f26084e = list;
        this.f26085f = map;
        this.f26086g = u8Var;
        this.f26087h = z;
        this.f26088i = i;
    }

    /* renamed from: a */
    public synchronized C12063tF m43647a() {
        if (this.f26089j == null) {
            if (((C8009kf) this.f26083d) != null) {
                C12063tF tFVar = new C12063tF();
                tFVar.f38319t = true;
                this.f26089j = tFVar;
            } else {
                throw null;
            }
        }
        return this.f26089j;
    }
}
