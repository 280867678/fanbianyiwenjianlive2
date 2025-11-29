package com.xiaomi.push.service;

import com.xiaomi.push.AbstractC16999gn;
import com.xiaomi.push.C17026hj;
import java.util.List;

/* renamed from: com.xiaomi.push.service.bn */
/* loaded from: classes5.dex */
public class C17177bn implements AbstractC16999gn {

    /* renamed from: a */
    private final XMPushService f54702a;

    public C17177bn(XMPushService xMPushService) {
        this.f54702a = xMPushService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public String m19311a(String str) {
        return "com.xiaomi.xmsf".equals(str) ? "1000271" : this.f54702a.getSharedPreferences("pref_registered_pkg_names", 0).getString(str, null);
    }

    @Override // com.xiaomi.push.AbstractC16999gn
    /* renamed from: a */
    public void mo19310a(List<C17026hj> list, String str, String str2) {
        this.f54702a.m19573a(new C17178bo(this, 4, str, list, str2));
    }
}
