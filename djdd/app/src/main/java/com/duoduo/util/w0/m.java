package com.duoduo.util.w0;

import com.duoduo.util.NetworkStateUtil;
import com.duoduo.util.f0;
import com.duoduo.util.k0;
import com.duoduo.util.r;
import com.duoduo.util.w;
import com.pgl.sys.ces.out.ISdkLite;
import d.e.b.g.f;
import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: ServiceProbe.java */
/* loaded from: classes.dex */
public class m {

    /* renamed from: c  reason: collision with root package name */
    private static final String f5083c = "ServiceProbe";

    /* renamed from: d  reason: collision with root package name */
    private static volatile String f5084d = null;

    /* renamed from: e  reason: collision with root package name */
    private static volatile String f5085e = null;

    /* renamed from: f  reason: collision with root package name */
    private static volatile String f5086f = null;

    /* renamed from: g  reason: collision with root package name */
    private static volatile String f5087g = null;

    /* renamed from: h  reason: collision with root package name */
    private static final String f5088h = "http://new.djduoduo.com";

    /* renamed from: i  reason: collision with root package name */
    private static final String f5089i = "http://bdcdn.djduoduo.com";

    /* renamed from: j  reason: collision with root package name */
    private static final String f5090j = "http://ugc.djduoduo.com";

    /* renamed from: k  reason: collision with root package name */
    private static List<String> f5091k = Arrays.asList(m4183("ʯ渚䖺ﾏ˽精䗡ﾑʢ海䗠ﾛʭ節䖻ﾐʣ漢䖡\uffd1ʤ艹䖣").intern(), m4183("ʯ渚䖺ﾏ˽精䗡ﾞʷ者䗠ﾛʭ節䖻ﾐʣ漢䖡\uffd1ʤ艹䖣").intern(), m4183("ʯ渚䖺ﾏ˽精䗡ﾈʰ海䗠ﾌʯ艹䖻ﾕʮ節䖻ﾐʣ漢䖡\uffd1ʤ艹䖣").intern(), m4183("ʯ渚䖺ﾏ˽精䗡ￎ˶宅䗠\uffc9˵靖䗼ￎ˱靖䗼ￍ˵").intern());
    private static List<String> l = Arrays.asList(m4183("ʯ渚䖺ﾏ˽精䗡ﾝʣ祝䖪ﾑ˩節䖤ﾛʲ艹䖪ﾊʨ靖䖭ﾐʪ").intern(), m4183("ʯ渚䖺ﾏ˽精䗡ﾊʤ祝䖪ﾑ˩節䖤ﾛʲ艹䖪ﾊʨ靖䖭ﾐʪ").intern());
    private static List<String> m = Arrays.asList(m4183("ʯ渚䖺ﾏ˽精䗡ﾊʠ祝䗠ﾛʭ節䖻ﾐʣ漢䖡\uffd1ʤ艹䖣").intern(), m4183("ʯ渚䖺ﾏ˽精䗡ￋ˰靖䗷\uffc9˩糖䗽ￏ˩切䗿ￆ").intern());
    private static final m n = new m();

    /* renamed from: a  reason: collision with root package name */
    private int f5092a = 8000;

    /* renamed from: b  reason: collision with root package name */
    private int f5093b = 3;

    /* compiled from: ServiceProbe.java */
    /* loaded from: classes.dex */
    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ List f5094a;

        a(List list) {
            this.f5094a = list;
        }

