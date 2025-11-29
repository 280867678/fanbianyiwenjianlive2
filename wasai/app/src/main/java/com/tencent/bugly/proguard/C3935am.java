package com.tencent.bugly.proguard;

import java.util.HashMap;
import java.util.Map;

/* compiled from: BUGLY */
/* renamed from: com.tencent.bugly.proguard.am */
/* loaded from: classes.dex */
public final class C3935am extends AbstractC3951k {

    /* renamed from: y */
    private static byte[] f18422y;

    /* renamed from: z */
    private static Map<String, String> f18423z = new HashMap();

    /* renamed from: a */
    public int f18424a = 0;

    /* renamed from: b */
    public String f18425b = "";

    /* renamed from: c */
    public String f18426c = "";

    /* renamed from: d */
    public String f18427d = "";

    /* renamed from: e */
    public String f18428e = "";

    /* renamed from: f */
    public String f18429f = "";

    /* renamed from: g */
    public int f18430g = 0;

    /* renamed from: h */
    public byte[] f18431h = null;

    /* renamed from: i */
    public String f18432i = "";

    /* renamed from: j */
    public String f18433j = "";

    /* renamed from: k */
    public Map<String, String> f18434k = null;

    /* renamed from: l */
    public String f18435l = "";

    /* renamed from: m */
    public long f18436m = 0;

    /* renamed from: n */
    public String f18437n = "";

    /* renamed from: o */
    public String f18438o = "";

    /* renamed from: p */
    public String f18439p = "";

    /* renamed from: q */
    public long f18440q = 0;

    /* renamed from: u */
    private String f18444u = "";

    /* renamed from: r */
    public String f18441r = "";

    /* renamed from: v */
    private String f18445v = "";

    /* renamed from: w */
    private String f18446w = "";

    /* renamed from: s */
    public String f18442s = "";

    /* renamed from: t */
    public String f18443t = "";

    /* renamed from: x */
    private String f18447x = "";

    @Override // com.tencent.bugly.proguard.AbstractC3951k
    /* renamed from: a */
    public final void mo5960a(C3950j jVar) {
        jVar.m5974a(this.f18424a, 0);
        jVar.m5969a(this.f18425b, 1);
        jVar.m5969a(this.f18426c, 2);
        jVar.m5969a(this.f18427d, 3);
        String str = this.f18428e;
        if (str != null) {
            jVar.m5969a(str, 4);
        }
        jVar.m5969a(this.f18429f, 5);
        jVar.m5974a(this.f18430g, 6);
        jVar.m5964a(this.f18431h, 7);
        String str2 = this.f18432i;
        if (str2 != null) {
            jVar.m5969a(str2, 8);
        }
        String str3 = this.f18433j;
        if (str3 != null) {
            jVar.m5969a(str3, 9);
        }
        Map<String, String> map = this.f18434k;
        if (map != null) {
            jVar.m5967a((Map) map, 10);
        }
        String str4 = this.f18435l;
        if (str4 != null) {
            jVar.m5969a(str4, 11);
        }
        jVar.m5973a(this.f18436m, 12);
        String str5 = this.f18437n;
        if (str5 != null) {
            jVar.m5969a(str5, 13);
        }
        String str6 = this.f18438o;
        if (str6 != null) {
            jVar.m5969a(str6, 14);
        }
        String str7 = this.f18439p;
        if (str7 != null) {
            jVar.m5969a(str7, 15);
        }
        jVar.m5973a(this.f18440q, 16);
        String str8 = this.f18444u;
        if (str8 != null) {
            jVar.m5969a(str8, 17);
        }
        String str9 = this.f18441r;
        if (str9 != null) {
            jVar.m5969a(str9, 18);
        }
        String str10 = this.f18445v;
        if (str10 != null) {
            jVar.m5969a(str10, 19);
        }
        String str11 = this.f18446w;
        if (str11 != null) {
            jVar.m5969a(str11, 20);
        }
        String str12 = this.f18442s;
        if (str12 != null) {
            jVar.m5969a(str12, 21);
        }
        String str13 = this.f18443t;
        if (str13 != null) {
            jVar.m5969a(str13, 22);
        }
        String str14 = this.f18447x;
        if (str14 != null) {
            jVar.m5969a(str14, 23);
        }
    }

    static {
        f18422y = r0;
        byte[] bArr = {0};
        f18423z.put("", "");
    }

    @Override // com.tencent.bugly.proguard.AbstractC3951k
    /* renamed from: a */
    public final void mo5961a(C3948i iVar) {
        this.f18424a = iVar.m5998a(this.f18424a, 0, true);
        this.f18425b = iVar.m5986b(1, true);
        this.f18426c = iVar.m5986b(2, true);
        this.f18427d = iVar.m5986b(3, true);
        this.f18428e = iVar.m5986b(4, false);
        this.f18429f = iVar.m5986b(5, true);
        this.f18430g = iVar.m5998a(this.f18430g, 6, true);
        byte[] bArr = f18422y;
        this.f18431h = iVar.m5984c(7, true);
        this.f18432i = iVar.m5986b(8, false);
        this.f18433j = iVar.m5986b(9, false);
        this.f18434k = (Map) iVar.m5993a((C3948i) f18423z, 10, false);
        this.f18435l = iVar.m5986b(11, false);
        this.f18436m = iVar.m5996a(this.f18436m, 12, false);
        this.f18437n = iVar.m5986b(13, false);
        this.f18438o = iVar.m5986b(14, false);
        this.f18439p = iVar.m5986b(15, false);
        this.f18440q = iVar.m5996a(this.f18440q, 16, false);
        this.f18444u = iVar.m5986b(17, false);
        this.f18441r = iVar.m5986b(18, false);
        this.f18445v = iVar.m5986b(19, false);
        this.f18446w = iVar.m5986b(20, false);
        this.f18442s = iVar.m5986b(21, false);
        this.f18443t = iVar.m5986b(22, false);
        this.f18447x = iVar.m5986b(23, false);
    }
}
