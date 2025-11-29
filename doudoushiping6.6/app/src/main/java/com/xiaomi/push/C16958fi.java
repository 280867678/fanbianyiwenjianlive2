package com.xiaomi.push;

import android.os.Bundle;
import android.text.TextUtils;

/* renamed from: com.xiaomi.push.fi */
/* loaded from: classes3.dex */
public class C16958fi extends AbstractC16959fj {

    /* renamed from: c */
    private String f53356c;

    /* renamed from: d */
    private String f53357d;

    /* renamed from: e */
    private String f53358e;

    /* renamed from: f */
    private String f53359f;

    /* renamed from: g */
    private String f53360g;

    /* renamed from: h */
    private String f53361h;

    /* renamed from: i */
    private boolean f53362i;

    /* renamed from: j */
    private String f53363j;

    /* renamed from: k */
    private String f53364k;

    /* renamed from: l */
    private String f53365l;

    /* renamed from: m */
    private String f53366m;

    /* renamed from: n */
    private String f53367n;

    /* renamed from: o */
    private boolean f53368o;

    public C16958fi() {
        this.f53356c = null;
        this.f53357d = null;
        this.f53362i = false;
        this.f53364k = "";
        this.f53365l = "";
        this.f53366m = "";
        this.f53367n = "";
        this.f53368o = false;
    }

    public C16958fi(Bundle bundle) {
        super(bundle);
        this.f53356c = null;
        this.f53357d = null;
        this.f53362i = false;
        this.f53364k = "";
        this.f53365l = "";
        this.f53366m = "";
        this.f53367n = "";
        this.f53368o = false;
        this.f53356c = bundle.getString("ext_msg_type");
        this.f53358e = bundle.getString("ext_msg_lang");
        this.f53357d = bundle.getString("ext_msg_thread");
        this.f53359f = bundle.getString("ext_msg_sub");
        this.f53360g = bundle.getString("ext_msg_body");
        this.f53361h = bundle.getString("ext_body_encode");
        this.f53363j = bundle.getString("ext_msg_appid");
        this.f53362i = bundle.getBoolean("ext_msg_trans", false);
        this.f53368o = bundle.getBoolean("ext_msg_encrypt", false);
        this.f53364k = bundle.getString("ext_msg_seq");
        this.f53365l = bundle.getString("ext_msg_mseq");
        this.f53366m = bundle.getString("ext_msg_fseq");
        this.f53367n = bundle.getString("ext_msg_status");
    }

    /* renamed from: a */
    public String m20552a() {
        return this.f53356c;
    }

    /* renamed from: a */
    public void m20551a(String str) {
        this.f53363j = str;
    }

    /* renamed from: a */
    public void m20550a(String str, String str2) {
        this.f53360g = str;
        this.f53361h = str2;
    }

    /* renamed from: a */
    public void m20549a(boolean z) {
        this.f53362i = z;
    }

    @Override // com.xiaomi.push.AbstractC16959fj
    /* renamed from: b */
    public Bundle mo20430b() {
        Bundle b = super.mo20430b();
        if (!TextUtils.isEmpty(this.f53356c)) {
            b.putString("ext_msg_type", this.f53356c);
        }
        String str = this.f53358e;
        if (str != null) {
            b.putString("ext_msg_lang", str);
        }
        String str2 = this.f53359f;
        if (str2 != null) {
            b.putString("ext_msg_sub", str2);
        }
        String str3 = this.f53360g;
        if (str3 != null) {
            b.putString("ext_msg_body", str3);
        }
        if (!TextUtils.isEmpty(this.f53361h)) {
            b.putString("ext_body_encode", this.f53361h);
        }
        String str4 = this.f53357d;
        if (str4 != null) {
            b.putString("ext_msg_thread", str4);
        }
        String str5 = this.f53363j;
        if (str5 != null) {
            b.putString("ext_msg_appid", str5);
        }
        if (this.f53362i) {
            b.putBoolean("ext_msg_trans", true);
        }
        if (!TextUtils.isEmpty(this.f53364k)) {
            b.putString("ext_msg_seq", this.f53364k);
        }
        if (!TextUtils.isEmpty(this.f53365l)) {
            b.putString("ext_msg_mseq", this.f53365l);
        }
        if (!TextUtils.isEmpty(this.f53366m)) {
            b.putString("ext_msg_fseq", this.f53366m);
        }
        if (this.f53368o) {
            b.putBoolean("ext_msg_encrypt", true);
        }
        if (!TextUtils.isEmpty(this.f53367n)) {
            b.putString("ext_msg_status", this.f53367n);
        }
        return b;
    }

    /* renamed from: b */
    public void m20548b(String str) {
        this.f53364k = str;
    }

    /* renamed from: b */
    public void m20547b(boolean z) {
        this.f53368o = z;
    }

