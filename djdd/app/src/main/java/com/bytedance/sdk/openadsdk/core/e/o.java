package com.bytedance.sdk.openadsdk.core.e;

import com.pgl.sys.ces.out.ISdkLite;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: TempPkgModel.java */
/* loaded from: classes.dex */
public class o {

    /* renamed from: a  reason: collision with root package name */
    private String f2106a;

    /* renamed from: b  reason: collision with root package name */
    private String f2107b;

    /* renamed from: c  reason: collision with root package name */
    private String f2108c;

    /* renamed from: d  reason: collision with root package name */
    private List<a> f2109d;

    /* compiled from: TempPkgModel.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private String f2110a;

        /* renamed from: b  reason: collision with root package name */
        private String f2111b;

        /* renamed from: c  reason: collision with root package name */
        private int f2112c;

        /* renamed from: ًًٌٌٍٍٍََُِِّّّْْٟٕٜٖٖٕٟٛٝٙٝٔٙ٘ٓٞٗ٘ٙٔ٘ٙ٘  reason: not valid java name and contains not printable characters */
        private static int m1333(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1813527290;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٍَََََُُُِِِّّّّٜٕٟٝٙٔٔٝٝٓٚٛٞٛٔٚ٘ٚٗٝ  reason: not valid java name and contains not printable characters */
        private static String m1334(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 58741));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 2662));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 59204));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        public String a() {
            return this.f2110a;
        }

        public String b() {
            return this.f2111b;
        }

        public int c() {
            return this.f2112c;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return super.equals(obj);
            }
            String str = this.f2110a;
            return str != null && str.equals(((a) obj).a());
        }

        public void a(String str) {
            this.f2110a = str;
        }

        public void b(String str) {
            this.f2111b = str;
        }

        public void a(int i2) {
            this.f2112c = i2;
        }
    }

    /* renamed from: ًٌٍٍٍُُُِِِِّّْٖٟٜٟٕٖٖٟٜٖٕٙٛٛٔٙٚٙٓٙٓٚٞٝٗ  reason: not valid java name and contains not printable characters */
    private static String m1331(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 26339));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 32074));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 17122));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٌٍٍٍََِِِْْْٟٖٕٜٕٙٔٚٓٞٝٗٛٛٚٙٝٗ٘ٞٙٝٓٔ  reason: not valid java name and contains not printable characters */
    private static int m1332(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 955311646;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public String a() {
        return this.f2106a;
    }

    public String b() {
        return this.f2107b;
    }

    public String c() {
        return this.f2108c;
    }

    public List<a> d() {
        if (this.f2109d == null) {
            this.f2109d = new ArrayList();
        }
        return this.f2109d;
    }

    public boolean e() {
        return (c() == null || b() == null || a() == null) ? false : true;
    }

    public String f() {
        if (!e()) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt(m1331("暍紫䊏ﾚ").intern(), a());
            jSONObject.putOpt(m1331("暕累䊐ﾌ暊紥䊌").intern(), b());
            jSONObject.putOpt(m1331("暎紫䊋ﾑ").intern(), c());
            JSONArray jSONArray = new JSONArray();
            if (d() != null) {
                for (a aVar : d()) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.putOpt(m1331("暖紸䊎").intern(), aVar.a());
                    jSONObject2.putOpt(m1331("暎紮䋗").intern(), aVar.b());
                    jSONObject2.putOpt(m1331("暏累䊔ﾚ暏").intern(), Integer.valueOf(aVar.c()));
                    jSONArray.put(jSONObject2);
                }
            }
            jSONObject.putOpt(m1331("暑累䊑ﾐ暖紸䊁ﾚ暐").intern(), jSONArray);
            return jSONObject.toString();
        } catch (Throwable unused) {
            return null;
        }
    }

    public void a(String str) {
        this.f2106a = str;
    }

    public void b(String str) {
        this.f2107b = str;
    }

    public void c(String str) {
        this.f2108c = str;
    }

    public void a(List<a> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        this.f2109d = list;
    }

    public static o a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            o oVar = new o();
            try {
                oVar.a(jSONObject.getString(m1331("暍紫䊏ﾚ").intern()));
                oVar.b(jSONObject.getString(m1331("暕累䊐ﾌ暊紥䊌").intern()));
                oVar.c(jSONObject.getString(m1331("暎紫䊋ﾑ").intern()));
                JSONArray jSONArray = jSONObject.getJSONArray(m1331("暑累䊑ﾐ暖紸䊁ﾚ暐").intern());
                ArrayList arrayList = new ArrayList();
                if (jSONArray != null && jSONArray.length() > 0) {
                    for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
                        a aVar = new a();
                        aVar.a(jSONObject2.getString(m1331("暖紸䊎").intern()));
                        aVar.b(jSONObject2.getString(m1331("暎紮䋗").intern()));
                        aVar.a(jSONObject2.getInt(m1331("暏累䊔ﾚ暏").intern()));
                        arrayList.add(aVar);
                    }
                }
                oVar.a(arrayList);
                if (!oVar.e()) {
                    return null;
                }
            } catch (Throwable unused) {
            }
            return oVar;
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static o d(String str) {
        if (str == null) {
            return null;
        }
        try {
            return a(new JSONObject(str));
        } catch (Exception unused) {
            return null;
        }
    }
}
