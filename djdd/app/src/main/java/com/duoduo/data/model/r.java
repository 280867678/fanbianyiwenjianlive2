package com.duoduo.data.model;

import com.duoduo.util.k0;
import com.pgl.sys.ces.out.ISdkLite;
import d.e.b.a;
import d.e.b.h.j;
import d.e.b.h.o;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.json.JSONObject;

/* compiled from: Song.java */
/* loaded from: classes.dex */
public class r implements Serializable {
    private static final long K = 1;
    private static final String[] L = {m2603("薻䤨").intern(), m2603("薻䤨砨ﾑ薮").intern(), m2603("薻䤨砨ﾗ薮").intern(), m2603("薻䤨砨ﾌ薮").intern()};
    public boolean A;
    public Object B;
    public int C;
    public int D;
    public String F;
    public String G;
    public String H;
    public int I;
    public int J;

    /* renamed from: a  reason: collision with root package name */
    public int f3687a;

    /* renamed from: b  reason: collision with root package name */
    public String f3688b;

    /* renamed from: c  reason: collision with root package name */
    public String f3689c;

    /* renamed from: d  reason: collision with root package name */
    public int f3690d;

    /* renamed from: e  reason: collision with root package name */
    public String f3691e;

    /* renamed from: f  reason: collision with root package name */
    public String f3692f;

    /* renamed from: g  reason: collision with root package name */
    public int f3693g;

    /* renamed from: h  reason: collision with root package name */
    public String f3694h;

    /* renamed from: i  reason: collision with root package name */
    public int f3695i;

    /* renamed from: j  reason: collision with root package name */
    public long f3696j;

    /* renamed from: k  reason: collision with root package name */
    public int f3697k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public String q;
    public String r;
    public String s;
    public int t;
    public int v;
    public int w;
    public List<b> x;
    public int y;
    public boolean z;
    public int u = -3;
    public int E = -1;

