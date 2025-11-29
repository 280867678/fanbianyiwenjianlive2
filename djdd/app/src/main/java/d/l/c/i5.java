package d.l.c;

import android.os.Bundle;
import com.ali.auth.third.login.LoginConstants;
import com.heytap.mcssdk.n.b;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class i5 extends k5 {
    private a o;
    private final Map<String, String> p;

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final a f10354a = new a("get");

        /* renamed from: b  reason: collision with root package name */
        public static final a f10355b = new a("set");

        /* renamed from: c  reason: collision with root package name */
        public static final a f10356c = new a(LoginConstants.RESULT);

        /* renamed from: d  reason: collision with root package name */
        public static final a f10357d = new a("error");

        /* renamed from: e  reason: collision with root package name */
        public static final a f10358e = new a(b.COMMAND);

        /* renamed from: f  reason: collision with root package name */
        private String f10359f;

        private a(String str) {
            this.f10359f = str;
        }

        public static a a(String str) {
            if (str == null) {
                return null;
            }
            String lowerCase = str.toLowerCase();
            if (f10354a.toString().equals(lowerCase)) {
                return f10354a;
            }
            if (f10355b.toString().equals(lowerCase)) {
                return f10355b;
            }
            if (f10357d.toString().equals(lowerCase)) {
                return f10357d;
            }
            if (f10356c.toString().equals(lowerCase)) {
                return f10356c;
            }
            if (f10358e.toString().equals(lowerCase)) {
                return f10358e;
            }
            return null;
        }

        public String toString() {
            return this.f10359f;
        }
    }

    public i5() {
        this.o = a.f10354a;
        this.p = new HashMap();
    }

    public i5(Bundle bundle) {
        super(bundle);
        this.o = a.f10354a;
        this.p = new HashMap();
        if (bundle.containsKey("ext_iq_type")) {
            this.o = a.a(bundle.getString("ext_iq_type"));
        }
    }

    @Override // d.l.c.k5
    /* renamed from: a */
    public Bundle mo5839a() {
        Bundle a2 = super.mo5839a();
        a aVar = this.o;
        if (aVar != null) {
            a2.putString("ext_iq_type", aVar.toString());
        }
        return a2;
    }

    @Override // d.l.c.k5
    /* renamed from: a  reason: collision with other method in class */
    public a mo5839a() {
        return this.o;
    }

    @Override // d.l.c.k5
    /* renamed from: a */
    public String mo5839a() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("<iq ");
        if (c() != null) {
            sb.append("id=\"" + c() + "\" ");
        }
        if (e() != null) {
            sb.append("to=\"");
            sb.append(v5.a(e()));
            sb.append("\" ");
        }
        if (f() != null) {
            sb.append("from=\"");
            sb.append(v5.a(f()));
            sb.append("\" ");
        }
        if (d() != null) {
            sb.append("chid=\"");
            sb.append(v5.a(d()));
            sb.append("\" ");
        }
        for (Map.Entry<String, String> entry : this.p.entrySet()) {
            sb.append(v5.a(entry.getKey()));
            sb.append("=\"");
            sb.append(v5.a(entry.getValue()));
            sb.append("\" ");
        }
        if (this.o == null) {
            str = "type=\"get\">";
        } else {
            sb.append("type=\"");
            sb.append(mo5839a());
            str = "\">";
        }
        sb.append(str);
        String b2 = b();
        if (b2 != null) {
            sb.append(b2);
        }
        sb.append(h());
        o5 a2 = a();
        if (a2 != null) {
            sb.append(a2.m5861a());
        }
        sb.append("</iq>");
        return sb.toString();
    }

    public void a(a aVar) {
        if (aVar == null) {
            aVar = a.f10354a;
        }
        this.o = aVar;
    }

    public synchronized void a(Map<String, String> map) {
        this.p.putAll(map);
    }

    @Override // d.l.c.k5
    public String b() {
        return null;
    }
}
