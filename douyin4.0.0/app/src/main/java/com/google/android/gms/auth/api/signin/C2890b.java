package com.google.android.gms.auth.api.signin;

import com.google.android.gms.common.api.Scope;
import java.util.Comparator;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.auth.api.signin.b */
/* loaded from: classes.dex */
public final /* synthetic */ class C2890b implements Comparator {

    /* renamed from: a */
    static final Comparator f20759a = new C2890b();

    private C2890b() {
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int compareTo;
        compareTo = ((Scope) obj).m22454a().compareTo(((Scope) obj2).m22454a());
        return compareTo;
    }
}
