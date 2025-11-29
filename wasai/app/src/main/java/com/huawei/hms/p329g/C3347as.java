package com.huawei.hms.p329g;

import android.content.Context;
import android.text.TextUtils;
import java.util.LinkedHashMap;

/* renamed from: com.huawei.hms.g.as */
/* loaded from: classes.dex */
public class C3347as {

    /* renamed from: a */
    public C3372bm f15830a;

    /* renamed from: b */
    private String f15831b;

    public C3347as(String str) {
        this.f15831b = str;
        this.f15830a = new C3372bm(str);
        C3368bi.m8567a().m8565a(this.f15831b, this.f15830a);
    }

    /* renamed from: b */
    private C3370bk m8644b(int i) {
        switch (i) {
            case 0:
                return this.f15830a.m8485b();
            case 1:
                return this.f15830a.m8488a();
            case 2:
                return this.f15830a.m8483c();
            case 3:
                return this.f15830a.m8482d();
            default:
                return null;
        }
    }

    /* renamed from: c */
    private boolean m8642c(int i) {
        if (i != 2) {
            C3370bk b = m8644b(i);
            if (b != null && !TextUtils.isEmpty(b.m8527h())) {
                return true;
            }
            C3385g.m8413c("hmsSdk", "verifyURL(): URL check failed. type: " + i);
            return false;
        } else if ("_default_config_tag".equals(this.f15831b)) {
            return true;
        } else {
            C3385g.m8413c("hmsSdk", "verifyURL(): type: preins. Only default config can report Pre-install data.");
            return false;
        }
    }

    /* renamed from: a */
    public void m8648a(int i) {
        C3385g.m8417a("hmsSdk", "HiAnalyticsInstance.onReport() is execute.TAG: %s,TYPE: %d", this.f15831b, Integer.valueOf(i));
        C3346ar.m8655a().m8653a(this.f15831b, i);
    }

    /* renamed from: a */
    public void m8647a(int i, String str, LinkedHashMap<String, String> linkedHashMap) {
        C3385g.m8417a("hmsSdk", "HiAnalyticsInstance.onEvent(int type, String eventId, Map<String, String> mapValue) is execute.TAG: %s,TYPE: %d", this.f15831b, Integer.valueOf(i));
        if (C3327aa.m8741a(str) || !m8642c(i)) {
            C3385g.m8413c("hmsSdk", "onEvent() parameters check fail. Nothing will be recorded.TAG: " + this.f15831b + ", TYPE: " + i);
            return;
        }
        if (!C3327aa.m8737a(linkedHashMap)) {
            C3385g.m8413c("hmsSdk", "onEvent() parameter mapValue will be cleared.TAG: " + this.f15831b + ", TYPE: " + i);
            linkedHashMap = null;
        }
        C3346ar.m8655a().m8652a(this.f15831b, i, str, linkedHashMap);
    }

    /* renamed from: a */
    public void m8646a(Context context, String str, String str2) {
        C3385g.m8415b("hmsSdk", "HiAnalyticsInstance.onEvent(eventId, mapValue) is execute.TAG : " + this.f15831b);
        if (context == null) {
            C3385g.m8413c("hmsSdk", "context is null in onevent ");
        } else if (C3327aa.m8741a(str) || !m8642c(0)) {
            C3385g.m8413c("hmsSdk", "onEvent() parameters check fail. Nothing will be recorded.TAG: " + this.f15831b);
        } else {
            if (!C3327aa.m8740a("value", str2, 65536)) {
                C3385g.m8413c("hmsSdk", "onEvent() parameter VALUE is overlong, content will be cleared.TAG: " + this.f15831b);
                str2 = "";
            }
            C3346ar.m8655a().m8651a(this.f15831b, context, str, str2);
        }
    }

    /* renamed from: a */
    public void m8645a(C3370bk bkVar) {
        C3385g.m8415b("hmsSdk", "HiAnalyticsInstanceImpl.setMaintConf() is executed.TAG : " + this.f15831b);
        if (bkVar == null) {
            C3385g.m8413c("hmsSdk", "HiAnalyticsInstanceImpl.setMaintConf(): config for maint is null!");
            this.f15830a.m8487a((C3370bk) null);
            return;
        }
        this.f15830a.m8487a(bkVar);
    }

    /* renamed from: b */
    public void m8643b(C3370bk bkVar) {
        C3385g.m8415b("hmsSdk", "HiAnalyticsInstanceImpl.setOperConf() is executed.TAG: " + this.f15831b);
        if (bkVar == null) {
            this.f15830a.m8484b(null);
            C3385g.m8413c("hmsSdk", "HiAnalyticsInstanceImpl.setOperConf(): config for oper is null!");
            return;
        }
        this.f15830a.m8484b(bkVar);
    }
}
