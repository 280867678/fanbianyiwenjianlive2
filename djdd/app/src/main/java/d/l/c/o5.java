package d.l.c;

import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class o5 {

    /* renamed from: a  reason: collision with root package name */
    private int f10681a;

    /* renamed from: b  reason: collision with root package name */
    private String f10682b;

    /* renamed from: c  reason: collision with root package name */
    private String f10683c;

    /* renamed from: d  reason: collision with root package name */
    private String f10684d;

    /* renamed from: e  reason: collision with root package name */
    private String f10685e;

    /* renamed from: f  reason: collision with root package name */
    private List<h5> f10686f;

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final a f10687a = new a("internal-server-error");

        /* renamed from: b  reason: collision with root package name */
        public static final a f10688b = new a("forbidden");

        /* renamed from: c  reason: collision with root package name */
        public static final a f10689c = new a("bad-request");

        /* renamed from: d  reason: collision with root package name */
        public static final a f10690d = new a("conflict");

        /* renamed from: e  reason: collision with root package name */
        public static final a f10691e = new a("feature-not-implemented");

        /* renamed from: f  reason: collision with root package name */
        public static final a f10692f = new a("gone");

        /* renamed from: g  reason: collision with root package name */
        public static final a f10693g = new a("item-not-found");

        /* renamed from: h  reason: collision with root package name */
        public static final a f10694h = new a("jid-malformed");

        /* renamed from: i  reason: collision with root package name */
        public static final a f10695i = new a("not-acceptable");

        /* renamed from: j  reason: collision with root package name */
        public static final a f10696j = new a("not-allowed");

        /* renamed from: k  reason: collision with root package name */
        public static final a f10697k = new a("not-authorized");
        public static final a l = new a("payment-required");
        public static final a m = new a("recipient-unavailable");
        public static final a n = new a("redirect");
        public static final a o = new a("registration-required");
        public static final a p = new a("remote-server-error");
        public static final a q = new a("remote-server-not-found");
        public static final a r = new a("remote-server-timeout");
        public static final a s = new a("resource-constraint");
        public static final a t = new a("service-unavailable");
        public static final a u = new a("subscription-required");
        public static final a v = new a("undefined-condition");
        public static final a w = new a("unexpected-request");
        public static final a x = new a("request-timeout");
        private String y;

        public a(String str) {
            this.y = str;
        }

        public String toString() {
            return this.y;
        }
    }

    public o5(int i2, String str, String str2, String str3, String str4, List<h5> list) {
        this.f10686f = null;
        this.f10681a = i2;
        this.f10682b = str;
        this.f10684d = str2;
        this.f10683c = str3;
        this.f10685e = str4;
        this.f10686f = list;
    }

    public o5(Bundle bundle) {
        this.f10686f = null;
        this.f10681a = bundle.getInt("ext_err_code");
        if (bundle.containsKey("ext_err_type")) {
            this.f10682b = bundle.getString("ext_err_type");
        }
        this.f10683c = bundle.getString("ext_err_cond");
        this.f10684d = bundle.getString("ext_err_reason");
        this.f10685e = bundle.getString("ext_err_msg");
        Parcelable[] parcelableArray = bundle.getParcelableArray("ext_exts");
        if (parcelableArray != null) {
            this.f10686f = new ArrayList(parcelableArray.length);
            for (Parcelable parcelable : parcelableArray) {
                h5 a2 = h5.a((Bundle) parcelable);
                if (a2 != null) {
                    this.f10686f.add(a2);
                }
            }
        }
    }

    public o5(a aVar) {
        this.f10686f = null;
        a(aVar);
        this.f10685e = null;
    }

    private void a(a aVar) {
        this.f10683c = aVar.y;
    }

    public Bundle a() {
        Bundle bundle = new Bundle();
        String str = this.f10682b;
        if (str != null) {
            bundle.putString("ext_err_type", str);
        }
        bundle.putInt("ext_err_code", this.f10681a);
        String str2 = this.f10684d;
        if (str2 != null) {
            bundle.putString("ext_err_reason", str2);
        }
        String str3 = this.f10683c;
        if (str3 != null) {
            bundle.putString("ext_err_cond", str3);
        }
        String str4 = this.f10685e;
        if (str4 != null) {
            bundle.putString("ext_err_msg", str4);
        }
        List<h5> list = this.f10686f;
        if (list != null) {
            Bundle[] bundleArr = new Bundle[list.size()];
            int i2 = 0;
            for (h5 h5Var : this.f10686f) {
                Bundle a2 = h5Var.a();
                if (a2 != null) {
                    i2++;
                    bundleArr[i2] = a2;
                }
            }
            bundle.putParcelableArray("ext_exts", bundleArr);
        }
        return bundle;
    }

    /* renamed from: a  reason: collision with other method in class */
    public String m5861a() {
        StringBuilder sb = new StringBuilder();
        sb.append("<error code=\"");
        sb.append(this.f10681a);
        sb.append("\"");
        if (this.f10682b != null) {
            sb.append(" type=\"");
            sb.append(this.f10682b);
            sb.append("\"");
        }
        if (this.f10684d != null) {
            sb.append(" reason=\"");
            sb.append(this.f10684d);
            sb.append("\"");
        }
        sb.append(">");
        if (this.f10683c != null) {
            sb.append("<");
            sb.append(this.f10683c);
            sb.append(" xmlns=\"urn:ietf:params:xml:ns:xmpp-stanzas\"/>");
        }
        if (this.f10685e != null) {
            sb.append("<text xml:lang=\"en\" xmlns=\"urn:ietf:params:xml:ns:xmpp-stanzas\">");
            sb.append(this.f10685e);
            sb.append("</text>");
        }
        for (h5 h5Var : m5862a()) {
            sb.append(h5Var.d());
        }
        sb.append("</error>");
        return sb.toString();
    }

    /* renamed from: a  reason: collision with other method in class */
    public synchronized List<h5> m5862a() {
        if (this.f10686f == null) {
            return Collections.emptyList();
        }
        return Collections.unmodifiableList(this.f10686f);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        String str = this.f10683c;
        if (str != null) {
            sb.append(str);
        }
        sb.append("(");
        sb.append(this.f10681a);
        sb.append(")");
        if (this.f10685e != null) {
            sb.append(" ");
            sb.append(this.f10685e);
        }
        return sb.toString();
    }
}
