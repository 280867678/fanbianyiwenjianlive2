package com.xiaomi.push;

import android.os.Bundle;
import android.text.TextUtils;

/* renamed from: com.xiaomi.push.gb */
/* loaded from: classes2.dex */
public class C6505gb extends AbstractC6506gc {

    /* renamed from: a */
    private boolean f24694a;

    /* renamed from: b */
    private String f24695b;

    /* renamed from: b */
    private boolean f24696b;

    /* renamed from: c */
    private String f24697c;

    /* renamed from: d */
    private String f24698d;

    /* renamed from: e */
    private String f24699e;

    /* renamed from: f */
    private String f24700f;

    /* renamed from: g */
    private String f24701g;

    /* renamed from: h */
    private String f24702h;

    /* renamed from: i */
    private String f24703i;

    /* renamed from: j */
    private String f24704j;

    /* renamed from: k */
    private String f24705k;

    /* renamed from: l */
    private String f24706l;

    public C6505gb() {
        this.f24695b = null;
        this.f24697c = null;
        this.f24694a = false;
        this.f24703i = "";
        this.f24704j = "";
        this.f24705k = "";
        this.f24706l = "";
        this.f24696b = false;
    }

    public C6505gb(Bundle bundle) {
        super(bundle);
        this.f24695b = null;
        this.f24697c = null;
        this.f24694a = false;
        this.f24703i = "";
        this.f24704j = "";
        this.f24705k = "";
        this.f24706l = "";
        this.f24696b = false;
        this.f24695b = bundle.getString("ext_msg_type");
        this.f24698d = bundle.getString("ext_msg_lang");
        this.f24697c = bundle.getString("ext_msg_thread");
        this.f24699e = bundle.getString("ext_msg_sub");
        this.f24700f = bundle.getString("ext_msg_body");
        this.f24701g = bundle.getString("ext_body_encode");
        this.f24702h = bundle.getString("ext_msg_appid");
        this.f24694a = bundle.getBoolean("ext_msg_trans", false);
        this.f24696b = bundle.getBoolean("ext_msg_encrypt", false);
        this.f24703i = bundle.getString("ext_msg_seq");
        this.f24704j = bundle.getString("ext_msg_mseq");
        this.f24705k = bundle.getString("ext_msg_fseq");
        this.f24706l = bundle.getString("ext_msg_status");
    }

    @Override // com.xiaomi.push.AbstractC6506gc
    /* renamed from: a */
    public Bundle mo26343a() {
        Bundle a = super.mo26343a();
        if (!TextUtils.isEmpty(this.f24695b)) {
            a.putString("ext_msg_type", this.f24695b);
        }
        String str = this.f24698d;
        if (str != null) {
            a.putString("ext_msg_lang", str);
        }
        String str2 = this.f24699e;
        if (str2 != null) {
            a.putString("ext_msg_sub", str2);
        }
        String str3 = this.f24700f;
        if (str3 != null) {
            a.putString("ext_msg_body", str3);
        }
        if (!TextUtils.isEmpty(this.f24701g)) {
            a.putString("ext_body_encode", this.f24701g);
        }
        String str4 = this.f24697c;
        if (str4 != null) {
            a.putString("ext_msg_thread", str4);
        }
        String str5 = this.f24702h;
        if (str5 != null) {
            a.putString("ext_msg_appid", str5);
        }
        if (this.f24694a) {
            a.putBoolean("ext_msg_trans", true);
        }
        if (!TextUtils.isEmpty(this.f24703i)) {
            a.putString("ext_msg_seq", this.f24703i);
        }
        if (!TextUtils.isEmpty(this.f24704j)) {
            a.putString("ext_msg_mseq", this.f24704j);
        }
        if (!TextUtils.isEmpty(this.f24705k)) {
            a.putString("ext_msg_fseq", this.f24705k);
        }
        if (this.f24696b) {
            a.putBoolean("ext_msg_encrypt", true);
        }
        if (!TextUtils.isEmpty(this.f24706l)) {
            a.putString("ext_msg_status", this.f24706l);
        }
        return a;
    }

