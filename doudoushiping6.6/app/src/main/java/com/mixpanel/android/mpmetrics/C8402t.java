package com.mixpanel.android.mpmetrics;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;

/* renamed from: com.mixpanel.android.mpmetrics.t */
/* loaded from: classes3.dex */
class C8402t {

    /* renamed from: a */
    private final Executor f27149a = Executors.newSingleThreadExecutor();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.mixpanel.android.mpmetrics.t$b */
    /* loaded from: classes3.dex */
    public interface AbstractC8404b {
        /* renamed from: a */
        void mo42493a(SharedPreferences sharedPreferences);
    }

    /* renamed from: a */
    public Future<SharedPreferences> m42495a(Context context, String str, AbstractC8404b bVar) {
        FutureTask futureTask = new FutureTask(new CallableC8403a(context, str, bVar));
        this.f27149a.execute(futureTask);
        return futureTask;
    }

    /* renamed from: com.mixpanel.android.mpmetrics.t$a */
    /* loaded from: classes3.dex */
    private static class CallableC8403a implements Callable<SharedPreferences> {

        /* renamed from: a */
        private final Context f27150a;

        /* renamed from: b */
        private final String f27151b;

        /* renamed from: c */
        private final AbstractC8404b f27152c;

        public CallableC8403a(Context context, String str, AbstractC8404b bVar) {
            this.f27150a = context;
            this.f27151b = str;
            this.f27152c = bVar;
        }

        /* renamed from: a */
        public SharedPreferences call() {
            SharedPreferences sharedPreferences = this.f27150a.getSharedPreferences(this.f27151b, 0);
            AbstractC8404b bVar = this.f27152c;
            if (bVar != null) {
                bVar.mo42493a(sharedPreferences);
            }
            return sharedPreferences;
        }
    }
}
