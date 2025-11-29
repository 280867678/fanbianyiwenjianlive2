package com.tencent.bugly.proguard;

import java.util.HashMap;
import java.util.Map;

/* renamed from: com.tencent.bugly.proguard.ap */
/* loaded from: classes5.dex */
public final class C12260ap extends AbstractC12276k {

    /* renamed from: y */
    private static byte[] f41757y;

    /* renamed from: z */
    private static Map<String, String> f41758z = new HashMap();

    /* renamed from: a */
    public int f41759a = 0;

    /* renamed from: b */
    public String f41760b = "";

    /* renamed from: c */
    public String f41761c = "";

    /* renamed from: d */
    public String f41762d = "";

    /* renamed from: e */
    public String f41763e = "";

    /* renamed from: f */
    public String f41764f = "";

    /* renamed from: g */
    public int f41765g = 0;

    /* renamed from: h */
    public byte[] f41766h = null;

    /* renamed from: i */
    public String f41767i = "";

    /* renamed from: j */
    public String f41768j = "";

    /* renamed from: k */
    public Map<String, String> f41769k = null;

    /* renamed from: l */
    public String f41770l = "";

    /* renamed from: m */
    public long f41771m = 0;

    /* renamed from: n */
    public String f41772n = "";

    /* renamed from: o */
    public String f41773o = "";

    /* renamed from: p */
    public String f41774p = "";

    /* renamed from: q */
    public long f41775q = 0;

    /* renamed from: r */
    public String f41776r = "";

    /* renamed from: s */
    public String f41777s = "";

    /* renamed from: t */
    public String f41778t = "";

    /* renamed from: u */
    public String f41779u = "";

    /* renamed from: v */
    public String f41780v = "";

    /* renamed from: w */
    public String f41781w = "";

    /* renamed from: x */
    private String f41782x = "";

    @Override // com.tencent.bugly.proguard.AbstractC12276k
    /* renamed from: a */
    public final void mo30684a(C12275j jVar) {
        jVar.m30698a(this.f41759a, 0);
        jVar.m30693a(this.f41760b, 1);
        jVar.m30693a(this.f41761c, 2);
        jVar.m30693a(this.f41762d, 3);
        String str = this.f41763e;
        if (str != null) {
            jVar.m30693a(str, 4);
        }
        jVar.m30693a(this.f41764f, 5);
        jVar.m30698a(this.f41765g, 6);
        jVar.m30688a(this.f41766h, 7);
        String str2 = this.f41767i;
        if (str2 != null) {
            jVar.m30693a(str2, 8);
        }
        String str3 = this.f41768j;
        if (str3 != null) {
            jVar.m30693a(str3, 9);
        }
        Map<String, String> map = this.f41769k;
        if (map != null) {
            jVar.m30691a((Map) map, 10);
        }
        String str4 = this.f41770l;
        if (str4 != null) {
            jVar.m30693a(str4, 11);
        }
        jVar.m30697a(this.f41771m, 12);
        String str5 = this.f41772n;
        if (str5 != null) {
            jVar.m30693a(str5, 13);
        }
        String str6 = this.f41773o;
        if (str6 != null) {
            jVar.m30693a(str6, 14);
        }
        String str7 = this.f41774p;
        if (str7 != null) {
            jVar.m30693a(str7, 15);
        }
        jVar.m30697a(this.f41775q, 16);
        String str8 = this.f41776r;
        if (str8 != null) {
            jVar.m30693a(str8, 17);
        }
        String str9 = this.f41777s;
        if (str9 != null) {
            jVar.m30693a(str9, 18);
        }
        String str10 = this.f41778t;
        if (str10 != null) {
            jVar.m30693a(str10, 19);
        }
        String str11 = this.f41779u;
        if (str11 != null) {
            jVar.m30693a(str11, 20);
        }
        String str12 = this.f41780v;
        if (str12 != null) {
            jVar.m30693a(str12, 21);
        }
        String str13 = this.f41781w;
        if (str13 != null) {
            jVar.m30693a(str13, 22);
        }
        String str14 = this.f41782x;
        if (str14 != null) {
            jVar.m30693a(str14, 23);
        }
    }

    static {
        f41757y = r0;
        byte[] bArr = {0};
        f41758z.put("", "");
    }

    @Override // com.tencent.bugly.proguard.AbstractC12276k
    /* renamed from: a */
    public final void mo30685a(C12273i iVar) {
        this.f41759a = iVar.m30722a(this.f41759a, 0, true);
        this.f41760b = iVar.m30710b(1, true);
        this.f41761c = iVar.m30710b(2, true);
        this.f41762d = iVar.m30710b(3, true);
        this.f41763e = iVar.m30710b(4, false);
        this.f41764f = iVar.m30710b(5, true);
        this.f41765g = iVar.m30722a(this.f41765g, 6, true);
        byte[] bArr = f41757y;
        this.f41766h = iVar.m30708c(7, true);
        this.f41767i = iVar.m30710b(8, false);
        this.f41768j = iVar.m30710b(9, false);
        this.f41769k = (Map) iVar.m30717a((C12273i) f41758z, 10, false);
        this.f41770l = iVar.m30710b(11, false);
        this.f41771m = iVar.m30720a(this.f41771m, 12, false);
        this.f41772n = iVar.m30710b(13, false);
        this.f41773o = iVar.m30710b(14, false);
        this.f41774p = iVar.m30710b(15, false);
        this.f41775q = iVar.m30720a(this.f41775q, 16, false);
        this.f41776r = iVar.m30710b(17, false);
        this.f41777s = iVar.m30710b(18, false);
        this.f41778t = iVar.m30710b(19, false);
        this.f41779u = iVar.m30710b(20, false);
        this.f41780v = iVar.m30710b(21, false);
        this.f41781w = iVar.m30710b(22, false);
        this.f41782x = iVar.m30710b(23, false);
    }
}
