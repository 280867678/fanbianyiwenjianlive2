package com.google.zxing.client.result;

import java.util.Map;
import java.util.Objects;

/* renamed from: com.google.zxing.client.result.k */
/* loaded from: classes4.dex */
public final class C7041k extends AbstractC7047q {

    /* renamed from: a */
    public static final String f23166a = "KG";

    /* renamed from: b */
    public static final String f23167b = "LB";

    /* renamed from: c */
    private final String f23168c;

    /* renamed from: d */
    private final String f23169d;

    /* renamed from: e */
    private final String f23170e;

    /* renamed from: f */
    private final String f23171f;

    /* renamed from: g */
    private final String f23172g;

    /* renamed from: h */
    private final String f23173h;

    /* renamed from: i */
    private final String f23174i;

    /* renamed from: j */
    private final String f23175j;

    /* renamed from: k */
    private final String f23176k;

    /* renamed from: l */
    private final String f23177l;

    /* renamed from: m */
    private final String f23178m;

    /* renamed from: n */
    private final String f23179n;

    /* renamed from: o */
    private final String f23180o;

    /* renamed from: p */
    private final String f23181p;

    /* renamed from: q */
    private final Map<String, String> f23182q;

    public C7041k(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, Map<String, String> map) {
        super(ParsedResultType.PRODUCT);
        this.f23168c = str;
        this.f23169d = str2;
        this.f23170e = str3;
        this.f23171f = str4;
        this.f23172g = str5;
        this.f23173h = str6;
        this.f23174i = str7;
        this.f23175j = str8;
        this.f23176k = str9;
        this.f23177l = str10;
        this.f23178m = str11;
        this.f23179n = str12;
        this.f23180o = str13;
        this.f23181p = str14;
        this.f23182q = map;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C7041k)) {
            return false;
        }
        C7041k kVar = (C7041k) obj;
        return Objects.equals(this.f23169d, kVar.f23169d) && Objects.equals(this.f23170e, kVar.f23170e) && Objects.equals(this.f23171f, kVar.f23171f) && Objects.equals(this.f23172g, kVar.f23172g) && Objects.equals(this.f23174i, kVar.f23174i) && Objects.equals(this.f23175j, kVar.f23175j) && Objects.equals(this.f23176k, kVar.f23176k) && Objects.equals(this.f23177l, kVar.f23177l) && Objects.equals(this.f23178m, kVar.f23178m) && Objects.equals(this.f23179n, kVar.f23179n) && Objects.equals(this.f23180o, kVar.f23180o) && Objects.equals(this.f23181p, kVar.f23181p) && Objects.equals(this.f23182q, kVar.f23182q);
    }

    public int hashCode() {
        return (((((((((((Objects.hashCode(this.f23169d) ^ Objects.hashCode(this.f23170e)) ^ Objects.hashCode(this.f23171f)) ^ Objects.hashCode(this.f23172g)) ^ Objects.hashCode(this.f23174i)) ^ Objects.hashCode(this.f23175j)) ^ Objects.hashCode(this.f23176k)) ^ Objects.hashCode(this.f23177l)) ^ Objects.hashCode(this.f23178m)) ^ Objects.hashCode(this.f23179n)) ^ Objects.hashCode(this.f23180o)) ^ Objects.hashCode(this.f23181p)) ^ Objects.hashCode(this.f23182q);
    }

    /* renamed from: a */
    public String m46888a() {
        return this.f23168c;
    }

    /* renamed from: b */
    public String m46887b() {
        return this.f23169d;
    }

    /* renamed from: c */
    public String m46886c() {
        return this.f23170e;
    }

    /* renamed from: d */
    public String m46885d() {
        return this.f23171f;
    }

    /* renamed from: e */
    public String m46884e() {
        return this.f23172g;
    }

    /* renamed from: f */
    public String m46883f() {
        return this.f23173h;
    }

    /* renamed from: g */
    public String m46882g() {
        return this.f23174i;
    }

    /* renamed from: h */
    public String m46881h() {
        return this.f23175j;
    }

    /* renamed from: i */
    public String m46880i() {
        return this.f23176k;
    }

    /* renamed from: j */
    public String m46879j() {
        return this.f23177l;
    }

    /* renamed from: k */
    public String m46878k() {
        return this.f23178m;
    }

    /* renamed from: l */
    public String m46877l() {
        return this.f23179n;
    }

    /* renamed from: m */
    public String m46876m() {
        return this.f23180o;
    }

    /* renamed from: n */
    public String m46875n() {
        return this.f23181p;
    }

    /* renamed from: o */
    public Map<String, String> m46874o() {
        return this.f23182q;
    }

    @Override // com.google.zxing.client.result.AbstractC7047q
    /* renamed from: q */
    public String mo46829q() {
        return String.valueOf(this.f23168c);
    }
}