    /* renamed from: ًٌٌَُِِِِّّّْْٕٟٟٜٕٟٟٟٟٕٜٟٙٞٔٚٛٝٞٛٔٚٛٓٗٞ  reason: not valid java name and contains not printable characters */
    private static String m2603(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 34271));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 18754));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 30839));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٍٍََُِِْٜٟٕٖٖٖٟٝٓٞٞ٘ٔٙٛٓٓٙ٘ٔٗٚٓ٘ٓٞٔ٘ٚ  reason: not valid java name and contains not printable characters */
    private static int m2604(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-101585330);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public void a() {
        ArrayList arrayList = new ArrayList();
        b bVar = new b();
        bVar.f3600a = 0;
        bVar.f3602c = this.p;
        bVar.f3603d = this.q;
        bVar.f3601b = this.f3696j;
        arrayList.add(bVar);
        this.x = arrayList;
    }

    public String b() {
        if (!k0.e(this.f3691e)) {
            return this.f3691e;
        }
        return this.f3689c;
    }

    public String c() {
        return b(500);
    }

    public String d() {
        return a(this.f3695i);
    }

    public String e() {
        int lastIndexOf;
        String str = this.q;
        if (str == null || (lastIndexOf = str.lastIndexOf(m2603("藱").intern())) == -1) {
            return null;
        }
        return this.q.substring(lastIndexOf + 1);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && this.f3687a == ((r) obj).f3687a;
    }

    public String f() {
        if (this.f3697k < 10000) {
            return "" + this.f3697k + m2603("ꓜ").intern();
        }
        return (this.f3697k / 10000) + m2603("쯘桁").intern();
    }

    public String g() {
        boolean e2 = k0.e(this.f3689c);
        String intern = m2603("藖䥋\u089aꅙ竅").intern();
        if (!e2) {
            return this.f3689c + intern + this.f3697k + "";
        }
        return this.f3691e + intern + this.f3697k + "";
    }

    public String h() {
        return b(300);
    }

    public String i() {
        if (k0.e(this.q)) {
            return null;
        }
        if (this.q.startsWith(m2603("薷䤶砃ﾏ").intern())) {
            return this.q;
        }
        if (this.q.startsWith(m2603("藰").intern())) {
            return a.a() + this.q;
        }
        return a.a() + String.format(Locale.CHINA, m2603("藰䤦砝\uffd0藺䥲硄ﾛ藰").intern(), Integer.valueOf(this.f3687a % 1000)) + this.q;
    }

    public String j() {
        return b(150);
    }

    public String k() {
        return b(80);
    }

    public String l() {
        return v.a(this.f3690d, this.f3692f, 80);
    }

    public final String m() {
        if (k0.e(this.f3689c)) {
            return this.f3688b;
        }
        return this.f3688b + m2603("藿䥯硗").intern() + this.f3689c;
    }

    public String toString() {
        return this.f3687a + m2603("藥").intern() + this.f3688b;
    }

    private String b(int i2) {
        if (k0.e(this.r)) {
            return null;
        }
        boolean startsWith = this.r.startsWith(m2603("薷䤶砃ﾏ").intern());
        String intern = m2603("藰䥷硇ￏ藰").intern();
        String intern2 = m2603("藰").intern();
        if (startsWith) {
            String str = this.r;
            return k0.c(str, intern, intern2 + i2 + intern2);
        } else if (this.r.startsWith(intern2)) {
            StringBuilder sb = new StringBuilder();
            sb.append(a.a());
            String str2 = this.r;
            sb.append(k0.c(str2, intern, intern2 + i2 + intern2));
            return sb.toString();
        } else if (this.f3687a < 10000) {
            return null;
        } else {
            return a.a() + String.format(Locale.CHINA, m2603("藰䤦砝\uffd0薼䤭码ﾚ薭䥭硒ￏ藬䤦硘ￚ薻䥭").intern(), Integer.valueOf(this.f3687a % 1000), Integer.valueOf(i2)) + this.r;
        }
    }

    public String a(int i2) {
        String str;
        b bVar;
        List<b> list = this.x;
        String intern = m2603("藰").intern();
        String intern2 = m2603("薷䤶砃ﾏ").intern();
        if (list == null || list.size() <= i2 || (bVar = this.x.get(i2)) == null) {
            str = null;
        } else if (k0.e(bVar.f3603d)) {
            return null;
        } else {
            String str2 = bVar.f3603d;
            if (str2 == null || !str2.startsWith(intern2)) {
                String str3 = bVar.f3603d;
                if (str3 == null || !str3.startsWith(intern)) {
                    str = a.a() + String.format(Locale.CHINA, m2603("藰䥧砄\uffd0藺䥲硄ﾛ藰").intern(), L[i2], Integer.valueOf(this.f3687a % 1000)) + bVar.f3603d;
                } else {
                    str = a.a() + bVar.f3603d;
                }
            } else {
                str = bVar.f3603d;
            }
        }
        if (str != null || i2 != 0) {
            return str;
        }
        if (k0.e(this.q)) {
            return null;
        }
        String str4 = this.q;
        if (str4 != null && str4.startsWith(intern2)) {
            return this.q;
        }
        String str5 = this.q;
        if (str5 == null || !str5.startsWith(intern)) {
            return a.a() + String.format(m2603("藰䤦砝\uffd0藺䥲硄ﾛ藰").intern(), Integer.valueOf(this.f3687a % 1000)) + this.q;
        }
        return a.a() + this.q;
    }

    public static List<r> b(JSONObject jSONObject) {
        return a(jSONObject, m2603("薓䤫砄ﾋ").intern());
    }

    public static String a(long j2) {
        String str;
        String str2;
        int i2 = (int) (j2 / 60);
        String intern = m2603("藯").intern();
        if (i2 < 10) {
            str = intern + i2;
        } else {
            str = "" + i2;
        }
        int i3 = (int) (j2 % 60);
        if (i3 < 10) {
            str2 = intern + i3;
        } else {
            str2 = "" + i3;
        }
        return str + m2603("藥").intern() + str2;
    }

    public r a(r rVar) {
        rVar.f3687a = this.f3687a;
        rVar.f3688b = this.f3688b;
        rVar.f3689c = this.f3689c;
        rVar.f3691e = this.f3691e;
        rVar.f3692f = this.f3692f;
        rVar.f3690d = this.f3690d;
        rVar.f3695i = this.f3695i;
        rVar.f3696j = this.f3696j;
        rVar.p = this.p;
        rVar.q = this.q;
        rVar.r = this.r;
        rVar.F = this.F;
        rVar.E = this.E;
        rVar.x = this.x;
        rVar.u = this.u;
        rVar.w = this.w;
        rVar.J = this.J;
        return rVar;
    }

    public static r a(JSONObject jSONObject) {
        try {
            return o.Network.parse(jSONObject.getJSONObject(m2603("薖䤶砒ﾒ").intern()));
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static List<r> a(JSONObject jSONObject, String str) {
        try {
            List<r> a2 = j.a(jSONObject, str, o.Network);
            if (a2 == null) {
                return null;
            }
            if (a2.size() > 0) {
                return a2;
            }
            return null;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }
}
