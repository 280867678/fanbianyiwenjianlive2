package com.tencent.bugly.proguard;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* compiled from: BUGLY */
/* renamed from: com.tencent.bugly.proguard.ar */
/* loaded from: classes.dex */
public final class C3940ar extends AbstractC3951k implements Cloneable {

    /* renamed from: f */
    private static ArrayList<C3939aq> f18484f;

    /* renamed from: g */
    private static Map<String, String> f18485g;

    /* renamed from: a */
    public byte f18486a = 0;

    /* renamed from: b */
    public String f18487b = "";

    /* renamed from: c */
    public String f18488c = "";

    /* renamed from: d */
    public ArrayList<C3939aq> f18489d = null;

    /* renamed from: e */
    public Map<String, String> f18490e = null;

    @Override // com.tencent.bugly.proguard.AbstractC3951k
    /* renamed from: a */
    public final void mo5959a(StringBuilder sb, int i) {
    }

    @Override // com.tencent.bugly.proguard.AbstractC3951k
    /* renamed from: a */
    public final void mo5960a(C3950j jVar) {
        jVar.m5976a(this.f18486a, 0);
        String str = this.f18487b;
        if (str != null) {
            jVar.m5969a(str, 1);
        }
        String str2 = this.f18488c;
        if (str2 != null) {
            jVar.m5969a(str2, 2);
        }
        ArrayList<C3939aq> arrayList = this.f18489d;
        if (arrayList != null) {
            jVar.m5968a((Collection) arrayList, 3);
        }
        Map<String, String> map = this.f18490e;
        if (map != null) {
            jVar.m5967a((Map) map, 4);
        }
    }

    @Override // com.tencent.bugly.proguard.AbstractC3951k
    /* renamed from: a */
    public final void mo5961a(C3948i iVar) {
        this.f18486a = iVar.m6002a(this.f18486a, 0, true);
        this.f18487b = iVar.m5986b(1, false);
        this.f18488c = iVar.m5986b(2, false);
        if (f18484f == null) {
            f18484f = new ArrayList<>();
            f18484f.add(new C3939aq());
        }
        this.f18489d = (ArrayList) iVar.m5993a((C3948i) f18484f, 3, false);
        if (f18485g == null) {
            f18485g = new HashMap();
            f18485g.put("", "");
        }
        this.f18490e = (Map) iVar.m5993a((C3948i) f18485g, 4, false);
    }
}
