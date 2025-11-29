package com.bytedance.sdk.openadsdk.core.e;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: MaterialMeta.java */
/* loaded from: classes.dex */
public class k {
    private Map<String, Object> A;
    private a B;
    private boolean C;
    private int D;
    private AdSlot H;
    private int I;
    private String K;

    /* renamed from: a  reason: collision with root package name */
    private int f2070a;

    /* renamed from: b  reason: collision with root package name */
    private j f2071b;

    /* renamed from: c  reason: collision with root package name */
    private j f2072c;

    /* renamed from: d  reason: collision with root package name */
    private String f2073d;

    /* renamed from: f  reason: collision with root package name */
    private String f2075f;

    /* renamed from: i  reason: collision with root package name */
    private String f2078i;

    /* renamed from: j  reason: collision with root package name */
    private String f2079j;

    /* renamed from: k  reason: collision with root package name */
    private String f2080k;
    private b m;
    private f n;
    private int o;
    private String p;
    private String q;
    private long t;
    private int u;
    private r v;
    private boolean w;
    private boolean x;
    private boolean y;
    private g z;

    /* renamed from: e  reason: collision with root package name */
    private List<j> f2074e = new ArrayList();

    /* renamed from: g  reason: collision with root package name */
    private List<String> f2076g = new ArrayList();

    /* renamed from: h  reason: collision with root package name */
    private List<String> f2077h = new ArrayList();
    private String l = m1322("엘").intern();
    private List<FilterWord> r = new ArrayList();
    private int s = 0;
    private int E = -200;
    private int F = 0;
    private d G = new d();
    private int J = 1;
    private int L = 0;

    /* compiled from: MaterialMeta.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private String f2081a;

        /* renamed from: b  reason: collision with root package name */
        private String f2082b;

        /* renamed from: c  reason: collision with root package name */
        private String f2083c;

        /* renamed from: d  reason: collision with root package name */
        private String f2084d;

        /* renamed from: e  reason: collision with root package name */
        private String f2085e;

        /* renamed from: f  reason: collision with root package name */
        private String f2086f;

        /* renamed from: g  reason: collision with root package name */
        private String f2087g;