    @Override // com.xiaomi.push.AbstractC6506gc
    /* renamed from: a  reason: collision with other method in class */
    public String mo26343a() {
        C6512gg a;
        StringBuilder sb = new StringBuilder();
        sb.append("<message");
        if (m1757p() != null) {
            sb.append(" xmlns=\"");
            sb.append(m1757p());
            sb.append("\"");
        }
        if (this.f24698d != null) {
            sb.append(" xml:lang=\"");
            sb.append(m1780h());
            sb.append("\"");
        }
        if (m1768j() != null) {
            sb.append(" id=\"");
            sb.append(m1768j());
            sb.append("\"");
        }
        if (m1765l() != null) {
            sb.append(" to=\"");
            sb.append(C6520gn.m1727a(m1765l()));
            sb.append("\"");
        }
        if (!TextUtils.isEmpty(m1788d())) {
            sb.append(" seq=\"");
            sb.append(m1788d());
            sb.append("\"");
        }
        if (!TextUtils.isEmpty(m1786e())) {
            sb.append(" mseq=\"");
            sb.append(m1786e());
            sb.append("\"");
        }
        if (!TextUtils.isEmpty(m1784f())) {
            sb.append(" fseq=\"");
            sb.append(m1784f());
            sb.append("\"");
        }
        if (!TextUtils.isEmpty(m1782g())) {
            sb.append(" status=\"");
            sb.append(m1782g());
            sb.append("\"");
        }
        if (m1763m() != null) {
            sb.append(" from=\"");
            sb.append(C6520gn.m1727a(m1763m()));
            sb.append("\"");
        }
        if (m1767k() != null) {
            sb.append(" chid=\"");
            sb.append(C6520gn.m1727a(m1767k()));
            sb.append("\"");
        }
        if (this.f24694a) {
            sb.append(" transient=\"true\"");
        }
        if (!TextUtils.isEmpty(this.f24702h)) {
            sb.append(" appid=\"");
            sb.append(m1790c());
            sb.append("\"");
        }
        if (!TextUtils.isEmpty(this.f24695b)) {
            sb.append(" type=\"");
            sb.append(this.f24695b);
            sb.append("\"");
        }
        if (this.f24696b) {
            sb.append(" s=\"1\"");
        }
        sb.append(">");
        if (this.f24699e != null) {
            sb.append("<subject>");
            sb.append(C6520gn.m1727a(this.f24699e));
            sb.append("</subject>");
        }
        if (this.f24700f != null) {
            sb.append("<body");
            if (!TextUtils.isEmpty(this.f24701g)) {
                sb.append(" encode=\"");
                sb.append(this.f24701g);
                sb.append("\"");
            }
            sb.append(">");
            sb.append(C6520gn.m1727a(this.f24700f));
            sb.append("</body>");
        }
        if (this.f24697c != null) {
            sb.append("<thread>");
            sb.append(this.f24697c);
            sb.append("</thread>");
        }
        if ("error".equalsIgnoreCase(this.f24695b) && (a = mo26343a()) != null) {
            sb.append(a.m1748a());
        }
        sb.append(m1759o());
        sb.append("</message>");
        return sb.toString();
    }

    @Override // com.xiaomi.push.AbstractC6506gc
    /* renamed from: a */
    public void mo1750a(String str) {
        this.f24702h = str;
    }

    @Override // com.xiaomi.push.AbstractC6506gc
    /* renamed from: a */
    public void mo1770a(String str, String str2) {
        this.f24700f = str;
        this.f24701g = str2;
    }

    /* renamed from: a */
    public void m1793a(boolean z) {
        this.f24694a = z;
    }

    @Override // com.xiaomi.push.AbstractC6506gc
    /* renamed from: b */
    public String mo1729b() {
        return this.f24695b;
    }

    /* renamed from: b */
    public void m1792b(String str) {
        this.f24703i = str;
    }

    /* renamed from: b */
    public void m1791b(boolean z) {
        this.f24696b = z;
    }

    /* renamed from: c */
    public String m1790c() {
        return this.f24702h;
    }

    /* renamed from: c */
    public void m1789c(String str) {
        this.f24704j = str;
    }

    /* renamed from: d */
    public String m1788d() {
        return this.f24703i;
    }

    /* renamed from: d */
    public void m1787d(String str) {
        this.f24705k = str;
    }

    /* renamed from: e */
    public String m1786e() {
        return this.f24704j;
    }

    /* renamed from: e */
    public void m1785e(String str) {
        this.f24706l = str;
    }

    @Override // com.xiaomi.push.AbstractC6506gc
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C6505gb gbVar = (C6505gb) obj;
        if (!super.equals(gbVar)) {
            return false;
        }
        String str = this.f24700f;
        if (str == null ? gbVar.f24700f != null : !str.equals(gbVar.f24700f)) {
            return false;
        }
        String str2 = this.f24698d;
        if (str2 == null ? gbVar.f24698d != null : !str2.equals(gbVar.f24698d)) {
            return false;
        }
        String str3 = this.f24699e;
        if (str3 == null ? gbVar.f24699e != null : !str3.equals(gbVar.f24699e)) {
            return false;
        }
        String str4 = this.f24697c;
        if (str4 == null ? gbVar.f24697c == null : str4.equals(gbVar.f24697c)) {
            return this.f24695b == gbVar.f24695b;
        }
        return false;
    }

    /* renamed from: f */
    public String m1784f() {
        return this.f24705k;
    }

    /* renamed from: f */
    public void m1783f(String str) {
        this.f24695b = str;
    }

    /* renamed from: g */
    public String m1782g() {
        return this.f24706l;
    }

    /* renamed from: g */
    public void m1781g(String str) {
        this.f24699e = str;
    }

    /* renamed from: h */
    public String m1780h() {
        return this.f24698d;
    }

    /* renamed from: h */
    public void m1779h(String str) {
        this.f24700f = str;
    }

    @Override // com.xiaomi.push.AbstractC6506gc
    public int hashCode() {
        String str = this.f24695b;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f24700f;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f24697c;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f24698d;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f24699e;
        if (str5 != null) {
            i = str5.hashCode();
        }
        return hashCode4 + i;
    }

    /* renamed from: i */
    public void m1778i(String str) {
        this.f24697c = str;
    }

    /* renamed from: j */
    public void m1777j(String str) {
        this.f24698d = str;
    }
}
