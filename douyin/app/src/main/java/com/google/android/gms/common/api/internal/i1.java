package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.util.d0.c;
import com.google.android.gms.internal.base.l;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public final class i1 {

    /* renamed from: a  reason: collision with root package name */
    private static final ExecutorService f5830a = l.a().a(2, new c("GAC_Executor"), 9);

    public static ExecutorService a() {
        return f5830a;
    }
}
