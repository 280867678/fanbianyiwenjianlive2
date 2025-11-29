package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.util.p193a.ThreadFactoryC2943c;
import com.google.android.gms.internal.base.C3048l;
import java.util.concurrent.ExecutorService;

/* renamed from: com.google.android.gms.common.api.internal.bi */
/* loaded from: classes.dex */
public final class C2623bi {

    /* renamed from: a */
    private static final ExecutorService f19026a = C3048l.m18241a().mo18240a(2, new ThreadFactoryC2943c("GAC_Executor"), 9);

    /* renamed from: a */
    public static ExecutorService m19650a() {
        return f19026a;
    }
}
