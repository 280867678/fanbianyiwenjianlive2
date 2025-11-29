package com.google.zxing.client.result;

import java.util.Map;

/* renamed from: com.google.zxing.client.result.k */
/* loaded from: classes.dex */
public final class ExpandedProductParsedResult extends ParsedResult {

    /* renamed from: a */
    public static final String f23813a = "KG";

    /* renamed from: b */
    public static final String f23814b = "LB";

    /* renamed from: c */
    private final String f23815c;

    /* renamed from: d */
    private final String f23816d;

    /* renamed from: e */
    private final String f23817e;

    /* renamed from: f */
    private final String f23818f;

    /* renamed from: g */
    private final String f23819g;

    /* renamed from: h */
    private final String f23820h;

    /* renamed from: i */
    private final String f23821i;

    /* renamed from: j */
    private final String f23822j;

    /* renamed from: k */
    private final String f23823k;

    /* renamed from: l */
    private final String f23824l;

    /* renamed from: m */
    private final String f23825m;

    /* renamed from: n */
    private final String f23826n;

    /* renamed from: o */
    private final String f23827o;

    /* renamed from: p */
    private final String f23828p;

    /* renamed from: q */
    private final Map<String, String> f23829q;

    public ExpandedProductParsedResult(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, Map<String, String> map) {
        super(ParsedResultType.PRODUCT);
        this.f23815c = str;
        this.f23816d = str2;
        this.f23817e = str3;
        this.f23818f = str4;
        this.f23819g = str5;
        this.f23820h = str6;
        this.f23821i = str7;
        this.f23822j = str8;
        this.f23823k = str9;
        this.f23824l = str10;
        this.f23825m = str11;
        this.f23826n = str12;
        this.f23827o = str13;
        this.f23828p = str14;
        this.f23829q = map;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ExpandedProductParsedResult)) {
            return false;
        }
        ExpandedProductParsedResult kVar = (ExpandedProductParsedResult) obj;
        return m13199a(this.f23816d, kVar.f23816d) && m13199a(this.f23817e, kVar.f23817e) && m13199a(this.f23818f, kVar.f23818f) && m13199a(this.f23819g, kVar.f23819g) && m13199a(this.f23821i, kVar.f23821i) && m13199a(this.f23822j, kVar.f23822j) && m13199a(this.f23823k, kVar.f23823k) && m13199a(this.f23824l, kVar.f23824l) && m13199a(this.f23825m, kVar.f23825m) && m13199a(this.f23826n, kVar.f23826n) && m13199a(this.f23827o, kVar.f23827o) && m13199a(this.f23828p, kVar.f23828p) && m13199a(this.f23829q, kVar.f23829q);
    }

    /* renamed from: a */
    private static boolean m13199a(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    public int hashCode() {
        return ((((((((((((m13200a(this.f23816d) ^ 0) ^ m13200a(this.f23817e)) ^ m13200a(this.f23818f)) ^ m13200a(this.f23819g)) ^ m13200a(this.f23821i)) ^ m13200a(this.f23822j)) ^ m13200a(this.f23823k)) ^ m13200a(this.f23824l)) ^ m13200a(this.f23825m)) ^ m13200a(this.f23826n)) ^ m13200a(this.f23827o)) ^ m13200a(this.f23828p)) ^ m13200a(this.f23829q);
    }

    /* renamed from: a */
    private static int m13200a(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    /* renamed from: a */
    public String m13201a() {
        return this.f23815c;
    }

    /* renamed from: b */
    public String m13198b() {
        return this.f23816d;
    }

    /* renamed from: c */
    public String m13197c() {
        return this.f23817e;
    }

    /* renamed from: d */
    public String m13196d() {
        return this.f23818f;
    }

    /* renamed from: e */
    public String m13195e() {
        return this.f23819g;
    }

    /* renamed from: f */
    public String m13194f() {
        return this.f23820h;
    }

    /* renamed from: g */
    public String m13193g() {
        return this.f23821i;
    }

    /* renamed from: h */
    public String m13192h() {
        return this.f23822j;
    }

    /* renamed from: i */
    public String m13191i() {
        return this.f23823k;
    }

    /* renamed from: j */
    public String m13190j() {
        return this.f23824l;
    }

    /* renamed from: k */
    public String m13189k() {
        return this.f23825m;
    }

    /* renamed from: l */
    public String m13188l() {
        return this.f23826n;
    }

    /* renamed from: m */
    public String m13187m() {
        return this.f23827o;
    }

    /* renamed from: n */
    public String m13186n() {
        return this.f23828p;
    }

    /* renamed from: o */
    public Map<String, String> m13185o() {
        return this.f23829q;
    }

    @Override // com.google.zxing.client.result.ParsedResult
    /* renamed from: q */
    public String mo13140q() {
        return String.valueOf(this.f23815c);
    }
}
