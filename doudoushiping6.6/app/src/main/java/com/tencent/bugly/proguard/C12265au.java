package com.tencent.bugly.proguard;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.tencent.bugly.proguard.au */
/* loaded from: classes5.dex */
public final class C12265au extends AbstractC12276k implements Cloneable {

    /* renamed from: f */
    private static ArrayList<C12264at> f41819f;

    /* renamed from: g */
    private static Map<String, String> f41820g;

    /* renamed from: a */
    public byte f41821a = 0;

    /* renamed from: b */
    public String f41822b = "";

    /* renamed from: c */
    public String f41823c = "";

    /* renamed from: d */
    public ArrayList<C12264at> f41824d = null;

    /* renamed from: e */
    public Map<String, String> f41825e = null;

    @Override // com.tencent.bugly.proguard.AbstractC12276k
    /* renamed from: a */
    public final void mo30683a(StringBuilder sb, int i) {
    }

    @Override // com.tencent.bugly.proguard.AbstractC12276k
    /* renamed from: a */
    public final void mo30684a(C12275j jVar) {
        jVar.m30700a(this.f41821a, 0);
        String str = this.f41822b;
        if (str != null) {
            jVar.m30693a(str, 1);
        }
        String str2 = this.f41823c;
        if (str2 != null) {
            jVar.m30693a(str2, 2);
        }
        ArrayList<C12264at> arrayList = this.f41824d;
        if (arrayList != null) {
            jVar.m30692a((Collection) arrayList, 3);
        }
        Map<String, String> map = this.f41825e;
        if (map != null) {
            jVar.m30691a((Map) map, 4);
        }
    }

    @Override // com.tencent.bugly.proguard.AbstractC12276k
    /* renamed from: a */
    public final void mo30685a(C12273i iVar) {
        this.f41821a = iVar.m30726a(this.f41821a, 0, true);
        this.f41822b = iVar.m30710b(1, false);
        this.f41823c = iVar.m30710b(2, false);
        if (f41819f == null) {
            f41819f = new ArrayList<>();
            f41819f.add(new C12264at());
        }
        this.f41824d = (ArrayList) iVar.m30717a((C12273i) f41819f, 3, false);
        if (f41820g == null) {
            f41820g = new HashMap();
            f41820g.put("", "");
        }
        this.f41825e = (Map) iVar.m30717a((C12273i) f41820g, 4, false);
    }
}
