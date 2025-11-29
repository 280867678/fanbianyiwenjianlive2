package com.google.android.gms.auth.api.signin;

import com.google.android.gms.common.api.Scope;
import java.util.Comparator;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.auth.api.signin.b */
/* loaded from: classes.dex */
public final /* synthetic */ class C2527b implements Comparator {

    /* renamed from: a */
    static final Comparator f18733a = new C2527b();

    private C2527b() {
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int compareTo;
        compareTo = ((Scope) obj).m19869a().compareTo(((Scope) obj2).m19869a());
        return compareTo;
    }
}
