package com.tencent.bugly.proguard;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* compiled from: BUGLY */
/* renamed from: com.tencent.bugly.proguard.ak */
/* loaded from: classes.dex */
public final class C3933ak extends AbstractC3951k {

    /* renamed from: a */
    public String f18399a = "";

    /* renamed from: b */
    public long f18400b = 0;

    /* renamed from: c */
    public String f18401c = "";

    /* renamed from: d */
    public String f18402d = "";

    /* renamed from: e */
    public String f18403e = "";

    /* renamed from: f */
    public String f18404f = "";

    /* renamed from: g */
    public String f18405g = "";

    /* renamed from: h */
    public Map<String, String> f18406h = null;

    /* renamed from: i */
    public String f18407i = "";

    /* renamed from: j */
    public C3931ai f18408j = null;

    /* renamed from: k */
    public int f18409k = 0;

    /* renamed from: l */
    public String f18410l = "";

    /* renamed from: m */
    public String f18411m = "";

    /* renamed from: n */
    public C3930ah f18412n = null;

    /* renamed from: o */
    public ArrayList<C3930ah> f18413o = null;

    /* renamed from: p */
    public ArrayList<C3930ah> f18414p = null;

    /* renamed from: q */
    public ArrayList<C3932aj> f18415q = null;

    /* renamed from: r */
    public Map<String, String> f18416r = null;

    /* renamed from: s */
    public Map<String, String> f18417s = null;

    /* renamed from: t */
    private String f18418t = "";

    /* renamed from: u */
    private boolean f18419u = true;

    /* renamed from: v */
    private static Map<String, String> f18394v = new HashMap();

    /* renamed from: w */
    private static C3931ai f18395w = new C3931ai();

    /* renamed from: x */
    private static C3930ah f18396x = new C3930ah();

    /* renamed from: y */
    private static ArrayList<C3930ah> f18397y = new ArrayList<>();

    /* renamed from: z */
    private static ArrayList<C3930ah> f18398z = new ArrayList<>();

    /* renamed from: A */
    private static ArrayList<C3932aj> f18391A = new ArrayList<>();

    /* renamed from: B */
    private static Map<String, String> f18392B = new HashMap();

    /* renamed from: C */
    private static Map<String, String> f18393C = new HashMap();

    @Override // com.tencent.bugly.proguard.AbstractC3951k
    /* renamed from: a */
    public final void mo5960a(C3950j jVar) {
        jVar.m5969a(this.f18399a, 0);
        jVar.m5973a(this.f18400b, 1);
        jVar.m5969a(this.f18401c, 2);
        String str = this.f18402d;
        if (str != null) {
            jVar.m5969a(str, 3);
        }
        String str2 = this.f18403e;
        if (str2 != null) {
            jVar.m5969a(str2, 4);
        }
        String str3 = this.f18404f;
        if (str3 != null) {
            jVar.m5969a(str3, 5);
        }
        String str4 = this.f18405g;
        if (str4 != null) {
            jVar.m5969a(str4, 6);
        }
        Map<String, String> map = this.f18406h;
        if (map != null) {
            jVar.m5967a((Map) map, 7);
        }
        String str5 = this.f18407i;
        if (str5 != null) {
            jVar.m5969a(str5, 8);
        }
        C3931ai aiVar = this.f18408j;
        if (aiVar != null) {
            jVar.m5972a((AbstractC3951k) aiVar, 9);
        }
        jVar.m5974a(this.f18409k, 10);
        String str6 = this.f18410l;
        if (str6 != null) {
            jVar.m5969a(str6, 11);
        }
        String str7 = this.f18411m;
        if (str7 != null) {
            jVar.m5969a(str7, 12);
        }
        C3930ah ahVar = this.f18412n;
        if (ahVar != null) {
            jVar.m5972a((AbstractC3951k) ahVar, 13);
        }
        ArrayList<C3930ah> arrayList = this.f18413o;
        if (arrayList != null) {
            jVar.m5968a((Collection) arrayList, 14);
        }
        ArrayList<C3930ah> arrayList2 = this.f18414p;
        if (arrayList2 != null) {
            jVar.m5968a((Collection) arrayList2, 15);
        }
        ArrayList<C3932aj> arrayList3 = this.f18415q;
        if (arrayList3 != null) {
            jVar.m5968a((Collection) arrayList3, 16);
        }
        Map<String, String> map2 = this.f18416r;
        if (map2 != null) {
            jVar.m5967a((Map) map2, 17);
        }
        Map<String, String> map3 = this.f18417s;
        if (map3 != null) {
            jVar.m5967a((Map) map3, 18);
        }
        String str8 = this.f18418t;
        if (str8 != null) {
            jVar.m5969a(str8, 19);
        }
        jVar.m5965a(this.f18419u, 20);
    }

    static {
        f18394v.put("", "");
        f18397y.add(new C3930ah());
        f18398z.add(new C3930ah());
        f18391A.add(new C3932aj());
        f18392B.put("", "");
        f18393C.put("", "");
    }

    @Override // com.tencent.bugly.proguard.AbstractC3951k
    /* renamed from: a */
    public final void mo5961a(C3948i iVar) {
        this.f18399a = iVar.m5986b(0, true);
        this.f18400b = iVar.m5996a(this.f18400b, 1, true);
        this.f18401c = iVar.m5986b(2, true);
        this.f18402d = iVar.m5986b(3, false);
        this.f18403e = iVar.m5986b(4, false);
        this.f18404f = iVar.m5986b(5, false);
        this.f18405g = iVar.m5986b(6, false);
        this.f18406h = (Map) iVar.m5993a((C3948i) f18394v, 7, false);
        this.f18407i = iVar.m5986b(8, false);
        this.f18408j = (C3931ai) iVar.m5994a((AbstractC3951k) f18395w, 9, false);
        this.f18409k = iVar.m5998a(this.f18409k, 10, false);
        this.f18410l = iVar.m5986b(11, false);
        this.f18411m = iVar.m5986b(12, false);
        this.f18412n = (C3930ah) iVar.m5994a((AbstractC3951k) f18396x, 13, false);
        this.f18413o = (ArrayList) iVar.m5993a((C3948i) f18397y, 14, false);
        this.f18414p = (ArrayList) iVar.m5993a((C3948i) f18398z, 15, false);
        this.f18415q = (ArrayList) iVar.m5993a((C3948i) f18391A, 16, false);
        this.f18416r = (Map) iVar.m5993a((C3948i) f18392B, 17, false);
        this.f18417s = (Map) iVar.m5993a((C3948i) f18393C, 18, false);
        this.f18418t = iVar.m5986b(19, false);
        boolean z = this.f18419u;
        this.f18419u = iVar.m5997a(20, false);
    }
}
