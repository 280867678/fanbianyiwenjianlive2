package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.util.p193a.ThreadFactoryC2943c;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.google.android.gms.common.api.internal.cd */
/* loaded from: classes.dex */
public final class C2646cd {

    /* renamed from: a */
    private static final ExecutorService f19052a = new ThreadPoolExecutor(0, 4, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC2943c("GAC_Transform"));

    /* renamed from: a */
    public static ExecutorService m19634a() {
        return f19052a;
    }
}
