package com.tencent.bugly.proguard;

import java.util.HashMap;
import java.util.Map;

/* compiled from: BUGLY */
/* renamed from: com.tencent.bugly.proguard.aq */
/* loaded from: classes.dex */
public final class C3939aq extends AbstractC3951k {

    /* renamed from: i */
    private static Map<String, String> f18475i = new HashMap();

    /* renamed from: a */
    public long f18476a = 0;

    /* renamed from: b */
    public byte f18477b = 0;

    /* renamed from: c */
    public String f18478c = "";

    /* renamed from: d */
    public String f18479d = "";

    /* renamed from: e */
    public String f18480e = "";

    /* renamed from: f */
    public Map<String, String> f18481f = null;

    /* renamed from: h */
    private String f18483h = "";

    /* renamed from: g */
    public boolean f18482g = true;

    @Override // com.tencent.bugly.proguard.AbstractC3951k
    /* renamed from: a */
    public final void mo5960a(C3950j jVar) {
        jVar.m5973a(this.f18476a, 0);
        jVar.m5976a(this.f18477b, 1);
        String str = this.f18478c;
        if (str != null) {
            jVar.m5969a(str, 2);
        }
        String str2 = this.f18479d;
        if (str2 != null) {
            jVar.m5969a(str2, 3);
        }
        String str3 = this.f18480e;
        if (str3 != null) {
            jVar.m5969a(str3, 4);
        }
        Map<String, String> map = this.f18481f;
        if (map != null) {
            jVar.m5967a((Map) map, 5);
        }
        String str4 = this.f18483h;
        if (str4 != null) {
            jVar.m5969a(str4, 6);
        }
        jVar.m5965a(this.f18482g, 7);
    }

    static {
        f18475i.put("", "");
    }

    @Override // com.tencent.bugly.proguard.AbstractC3951k
    /* renamed from: a */
    public final void mo5961a(C3948i iVar) {
        this.f18476a = iVar.m5996a(this.f18476a, 0, true);
        this.f18477b = iVar.m6002a(this.f18477b, 1, true);
        this.f18478c = iVar.m5986b(2, false);
        this.f18479d = iVar.m5986b(3, false);
        this.f18480e = iVar.m5986b(4, false);
        this.f18481f = (Map) iVar.m5993a((C3948i) f18475i, 5, false);
        this.f18483h = iVar.m5986b(6, false);
        boolean z = this.f18482g;
        this.f18482g = iVar.m5997a(7, false);
    }
}
