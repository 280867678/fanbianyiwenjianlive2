package com.google.android.gms.signin;

import com.google.android.gms.common.C3267j;
import com.google.android.gms.common.api.C2917a;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.signin.internal.C4152a;

/* renamed from: com.google.android.gms.signin.b */
/* loaded from: classes.dex */
public final class C4148b {

    /* renamed from: c */
    private static final C2917a.C2930g<C4152a> f23600c = new C2917a.C2930g<>();
    @ShowFirstParty

    /* renamed from: d */
    private static final C2917a.C2930g<C4152a> f23601d = new C2917a.C2930g<>();

    /* renamed from: a */
    public static final C2917a.AbstractC2918a<C4152a, C4146a> f23598a = new C4149c();

    /* renamed from: e */
    private static final C2917a.AbstractC2918a<C4152a, Object> f23602e = new C4150d();

    /* renamed from: f */
    private static final Scope f23603f = new Scope(C3267j.f21631a);

    /* renamed from: g */
    private static final Scope f23604g = new Scope("email");

    /* renamed from: b */
    public static final C2917a<C4146a> f23599b = new C2917a<>("SignIn.API", f23598a, f23600c);

    /* renamed from: h */
    private static final C2917a<Object> f23605h = new C2917a<>("SignIn.INTERNAL_API", f23602e, f23601d);
}
