package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.util.p213a.ThreadFactoryC3306c;
import com.google.android.gms.internal.base.C3411l;
import java.util.concurrent.ExecutorService;

/* renamed from: com.google.android.gms.common.api.internal.bi */
/* loaded from: classes.dex */
public final class C2986bi {

    /* renamed from: a */
    private static final ExecutorService f21052a = C3411l.m20826a().mo20825a(2, new ThreadFactoryC3306c("GAC_Executor"), 9);

    /* renamed from: a */
    public static ExecutorService m22235a() {
        return f21052a;
    }
}