        /* renamed from: ًًٌٌٍُُُِِّْْْٖٕٟٖٕٕٕٞٙٓٞٛٗٛٝٛٞٚٙٞ٘ٗٛٓٞٚ  reason: not valid java name and contains not printable characters */
        private static int m1323(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1359506247;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ٌََََََُُِِْٜٖٖٟٕٟٕٕ٘ٚٝ٘ٓٝ٘ٙٙٔٓٛٚٚٛٓٙٝٔٚ  reason: not valid java name and contains not printable characters */
        private static String m1324(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 17027));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 951));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 31769));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        public String a() {
            return this.f2086f;
        }

        public String b() {
            return this.f2081a;
        }

        public String c() {
            return this.f2082b;
        }

        public String d() {
            return this.f2083c;
        }

        public String e() {
            return this.f2084d;
        }

        public String f() {
            return this.f2085e;
        }

        public String g() {
            return this.f2087g;
        }

        public void a(String str) {
            this.f2086f = str;
        }

        public void b(String str) {
            this.f2081a = str;
        }

        public void c(String str) {
            this.f2082b = str;
        }

        public void d(String str) {
            this.f2083c = str;
        }

        public void e(String str) {
            this.f2084d = str;
        }

        public void f(String str) {
            this.f2085e = str;
        }

        public void g(String str) {
            this.f2087g = str;
        }
    }

    private int Y() {
        g gVar = this.z;
        if (gVar == null) {
            return 0;
        }
        return gVar.d();
    }

    /* renamed from: ٌٌٌٍٍََََُُُِّّٕٕٟٕٖٕٜٔ٘ٞٙٚ٘ٚٞٙٗ٘ٞٝٓٛ٘ٞٚ  reason: not valid java name and contains not printable characters */
    private static int m1321(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1783593890;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ٍٍٍََََُُِِِّّّْٜٜٖٜٟٜٖٜ٘ٞ٘ٝٙٓٔٚٓٗٞٙٝٞٛٝ  reason: not valid java name and contains not printable characters */
    private static String m1322(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 50664));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 28447));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 36616));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public String A() {
        return this.f2075f;
    }

    public List<String> B() {
        return this.f2076g;
    }

    public List<String> C() {
        return this.f2077h;
    }

    public String D() {
        return this.f2078i;
    }

    public String E() {
        return this.f2079j;
    }

    public String F() {
        return this.f2080k;
    }

    public String G() {
        return this.l;
    }

    public b H() {
        return this.m;
    }

    public f I() {
        return this.n;
    }

    public String J() {
        return this.q;
    }

    public int K() {
        return this.o;
    }

    public List<FilterWord> L() {
        return this.r;
    }

    public long M() {
        return this.t;
    }

    public int N() {
        return this.u;
    }

    public boolean O() {
        return this.w;
    }

    public boolean P() {
        return this.x;
    }

    public boolean Q() {
        return this.y;
    }

    public Map<String, Object> R() {
        return this.A;
    }

    public String S() {
        return this.K;
    }

    public boolean T() {
        if (this.f2074e.isEmpty()) {
            return false;
        }
        if (this.o == 4 && this.f2074e.size() < 3) {
            return false;
        }
        for (j jVar : this.f2074e) {
            if (!jVar.d()) {
                return false;
            }
        }
        return true;
    }

    public int U() {
        g gVar = this.z;
        if (gVar == null) {
            return -1;
        }
        return gVar.b();
    }

    public boolean V() {
        return W() == 1;
    }

    public int W() {
        return this.s;
    }

    public JSONObject X() {
        String intern = m1322("얁潬轗ﾏ얄潾轱ﾞ얊潳轭").intern();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(m1322("얁潱轼ﾚ얚潾轫ﾋ얁潰车ﾠ얜潦轸ﾚ").intern(), v());
            jSONObject.put(m1322("얜潾轺ﾘ얍潫轗ﾊ얚潳").intern(), y());
            jSONObject.put(m1322("얉潻轗ﾖ얌").intern(), G());
            jSONObject.put(m1322("얛潰载ﾍ얋潺").intern(), u());
            jSONObject.put(m1322("얛潼轺ﾚ얍潱轻ﾗ얇潫").intern(), O());
            jSONObject.put(m1322("얌潶轻ﾓ얁潴轭ﾠ얋潰车ﾋ얚潰轤").intern(), W());
            jSONObject.put(m1322("얘潳轩ﾆ얷潽轩ﾍ얷潬轠ﾐ얟潀轼ﾖ얅潺").intern(), k());
            jSONObject.put(intern, l());
            jSONObject.put(m1322("얘潳轩ﾆ얉潽轤ﾚ얷潫轱ﾏ얍").intern(), c());
            jSONObject.put(m1322("얘潳轩ﾆ얷潽轩ﾍ얷潬轼ﾆ얄潺").intern(), e());
            jSONObject.put(m1322("얁潹轗ﾝ얄潰轫ﾔ얷潳轸").intern(), a());
            j w = w();
            String intern2 = m1322("얟潶转ﾋ얀").intern();
            String intern3 = m1322("얀潺轡ﾘ얀潫").intern();
            String intern4 = m1322("얝潭轤").intern();
            if (w != null && !TextUtils.isEmpty(w.a())) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(intern4, w.a());
                jSONObject2.put(intern3, w.c());
                jSONObject2.put(intern2, w.b());
                jSONObject.put(m1322("얁潼轧ﾑ").intern(), jSONObject2);
            }
            j x = x();
            if (x != null && !TextUtils.isEmpty(x.a())) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put(intern4, x.a());
                jSONObject3.put(intern3, x.c());
                jSONObject3.put(intern2, x.b());
                jSONObject.put(m1322("얋潰轾ﾚ얚潀轡ﾒ얉潸轭").intern(), jSONObject3);
            }
            d f2 = f();
            if (f2 != null) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put(m1322("얋潳轡ﾜ얃潀载ﾏ얘潺轺ﾠ얋潰车ﾋ얍潱轼ﾠ얉潭轭ﾞ").intern(), f2.f2008a);
                jSONObject4.put(m1322("얋潳轡ﾜ얃潀载ﾏ얘潺轺ﾠ얆潰车ﾠ얋潰车ﾋ얍潱轼ﾠ얉潭轭ﾞ").intern(), f2.f2009b);
                jSONObject4.put(m1322("얋潳轡ﾜ얃潀轤ﾐ얟潺轺ﾠ얋潰车ﾋ얍潱轼ﾠ얉潭轭ﾞ").intern(), f2.f2010c);
                jSONObject4.put(m1322("얋潳轡ﾜ얃潀轤ﾐ얟潺轺ﾠ얆潰车ﾠ얋潰车ﾋ얍潱轼ﾠ얉潭轭ﾞ").intern(), f2.f2011d);
                jSONObject4.put(m1322("얋潳轡ﾜ얃潀轪ﾊ얜潫轧ﾑ얷潾轺ﾚ얉").intern(), f2.f2012e);
                jSONObject4.put(m1322("얋潳轡ﾜ얃潀轾ﾖ얌潺轧ﾠ얉潭轭ﾞ").intern(), f2.f2013f);
                jSONObject.put(m1322("얋潳轡ﾜ얃潀轩ﾍ얍潾").intern(), jSONObject4);
            }
            AdSlot g2 = g();
            if (g2 != null) {
                jSONObject.put(m1322("얉潻轻ﾓ얇潫").intern(), g2.toJsonObj());
            }
            List<j> z = z();
            if (z != null) {
                JSONArray jSONArray = new JSONArray();
                for (j jVar : z) {
                    JSONObject jSONObject5 = new JSONObject();
                    jSONObject5.put(intern4, jVar.a());
                    jSONObject5.put(intern3, jVar.c());
                    jSONObject5.put(intern2, jVar.b());
                    jSONArray.put(jSONObject5);
                }
                jSONObject.put(m1322("얁潲轩ﾘ얍").intern(), jSONArray);
            }
            List<String> B = B();
            if (B != null) {
                JSONArray jSONArray2 = new JSONArray();
                for (String str : B) {
                    jSONArray2.put(str);
                }
                jSONObject.put(m1322("얛潷轧ﾈ얷潪轺ﾓ").intern(), jSONArray2);
            }
            List<String> C = C();
            if (C != null) {
                JSONArray jSONArray3 = new JSONArray();
                for (String str2 : C) {
                    jSONArray3.put(str2);
                }
                jSONObject.put(m1322("얋潳轡ﾜ얃潀载ﾍ얄").intern(), jSONArray3);
            }
            jSONObject.put(m1322("얘潷轧ﾑ얍潀车ﾊ얅").intern(), A());
            jSONObject.put(m1322("얜潶轼ﾓ얍").intern(), D());
            jSONObject.put(m1322("얌潺轻ﾜ얚潶轸ﾋ얁潰车").intern(), E());
            jSONObject.put(m1322("얍潧轼").intern(), J());
            jSONObject.put(m1322("얁潲轩ﾘ얍潀轥ﾐ얌潺").intern(), K());
            jSONObject.put(intern, l());
            jSONObject.put(m1322("얁潱轼ﾚ얚潼轭ﾏ얜潀轮ﾓ얉潸").intern(), j());
            jSONObject.put(m1322("얊潪轼ﾋ얇潱轗ﾋ얍潧轼").intern(), F());
            jSONObject.put(m1322("얉潻轗ﾓ얇潸轧").intern(), d());
            b H = H();
            if (H != null) {
                JSONObject jSONObject6 = new JSONObject();
                jSONObject6.put(m1322("얉潯轸ﾠ얆潾轥ﾚ").intern(), H.c());
                jSONObject6.put(m1322("얘潾轫ﾔ얉潸轭ﾠ얆潾轥ﾚ").intern(), H.d());
                jSONObject6.put(m1322("얌潰轿ﾑ얄潰轩ﾛ얷潪轺ﾓ").intern(), H.b());
                jSONObject6.put(m1322("얛潼轧ﾍ얍").intern(), H.e());
                jSONObject6.put(m1322("얋潰轥ﾒ얍潱轼ﾠ얆潪轥").intern(), H.f());
                jSONObject6.put(m1322("얙潪轡ﾜ얃潀轩ﾏ얘潀载ﾍ얄").intern(), H.a());
                jSONObject6.put(m1322("얉潯轸ﾠ얛潶轲ﾚ").intern(), H.g());
                jSONObject.put(m1322("얉潯轸").intern(), jSONObject6);
            }
            f I = I();
            if (I != null) {
                JSONObject jSONObject7 = new JSONObject();
                jSONObject7.put(m1322("얌潺轭ﾏ얄潶车ﾔ얷潪轺ﾓ").intern(), I.a());
                jSONObject7.put(m1322("얎潾轤ﾓ얊潾轫ﾔ얷潪轺ﾓ").intern(), I.b());
                jSONObject7.put(m1322("얎潾轤ﾓ얊潾轫ﾔ얷潫轱ﾏ얍").intern(), I.c());
                jSONObject.put(m1322("얌潺轭ﾏ얷潳轡ﾑ얃").intern(), jSONObject7);
            }
            List<FilterWord> L = L();
            if (L != null) {
                JSONArray jSONArray4 = new JSONArray();
                for (FilterWord filterWord : L) {
                    JSONObject b2 = b(filterWord);
                    if (b2 != null) {
                        jSONArray4.put(b2);
                    }
                }
                jSONObject.put(m1322("얎潶轤ﾋ얍潭轗ﾈ얇潭转ﾌ").intern(), jSONArray4);
            }
            jSONObject.put(m1322("얋潰载ﾑ얜潀转ﾐ얟潱").intern(), N());
            jSONObject.put(m1322("얍潧轸ﾖ얚潾轼ﾖ얇潱轗ﾋ얁潲轭").intern(), M());
            r t = t();
            if (t != null) {
                JSONObject jSONObject8 = new JSONObject();
                jSONObject8.put(m1322("얋潰轾ﾚ얚潀轠ﾚ얁潸轠ﾋ").intern(), t.a());
                jSONObject8.put(m1322("얋潰轾ﾚ얚潀轿ﾖ얌潫轠").intern(), t.b());
                jSONObject8.put(m1322("얚潺轻ﾐ얄潪轼ﾖ얇潱").intern(), t.e());
                jSONObject8.put(m1322("얛潶轲ﾚ").intern(), t.c());
                jSONObject8.put(m1322("얞潶转ﾚ얇潀转ﾊ얚潾轼ﾖ얇潱").intern(), t.d());
                jSONObject8.put(m1322("얋潰轾ﾚ얚潀载ﾍ얄").intern(), t.f());
                jSONObject8.put(m1322("얞潶转ﾚ얇潀载ﾍ얄").intern(), t.g());
                jSONObject8.put(m1322("얍潱转ﾜ얉潭转").intern(), t.h());
                jSONObject8.put(m1322("얘潳轩ﾆ얉潽轤ﾚ얷潻轧ﾈ얆潳轧ﾞ얌潀载ﾍ얄").intern(), t.i());
                jSONObject8.put(m1322("얎潶轤ﾚ얷潷轩ﾌ얀").intern(), t.j());
                jSONObject.put(m1322("얞潶转ﾚ얇").intern(), jSONObject8);
            }
            JSONObject jSONObject9 = new JSONObject();
            jSONObject9.put(m1322("얉潪轼ﾐ얷潰轸ﾚ얆").intern(), p());
            jSONObject9.put(m1322("얌潰轿ﾑ얄潰轩ﾛ얷潲轧ﾛ얍").intern(), q());
            jSONObject9.put(m1322("얛潪轸ﾏ얇潭轼ﾠ얅潪轤ﾋ얁潯轤ﾚ").intern(), Y());
            jSONObject9.put(m1322("얌潰轿ﾑ얄潰轩ﾛ얷潫轱ﾏ얍").intern(), U());
            jSONObject9.put(m1322("얉潪轼ﾐ얷潼轧ﾑ얜潭轧ﾓ").intern(), i());
            jSONObject9.put(m1322("얁潹轗ﾌ얝潬轸ﾚ얆潻轗ﾛ얇潨车ﾓ얇潾转").intern(), n());
            jSONObject.put(m1322("얌潰轿ﾑ얄潰轩ﾛ얷潼轧ﾑ얎").intern(), jSONObject9);
            if (R() != null) {
                JSONObject jSONObject10 = new JSONObject();
                Set<Map.Entry<String, Object>> entrySet = R().entrySet();
                if (entrySet != null && !entrySet.isEmpty()) {
                    for (Map.Entry<String, Object> entry : entrySet) {
                        jSONObject10.put(entry.getKey(), entry.getValue());
                    }
                }
                jSONObject.put(m1322("얅潺转ﾖ얉潀轭ﾇ얜").intern(), jSONObject10);
            }
            a r = r();
            if (r != null) {
                JSONObject jSONObject11 = new JSONObject();
                jSONObject11.put(m1322("얁潻").intern(), r.b());
                jSONObject11.put(m1322("얅潻輽").intern(), r.c());
                jSONObject11.put(intern4, r.d());
                jSONObject11.put(m1322("얌潾轼ﾞ").intern(), r.e());
                jSONObject11.put(m1322("얌潶轮ﾙ얷潻轩ﾋ얉").intern(), r.f());
                jSONObject11.put(m1322("얞潺轺ﾌ얁潰车").intern(), r.a());
                jSONObject11.put(m1322("얌潦车ﾞ얅潶轫ﾠ얋潭轭ﾞ얜潶轾ﾚ").intern(), r.g());
                jSONObject.put(m1322("얜潯轤ﾠ얁潱轮ﾐ").intern(), jSONObject11);
            }
            jSONObject.put(m1322("얅潾轺ﾔ얍潫轗ﾊ얚潳").intern(), S());
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public int a() {
        return this.L;
    }

    public boolean b() {
        return this.L == 1;
    }

    public int c() {
        return this.D;
    }

    public int d() {
        return this.J;
    }

    public int e() {
        return this.F;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || k.class != obj.getClass()) {
            return false;
        }
        k kVar = (k) obj;
        return this.l.equals(kVar.l) && this.q.equals(kVar.q);
    }

    public d f() {
        return this.G;
    }

    public AdSlot g() {
        return this.H;
    }

    public boolean h() {
        return i() == 1;
    }

    public int hashCode() {
        return (this.l.hashCode() * 31) + this.q.hashCode();
    }

    public int i() {
        g gVar = this.z;
        if (gVar == null) {
            return 0;
        }
        return gVar.g();
    }

    public int j() {
        return this.I;
    }

    public int k() {
        return this.E;
    }

    public boolean l() {
        return this.C;
    }

    public boolean m() {
        return n() == 1;
    }

    public int n() {
        g gVar = this.z;
        if (gVar == null) {
            return 1;
        }
        return gVar.a();
    }

    public boolean o() {
        g gVar = this.z;
        return gVar != null && gVar.c();
    }

    public int p() {
        g gVar = this.z;
        if (gVar == null) {
            return 1;
        }
        return gVar.e();
    }

    public int q() {
        g gVar = this.z;
        if (gVar == null) {
            return 0;
        }
        return gVar.f();
    }

    public a r() {
        return this.B;
    }

    public g s() {
        return this.z;
    }

    public r t() {
        return this.v;
    }

    public String u() {
        return this.p;
    }

    public int v() {
        return this.f2070a;
    }

    public j w() {
        return this.f2071b;
    }

    public j x() {
        return this.f2072c;
    }

    public String y() {
        return this.f2073d;
    }

    public List<j> z() {
        return this.f2074e;
    }

    public void a(int i2) {
        this.L = i2;
    }

    public void b(int i2) {
        this.D = i2;
    }

    public void c(int i2) {
        this.J = i2;
    }

    public void d(int i2) {
        this.F = i2;
    }

    public void e(int i2) {
        this.I = i2;
    }

    public void f(int i2) {
        this.E = i2;
    }

    public void g(int i2) {
        this.f2070a = i2;
    }

    public void h(String str) {
        this.q = str;
    }

    public void i(int i2) {
        this.u = i2;
    }

    public void j(int i2) {
        this.s = i2;
    }

    public void a(d dVar) {
        this.G = dVar;
    }

    public void b(j jVar) {
        this.f2072c = jVar;
    }

    public void c(j jVar) {
        this.f2074e.add(jVar);
    }

    public void d(String str) {
        this.f2078i = str;
    }

    public void e(String str) {
        this.f2079j = str;
    }

    public void f(String str) {
        this.f2080k = str;
    }

    public void g(String str) {
        this.l = str;
    }

    public void h(int i2) {
        this.o = i2;
    }

    public void i(String str) {
        this.K = str;
    }

    public void a(AdSlot adSlot) {
        this.H = adSlot;
    }

    public void b(String str) {
        this.f2073d = str;
    }

    public void c(String str) {
        this.f2075f = str;
    }

    public void d(boolean z) {
        this.y = z;
    }

    public void a(boolean z) {
        this.C = z;
    }

    public void b(boolean z) {
        this.w = z;
    }

    public void c(boolean z) {
        this.x = z;
    }

    private JSONObject b(FilterWord filterWord) {
        if (filterWord == null) {
            return null;
        }
        try {
            if (filterWord.isValid()) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(m1322("얁潻").intern(), filterWord.getId());
                jSONObject.put(m1322("얆潾轥ﾚ").intern(), filterWord.getName());
                jSONObject.put(m1322("얁潬轗ﾌ얍潳轭ﾜ얜潺转").intern(), filterWord.getIsSelected());
                if (filterWord.hasSecondOptions()) {
                    JSONArray jSONArray = new JSONArray();
                    for (FilterWord filterWord2 : filterWord.getOptions()) {
                        jSONArray.put(b(filterWord2));
                    }
                    if (jSONArray.length() > 0) {
                        jSONObject.put(m1322("얇潯轼ﾖ얇潱轻").intern(), jSONArray);
                    }
                }
                return jSONObject;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public void a(a aVar) {
        this.B = aVar;
        com.bytedance.sdk.openadsdk.core.widget.webview.a.a.a(this);
    }

    public void a(g gVar) {
        this.z = gVar;
    }

    public void a(r rVar) {
        this.v = rVar;
    }

    public void a(String str) {
        this.p = str;
    }

    public void a(j jVar) {
        this.f2071b = jVar;
    }

    public void a(b bVar) {
        this.m = bVar;
    }

    public void a(f fVar) {
        this.n = fVar;
    }

    public void a(FilterWord filterWord) {
        this.r.add(filterWord);
    }

    public void a(long j2) {
        this.t = j2;
    }

    public void a(Map<String, Object> map) {
        this.A = map;
    }

    public void a(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.f2070a = 4;
            this.l = jSONObject.optString(m1322("얁潻").intern());
            this.p = jSONObject.optString(m1322("얛潰载ﾍ얋潺").intern());
            this.m = new b();
            this.m.d(jSONObject.optString(m1322("얘潴软ﾠ얆潾轥ﾚ").intern()));
            this.m.c(jSONObject.optString(m1322("얆潾轥ﾚ").intern()));
            this.m.b(jSONObject.optString(m1322("얌潰轿ﾑ얄潰轩ﾛ얷潪轺ﾓ").intern()));
        }
    }
}
