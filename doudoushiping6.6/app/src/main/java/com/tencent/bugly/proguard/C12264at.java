package com.tencent.bugly.proguard;

import java.util.HashMap;
import java.util.Map;

/* renamed from: com.tencent.bugly.proguard.at */
/* loaded from: classes5.dex */
public final class C12264at extends AbstractC12276k {

    /* renamed from: i */
    private static Map<String, String> f41810i = new HashMap();

    /* renamed from: a */
    public long f41811a = 0;

    /* renamed from: b */
    public byte f41812b = 0;

    /* renamed from: c */
    public String f41813c = "";

    /* renamed from: d */
    public String f41814d = "";

    /* renamed from: e */
    public String f41815e = "";

    /* renamed from: f */
    public Map<String, String> f41816f = null;

    /* renamed from: g */
    public String f41817g = "";

    /* renamed from: h */
    public boolean f41818h = true;

    @Override // com.tencent.bugly.proguard.AbstractC12276k
    /* renamed from: a */
    public final void mo30684a(C12275j jVar) {
        jVar.m30697a(this.f41811a, 0);
        jVar.m30700a(this.f41812b, 1);
        String str = this.f41813c;
        if (str != null) {
            jVar.m30693a(str, 2);
        }
        String str2 = this.f41814d;
        if (str2 != null) {
            jVar.m30693a(str2, 3);
        }
        String str3 = this.f41815e;
        if (str3 != null) {
            jVar.m30693a(str3, 4);
        }
        Map<String, String> map = this.f41816f;
        if (map != null) {
            jVar.m30691a((Map) map, 5);
        }
        String str4 = this.f41817g;
        if (str4 != null) {
            jVar.m30693a(str4, 6);
        }
        jVar.m30689a(this.f41818h, 7);
    }

    static {
        f41810i.put("", "");
    }

    @Override // com.tencent.bugly.proguard.AbstractC12276k
    /* renamed from: a */
    public final void mo30685a(C12273i iVar) {
        this.f41811a = iVar.m30720a(this.f41811a, 0, true);
        this.f41812b = iVar.m30726a(this.f41812b, 1, true);
        this.f41813c = iVar.m30710b(2, false);
        this.f41814d = iVar.m30710b(3, false);
        this.f41815e = iVar.m30710b(4, false);
        this.f41816f = (Map) iVar.m30717a((C12273i) f41810i, 5, false);
        this.f41817g = iVar.m30710b(6, false);
        boolean z = this.f41818h;
        this.f41818h = iVar.m30721a(7, false);
    }
}