    @Override // com.xiaomi.push.AbstractC16959fj
    /* renamed from: c */
    public String mo20429c() {
        C16962fm p;
        StringBuilder sb = new StringBuilder();
        sb.append("<message");
        if (m20512t() != null) {
            sb.append(" xmlns=\"");
            sb.append(m20512t());
            sb.append("\"");
        }
        if (this.f53358e != null) {
            sb.append(" xml:lang=\"");
            sb.append(m20535i());
            sb.append("\"");
        }
        if (m20528k() != null) {
            sb.append(" id=\"");
            sb.append(m20528k());
            sb.append("\"");
        }
        if (m20524m() != null) {
            sb.append(" to=\"");
            sb.append(C16970ft.m20487a(m20524m()));
            sb.append("\"");
        }
        if (!TextUtils.isEmpty(m20543e())) {
            sb.append(" seq=\"");
            sb.append(m20543e());
            sb.append("\"");
        }
        if (!TextUtils.isEmpty(m20541f())) {
            sb.append(" mseq=\"");
            sb.append(m20541f());
            sb.append("\"");
        }
        if (!TextUtils.isEmpty(m20539g())) {
            sb.append(" fseq=\"");
            sb.append(m20539g());
            sb.append("\"");
        }
        if (!TextUtils.isEmpty(m20537h())) {
            sb.append(" status=\"");
            sb.append(m20537h());
            sb.append("\"");
        }
        if (m20522n() != null) {
            sb.append(" from=\"");
            sb.append(C16970ft.m20487a(m20522n()));
            sb.append("\"");
        }
        if (m20526l() != null) {
            sb.append(" chid=\"");
            sb.append(C16970ft.m20487a(m20526l()));
            sb.append("\"");
        }
        if (this.f53362i) {
            sb.append(" transient=\"true\"");
        }
        if (!TextUtils.isEmpty(this.f53363j)) {
            sb.append(" appid=\"");
            sb.append(m20545d());
            sb.append("\"");
        }
        if (!TextUtils.isEmpty(this.f53356c)) {
            sb.append(" type=\"");
            sb.append(this.f53356c);
            sb.append("\"");
        }
        if (this.f53368o) {
            sb.append(" s=\"1\"");
        }
        sb.append(">");
        if (this.f53359f != null) {
            sb.append("<subject>");
            sb.append(C16970ft.m20487a(this.f53359f));
            sb.append("</subject>");
        }
        if (this.f53360g != null) {
            sb.append("<body");
            if (!TextUtils.isEmpty(this.f53361h)) {
                sb.append(" encode=\"");
                sb.append(this.f53361h);
                sb.append("\"");
            }
            sb.append(">");
            sb.append(C16970ft.m20487a(this.f53360g));
            sb.append("</body>");
        }
        if (this.f53357d != null) {
            sb.append("<thread>");
            sb.append(this.f53357d);
            sb.append("</thread>");
        }
        if ("error".equalsIgnoreCase(this.f53356c) && (p = m20518p()) != null) {
            sb.append(p.m20507b());
        }
        sb.append(m20513s());
        sb.append("</message>");
        return sb.toString();
    }

    /* renamed from: c */
    public void m20546c(String str) {
        this.f53365l = str;
    }

    /* renamed from: d */
    public String m20545d() {
        return this.f53363j;
    }

    /* renamed from: d */
    public void m20544d(String str) {
        this.f53366m = str;
    }

    /* renamed from: e */
    public String m20543e() {
        return this.f53364k;
    }

    /* renamed from: e */
    public void m20542e(String str) {
        this.f53367n = str;
    }

    @Override // com.xiaomi.push.AbstractC16959fj
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C16958fi fiVar = (C16958fi) obj;
        if (!super.equals(fiVar)) {
            return false;
        }
        String str = this.f53360g;
        if (str == null ? fiVar.f53360g != null : !str.equals(fiVar.f53360g)) {
            return false;
        }
        String str2 = this.f53358e;
        if (str2 == null ? fiVar.f53358e != null : !str2.equals(fiVar.f53358e)) {
            return false;
        }
        String str3 = this.f53359f;
        if (str3 == null ? fiVar.f53359f != null : !str3.equals(fiVar.f53359f)) {
            return false;
        }
        String str4 = this.f53357d;
        if (str4 == null ? fiVar.f53357d == null : str4.equals(fiVar.f53357d)) {
            return this.f53356c == fiVar.f53356c;
        }
        return false;
    }

    /* renamed from: f */
    public String m20541f() {
        return this.f53365l;
    }

    /* renamed from: f */
    public void m20540f(String str) {
        this.f53356c = str;
    }

    /* renamed from: g */
    public String m20539g() {
        return this.f53366m;
    }

    /* renamed from: g */
    public void m20538g(String str) {
        this.f53359f = str;
    }

    /* renamed from: h */
    public String m20537h() {
        return this.f53367n;
    }

    /* renamed from: h */
    public void m20536h(String str) {
        this.f53360g = str;
    }

    @Override // com.xiaomi.push.AbstractC16959fj
    public int hashCode() {
        String str = this.f53356c;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f53360g;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f53357d;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f53358e;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f53359f;
        if (str5 != null) {
            i = str5.hashCode();
        }
        return hashCode4 + i;
    }

    /* renamed from: i */
    public String m20535i() {
        return this.f53358e;
    }

    /* renamed from: i */
    public void m20534i(String str) {
        this.f53357d = str;
    }

    /* renamed from: j */
    public void m20533j(String str) {
        this.f53358e = str;
    }
}
