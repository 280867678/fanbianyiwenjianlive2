package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.util.p213a.ThreadFactoryC3306c;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.google.android.gms.common.api.internal.cd */
/* loaded from: classes.dex */
public final class C3009cd {

    /* renamed from: a */
    private static final ExecutorService f21078a = new ThreadPoolExecutor(0, 4, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC3306c("GAC_Transform"));

    /* renamed from: a */
    public static ExecutorService m22219a() {
        return f21078a;
    }
}
