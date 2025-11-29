package com.xiaomi.push;

import android.os.Bundle;
import android.os.Parcelable;
import com.tomatolive.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.xiaomi.push.fm */
/* loaded from: classes5.dex */
public class C16962fm {

    /* renamed from: a */
    private int f53384a;

    /* renamed from: b */
    private String f53385b;

    /* renamed from: c */
    private String f53386c;

    /* renamed from: d */
    private String f53387d;

    /* renamed from: e */
    private String f53388e;

    /* renamed from: f */
    private List<C16955fg> f53389f;

    /* renamed from: com.xiaomi.push.fm$a */
    /* loaded from: classes5.dex */
    public static class C16963a {

        /* renamed from: a */
        public static final C16963a f53390a = new C16963a("internal-server-error");

        /* renamed from: b */
        public static final C16963a f53391b = new C16963a("forbidden");

        /* renamed from: c */
        public static final C16963a f53392c = new C16963a("bad-request");

        /* renamed from: d */
        public static final C16963a f53393d = new C16963a("conflict");

        /* renamed from: e */
        public static final C16963a f53394e = new C16963a("feature-not-implemented");

        /* renamed from: f */
        public static final C16963a f53395f = new C16963a("gone");

        /* renamed from: g */
        public static final C16963a f53396g = new C16963a("item-not-found");

        /* renamed from: h */
        public static final C16963a f53397h = new C16963a("jid-malformed");

        /* renamed from: i */
        public static final C16963a f53398i = new C16963a("not-acceptable");

        /* renamed from: j */
        public static final C16963a f53399j = new C16963a("not-allowed");

        /* renamed from: k */
        public static final C16963a f53400k = new C16963a("not-authorized");

        /* renamed from: l */
        public static final C16963a f53401l = new C16963a("payment-required");

        /* renamed from: m */
        public static final C16963a f53402m = new C16963a("recipient-unavailable");

        /* renamed from: n */
        public static final C16963a f53403n = new C16963a("redirect");

        /* renamed from: o */
        public static final C16963a f53404o = new C16963a("registration-required");

        /* renamed from: p */
        public static final C16963a f53405p = new C16963a("remote-server-error");

        /* renamed from: q */
        public static final C16963a f53406q = new C16963a("remote-server-not-found");

        /* renamed from: r */
        public static final C16963a f53407r = new C16963a("remote-server-timeout");

        /* renamed from: s */
        public static final C16963a f53408s = new C16963a("resource-constraint");

        /* renamed from: t */
        public static final C16963a f53409t = new C16963a("service-unavailable");

        /* renamed from: u */
        public static final C16963a f53410u = new C16963a("subscription-required");

        /* renamed from: v */
        public static final C16963a f53411v = new C16963a("undefined-condition");

        /* renamed from: w */
        public static final C16963a f53412w = new C16963a("unexpected-request");

        /* renamed from: x */
        public static final C16963a f53413x = new C16963a("request-timeout");

        /* renamed from: y */
        private String f53414y;

        public C16963a(String str) {
            this.f53414y = str;
        }

        public String toString() {
            return this.f53414y;
        }
    }

    public C16962fm(int i, String str, String str2, String str3, String str4, List<C16955fg> list) {
        this.f53389f = null;
        this.f53384a = i;
        this.f53385b = str;
        this.f53387d = str2;
        this.f53386c = str3;
        this.f53388e = str4;
        this.f53389f = list;
    }

    public C16962fm(Bundle bundle) {
        this.f53389f = null;
        this.f53384a = bundle.getInt("ext_err_code");
        if (bundle.containsKey("ext_err_type")) {
            this.f53385b = bundle.getString("ext_err_type");
        }
        this.f53386c = bundle.getString("ext_err_cond");
        this.f53387d = bundle.getString("ext_err_reason");
        this.f53388e = bundle.getString("ext_err_msg");
        Parcelable[] parcelableArray = bundle.getParcelableArray("ext_exts");
        if (parcelableArray != null) {
            this.f53389f = new ArrayList(parcelableArray.length);
            for (Parcelable parcelable : parcelableArray) {
                C16955fg a = C16955fg.m20566a((Bundle) parcelable);
                if (a != null) {
                    this.f53389f.add(a);
                }
            }
        }
    }

    public C16962fm(C16963a aVar) {
        this.f53389f = null;
        m20508a(aVar);
        this.f53388e = null;
    }

    /* renamed from: a */
    private void m20508a(C16963a aVar) {
        this.f53386c = aVar.f53414y;
    }

    /* renamed from: a */
    public Bundle m20509a() {
        Bundle bundle = new Bundle();
        String str = this.f53385b;
        if (str != null) {
            bundle.putString("ext_err_type", str);
        }
        bundle.putInt("ext_err_code", this.f53384a);
        String str2 = this.f53387d;
        if (str2 != null) {
            bundle.putString("ext_err_reason", str2);
        }
        String str3 = this.f53386c;
        if (str3 != null) {
            bundle.putString("ext_err_cond", str3);
        }
        String str4 = this.f53388e;
        if (str4 != null) {
            bundle.putString("ext_err_msg", str4);
        }
        List<C16955fg> list = this.f53389f;
        if (list != null) {
            Bundle[] bundleArr = new Bundle[list.size()];
            int i = 0;
            for (C16955fg fgVar : this.f53389f) {
                Bundle e = fgVar.m20558e();
                if (e != null) {
                    i++;
                    bundleArr[i] = e;
                }
            }
            bundle.putParcelableArray("ext_exts", bundleArr);
        }
        return bundle;
    }

    /* renamed from: b */
    public String m20507b() {
        StringBuilder sb = new StringBuilder();
        sb.append("<error code=\"");
        sb.append(this.f53384a);
        sb.append("\"");
        if (this.f53385b != null) {
            sb.append(" type=\"");
            sb.append(this.f53385b);
            sb.append("\"");
        }
        if (this.f53387d != null) {
            sb.append(" reason=\"");
            sb.append(this.f53387d);
            sb.append("\"");
        }
        sb.append(">");
        if (this.f53386c != null) {
            sb.append("<");
            sb.append(this.f53386c);
            sb.append(" xmlns=\"urn:ietf:params:xml:ns:xmpp-stanzas\"/>");
        }
        if (this.f53388e != null) {
            sb.append("<text xml:lang=\"en\" xmlns=\"urn:ietf:params:xml:ns:xmpp-stanzas\">");
            sb.append(this.f53388e);
            sb.append("</text>");
        }
        for (C16955fg fgVar : m20506c()) {
            sb.append(fgVar.mo20510d());
        }
        sb.append("</error>");
        return sb.toString();
    }

    /* renamed from: c */
    public synchronized List<C16955fg> m20506c() {
        if (this.f53389f == null) {
            return Collections.emptyList();
        }
        return Collections.unmodifiableList(this.f53389f);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        String str = this.f53386c;
        if (str != null) {
            sb.append(str);
        }
        sb.append("(");
        sb.append(this.f53384a);
        sb.append(")");
        if (this.f53388e != null) {
            sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            sb.append(this.f53388e);
        }
        return sb.toString();
    }
}
