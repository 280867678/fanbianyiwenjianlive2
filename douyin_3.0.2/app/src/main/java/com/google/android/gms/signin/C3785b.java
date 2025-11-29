package com.google.android.gms.signin;

import com.google.android.gms.common.C2904j;
import com.google.android.gms.common.api.C2554a;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.signin.internal.C3789a;

/* renamed from: com.google.android.gms.signin.b */
/* loaded from: classes.dex */
public final class C3785b {

    /* renamed from: c */
    private static final C2554a.C2567g<C3789a> f21574c = new C2554a.C2567g<>();
    @ShowFirstParty

    /* renamed from: d */
    private static final C2554a.C2567g<C3789a> f21575d = new C2554a.C2567g<>();

    /* renamed from: a */
    public static final C2554a.AbstractC2555a<C3789a, C3783a> f21572a = new C3786c();

    /* renamed from: e */
    private static final C2554a.AbstractC2555a<C3789a, Object> f21576e = new C3787d();

    /* renamed from: f */
    private static final Scope f21577f = new Scope(C2904j.f19605a);

    /* renamed from: g */
    private static final Scope f21578g = new Scope("email");

    /* renamed from: b */
    public static final C2554a<C3783a> f21573b = new C2554a<>("SignIn.API", f21572a, f21574c);

    /* renamed from: h */
    private static final C2554a<Object> f21579h = new C2554a<>("SignIn.INTERNAL_API", f21576e, f21575d);
}
