package com.crashlytics.android.answers;

import io.fabric.sdk.android.services.concurrency.internal.C17664b;
import io.fabric.sdk.android.services.concurrency.internal.C17665c;
import io.fabric.sdk.android.services.concurrency.internal.C17668f;
import io.fabric.sdk.android.services.p462b.AbstractC17595k;
import java.io.File;
import java.util.List;

/* renamed from: com.crashlytics.android.answers.j */
/* loaded from: classes2.dex */
class C4158j implements AbstractC17595k {

    /* renamed from: a */
    private static final int f12156a = 5;

    /* renamed from: b */
    private static final int f12157b = 1000;

    /* renamed from: c */
    private static final int f12158c = 8;

    /* renamed from: d */
    private static final double f12159d = 0.1d;

    /* renamed from: e */
    private final C4135ak f12160e;

    /* renamed from: f */
    private final C4131ag f12161f;

    /* renamed from: a */
    public static C4158j m56769a(C4135ak akVar) {
        return new C4158j(akVar, new C4131ag(new C17668f(new C4129ae(new C17665c(1000L, 8), f12159d), new C17664b(5))));
    }

    C4158j(C4135ak akVar, C4131ag agVar) {
        this.f12160e = akVar;
        this.f12161f = agVar;
    }

    @Override // io.fabric.sdk.android.services.p462b.AbstractC17595k
    /* renamed from: a */
    public boolean mo17951a(List<File> list) {
        long nanoTime = System.nanoTime();
        if (this.f12161f.m56846a(nanoTime)) {
            if (this.f12160e.mo17951a(list)) {
                this.f12161f.m56847a();
                return true;
            }
            this.f12161f.m56845b(nanoTime);
        }
        return false;
    }
}
