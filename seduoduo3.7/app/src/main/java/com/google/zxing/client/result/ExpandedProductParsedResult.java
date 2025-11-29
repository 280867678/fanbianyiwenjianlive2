package com.google.zxing.client.result;

import java.util.Map;

/* loaded from: classes2.dex */
public final class ExpandedProductParsedResult extends ParsedResult {

    /* renamed from: a */
    public final String f28097a;

    /* renamed from: b */
    public final String f28098b;

    /* renamed from: c */
    public final String f28099c;

    /* renamed from: d */
    public final String f28100d;

    /* renamed from: e */
    public final String f28101e;

    /* renamed from: f */
    public final String f28102f;

    /* renamed from: g */
    public final String f28103g;

    /* renamed from: h */
    public final String f28104h;

    /* renamed from: i */
    public final String f28105i;

    /* renamed from: j */
    public final String f28106j;

    /* renamed from: k */
    public final String f28107k;

    /* renamed from: l */
    public final String f28108l;

    /* renamed from: m */
    public final String f28109m;

    /* renamed from: n */
    public final Map<String, String> f28110n;

    /* renamed from: a */
    public static boolean m15141a(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ExpandedProductParsedResult)) {
            return false;
        }
        ExpandedProductParsedResult expandedProductParsedResult = (ExpandedProductParsedResult) obj;
        return m15141a(this.f28098b, expandedProductParsedResult.f28098b) && m15141a(this.f28099c, expandedProductParsedResult.f28099c) && m15141a(this.f28100d, expandedProductParsedResult.f28100d) && m15141a(this.f28101e, expandedProductParsedResult.f28101e) && m15141a(this.f28102f, expandedProductParsedResult.f28102f) && m15141a(this.f28103g, expandedProductParsedResult.f28103g) && m15141a(this.f28104h, expandedProductParsedResult.f28104h) && m15141a(this.f28105i, expandedProductParsedResult.f28105i) && m15141a(this.f28106j, expandedProductParsedResult.f28106j) && m15141a(this.f28107k, expandedProductParsedResult.f28107k) && m15141a(this.f28108l, expandedProductParsedResult.f28108l) && m15141a(this.f28109m, expandedProductParsedResult.f28109m) && m15141a(this.f28110n, expandedProductParsedResult.f28110n);
    }

    public int hashCode() {
        return ((((((((((((m15142a(this.f28098b) ^ 0) ^ m15142a(this.f28099c)) ^ m15142a(this.f28100d)) ^ m15142a(this.f28101e)) ^ m15142a(this.f28102f)) ^ m15142a(this.f28103g)) ^ m15142a(this.f28104h)) ^ m15142a(this.f28105i)) ^ m15142a(this.f28106j)) ^ m15142a(this.f28107k)) ^ m15142a(this.f28108l)) ^ m15142a(this.f28109m)) ^ m15142a(this.f28110n);
    }

    /* renamed from: a */
    public static int m15142a(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    @Override // com.google.zxing.client.result.ParsedResult
    /* renamed from: a */
    public String mo15138a() {
        return String.valueOf(this.f28097a);
    }
}
