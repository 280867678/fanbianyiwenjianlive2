package com.xiaomi.push;

import android.os.Bundle;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.xiaomi.push.ga */
/* loaded from: classes2.dex */
public class C6503ga extends AbstractC6506gc {

    /* renamed from: a */
    private C6504a f24686a;

    /* renamed from: a */
    private final Map<String, String> f24687a;

    /* renamed from: com.xiaomi.push.ga$a */
    /* loaded from: classes2.dex */
    public static class C6504a {

        /* renamed from: a */
        public static final C6504a f24688a = new C6504a("get");

        /* renamed from: b */
        public static final C6504a f24689b = new C6504a("set");

        /* renamed from: c */
        public static final C6504a f24690c = new C6504a("result");

        /* renamed from: d */
        public static final C6504a f24691d = new C6504a("error");

        /* renamed from: e */
        public static final C6504a f24692e = new C6504a("command");

        /* renamed from: a */
        private String f24693a;

        private C6504a(String str) {
            this.f24693a = str;
        }

        /* renamed from: a */
        public static C6504a m1794a(String str) {
            if (str == null) {
                return null;
            }
            String lowerCase = str.toLowerCase();
            if (f24688a.toString().equals(lowerCase)) {
                return f24688a;
            }
            if (f24689b.toString().equals(lowerCase)) {
                return f24689b;
            }
            if (f24691d.toString().equals(lowerCase)) {
                return f24691d;
            }
            if (f24690c.toString().equals(lowerCase)) {
                return f24690c;
            }
            if (f24692e.toString().equals(lowerCase)) {
                return f24692e;
            }
            return null;
        }

        public String toString() {
            return this.f24693a;
        }
    }

    public C6503ga() {
        this.f24686a = C6504a.f24688a;
        this.f24687a = new HashMap();
    }

    public C6503ga(Bundle bundle) {
        super(bundle);
        this.f24686a = C6504a.f24688a;
        this.f24687a = new HashMap();
        if (bundle.containsKey("ext_iq_type")) {
            this.f24686a = C6504a.m1794a(bundle.getString("ext_iq_type"));
        }
    }

    @Override // com.xiaomi.push.AbstractC6506gc
    /* renamed from: a */
    public Bundle mo26343a() {
        Bundle a = super.mo26343a();
        C6504a aVar = this.f24686a;
        if (aVar != null) {
            a.putString("ext_iq_type", aVar.toString());
        }
        return a;
    }

    @Override // com.xiaomi.push.AbstractC6506gc
    /* renamed from: a  reason: collision with other method in class */
    public C6504a mo26343a() {
        return this.f24686a;
    }

    @Override // com.xiaomi.push.AbstractC6506gc
    /* renamed from: a */
    public String mo26343a() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("<iq ");
        if (m1768j() != null) {
            sb.append("id=\"" + m1768j() + "\" ");
        }
        if (m1765l() != null) {
            sb.append("to=\"");
            sb.append(C6520gn.m1727a(m1765l()));
            sb.append("\" ");
        }
        if (m1763m() != null) {
            sb.append("from=\"");
            sb.append(C6520gn.m1727a(m1763m()));
            sb.append("\" ");
        }
        if (m1767k() != null) {
            sb.append("chid=\"");
            sb.append(C6520gn.m1727a(m1767k()));
            sb.append("\" ");
        }
        for (Map.Entry<String, String> entry : this.f24687a.entrySet()) {
            sb.append(C6520gn.m1727a(entry.getKey()));
            sb.append("=\"");
            sb.append(C6520gn.m1727a(entry.getValue()));
            sb.append("\" ");
        }
        if (this.f24686a == null) {
            str = "type=\"get\">";
        } else {
            sb.append("type=\"");
            sb.append(mo26343a());
            str = "\">";
        }
        sb.append(str);
        String b = mo1729b();
        if (b != null) {
            sb.append(b);
        }
        sb.append(m1759o());
        C6512gg a = mo26343a();
        if (a != null) {
            sb.append(a.m1748a());
        }
        sb.append("</iq>");
        return sb.toString();
    }

    /* renamed from: a */
    public void m1796a(C6504a aVar) {
        if (aVar == null) {
            aVar = C6504a.f24688a;
        }
        this.f24686a = aVar;
    }

    /* renamed from: a */
    public synchronized void m1795a(Map<String, String> map) {
        this.f24687a.putAll(map);
    }

    @Override // com.xiaomi.push.AbstractC6506gc
    /* renamed from: b */
    public String mo1729b() {
        return null;
    }
}
