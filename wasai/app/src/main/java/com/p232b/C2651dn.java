package com.p232b;

import android.text.TextUtils;
import com.huawei.hms.aaid.HmsInstanceId;
import java.util.HashMap;
import java.util.Map;

/* compiled from: SDKInfo.java */
@AbstractC2675q(m11623a = HmsInstanceId.f15345a)
/* renamed from: com.b.dn */
/* loaded from: classes.dex */
public class C2651dn {
    @AbstractC2676r(m11621a = "a1", m11620b = 6)

    /* renamed from: a */
    private String f13239a;
    @AbstractC2676r(m11621a = "a2", m11620b = 6)

    /* renamed from: b */
    private String f13240b;
    @AbstractC2676r(m11621a = "a6", m11620b = 2)

    /* renamed from: c */
    private int f13241c;
    @AbstractC2676r(m11621a = "a3", m11620b = 6)

    /* renamed from: d */
    private String f13242d;
    @AbstractC2676r(m11621a = "a4", m11620b = 6)

    /* renamed from: e */
    private String f13243e;
    @AbstractC2676r(m11621a = "a5", m11620b = 6)

    /* renamed from: f */
    private String f13244f;

    /* renamed from: g */
    private String f13245g;

    /* renamed from: h */
    private String f13246h;

    /* renamed from: i */
    private String f13247i;

    /* renamed from: j */
    private String f13248j;

    /* renamed from: k */
    private String f13249k;

    /* renamed from: l */
    private String[] f13250l;

    /* compiled from: SDKInfo.java */
    /* renamed from: com.b.dn$a */
    /* loaded from: classes.dex */
    public static class C2652a {

        /* renamed from: a */
        private String f13251a;

        /* renamed from: b */
        private String f13252b;

        /* renamed from: c */
        private String f13253c;

        /* renamed from: d */
        private String f13254d;

        /* renamed from: e */
        private boolean f13255e = true;

        /* renamed from: f */
        private String f13256f = "standard";

        /* renamed from: g */
        private String[] f13257g = null;

        public C2652a(String str, String str2, String str3) {
            this.f13251a = str2;
            this.f13252b = str2;
            this.f13254d = str3;
            this.f13253c = str;
        }

        /* renamed from: a */
        public final C2652a m11741a(String str) {
            this.f13252b = str;
            return this;
        }

        /* renamed from: a */
        public final C2652a m11740a(String[] strArr) {
            this.f13257g = (String[]) strArr.clone();
            return this;
        }

        /* renamed from: a */
        public final C2651dn m11743a() throws C2626dc {
            if (this.f13257g != null) {
                return new C2651dn(this, (byte) 0);
            }
            throw new C2626dc("sdk packages is null");
        }
    }

    private C2651dn() {
        this.f13241c = 1;
        this.f13250l = null;
    }

    private C2651dn(C2652a aVar) {
        this.f13241c = 1;
        this.f13250l = null;
        this.f13245g = aVar.f13251a;
        this.f13246h = aVar.f13252b;
        this.f13248j = aVar.f13253c;
        this.f13247i = aVar.f13254d;
        this.f13241c = aVar.f13255e ? 1 : 0;
        this.f13249k = aVar.f13256f;
        this.f13250l = aVar.f13257g;
        this.f13240b = C2653do.m11718b(this.f13246h);
        this.f13239a = C2653do.m11718b(this.f13248j);
        this.f13242d = C2653do.m11718b(this.f13247i);
        this.f13243e = C2653do.m11718b(m11751a(this.f13250l));
        this.f13244f = C2653do.m11718b(this.f13249k);
    }

    /* synthetic */ C2651dn(C2652a aVar, byte b) {
        this(aVar);
    }

    /* renamed from: a */
    public static String m11753a(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("a1", C2653do.m11718b(str));
        return C2674p.m11627a((Map<String, String>) hashMap);
    }

    /* renamed from: a */
    private static String m11751a(String[] strArr) {
        if (strArr == null) {
            return null;
        }
        try {
            StringBuilder sb = new StringBuilder();
            for (String str : strArr) {
                sb.append(str);
                sb.append(";");
            }
            return sb.toString();
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    private static String[] m11749b(String str) {
        try {
            return str.split(";");
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* renamed from: g */
    public static String m11744g() {
        return "a6=1";
    }

    /* renamed from: a */
    public final String m11754a() {
        if (TextUtils.isEmpty(this.f13248j) && !TextUtils.isEmpty(this.f13239a)) {
            this.f13248j = C2653do.m11714c(this.f13239a);
        }
        return this.f13248j;
    }

    /* renamed from: a */
    public final void m11752a(boolean z) {
        this.f13241c = z ? 1 : 0;
    }

    /* renamed from: b */
    public final String m11750b() {
        return this.f13245g;
    }

    /* renamed from: c */
    public final String m11748c() {
        if (TextUtils.isEmpty(this.f13246h) && !TextUtils.isEmpty(this.f13240b)) {
            this.f13246h = C2653do.m11714c(this.f13240b);
        }
        return this.f13246h;
    }

    /* renamed from: d */
    public final String m11747d() {
        if (TextUtils.isEmpty(this.f13249k) && !TextUtils.isEmpty(this.f13244f)) {
            this.f13249k = C2653do.m11714c(this.f13244f);
        }
        if (TextUtils.isEmpty(this.f13249k)) {
            this.f13249k = "standard";
        }
        return this.f13249k;
    }

    /* renamed from: e */
    public final boolean m11746e() {
        return this.f13241c == 1;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        return getClass() == obj.getClass() && hashCode() == ((C2651dn) obj).hashCode();
    }

    /* renamed from: f */
    public final String[] m11745f() {
        String[] strArr = this.f13250l;
        if ((strArr == null || strArr.length == 0) && !TextUtils.isEmpty(this.f13243e)) {
            this.f13250l = m11749b(C2653do.m11714c(this.f13243e));
        }
        return (String[]) this.f13250l.clone();
    }

    public int hashCode() {
        C2659g gVar = new C2659g();
        gVar.m11695a(this.f13248j).m11695a(this.f13245g).m11695a(this.f13246h).m11694a((Object[]) this.f13250l);
        return gVar.m11697a();
    }
}
