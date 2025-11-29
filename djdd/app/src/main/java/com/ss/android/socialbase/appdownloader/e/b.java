package com.ss.android.socialbase.appdownloader.e;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.socialbase.appdownloader.d;
import com.ss.android.socialbase.appdownloader.f;
import com.ss.android.socialbase.appdownloader.g;
import com.ss.android.socialbase.downloader.downloader.m;
import com.ss.android.socialbase.downloader.f.c;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* compiled from: DefaultDownloadLaunchHandler.java */
/* loaded from: classes.dex */
public class b implements m {

    /* compiled from: DefaultDownloadLaunchHandler.java */
    /* loaded from: classes.dex */
    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ List f5786a;

        a(List list) {
            this.f5786a = list;
        }

        /* renamed from: ًًًًٌٌٍٍَُُُّٖٜٜٜٟٕٟٖٞٝٓٛٓٓٔٗ٘ٓٛٙٛٛٔ٘ٔٔٔ  reason: not valid java name and contains not printable characters */
        private static int m4936(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-957690385);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٍٍَُِّّّّٟٜٜٖٟٜٖٟٕٔٓ٘ٞٞٙٛٚٗٚٙٗٗٚٙٓٗٔٝ٘ٔ  reason: not valid java name and contains not printable characters */
        private static String m4937(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 55262));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 19459));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 51687));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                b.this.b(this.f5786a);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DefaultDownloadLaunchHandler.java */
    /* renamed from: com.ss.android.socialbase.appdownloader.e.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0141b {

        /* renamed from: a  reason: collision with root package name */
        int f5788a;

        /* renamed from: b  reason: collision with root package name */
        long f5789b;

        /* renamed from: c  reason: collision with root package name */
        int f5790c;

        /* renamed from: d  reason: collision with root package name */
        long f5791d;

        /* renamed from: e  reason: collision with root package name */
        int f5792e;

        public C0141b(int i2) {
            this.f5788a = i2;
        }

        /* renamed from: ًٌٌٍٍََََُُُُِِّّّْْْٜٖٟٖٜٟٜٟٗٝٓٔٙٛٓٔ٘٘٘  reason: not valid java name and contains not printable characters */
        private static int m4938(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 329402810;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًًًًًٌٍٍٍَُِّّٟٕٕٜٙٓٓٔٗٓٚٝٙٝٗٔ٘ٚٞٝٔٗٗٓ  reason: not valid java name and contains not printable characters */
        private static String m4939(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 7871));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 1247));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 27169));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        public String a() {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(m4939("Ỗһ").intern(), this.f5788a);
                jSONObject.put(m4939("ồҾ橒ﾋỠҫ橈ﾒỚҀ橇ﾞỖҳ橄ﾛỠҭ橄ﾌỊҲ橄").intern(), this.f5789b);
                jSONObject.put(m4939("Ọҷ橎ﾈỠҼ橎ﾊốҫ橾ﾙỞҶ橍ﾚớҀ橓ﾚỌҪ橌ﾚ").intern(), this.f5790c);
                jSONObject.put(m4939("ồҾ橒ﾋỠҫ橈ﾒỚҀ橔ﾑỖұ橒ﾋỞҳ橍ﾠọҺ橒ﾊỒҺ").intern(), this.f5791d);
                jSONObject.put(m4939("Ọҷ橎ﾈỠҼ橎ﾊốҀ橔ﾑỖұ橒ﾋỞҳ橍ﾠọҺ橒ﾊỒҺ").intern(), this.f5792e);
                return jSONObject.toString();
            } catch (Exception e2) {
                e2.printStackTrace();
                return "";
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(List<c> list) {
        Context y;
        C0141b bVar;
        if (!(list == null || list.isEmpty() || (y = com.ss.android.socialbase.downloader.downloader.b.y()) == null)) {
            SharedPreferences sharedPreferences = y.getSharedPreferences(m4935("\uded0쨐屫ﾞ\uded3쨐屐ﾐ\uded4쨎屘ﾐ\udec2쨄屑ﾍ").intern(), 0);
            for (c cVar : list) {
                if (cVar != null && cVar.y()) {
                    String string = sharedPreferences.getString(Long.toString(cVar.q0()), "");
                    if (!TextUtils.isEmpty(string)) {
                        bVar = a(string);
                    } else {
                        bVar = new C0141b(cVar.q0());
                    }
                    int G0 = cVar.G0();
                    boolean z = true;
                    if (G0 == -5 && !cVar.h0()) {
                        if (System.currentTimeMillis() - bVar.f5789b <= d.m().g() || bVar.f5790c >= d.m().i()) {
                            z = false;
                        }
                        if (z) {
                            a(cVar, z);
                            a(sharedPreferences, bVar);
                        }
                    } else if (G0 == -3 && cVar.h0() && !com.ss.android.socialbase.appdownloader.c.a(y, cVar.u0(), cVar.r0())) {
                        if (System.currentTimeMillis() - bVar.f5791d <= d.m().h() || bVar.f5792e >= d.m().j()) {
                            z = false;
                        }
                        if (z) {
                            com.ss.android.socialbase.downloader.notification.a d2 = com.ss.android.socialbase.downloader.notification.b.a().d(cVar.q0());
                            if (d2 == null) {
                                f fVar = new f(y, cVar.q0(), cVar.s0(), cVar.u0(), cVar.r0(), cVar.I0());
                                com.ss.android.socialbase.downloader.notification.b.a().a(fVar);
                                d2 = fVar;
                            } else {
                                d2.a(cVar);
                            }
                            d2.b(cVar.s());
                            d2.a(cVar.s());
                            d2.a(cVar.A0(), null, false);
                            b(sharedPreferences, bVar);
                        }
                    }
                }
            }
        }
    }

    /* renamed from: ًًٌٌَُِِّٕٜٜٜٜٟٜٟٖٕٟٟٝ٘ٓ٘ٓٞٙٗٙٞٙٞٝٔٞٙ٘٘ٞ  reason: not valid java name and contains not printable characters */
    private static int m4934(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1530058890;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٍُُِِّّّّْٟٜٕٕٟٖٟٔٓٙٔٗٔٓٔٝٞٞٙٞ٘ٛٔٙٗ٘  reason: not valid java name and contains not printable characters */
    private static String m4935(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 56995));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 51808));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 23604));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.ss.android.socialbase.downloader.downloader.m
    public List<String> a() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(m4935("\udec2쨐屄ﾓ\udeca쨃展ﾋ\udeca쨏屚\uffd0\uded5쨎屐\uffd1\udec2쨎屐ﾍ\udecc쨉屐\uffd1\uded3쨁屗ﾔ\udec2쨇屑ￒ\udec2쨒屗ﾗ\udeca쨖屑").intern());
        return arrayList;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.m
    public void a(List<c> list) {
        if (d.k.a.d.a.i.d.e()) {
            com.ss.android.socialbase.downloader.downloader.b.l().execute(new a(list));
        } else {
            b(list);
        }
    }

    private void a(SharedPreferences sharedPreferences, C0141b bVar) {
        if (bVar != null) {
            try {
                bVar.f5789b = System.currentTimeMillis();
                bVar.f5790c++;
                sharedPreferences.edit().putString(Integer.toString(bVar.f5788a), bVar.a()).commit();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    private void a(c cVar, boolean z) {
        d.m().a(new g(com.ss.android.socialbase.downloader.downloader.b.y(), cVar.t0()).a(cVar.s0()).b(cVar.r0()).c(cVar.u0()).a(cVar.y()).c(cVar.H0()).d(cVar.I0()).e(cVar.z()).a(cVar.b()).e(true).a(cVar.f0()).b(cVar.e0()).f(z).d(cVar.L()).f(cVar.J0()).g(cVar.a()).h(cVar.y0()).i(cVar.j()).k(cVar.k()).a(cVar.B0()).m(cVar.p()).l(cVar.l()).g(cVar.M()));
    }

    private void b(SharedPreferences sharedPreferences, C0141b bVar) {
        if (bVar != null) {
            try {
                bVar.f5791d = System.currentTimeMillis();
                bVar.f5792e++;
                sharedPreferences.edit().putString(Integer.toString(bVar.f5788a), bVar.a()).commit();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public C0141b a(String str) {
        Exception e2;
        C0141b bVar;
        int optInt;
        String intern = m4935("\uded0쨈屛ﾈ\udefc쨃屛ﾊ\udecd쨿屁ﾑ\udeca쨎屇ﾋ\udec2쨌屘ﾠ\uded1쨅屇ﾊ\udece쨅").intern();
        String intern2 = m4935("\udecf쨁屇ﾋ\udefc쨔屝ﾒ\udec6쨿屁ﾑ\udeca쨎屇ﾋ\udec2쨌屘ﾠ\uded1쨅屇ﾊ\udece쨅").intern();
        String intern3 = m4935("\uded0쨈屛ﾈ\udefc쨃屛ﾊ\udecd쨔屫ﾙ\udec2쨉屘ﾚ\udec7쨿屆ﾚ\uded0쨕屙ﾚ").intern();
        String intern4 = m4935("\udecf쨁屇ﾋ\udefc쨔屝ﾒ\udec6쨿屒ﾞ\udeca쨌屑ﾛ\udefc쨒屑ﾌ\uded6쨍屑").intern();
        String intern5 = m4935("\udeca쨄").intern();
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.opt(intern5) == null || (optInt = jSONObject.optInt(intern5)) == 0) {
                return null;
            }
            bVar = new C0141b(optInt);
            try {
                if (jSONObject.opt(intern4) != null) {
                    bVar.f5789b = jSONObject.optLong(intern4);
                }
                if (jSONObject.opt(intern3) != null) {
                    bVar.f5790c = jSONObject.optInt(intern3);
                }
                if (jSONObject.opt(intern2) != null) {
                    bVar.f5791d = jSONObject.optLong(intern2);
                }
                if (jSONObject.opt(intern) == null) {
                    return bVar;
                }
                bVar.f5792e = jSONObject.optInt(intern);
                return bVar;
            } catch (Exception e3) {
                e2 = e3;
                e2.printStackTrace();
                return bVar;
            }
        } catch (Exception e4) {
            e2 = e4;
            bVar = null;
        }
    }
}
