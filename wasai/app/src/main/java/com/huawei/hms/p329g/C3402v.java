package com.huawei.hms.p329g;

import java.util.List;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;
import org.json.JSONArray;
import org.json.JSONException;

/* renamed from: com.huawei.hms.g.v */
/* loaded from: classes.dex */
public class C3402v implements AbstractRunnableC3403w {

    /* renamed from: a */
    private String f15991a;

    /* renamed from: b */
    private String f15992b;

    /* renamed from: c */
    private String f15993c;

    /* renamed from: d */
    private List<C3376bq> f15994d;

    public C3402v(List<C3376bq> list, String str, String str2, String str3) {
        this.f15991a = str;
        this.f15992b = str2;
        this.f15993c = str3;
        this.f15994d = list;
    }

    /* renamed from: a */
    private void m8346a() {
        C3397q.m8363a(AbstractC3328ab.m8724j(), "backup_event", AbstractC3330ad.m8712a(this.f15991a, this.f15993c, this.f15992b));
    }

    @Override // java.lang.Runnable
    public void run() {
        List<C3376bq> list = this.f15994d;
        if (list == null || list.size() == 0) {
            C3385g.m8415b("FailedEventHandlerTask", "failed events is empty");
            return;
        }
        if (C3407z.m8337a(AbstractC3328ab.m8724j(), "cached_v2_1", AbstractC3328ab.m8725i() * NTLMConstants.FLAG_UNIDENTIFIED_4)) {
            C3385g.m8413c("FailedEventHandlerTask", "The cacheFile is full,Can not writing data! reqID:" + this.f15992b);
            return;
        }
        String a = AbstractC3330ad.m8713a(this.f15991a, this.f15993c);
        List<C3376bq> list2 = C3382e.m8432b(AbstractC3328ab.m8724j(), "cached_v2_1", a).get(a);
        if (!(list2 == null || list2.size() == 0)) {
            this.f15994d.addAll(list2);
        }
        JSONArray jSONArray = new JSONArray();
        for (C3376bq bqVar : this.f15994d) {
            try {
                jSONArray.put(bqVar.m8463d());
            } catch (JSONException unused) {
                C3385g.m8413c("FailedEventHandlerTask", "event to json error");
            }
        }
        String jSONArray2 = jSONArray.toString();
        if (jSONArray2.length() > AbstractC3328ab.m8726h() * NTLMConstants.FLAG_UNIDENTIFIED_4) {
            C3385g.m8413c("FailedEventHandlerTask", "this failed data is too long,can not writing it");
            this.f15994d = null;
            return;
        }
        C3385g.m8415b("FailedEventHandlerTask", "data send failed, write to cache file...reqID:" + this.f15992b);
        C3397q.m8364a(AbstractC3328ab.m8724j(), "cached_v2_1", a, jSONArray2);
        m8346a();
    }
}
