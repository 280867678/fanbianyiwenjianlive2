package com.huawei.hms.p329g;

import android.content.Context;
import android.util.Pair;
import java.util.List;
import java.util.Map;

/* renamed from: com.huawei.hms.g.u */
/* loaded from: classes.dex */
public class C3401u implements AbstractRunnableC3403w {

    /* renamed from: a */
    private Context f15987a = AbstractC3328ab.m8724j();

    /* renamed from: b */
    private String f15988b;

    /* renamed from: c */
    private String f15989c;

    /* renamed from: d */
    private String f15990d;

    public C3401u(String str, String str2, String str3) {
        this.f15988b = str;
        this.f15989c = str2;
        this.f15990d = str3;
    }

    /* renamed from: a */
    private void m8347a(String str, List<C3376bq> list) {
        Pair<String, String> a = AbstractC3330ad.m8715a(str);
        new C3358b(list, (String) a.first, (String) a.second, this.f15990d).m8597a();
    }

    @Override // java.lang.Runnable
    public void run() {
        C3385g.m8415b("EventReportTask", "eventReportTask is running");
        boolean a = C3407z.m8339a(this.f15987a);
        if (a) {
            C3385g.m8415b("EventReportTask", "workKey is refresh,begin report all data");
            this.f15989c = "alltype";
        }
        Map<String, List<C3376bq>> a2 = C3382e.m8436a(this.f15987a, this.f15988b, this.f15989c);
        if (a2.size() == 0) {
            C3385g.m8417a("EventReportTask", "no have events to report: tag:%s : type:%s", this.f15988b, this.f15989c);
            return;
        }
        for (Map.Entry<String, List<C3376bq>> entry : a2.entrySet()) {
            m8347a(entry.getKey(), entry.getValue());
        }
        if ("alltype".equals(this.f15989c)) {
            C3397q.m8363a(this.f15987a, "stat_v2_1", new String[0]);
            C3397q.m8363a(this.f15987a, "cached_v2_1", new String[0]);
        } else {
            String a3 = AbstractC3330ad.m8713a(this.f15988b, this.f15989c);
            C3397q.m8363a(this.f15987a, "stat_v2_1", a3);
            C3397q.m8363a(this.f15987a, "cached_v2_1", a3);
        }
        if (a) {
            C3385g.m8415b("EventReportTask", "refresh local key");
            C3393n.m8387a().m8385b();
            C3379bt.m8453a().m8452a(C3379bt.m8453a().m8451b());
        }
    }
}
