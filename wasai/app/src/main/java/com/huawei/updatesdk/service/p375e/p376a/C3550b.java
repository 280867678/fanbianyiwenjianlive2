package com.huawei.updatesdk.service.p375e.p376a;

import android.os.AsyncTask;
import com.huawei.updatesdk.p353a.p354a.p356b.p357a.p358a.C3484a;
import com.huawei.updatesdk.p353a.p363b.p368d.AsyncTaskC3520b;
import com.huawei.updatesdk.p353a.p363b.p368d.p369a.AbstractC3514a;
import com.huawei.updatesdk.service.p370a.C3525c;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: com.huawei.updatesdk.service.e.a.b */
/* loaded from: classes.dex */
public class C3550b {

    /* renamed from: a */
    private static List<AsyncTask> f16595a = new CopyOnWriteArrayList();

    /* renamed from: a */
    public static AsyncTaskC3520b m7477a(C3525c cVar, AbstractC3514a aVar) {
        AsyncTaskC3520b bVar = new AsyncTaskC3520b(cVar, aVar);
        m7478a(bVar, cVar);
        return bVar;
    }

    /* renamed from: a */
    public static List<AsyncTask> m7480a() {
        return f16595a;
    }

    /* renamed from: a */
    public static void m7479a(AsyncTask asyncTask) {
        if (asyncTask != null) {
            for (AsyncTask asyncTask2 : f16595a) {
                if (asyncTask2 != null && (asyncTask2.getStatus() == AsyncTask.Status.FINISHED || asyncTask2.isCancelled())) {
                    f16595a.remove(asyncTask);
                }
            }
            f16595a.add(asyncTask);
        }
    }

    /* renamed from: a */
    private static void m7478a(AsyncTaskC3520b bVar, C3525c cVar) {
        C3484a.m7781a("StoreAgent", "executeTask, ActiveCount:" + C3551c.f16596a.getActiveCount() + ", TaskCount:" + C3551c.f16596a.getTaskCount());
        bVar.m7621a(C3551c.f16596a);
    }
}
