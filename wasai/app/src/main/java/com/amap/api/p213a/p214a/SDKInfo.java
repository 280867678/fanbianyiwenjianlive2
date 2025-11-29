package com.amap.api.p213a.p214a;

import android.text.TextUtils;
import com.huawei.hms.aaid.HmsInstanceId;
import java.util.HashMap;
import java.util.Map;

@EntityClass(m14729a = HmsInstanceId.f15345a)
/* renamed from: com.amap.api.a.a.gl */
/* loaded from: classes.dex */
public class SDKInfo {
    @EntityField(m14727a = "a1", m14726b = 6)

    /* renamed from: a */
    private String f9955a;
    @EntityField(m14727a = "a2", m14726b = 6)

    /* renamed from: b */
    private String f9956b;
    @EntityField(m14727a = "a6", m14726b = 2)

    /* renamed from: c */
    private int f9957c;
    @EntityField(m14727a = "a3", m14726b = 6)

    /* renamed from: d */
    private String f9958d;
    @EntityField(m14727a = "a4", m14726b = 6)

    /* renamed from: e */
    private String f9959e;
    @EntityField(m14727a = "a5", m14726b = 6)

    /* renamed from: f */
    private String f9960f;

    /* renamed from: g */
    private String f9961g;

    /* renamed from: h */
    private String f9962h;

    /* renamed from: i */
    private String f9963i;

    /* renamed from: j */
    private String f9964j;

    /* renamed from: k */
    private String f9965k;

    /* renamed from: l */
    private String[] f9966l;

    /* renamed from: h */
    public static String m14902h() {
        return "a6=1";
    }

    private SDKInfo() {
        this.f9957c = 1;
        this.f9966l = null;
    }

    private SDKInfo(C2108a aVar) {
        this.f9957c = 1;
        this.f9966l = null;
        this.f9961g = aVar.f9967a;
        this.f9962h = aVar.f9968b;
        this.f9964j = aVar.f9969c;
        this.f9963i = aVar.f9970d;
        this.f9957c = aVar.f9971e ? 1 : 0;
        this.f9965k = aVar.f9972f;
        this.f9966l = aVar.f9973g;
        this.f9956b = C2109gm.m14875b(this.f9962h);
        this.f9955a = C2109gm.m14875b(this.f9964j);
        this.f9958d = C2109gm.m14875b(this.f9963i);
        this.f9959e = C2109gm.m14875b(m14910a(this.f9966l));
        this.f9960f = C2109gm.m14875b(this.f9965k);
    }

    /* compiled from: SDKInfo.java */
    /* renamed from: com.amap.api.a.a.gl$a */
    /* loaded from: classes.dex */
    public static class C2108a {

        /* renamed from: a */
        private String f9967a;

        /* renamed from: b */
        private String f9968b;

        /* renamed from: c */
        private String f9969c;

        /* renamed from: d */
        private String f9970d;

        /* renamed from: e */
        private boolean f9971e = true;

        /* renamed from: f */
        private String f9972f = "standard";

        /* renamed from: g */
        private String[] f9973g = null;

        public C2108a(String str, String str2, String str3) {
            this.f9967a = str2;
            this.f9968b = str2;
            this.f9970d = str3;
            this.f9969c = str;
        }

        /* renamed from: a */
        public C2108a m14898a(String[] strArr) {
            this.f9973g = (String[]) strArr.clone();
            return this;
        }

        /* renamed from: a */
        public C2108a m14899a(String str) {
            this.f9968b = str;
            return this;
        }

        /* renamed from: a */
        public SDKInfo m14901a() throws AMapCoreException {
            if (this.f9973g != null) {
                return new SDKInfo(this);
            }
            throw new AMapCoreException("sdk packages is null");
        }
    }

    /* renamed from: a */
    public void m14911a(boolean z) {
        this.f9957c = z ? 1 : 0;
    }

    /* renamed from: a */
    public String m14913a() {
        if (TextUtils.isEmpty(this.f9964j) && !TextUtils.isEmpty(this.f9955a)) {
            this.f9964j = C2109gm.m14871c(this.f9955a);
        }
        return this.f9964j;
    }

    /* renamed from: b */
    public String m14909b() {
        return this.f9961g;
    }

    /* renamed from: c */
    public String m14907c() {
        if (TextUtils.isEmpty(this.f9962h) && !TextUtils.isEmpty(this.f9956b)) {
            this.f9962h = C2109gm.m14871c(this.f9956b);
        }
        return this.f9962h;
    }

    /* renamed from: d */
    public String m14906d() {
        if (TextUtils.isEmpty(this.f9963i) && !TextUtils.isEmpty(this.f9958d)) {
            this.f9963i = C2109gm.m14871c(this.f9958d);
        }
        return this.f9963i;
    }

    /* renamed from: e */
    public String m14905e() {
        if (TextUtils.isEmpty(this.f9965k) && !TextUtils.isEmpty(this.f9960f)) {
            this.f9965k = C2109gm.m14871c(this.f9960f);
        }
        if (TextUtils.isEmpty(this.f9965k)) {
            this.f9965k = "standard";
        }
        return this.f9965k;
    }

    /* renamed from: f */
    public boolean m14904f() {
        return this.f9957c == 1;
    }

    /* renamed from: g */
    public String[] m14903g() {
        String[] strArr = this.f9966l;
        if ((strArr == null || strArr.length == 0) && !TextUtils.isEmpty(this.f9959e)) {
            this.f9966l = m14908b(C2109gm.m14871c(this.f9959e));
        }
        return (String[]) this.f9966l.clone();
    }

    /* renamed from: b */
    private String[] m14908b(String str) {
        try {
            return str.split(";");
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    private String m14910a(String[] strArr) {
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
    public static String m14912a(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("a1", C2109gm.m14875b(str));
        return DBOperation.m14734a((Map<String, String>) hashMap);
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        return getClass() == obj.getClass() && hashCode() == ((SDKInfo) obj).hashCode();
    }

    public int hashCode() {
        HashCodeBuilder gvVar = new HashCodeBuilder();
        gvVar.m14843a(this.f9964j).m14843a(this.f9961g).m14843a(this.f9962h).m14834a((Object[]) this.f9966l);
        return gvVar.m14850a();
    }
}
