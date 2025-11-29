package com.xiaomi.push;

import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.xiaomi.push.gg */
/* loaded from: classes2.dex */
public class C6512gg {

    /* renamed from: a */
    private int f24741a;

    /* renamed from: a */
    private String f24742a;

    /* renamed from: a */
    private List<C6500fz> f24743a;

    /* renamed from: b */
    private String f24744b;

    /* renamed from: c */
    private String f24745c;

    /* renamed from: d */
    private String f24746d;

    /* renamed from: com.xiaomi.push.gg$a */
    /* loaded from: classes2.dex */
    public static class C6513a {

        /* renamed from: a */
        public static final C6513a f24747a = new C6513a("internal-server-error");

        /* renamed from: b */
        public static final C6513a f24748b = new C6513a("forbidden");

        /* renamed from: c */
        public static final C6513a f24749c = new C6513a("bad-request");

        /* renamed from: d */
        public static final C6513a f24750d = new C6513a("conflict");

        /* renamed from: e */
        public static final C6513a f24751e = new C6513a("feature-not-implemented");

        /* renamed from: f */
        public static final C6513a f24752f = new C6513a("gone");

        /* renamed from: g */
        public static final C6513a f24753g = new C6513a("item-not-found");

        /* renamed from: h */
        public static final C6513a f24754h = new C6513a("jid-malformed");

        /* renamed from: i */
        public static final C6513a f24755i = new C6513a("not-acceptable");

        /* renamed from: j */
        public static final C6513a f24756j = new C6513a("not-allowed");

        /* renamed from: k */
        public static final C6513a f24757k = new C6513a("not-authorized");

        /* renamed from: l */
        public static final C6513a f24758l = new C6513a("payment-required");

        /* renamed from: m */
        public static final C6513a f24759m = new C6513a("recipient-unavailable");

        /* renamed from: n */
        public static final C6513a f24760n = new C6513a("redirect");

        /* renamed from: o */
        public static final C6513a f24761o = new C6513a("registration-required");

        /* renamed from: p */
        public static final C6513a f24762p = new C6513a("remote-server-error");

        /* renamed from: q */
        public static final C6513a f24763q = new C6513a("remote-server-not-found");

        /* renamed from: r */
        public static final C6513a f24764r = new C6513a("remote-server-timeout");

        /* renamed from: s */
        public static final C6513a f24765s = new C6513a("resource-constraint");

        /* renamed from: t */
        public static final C6513a f24766t = new C6513a("service-unavailable");

        /* renamed from: u */
        public static final C6513a f24767u = new C6513a("subscription-required");

        /* renamed from: v */
        public static final C6513a f24768v = new C6513a("undefined-condition");

        /* renamed from: w */
        public static final C6513a f24769w = new C6513a("unexpected-request");

        /* renamed from: x */
        public static final C6513a f24770x = new C6513a("request-timeout");

        /* renamed from: a */
        private String f24771a;

        public C6513a(String str) {
            this.f24771a = str;
        }

        public String toString() {
            return this.f24771a;
        }
    }

    public C6512gg(int i, String str, String str2, String str3, String str4, List<C6500fz> list) {
        this.f24743a = null;
        this.f24741a = i;
        this.f24742a = str;
        this.f24745c = str2;
        this.f24744b = str3;
        this.f24746d = str4;
        this.f24743a = list;
    }

    public C6512gg(Bundle bundle) {
        this.f24743a = null;
        this.f24741a = bundle.getInt("ext_err_code");
        if (bundle.containsKey("ext_err_type")) {
            this.f24742a = bundle.getString("ext_err_type");
        }
        this.f24744b = bundle.getString("ext_err_cond");
        this.f24745c = bundle.getString("ext_err_reason");
        this.f24746d = bundle.getString("ext_err_msg");
        Parcelable[] parcelableArray = bundle.getParcelableArray("ext_exts");
        if (parcelableArray != null) {
            this.f24743a = new ArrayList(parcelableArray.length);
            for (Parcelable parcelable : parcelableArray) {
                C6500fz a = C6500fz.m1820a((Bundle) parcelable);
                if (a != null) {
                    this.f24743a.add(a);
                }
            }
        }
    }

    public C6512gg(C6513a aVar) {
        this.f24743a = null;
        m1746a(aVar);
        this.f24746d = null;
    }

    /* renamed from: a */
    private void m1746a(C6513a aVar) {
        this.f24744b = aVar.f24771a;
    }

    /* renamed from: a */
    public Bundle m1749a() {
        Bundle bundle = new Bundle();
        String str = this.f24742a;
        if (str != null) {
            bundle.putString("ext_err_type", str);
        }
        bundle.putInt("ext_err_code", this.f24741a);
        String str2 = this.f24745c;
        if (str2 != null) {
            bundle.putString("ext_err_reason", str2);
        }
        String str3 = this.f24744b;
        if (str3 != null) {
            bundle.putString("ext_err_cond", str3);
        }
        String str4 = this.f24746d;
        if (str4 != null) {
            bundle.putString("ext_err_msg", str4);
        }
        List<C6500fz> list = this.f24743a;
        if (list != null) {
            Bundle[] bundleArr = new Bundle[list.size()];
            int i = 0;
            for (C6500fz fzVar : this.f24743a) {
                Bundle a = fzVar.m1823a();
                if (a != null) {
                    i++;
                    bundleArr[i] = a;
                }
            }
            bundle.putParcelableArray("ext_exts", bundleArr);
        }
        return bundle;
    }

    /* renamed from: a */
    public String m1748a() {
        StringBuilder sb = new StringBuilder();
        sb.append("<error code=\"");
        sb.append(this.f24741a);
        sb.append("\"");
        if (this.f24742a != null) {
            sb.append(" type=\"");
            sb.append(this.f24742a);
            sb.append("\"");
        }
        if (this.f24745c != null) {
            sb.append(" reason=\"");
            sb.append(this.f24745c);
            sb.append("\"");
        }
        sb.append(">");
        if (this.f24744b != null) {
            sb.append("<");
            sb.append(this.f24744b);
            sb.append(" xmlns=\"urn:ietf:params:xml:ns:xmpp-stanzas\"/>");
        }
        if (this.f24746d != null) {
            sb.append("<text xml:lang=\"en\" xmlns=\"urn:ietf:params:xml:ns:xmpp-stanzas\">");
            sb.append(this.f24746d);
            sb.append("</text>");
        }
        for (C6500fz fzVar : m1747a()) {
            sb.append(fzVar.mo1755d());
        }
        sb.append("</error>");
        return sb.toString();
    }

    /* renamed from: a */
    public synchronized List<C6500fz> m1747a() {
        if (this.f24743a == null) {
            return Collections.emptyList();
        }
        return Collections.unmodifiableList(this.f24743a);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        String str = this.f24744b;
        if (str != null) {
            sb.append(str);
        }
        sb.append("(");
        sb.append(this.f24741a);
        sb.append(")");
        if (this.f24746d != null) {
            sb.append(" ");
            sb.append(this.f24746d);
        }
        return sb.toString();
    }
}
