package com.google.zxing.client.result;

import java.util.Map;

/* renamed from: com.google.zxing.client.result.k */
/* loaded from: classes2.dex */
public final class ExpandedProductParsedResult extends ParsedResult {

    /* renamed from: a */
    public static final String f25839a = "KG";

    /* renamed from: b */
    public static final String f25840b = "LB";

    /* renamed from: c */
    private final String f25841c;

    /* renamed from: d */
    private final String f25842d;

    /* renamed from: e */
    private final String f25843e;

    /* renamed from: f */
    private final String f25844f;

    /* renamed from: g */
    private final String f25845g;

    /* renamed from: h */
    private final String f25846h;

    /* renamed from: i */
    private final String f25847i;

    /* renamed from: j */
    private final String f25848j;

    /* renamed from: k */
    private final String f25849k;

    /* renamed from: l */
    private final String f25850l;

    /* renamed from: m */
    private final String f25851m;

    /* renamed from: n */
    private final String f25852n;

    /* renamed from: o */
    private final String f25853o;

    /* renamed from: p */
    private final String f25854p;

    /* renamed from: q */
    private final Map<String, String> f25855q;

    public ExpandedProductParsedResult(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, Map<String, String> map) {
        super(ParsedResultType.PRODUCT);
        this.f25841c = str;
        this.f25842d = str2;
        this.f25843e = str3;
        this.f25844f = str4;
        this.f25845g = str5;
        this.f25846h = str6;
        this.f25847i = str7;
        this.f25848j = str8;
        this.f25849k = str9;
        this.f25850l = str10;
        this.f25851m = str11;
        this.f25852n = str12;
        this.f25853o = str13;
        this.f25854p = str14;
        this.f25855q = map;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ExpandedProductParsedResult)) {
            return false;
        }
        ExpandedProductParsedResult kVar = (ExpandedProductParsedResult) obj;
        return m15784a(this.f25842d, kVar.f25842d) && m15784a(this.f25843e, kVar.f25843e) && m15784a(this.f25844f, kVar.f25844f) && m15784a(this.f25845g, kVar.f25845g) && m15784a(this.f25847i, kVar.f25847i) && m15784a(this.f25848j, kVar.f25848j) && m15784a(this.f25849k, kVar.f25849k) && m15784a(this.f25850l, kVar.f25850l) && m15784a(this.f25851m, kVar.f25851m) && m15784a(this.f25852n, kVar.f25852n) && m15784a(this.f25853o, kVar.f25853o) && m15784a(this.f25854p, kVar.f25854p) && m15784a(this.f25855q, kVar.f25855q);
    }

    /* renamed from: a */
    private static boolean m15784a(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    public int hashCode() {
        return ((((((((((((m15785a(this.f25842d) ^ 0) ^ m15785a(this.f25843e)) ^ m15785a(this.f25844f)) ^ m15785a(this.f25845g)) ^ m15785a(this.f25847i)) ^ m15785a(this.f25848j)) ^ m15785a(this.f25849k)) ^ m15785a(this.f25850l)) ^ m15785a(this.f25851m)) ^ m15785a(this.f25852n)) ^ m15785a(this.f25853o)) ^ m15785a(this.f25854p)) ^ m15785a(this.f25855q);
    }

    /* renamed from: a */
    private static int m15785a(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    /* renamed from: a */
    public String m15786a() {
        return this.f25841c;
    }

    /* renamed from: b */
    public String m15783b() {
        return this.f25842d;
    }

    /* renamed from: c */
    public String m15782c() {
        return this.f25843e;
    }

    /* renamed from: d */
    public String m15781d() {
        return this.f25844f;
    }

    /* renamed from: e */
    public String m15780e() {
        return this.f25845g;
    }

    /* renamed from: f */
    public String m15779f() {
        return this.f25846h;
    }

    /* renamed from: g */
    public String m15778g() {
        return this.f25847i;
    }

    /* renamed from: h */
    public String m15777h() {
        return this.f25848j;
    }

    /* renamed from: i */
    public String m15776i() {
        return this.f25849k;
    }

    /* renamed from: j */
    public String m15775j() {
        return this.f25850l;
    }

    /* renamed from: k */
    public String m15774k() {
        return this.f25851m;
    }

    /* renamed from: l */
    public String m15773l() {
        return this.f25852n;
    }

    /* renamed from: m */
    public String m15772m() {
        return this.f25853o;
    }

    /* renamed from: n */
    public String m15771n() {
        return this.f25854p;
    }

    /* renamed from: o */
    public Map<String, String> m15770o() {
        return this.f25855q;
    }

    @Override // com.google.zxing.client.result.ParsedResult
    /* renamed from: q */
    public String mo15725q() {
        return String.valueOf(this.f25841c);
    }
}
