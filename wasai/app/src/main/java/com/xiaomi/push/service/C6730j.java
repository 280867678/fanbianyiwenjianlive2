package com.xiaomi.push.service;

import com.xiaomi.push.AbstractC6543he;
import com.xiaomi.push.C6548hj;
import java.util.List;

/* renamed from: com.xiaomi.push.service.j */
/* loaded from: classes2.dex */
public class C6730j implements AbstractC6543he {

    /* renamed from: a */
    private final XMPushService f26056a;

    public C6730j(XMPushService xMPushService) {
        this.f26056a = xMPushService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public String m495a(String str) {
        return "com.xiaomi.xmsf".equals(str) ? "1000271" : this.f26056a.getSharedPreferences("pref_registered_pkg_names", 0).getString(str, null);
    }

    @Override // com.xiaomi.push.AbstractC6543he
    /* renamed from: a */
    public void mo494a(List<C6548hj> list, String str, String str2) {
        this.f26056a.m878a(new C6731k(this, 4, str, list, str2));
    }
}
