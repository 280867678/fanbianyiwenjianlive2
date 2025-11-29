package com.tencent.bugly.proguard;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.tencent.bugly.proguard.an */
/* loaded from: classes5.dex */
public final class C12258an extends AbstractC12276k {

    /* renamed from: a */
    public String f41734a = "";

    /* renamed from: b */
    public long f41735b = 0;

    /* renamed from: c */
    public String f41736c = "";

    /* renamed from: d */
    public String f41737d = "";

    /* renamed from: e */
    public String f41738e = "";

    /* renamed from: f */
    public String f41739f = "";

    /* renamed from: g */
    public String f41740g = "";

    /* renamed from: h */
    public Map<String, String> f41741h = null;

    /* renamed from: i */
    public String f41742i = "";

    /* renamed from: j */
    public C12256al f41743j = null;

    /* renamed from: k */
    public int f41744k = 0;

    /* renamed from: l */
    public String f41745l = "";

    /* renamed from: m */
    public String f41746m = "";

    /* renamed from: n */
    public C12255ak f41747n = null;

    /* renamed from: o */
    public ArrayList<C12255ak> f41748o = null;

    /* renamed from: p */
    public ArrayList<C12255ak> f41749p = null;

    /* renamed from: q */
    public ArrayList<C12257am> f41750q = null;

    /* renamed from: r */
    public Map<String, String> f41751r = null;

    /* renamed from: s */
    public Map<String, String> f41752s = null;

    /* renamed from: t */
    public String f41753t = "";

    /* renamed from: u */
    private boolean f41754u = true;

    /* renamed from: v */
    private static Map<String, String> f41729v = new HashMap();

    /* renamed from: w */
    private static C12256al f41730w = new C12256al();

    /* renamed from: x */
    private static C12255ak f41731x = new C12255ak();

    /* renamed from: y */
    private static ArrayList<C12255ak> f41732y = new ArrayList<>();

    /* renamed from: z */
    private static ArrayList<C12255ak> f41733z = new ArrayList<>();

    /* renamed from: A */
    private static ArrayList<C12257am> f41726A = new ArrayList<>();

    /* renamed from: B */
    private static Map<String, String> f41727B = new HashMap();

    /* renamed from: C */
    private static Map<String, String> f41728C = new HashMap();

    @Override // com.tencent.bugly.proguard.AbstractC12276k
    /* renamed from: a */
    public final void mo30684a(C12275j jVar) {
        jVar.m30693a(this.f41734a, 0);
        jVar.m30697a(this.f41735b, 1);
        jVar.m30693a(this.f41736c, 2);
        String str = this.f41737d;
        if (str != null) {
            jVar.m30693a(str, 3);
        }
        String str2 = this.f41738e;
        if (str2 != null) {
            jVar.m30693a(str2, 4);
        }
        String str3 = this.f41739f;
        if (str3 != null) {
            jVar.m30693a(str3, 5);
        }
        String str4 = this.f41740g;
        if (str4 != null) {
            jVar.m30693a(str4, 6);
        }
        Map<String, String> map = this.f41741h;
        if (map != null) {
            jVar.m30691a((Map) map, 7);
        }
        String str5 = this.f41742i;
        if (str5 != null) {
            jVar.m30693a(str5, 8);
        }
        C12256al alVar = this.f41743j;
        if (alVar != null) {
            jVar.m30696a((AbstractC12276k) alVar, 9);
        }
        jVar.m30698a(this.f41744k, 10);
        String str6 = this.f41745l;
        if (str6 != null) {
            jVar.m30693a(str6, 11);
        }
        String str7 = this.f41746m;
        if (str7 != null) {
            jVar.m30693a(str7, 12);
        }
        C12255ak akVar = this.f41747n;
        if (akVar != null) {
            jVar.m30696a((AbstractC12276k) akVar, 13);
        }
        ArrayList<C12255ak> arrayList = this.f41748o;
        if (arrayList != null) {
            jVar.m30692a((Collection) arrayList, 14);
        }
        ArrayList<C12255ak> arrayList2 = this.f41749p;
        if (arrayList2 != null) {
            jVar.m30692a((Collection) arrayList2, 15);
        }
        ArrayList<C12257am> arrayList3 = this.f41750q;
        if (arrayList3 != null) {
            jVar.m30692a((Collection) arrayList3, 16);
        }
        Map<String, String> map2 = this.f41751r;
        if (map2 != null) {
            jVar.m30691a((Map) map2, 17);
        }
        Map<String, String> map3 = this.f41752s;
        if (map3 != null) {
            jVar.m30691a((Map) map3, 18);
        }
        String str8 = this.f41753t;
        if (str8 != null) {
            jVar.m30693a(str8, 19);
        }
        jVar.m30689a(this.f41754u, 20);
    }

    static {
        f41729v.put("", "");
        f41732y.add(new C12255ak());
        f41733z.add(new C12255ak());
        f41726A.add(new C12257am());
        f41727B.put("", "");
        f41728C.put("", "");
    }

    @Override // com.tencent.bugly.proguard.AbstractC12276k
    /* renamed from: a */
    public final void mo30685a(C12273i iVar) {
        this.f41734a = iVar.m30710b(0, true);
        this.f41735b = iVar.m30720a(this.f41735b, 1, true);
        this.f41736c = iVar.m30710b(2, true);
        this.f41737d = iVar.m30710b(3, false);
        this.f41738e = iVar.m30710b(4, false);
        this.f41739f = iVar.m30710b(5, false);
        this.f41740g = iVar.m30710b(6, false);
        this.f41741h = (Map) iVar.m30717a((C12273i) f41729v, 7, false);
        this.f41742i = iVar.m30710b(8, false);
        this.f41743j = (C12256al) iVar.m30718a((AbstractC12276k) f41730w, 9, false);
        this.f41744k = iVar.m30722a(this.f41744k, 10, false);
        this.f41745l = iVar.m30710b(11, false);
        this.f41746m = iVar.m30710b(12, false);
        this.f41747n = (C12255ak) iVar.m30718a((AbstractC12276k) f41731x, 13, false);
        this.f41748o = (ArrayList) iVar.m30717a((C12273i) f41732y, 14, false);
        this.f41749p = (ArrayList) iVar.m30717a((C12273i) f41733z, 15, false);
        this.f41750q = (ArrayList) iVar.m30717a((C12273i) f41726A, 16, false);
        this.f41751r = (Map) iVar.m30717a((C12273i) f41727B, 17, false);
        this.f41752s = (Map) iVar.m30717a((C12273i) f41728C, 18, false);
        this.f41753t = iVar.m30710b(19, false);
        boolean z = this.f41754u;
        this.f41754u = iVar.m30721a(20, false);
    }
}