        /* renamed from: ًًًٍٍٍَََََََِّْْٜٜٖ٘ٗٔٓ٘٘ٚٓٗٝٞٓٓٝٞٞٗٗٙٛ  reason: not valid java name and contains not printable characters */
        private static String m4185(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 65457));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 47553));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 49527));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌٍٍٍٍَُُُُُُُّّْْْٜٟٖٖٟٖٝ٘ٓٔٗٙٙٙٛٚٔٔٛٞ  reason: not valid java name and contains not printable characters */
        private static int m4186(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-9178855);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // java.lang.Runnable
        public void run() {
            String intern;
            boolean z;
            Iterator it = this.f5094a.iterator();
            do {
                boolean hasNext = it.hasNext();
                intern = m4185("￢릤섅ﾉ\uffd8릢섒ﾯￃ릮섕ﾚ").intern();
                if (!hasNext) {
                    break;
                }
                String str = (String) it.next();
                z = false;
                int i2 = 0;
                while (true) {
                    if (i2 < m.this.f5093b) {
                        c cVar = new c(str);
                        cVar.start();
                        try {
                            cVar.join(m.this.f5092a);
                        } catch (InterruptedException e2) {
                            e2.printStackTrace();
                        }
                        String b2 = f.b().b(m4185("￢릤섅ﾉ\uffd8릢섒ﾴￔ릤섇ﾚￃ").intern(), m4185("\ufff2릅섹ﾼ\uffd9릤섔ﾔ￡릠섃ﾗ").intern(), m4185("ﾞ릥석\uffd0ￇ릤섅ﾖￗ릸셙ﾛ\uffd0릵").intern());
                        if (cVar.a() != null && m.this.a(str, b2, 2, true)) {
                            com.duoduo.util.v0.a.a(intern, m4185("ￒ릥섙\uffdfￕ릯섄\uffdf\uffd0릷섖ﾖ\uffdd릠섕ﾓￔ맻").intern() + str + m4185("ﾝ맡섞ﾏﾋ").intern() + cVar.a());
                            String unused = m.f5084d = str;
                            f0.b(m4185("�릠섄ﾋ\ufff0릷섖ﾖ\uffdd릠섕ﾓￔ릂섓ﾑ").intern(), str);
                            z = true;
                            continue;
                            break;
                        }
                        StringBuilder sb = new StringBuilder();
                        sb.append(m4185("ￒ릥섙\uffdfￕ릯섄\uffdf\uffdf릮섃\uffdfￆ릮섅ﾔﾋ").intern());
                        sb.append(str);
                        sb.append(m4185("ﾝ맡섅ﾚￅ릳섎\uffdfￅ릨섚ﾚￂ맻").intern());
                        i2++;
                        sb.append(i2);
                        com.duoduo.util.v0.a.e(intern, sb.toString());
                    }
                }
            } while (!z);
            com.duoduo.util.v0.a.a(intern, m4185("ￕ릤섃ﾚￒ릵셗ﾛ\uffdf릲셗ﾌￔ릳섁ﾚￃ맡섒ﾑￕ").intern());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ServiceProbe.java */
    /* loaded from: classes.dex */
    public class b implements Runnable {
        b() {
        }

        /* renamed from: ٌٍٍٍََََُُُُِّْْٜٜٜٜٛٞٙٞٗٛٝٝ٘ٚ٘ٚٓٞٞٞٙٔ٘ٛ  reason: not valid java name and contains not printable characters */
        private static int m4187(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 657847072;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌََََََُُُُُِِّْٟٖٕٜٖٟٜٞٛٝٓٓٙٔ٘ٓٙٓٙٔٛٛٝ  reason: not valid java name and contains not printable characters */
        private static String m4188(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 60192));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 37125));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 24676));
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
            String intern;
            boolean z;
            f b2 = f.b();
            List<String> list = m.f5091k;
            String intern2 = m4188("\ueb73酠怖ﾉ\ueb49酦态ﾴ\ueb45酠怔ﾚ\ueb52").intern();
            Iterator<String> it = b2.b(intern2, m4188("\ueb73酀怶ﾩ\ueb69酆怡ﾠ\ueb68酊怷ﾫ").intern(), list).iterator();
            do {
                boolean hasNext = it.hasNext();
                intern = m4188("\ueb73酠怖ﾉ\ueb49酦态ﾯ\ueb52酪怆ﾚ").intern();
                if (!hasNext) {
                    break;
                }
                String next = it.next();
                z = false;
                int i2 = 0;
                while (true) {
                    if (i2 < m.this.f5093b) {
                        if (!k0.e(next)) {
                            c cVar = new c(m.e(next));
                            cVar.start();
                            try {
                                cVar.join(m.this.f5092a);
                            } catch (InterruptedException e2) {
                                e2.printStackTrace();
                            }
                            String b3 = f.b().b(intern2, m4188("\ueb76酠怖ﾖ\ueb46酼怴ﾞ\ueb54酭").intern(), m4188("\ueb44酯总ﾉ\ueb45酷怍ﾙ\ueb59鄫怐ﾇ\ueb54").intern());
                            if (cVar.a() != null && m.this.a(next, b3, 1, false)) {
                                com.duoduo.util.v0.a.a(intern, m4188("\ueb48酪怗ﾋ\ueb00酶怑ﾜ").intern());
                                String unused = m.f5085e = next;
                                f0.b(m4188("\ueb6c酤怗ﾋ\ueb61酳怅ﾖ\ueb4c酤怆ﾓ\ueb45酁怠ﾬ\ueb45酷怒ﾚ\ueb52").intern(), next);
                                z = true;
                                continue;
                                break;
                            }
                            i2++;
                        }
                    } else {
                        break;
                    }
                }
            } while (!z);
            com.duoduo.util.v0.a.a(intern, m4188("\ueb44酠怐ﾚ\ueb43酱恄ﾛ\ueb55酪怀ﾊ\ueb4f鄥怗ﾚ\ueb52酳态ﾍ\ueb00酠怊ﾛ").intern());
        }
    }

    private m() {
    }

    private void h() {
        List<String> b2 = f.b().b(m4183("ʔ練䖼ﾉʮ祝䖫ﾴʢ練䖾ﾚʵ").intern(), m4183("ʄ勇䖀ﾠʏ墳䖝ﾫ").intern(), l);
        String intern = m4183("ʔ練䖼ﾉʮ祝䖫ﾯʵ艹䖬ﾚ").intern();
        com.duoduo.util.v0.a.a(intern, m4183("ʣ練䖺ﾚʤ渚䗮ﾌʳ禎䖼ﾋ").intern());
        com.duoduo.util.v0.a.a(intern, m4183("ʨ臭䖢ﾖʩ練䗮ﾋʮ著䖫ﾐʲ渚䗴").intern() + this.f5092a);
        com.duoduo.util.v0.a.a(intern, m4183("ʨ臭䖢ﾖʩ練䗮ﾍʢ渚䖼ﾆ˽").intern() + this.f5093b);
        w.a(w.b.NORMAL, new a(b2));
    }

    public static m i() {
        return n;
    }

    private void j() {
        w.a(w.b.NORMAL, new b());
    }

    /* renamed from: ًًٌٌٍٍََُِِِّّْٕٖٖٕٕٕٕٕٜٕ٘ٓٝٔٚٗٔٞٞٗ٘ٔ٘ٓ٘  reason: not valid java name and contains not printable characters */
    private static String m4183(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 711));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 64050));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 17870));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٌٌٌٌٍٍٍُِِِْْْٖٕٜٖٟٟٞٗٗ٘ٝٛٚٛٝٞٞٝٛٝٛٝٝٙٝٝ  reason: not valid java name and contains not printable characters */
    private static int m4184(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1986896570;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public String d() {
        List<String> b2 = f.b().b(m4183("ʔ練䖼ﾉʮ祝䖫ﾴʢ練䖾ﾚʵ").intern(), m4183("ʄ勇䖀ﾠʏ墳䖝ﾫ").intern(), l);
        return (b2 == null || b2.size() <= 0) ? m4183("ʯ渚䖺ﾏ˽精䗡ﾝʣ祝䖪ﾑ˩節䖤ﾛʲ艹䖪ﾊʨ靖䖭ﾐʪ").intern() : b2.get(0);
    }

    public String e() {
        List<String> b2 = f.b().b(m4183("ʔ練䖼ﾉʮ祝䖫ﾴʢ練䖾ﾚʵ").intern(), m4183("ʔ勺䖜ﾩʎ况䖋ﾠʏ墳䖝ﾫ").intern(), f5091k);
        return (b2 == null || b2.size() <= 0) ? m4183("ʯ渚䖺ﾏ˽精䗡ﾑʢ海䗠ﾛʭ節䖻ﾐʣ漢䖡\uffd1ʤ艹䖣").intern() : b2.get(0);
    }

    public String f() {
        List<String> b2 = f.b().b(m4183("ʔ練䖼ﾉʮ祝䖫ﾴʢ練䖾ﾚʵ").intern(), m4183("ʒ冀䖍ﾠʏ墳䖝ﾫ").intern(), m);
        return (b2 == null || b2.size() <= 0) ? m4183("ʯ渚䖺ﾏ˽精䗡ﾊʠ祝䗠ﾛʭ節䖻ﾐʣ漢䖡\uffd1ʤ艹䖣").intern() : b2.get(0);
    }

    /* compiled from: ServiceProbe.java */
    /* loaded from: classes.dex */
    private class c extends Thread {

        /* renamed from: a  reason: collision with root package name */
        private InetAddress f5097a;

        /* renamed from: b  reason: collision with root package name */
        private String f5098b;

        c(String str) {
            this.f5098b = str;
        }

        private synchronized void a(InetAddress inetAddress) {
            this.f5097a = inetAddress;
        }

        /* renamed from: ًًًٍُُُُُِّّٜٜٟٜٕٟٖٟٚٝٝٓٚٔٗٚٝٝٔٞ٘ٔٔٓٚٙٛٝ  reason: not valid java name and contains not printable characters */
        private static int m4189(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1622471992;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٌٌٍٍٍَََََََُُُُِْْْٜٖٓ٘ٗٓٝٔ٘ٙٓ٘ٞٝٓٝ  reason: not valid java name and contains not printable characters */
        private static String m4190(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 10866));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 33208));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 160));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                a(InetAddress.getByName(this.f5098b));
            } catch (UnknownHostException e2) {
                e2.printStackTrace();
            }
        }

        synchronized String a() {
            if (this.f5097a == null) {
                return null;
            }
            return this.f5097a.getHostAddress();
        }
    }

    public String c() {
        if (f5085e != null) {
            return f5085e;
        }
        return f5087g;
    }

    public String b() {
        if (f5084d != null) {
            return f5084d;
        }
        return f5086f;
    }

    private String d(String str) {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            httpURLConnection.setRequestMethod(m4183("ʀ勺䖚").intern());
            httpURLConnection.setConnectTimeout(10000);
            httpURLConnection.setReadTimeout(10000);
            httpURLConnection.connect();
            byte[] a2 = r.a(httpURLConnection.getInputStream());
            httpURLConnection.disconnect();
            if (a2 != null) {
                return new String(a2).trim();
            }
            return null;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String e(String str) {
        return str.substring(str.lastIndexOf(47) + 1);
    }

    public void a() {
        f5086f = f0.a(m4183("ʋ禎䖽ﾋʆ梅䖯ﾖʫ禎䖬ﾓʢ况䖪ﾑ").intern(), m4183("ʯ渚䖺ﾏ˽精䗡ﾝʣ祝䖪ﾑ˩節䖤ﾛʲ艹䖪ﾊʨ靖䖭ﾐʪ").intern());
        f5087g = f0.a(m4183("ʋ禎䖽ﾋʆ梅䖯ﾖʫ禎䖬ﾓʢ勇䖊ﾬʢ懲䖸ﾚʵ").intern(), m4183("ʯ渚䖺ﾏ˽精䗡ﾑʢ海䗠ﾛʭ節䖻ﾐʣ漢䖡\uffd1ʤ艹䖣").intern());
        f b2 = f.b();
        String intern = m4183("ʔ練䖼ﾉʮ祝䖫ﾴʢ練䖾ﾚʵ").intern();
        this.f5092a = b2.a(intern, m4183("ʓ者䖣ﾚʨ漢䖺ﾲʔ練䖭").intern(), 8000);
        this.f5093b = f.b().a(intern, m4183("ʕ練䖺ﾍʾ辶䖧ﾒʢ敏").intern(), 3);
        if (!NetworkStateUtil.l()) {
            com.duoduo.util.v0.a.e(m4183("ʔ練䖼ﾉʮ祝䖫ﾯʵ艹䖬ﾚ").intern(), m4183("ʩ練䖺ﾈʨ懲䖥\uffdfʮ敏䗮ﾑʨ渚䗮ﾞʱ禎䖧ﾓʦ祖䖢ﾚ").intern());
        } else {
            j();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(String str, String str2, int i2, boolean z) {
        String str3;
        boolean z2 = false;
        if (k0.e(str)) {
            return false;
        }
        if (k0.e(str2)) {
            return true;
        }
        String intern = m4183("˨").intern();
        if (str2.startsWith(intern)) {
            str3 = str + str2;
        } else {
            str3 = str + intern + str2;
        }
        String d2 = d(str3);
        boolean z3 = !k0.e(d2);
        StringBuilder sb = new StringBuilder();
        String intern2 = m4183("ʄ勇䖀ﾠʤ署䖫ﾜʬ").intern();
        String intern3 = m4183("ʣ漢䖡ﾛʲ艹䖑ﾜʯ練䖭ﾔ").intern();
        sb.append(z ? intern2 : intern3);
        sb.append(m4183("ʣ艹䖹ﾑʫ艹䖯ﾛ˧穀䖧ﾓʢ晴䖽ﾊʤ祝䖫ﾌʴ行").intern());
        sb.append(z3);
        String sb2 = sb.toString();
        String intern4 = m4183("ʔ練䖼ﾉʮ祝䖫ﾯʵ艹䖬ﾚ").intern();
        com.duoduo.util.v0.a.a(intern4, sb2);
        String intern5 = m4183("˧響䖧ﾌʑ練䖼ﾖʡ碑䖈ﾖʫ練䖁ﾔʚ行").intern();
        String intern6 = m4183("ʨ繁").intern();
        if (1 == i2) {
            if (z3 && intern6.equalsIgnoreCase(d2)) {
                z2 = true;
            }
            StringBuilder sb3 = new StringBuilder();
            if (!z) {
                intern2 = intern3;
            }
            sb3.append(intern2);
            sb3.append(intern5);
            sb3.append(z2);
            com.duoduo.util.v0.a.a(intern4, sb3.toString());
            return z2;
        } else if (2 == i2) {
            if (!z3 || intern6.equalsIgnoreCase(d2)) {
                z2 = true;
            }
            StringBuilder sb4 = new StringBuilder();
            if (!z) {
                intern2 = intern3;
            }
            sb4.append(intern2);
            sb4.append(intern5);
            sb4.append(z2);
            com.duoduo.util.v0.a.a(intern4, sb4.toString());
            return z2;
        } else {
            StringBuilder sb5 = new StringBuilder();
            if (!z) {
                intern2 = intern3;
            }
            sb5.append(intern2);
            sb5.append(m4183("˧響䖧ﾌʑ練䖼ﾖʡ碑䖈ﾖʫ練䖁ﾔʚ晴䗢\uffdf鰟熖쨚ꤡʳ懲䖻ﾚ").intern());
            com.duoduo.util.v0.a.a(intern4, sb5.toString());
            return true;
        }
    }
}
