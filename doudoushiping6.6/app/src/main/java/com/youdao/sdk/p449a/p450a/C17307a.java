package com.youdao.sdk.p449a.p450a;

import android.annotation.TargetApi;
import android.os.AsyncTask;
import android.os.Build;
import com.youdao.sdk.app.other.C17351r;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* renamed from: com.youdao.sdk.a.a.a */
/* loaded from: classes5.dex */
public class C17307a {

    /* renamed from: a */
    private static Executor f55022a;

    static {
        m18822a();
    }

    @TargetApi(11)
    /* renamed from: a */
    private static void m18822a() {
        if (Build.VERSION.SDK_INT >= 11) {
            f55022a = AsyncTask.THREAD_POOL_EXECUTOR;
        } else {
            f55022a = Executors.newSingleThreadExecutor();
        }
    }

    /* renamed from: a */
    public static void m18820a(Executor executor) {
        f55022a = executor;
    }

    @TargetApi(11)
    /* renamed from: a */
    public static <P> void m18821a(AsyncTask<P, ?, ?> asyncTask, P... pArr) {
        C17351r.m18659a(asyncTask, "Unable to execute null AsyncTask.");
        C17351r.m18657a("AsyncTask must be executed on the main thread");
        if (Build.VERSION.SDK_INT >= 11) {
            asyncTask.executeOnExecutor(f55022a, pArr);
        } else {
            asyncTask.execute(pArr);
        }
    }
}
