package com.amap.api.p215b.p216a;

import android.text.TextUtils;
import com.huawei.hms.aaid.HmsInstanceId;
import java.util.HashMap;
import java.util.Map;

/* compiled from: SDKInfo.java */
@AbstractC2237ak(m13604a = HmsInstanceId.f15345a)
/* renamed from: com.amap.api.b.a.r */
/* loaded from: classes.dex */
public class C2366r {
    @AbstractC2238al(m13602a = "a1", m13601b = 6)

    /* renamed from: a */
    private String f11420a;
    @AbstractC2238al(m13602a = "a2", m13601b = 6)

    /* renamed from: b */
    private String f11421b;
    @AbstractC2238al(m13602a = "a6", m13601b = 2)

    /* renamed from: c */
    private int f11422c;
    @AbstractC2238al(m13602a = "a3", m13601b = 6)

    /* renamed from: d */
    private String f11423d;
    @AbstractC2238al(m13602a = "a4", m13601b = 6)

    /* renamed from: e */
    private String f11424e;
    @AbstractC2238al(m13602a = "a5", m13601b = 6)

    /* renamed from: f */
    private String f11425f;

    /* renamed from: g */
    private String f11426g;

    /* renamed from: h */
    private String f11427h;

    /* renamed from: i */
    private String f11428i;

    /* renamed from: j */
    private String f11429j;

    /* renamed from: k */
    private String f11430k;

    /* renamed from: l */
    private String[] f11431l;

    /* renamed from: g */
    public static String m13106g() {
        return "a6=1";
    }

    private C2366r() {
        this.f11422c = 1;
        this.f11431l = null;
    }

    private C2366r(C2368a aVar) {
        this.f11422c = 1;
        this.f11431l = null;
        this.f11426g = aVar.f11432a;
        this.f11427h = aVar.f11433b;
        this.f11429j = aVar.f11434c;
        this.f11428i = aVar.f11435d;
        this.f11422c = aVar.f11436e ? 1 : 0;
        this.f11430k = aVar.f11437f;
        this.f11431l = aVar.f11438g;
        this.f11421b = C2369s.m13078b(this.f11427h);
        this.f11420a = C2369s.m13078b(this.f11429j);
        this.f11423d = C2369s.m13078b(this.f11428i);
        this.f11424e = C2369s.m13078b(m13113a(this.f11431l));
        this.f11425f = C2369s.m13078b(this.f11430k);
    }

    /* compiled from: SDKInfo.java */
    /* renamed from: com.amap.api.b.a.r$a */
    /* loaded from: classes.dex */
    public static class C2368a {

        /* renamed from: a */
        private String f11432a;

        /* renamed from: b */
        private String f11433b;

        /* renamed from: c */
        private String f11434c;

        /* renamed from: d */
        private String f11435d;

        /* renamed from: e */
        private boolean f11436e = true;

        /* renamed from: f */
        private String f11437f = "standard";

        /* renamed from: g */
        private String[] f11438g = null;

        public C2368a(String str, String str2, String str3) {
            this.f11432a = str2;
            this.f11433b = str2;
            this.f11435d = str3;
            this.f11434c = str;
        }

        /* renamed from: a */
        public C2368a m13102a(boolean z) {
            this.f11436e = z;
            return this;
        }

        /* renamed from: a */
        public C2368a m13101a(String[] strArr) {
            this.f11438g = (String[]) strArr.clone();
            return this;
        }

        /* renamed from: a */
        public C2368a m13103a(String str) {
            this.f11433b = str;
            return this;
        }

        /* renamed from: a */
        public C2366r m13105a() throws C2343i {
            if (this.f11438g != null) {
                return new C2366r(this);
            }
            throw new C2343i("sdk packages is null");
        }
    }

    /* renamed from: a */
    public void m13114a(boolean z) {
        this.f11422c = z ? 1 : 0;
    }

    /* renamed from: a */
    public String m13116a() {
        if (TextUtils.isEmpty(this.f11429j) && !TextUtils.isEmpty(this.f11420a)) {
            this.f11429j = C2369s.m13075c(this.f11420a);
        }
        return this.f11429j;
    }

    /* renamed from: b */
    public String m13112b() {
        return this.f11426g;
    }

    /* renamed from: c */
    public String m13110c() {
        if (TextUtils.isEmpty(this.f11427h) && !TextUtils.isEmpty(this.f11421b)) {
            this.f11427h = C2369s.m13075c(this.f11421b);
        }
        return this.f11427h;
    }

    /* renamed from: d */
    public String m13109d() {
        if (TextUtils.isEmpty(this.f11430k) && !TextUtils.isEmpty(this.f11425f)) {
            this.f11430k = C2369s.m13075c(this.f11425f);
        }
        if (TextUtils.isEmpty(this.f11430k)) {
            this.f11430k = "standard";
        }
        return this.f11430k;
    }

    /* renamed from: e */
    public boolean m13108e() {
        return this.f11422c == 1;
    }

    /* renamed from: f */
    public String[] m13107f() {
        String[] strArr = this.f11431l;
        if ((strArr == null || strArr.length == 0) && !TextUtils.isEmpty(this.f11424e)) {
            this.f11431l = m13111b(C2369s.m13075c(this.f11424e));
        }
        return (String[]) this.f11431l.clone();
    }

    /* renamed from: b */
    private String[] m13111b(String str) {
        try {
            return str.split(";");
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    private String m13113a(String[] strArr) {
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

    /* renamed from: a */
    public static String m13115a(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("a1", C2369s.m13078b(str));
        return C2236aj.m13609a((Map<String, String>) hashMap);
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        return getClass() == obj.getClass() && hashCode() == ((C2366r) obj).hashCode();
    }

    public int hashCode() {
        C2221aa aaVar = new C2221aa();
        aaVar.m13699a(this.f11429j).m13699a(this.f11426g).m13699a(this.f11427h).m13690a((Object[]) this.f11431l);
        return aaVar.m13706a();
    }
}
