package com.xiaomi.push;

import android.os.Bundle;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.xiaomi.push.fh */
/* loaded from: classes3.dex */
public class C16956fh extends AbstractC16959fj {

    /* renamed from: c */
    private C16957a f53348c;

    /* renamed from: d */
    private final Map<String, String> f53349d;

    /* renamed from: com.xiaomi.push.fh$a */
    /* loaded from: classes5.dex */
    public static class C16957a {

        /* renamed from: a */
        public static final C16957a f53350a = new C16957a("get");

        /* renamed from: b */
        public static final C16957a f53351b = new C16957a("set");

        /* renamed from: c */
        public static final C16957a f53352c = new C16957a("result");

        /* renamed from: d */
        public static final C16957a f53353d = new C16957a("error");

        /* renamed from: e */
        public static final C16957a f53354e = new C16957a("command");

        /* renamed from: f */
        private String f53355f;

        private C16957a(String str) {
            this.f53355f = str;
        }

        /* renamed from: a */
        public static C16957a m20553a(String str) {
            if (str == null) {
                return null;
            }
            String lowerCase = str.toLowerCase();
            if (f53350a.toString().equals(lowerCase)) {
                return f53350a;
            }
            if (f53351b.toString().equals(lowerCase)) {
                return f53351b;
            }
            if (f53353d.toString().equals(lowerCase)) {
                return f53353d;
            }
            if (f53352c.toString().equals(lowerCase)) {
                return f53352c;
            }
            if (f53354e.toString().equals(lowerCase)) {
                return f53354e;
            }
            return null;
        }

        public String toString() {
            return this.f53355f;
        }
    }

    public C16956fh() {
        this.f53348c = C16957a.f53350a;
        this.f53349d = new HashMap();
    }

    public C16956fh(Bundle bundle) {
        super(bundle);
        this.f53348c = C16957a.f53350a;
        this.f53349d = new HashMap();
        if (bundle.containsKey("ext_iq_type")) {
            this.f53348c = C16957a.m20553a(bundle.getString("ext_iq_type"));
        }
    }

    /* renamed from: a */
    public C16957a m20556a() {
        return this.f53348c;
    }

    /* renamed from: a */
    public void m20555a(C16957a aVar) {
        if (aVar == null) {
            aVar = C16957a.f53350a;
        }
        this.f53348c = aVar;
    }

    /* renamed from: a */
    public synchronized void m20554a(Map<String, String> map) {
        this.f53349d.putAll(map);
    }

    @Override // com.xiaomi.push.AbstractC16959fj
    /* renamed from: b */
    public Bundle mo20430b() {
        Bundle b = super.mo20430b();
        C16957a aVar = this.f53348c;
        if (aVar != null) {
            b.putString("ext_iq_type", aVar.toString());
        }
        return b;
    }

    @Override // com.xiaomi.push.AbstractC16959fj
    /* renamed from: c */
    public String mo20429c() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("<iq ");
        if (m20528k() != null) {
            sb.append("id=\"" + m20528k() + "\" ");
        }
        if (m20524m() != null) {
            sb.append("to=\"");
            sb.append(C16970ft.m20487a(m20524m()));
            sb.append("\" ");
        }
        if (m20522n() != null) {
            sb.append("from=\"");
            sb.append(C16970ft.m20487a(m20522n()));
            sb.append("\" ");
        }
        if (m20526l() != null) {
            sb.append("chid=\"");
            sb.append(C16970ft.m20487a(m20526l()));
            sb.append("\" ");
        }
        for (Map.Entry<String, String> entry : this.f53349d.entrySet()) {
            sb.append(C16970ft.m20487a(entry.getKey()));
            sb.append("=\"");
            sb.append(C16970ft.m20487a(entry.getValue()));
            sb.append("\" ");
        }
        if (this.f53348c == null) {
            str = "type=\"get\">";
        } else {
            sb.append("type=\"");
            sb.append(m20556a());
            str = "\">";
        }
        sb.append(str);
        String d = mo20489d();
        if (d != null) {
            sb.append(d);
        }
        sb.append(m20513s());
        C16962fm p = m20518p();
        if (p != null) {
            sb.append(p.m20507b());
        }
        sb.append("</iq>");
        return sb.toString();
    }

    /* renamed from: d */
    public String mo20489d() {
        return null;
    }
}
