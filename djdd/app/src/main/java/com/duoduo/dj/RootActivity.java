package com.duoduo.dj;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.view.Menu;
import android.view.View;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.duoduo.data.model.r;
import com.duoduo.service.DDService;
import com.duoduo.ui.widgets.d;
import com.duoduo.util.NetworkStateUtil;
import com.duoduo.util.a0;
import com.duoduo.util.d0;
import com.duoduo.util.f0;
import com.duoduo.util.k0;
import com.duoduo.util.n0;
import com.duoduo.util.o0;
import com.duoduo.util.p0;
import com.duoduo.util.t;
import com.duoduo.util.y;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;
import com.umeng.socialize.UMShareAPI;
import d.e.a.a.c;
import d.e.b.f.u;
import d.e.b.g.q;
import j.a.c;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

/*  JADX ERROR: NullPointerException in pass: ClassModifier
    java.lang.NullPointerException
    	at jadx.core.utils.BlockUtils.collectAllInsns(BlockUtils.java:941)
    	at jadx.core.dex.visitors.ClassModifier.removeBridgeMethod(ClassModifier.java:220)
    	at jadx.core.dex.visitors.ClassModifier.removeSyntheticMethods(ClassModifier.java:149)
    	at java.util.ArrayList.forEach(ArrayList.java:1257)
    	at jadx.core.dex.visitors.ClassModifier.visit(ClassModifier.java:59)
    */
/* loaded from: classes.dex */
public class RootActivity extends FragmentActivity implements View.OnClickListener {
    private static final int A = 4;
    private static final int B = 5;
    private static final int C = 6;
    public static final int CHOOSER_FILE = 5;
    private static final int D = 7;
    private static final int E = 8;
    private static final int r = 4;
    private static final String s = "MainActivity";
    private static Bitmap t = null;
    private static boolean u = false;
    private static boolean v = false;
    private static final int x = 1;
    private static final int y = 2;
    private static final int z = 3;

    /* renamed from: d */
    private ImageView f3913d;

    /* renamed from: e */
    private ProgressBar f3914e;

    /* renamed from: f */
    private Animation f3915f;

    /* renamed from: g */
    private d.e.d.h1.c f3916g;

    /* renamed from: i */
    private long f3918i;

    /* renamed from: j */
    private Intent f3919j;

    /* renamed from: k */
    private Timer f3920k;
    private int l;
    private r m;
    private boolean n;

    /* renamed from: short */
    private static final short[] f6short = {405, 441, 433, 438, 409, 443, 428, 433, 430, 433, 428, 417, 690, 693, 672, 691, 693, 737, 642, 686, 687, 690, 693, 691, 692, 674, 693, 680, 686, 687, 703, 703, 703, 2148, 2147, 2166, 2149, 2147, 2103, 2161, 2149, 2166, 2160, 2170, 2162, 2169, 2147, 2107, 2103, 2161, 2174, 2163, 2093, 2103, 2209, 2189, 2181, 2178, 2221, 2191, 2200, 2181, 2202, 2181, 2200, 2197, 3282, 3287, 3287, 3219, 3285, 3265, 3282, 3284, 3294, 3286, 3293, 3271, 3231, 3219, 3285, 3290, 3287, 3209, 3219, 567, 604, 594, 583, 590, 385, 462, 479, 452, 926, 917, 909, 916, 918, 917, 923, 926, 927, 926, 933, 1061, 1024, 1047, 1026, 1041, 1044, 1045, 1354, 1377, 1401, 1376, 1378, 1377, 1391, 1386, 1371, 1404, 1378, 3189, 3177, 3177, 3181, 3111, 3122, 3122, 3178, 3178, 3178, 3123, 3193, 3191, 3193, 3176, 3186, 3193, 3176, 3186, 3123, 3198, 3186, 3184, 3122, 3199, 3188, 3187, 3122, 3176, 3181, 3194, 3183, 3196, 3193, 3192, 3123, 3181, 3189, 3181, 3134, 3093, 3085, 3092, 3094, 3093, 3099, 3102, 3114, 3080, 3091, 3093, 3080, 3091, 3086, 3075, 829, 819, 23139, 23139, 2723, 2726, 2739, 2726, 2507, 2506, 2510, 2499, 2530, 2524, 2504, 2447, 3131, 3095, 3103, 3096, 3127, 3093, 3074, 3103, 3072, 3103, 3074, 3087, 3311, 3308, 3267, 3327, 3305, 3310, 3267, 3311, 3319, 3317, 3314, 3267, 3317, 3320, 1361, 1364, 1347, 1366, 1349, 1344, 1345, 1376, 1357, 1349, 1352, 1355, 1347, 2771, 2806, 2785, 2804, 2791, 2786, 2787, 2762, 2791, 2805, 2802, 2773, 2798, 2793, 2801, 2770, 2799, 2795, 2787, 2777, 2960, 3004, 2996, 2995, 2972, 3006, 2985, 2996, 2987, 2996, 2985, 2980, 763, 748, 746, 752, 746, 741, 748, 732, 704, 970, 965, 968, 986, 986, 960, 970, 1272, 1270, 1275, 1273, 1265, 1001, 971, 988, 961, 967, 966, 2118, 2145, 2175, 1037, 1056, 946, 925, 913, 921, 1718, 1664, 1673, 1717, 1668, 1675, 1664, 1673, 2553, 2498, 2510, 2535, 2504, 2500, 2508, 636, 595, 598, 607, 617, 595, 576, 607, 535, 537, 23369, 23369, 19953, 19789, -31946, 21731, -27695, 29742, 27588, 24684, 20989, -27592, 19867, 26470, 26357, -825, -27445, -30134, 25443, 24984, 23755, -27695, 29742, 25736, -27237, 13257, 26226, 28446, 23113, 19904, -815, -27695, 29742, 30826, 30669, 998, 1013, 21130, -30605, -27695, 29742, 9183, 1013, 24984, 23755, 19589, 19513, -32190, 21911, -27995, 30042, 27312, 24856, 20617, -27316, 19695, 26130, 26497, -589, -27201, -29890, 25111, 24812, 23999, -27995, 30042, 26108, -27409, 22802, 21053, -27128, 29175, 22973, 21766, 24105, 3146, 3153, 3158, 3150, 3178, 3149, 3160, 3147, 3149, 3191, 3158, 3149, 3152, 3167, 3152, 3162, 3160, 3149, 3152, 3158, 3159, 3197, 3152, 3160, 3157, 3158, 3166, 1506, 1505, 1486, 1506, 1530, 1528, 1535, 1486, 1532, 1526, 1507, 1486, 1523, 1533, 1508, 1507, 1068, 1071, 1056, 1084, 1066, 1069, 1056, 1086, 1075, 1071, 1079, 1086, 1066, 1065, 1062, 1082, 1068, 1067, 1062, 1069, 1073, 1084, 1076, 1084, 1062, 1072, 1085, 613, 630, 630, 630, 630, 630, 630, 2751, 2810, 2810, 2810, 2810, 2810, 2810, 2994, 2975, 2975, 3192, 3165, 3146, 3167, 3148, 3145, 3144, 536, 563, 570, 565, 565, 574, 567, 1141, 1104, 1095, 1106, 1089, 1092, 1093, 1132, 1089, 1107, 1108, 1139, 1096, 1103, 1111, 1140, 1097, 1101, 1093, 1151, 2107, 2064, 2050, 2083, 2064, 2055, 3152, 3178, 3183, 3174, 3181, 3168, 3174, 3143, 3170, 3194, 3187, 3162, 3143, 3158, 3152, 3168, 3141, 3154, 3143, 3156, 3153, 3152, 1102, 1139, 1134, 1142, 1151, 2696, 2742, 2722, 1288, 1316, 1335, 1326, 1312, 1329, 1292, 1323, 1334, 1329, 1316, 1321, 1321, 2010, 2037, 2030, 2031, 2024, 2015, 2036, 2041, 2047, 2039, 2002, 2035, 2024, 2037, 2042, 2037, 2047, 2045, 2024, 2037, 2035, 2034, 1914, 1909, 1910, 1898, 1916, 1862, 1911, 1910, 1901, 1904, 1919, 1904, 1862, 1917, 1904, 1912, 1909, 1910, 1918, 1809, 1802, 1805, 1813, 1853, 1804, 1805, 1814, 1803, 1796, 1819, 1853, 1798, 1803, 1795, 1806, 1805, 1797, 1853, 1814, 1803, 1807, 1799, 2053, 2058, 2048, 2070, 2059, 2061, 2048, 2122, 2071, 2049, 2064, 2064, 2061, 2058, 2051, 2071, 2122, 2085, 2100, 2100, 2107, 2090, 2091, 2096, 2093, 2082, 2093, 2087, 2085, 2096, 2093, 2091, 2090, 2107, 2103, 2081, 2096, 2096, 2093, 2090, 2083, 2103, 1453, 1442, 1448, 1470, 1443, 1445, 1448, 1506, 1468, 1470, 1443, 1466, 1445, 1448, 1449, 1470, 1506, 1449, 1460, 1464, 1470, 1453, 1506, 1421, 1436, 1436, 1427, 1436, 1421, 1423, 1415, 1421, 1419, 1417, 563, 572, 566, 544, 573, 571, 566, 636, 546, 544, 573, 548, 571, 566, 567, 544, 636, 567, 554, 550, 544, 563, 636, 529, 538, 531, 540, 540, 535, 542, 525, 539, 534, 2410, 2427, 2427, 2388, 2427, 2410, 2408, 2400, 2410, 2412, 2414, 266, 283, 283, 308, 286, 258, 271, 2924, 2915, 2921, 2943, 2914, 2916, 2921, 2851, 2942, 2920, 2937, 2937, 2916, 2915, 2922, 2942, 2851, 2892, 2909, 2909, 2881, 2884, 2894, 2892, 2905, 2884, 2882, 2883, 2898, 2889, 2888, 2905, 2892, 2884, 2881, 2910, 2898, 2910, 2888, 2905, 2905, 2884, 2883, 2890, 2910, 1283, 1298, 1296, 1304, 1298, 1300, 1302, 566, 569, 563, 549, 568, 574, 563, 633, 574, 569, 547, 562, 569, 547, 633, 566, 564, 547, 574, 568, 569, 633, 538, 534, 542, 537, 2140, 2131, 2137, 2127, 2130, 2132, 2137, 2067, 2132, 2131, 2121, 2136, 2131, 2121, 2067, 2142, 2140, 2121, 2136, 2138, 2130, 2127, 2116, 2067, 2165, 2162, 2160, 2168, 1794, 1805, 1799, 1809, 1804, 1802, 1799, 1869, 1802, 1805, 1815, 1798, 1805, 1815, 1869, 1792, 1794, 1815, 1798, 1796, 1804, 1809, 1818, 1869, 1839, 1826, 1846, 1837, 1824, 1835, 1830, 1841, 991, 1011, 1019, 1020, 979, 1009, 998, 1019, 996, 1019, 998, 1003, 1411, 1410, 1423, 1422, 735, 732, 723, 719, 729, 734, 723, 728, 708, 713, 705, 713, 723, 709, 712, 1931, 1928, 1959, 1947, 1933, 1930, 1959, 1931, 1939, 1937, 1942, 1959, 1937, 1948, 3062, 3025, 3020, 3019, 3038, 3027, 3027, 3051, 3030, 3026, 3034, 3040, 2829, 2843, 2832, 2842, 2879, 2830, 2830, 2866, 2839, 2829, 2826, 2986, 2951, 2965, 2962, 2986, 2963, 2952, 2949, 2958, 2978, 2951, 2975, 520, 523, 548, 541, 530, 521, 520, 527, 548, 530, 533, 520, 527, 538, 535, 535, 548, 543, 538, 514, 
    1514, 1478, 1486, 1481, 1510, 1476, 1491, 1486, 1489, 1486, 1491, 1502, 2553, 2558, 2539, 2552, 2558, 2474, 2533, 2532, 2507, 2537, 2558, 2531, 2556, 2531, 2558, 2547, 2520, 2543, 2553, 2559, 2534, 2558, 2548, 2548, 2548, 2049, 2093, 2085, 2082, 2061, 2095, 2104, 2085, 2106, 2085, 2104, 2101, 770, 773, 784, 771, 773, 849, 798, 799, 821, 788, 770, 773, 771, 798, 776, 783, 783, 783, 679, 680, 674, 692, 681, 687, 674, 744, 694, 675, 692, 683, 687, 693, 693, 687, 681, 680, 744, 660, 643, 647, 642, 665, 662, 654, 649, 648, 643, 665, 661, 658, 647, 658, 643, 735, 720, 730, 716, 721, 727, 730, 656, 718, 731, 716, 723, 727, 717, 717, 727, 721, 720, 656, 748, 763, 767, 762, 737, 763, 742, 746, 763, 748, 752, 767, 754, 737, 749, 746, 753, 748, 767, 761, 763, 1068, 1059, 1065, 1087, 1058, 1060, 1065, 1123, 1085, 1064, 1087, 1056, 1060, 1086, 1086, 1060, 1058, 1059, 1123, 1055, 1032, 1036, 1033, 1042, 1032, 1045, 1049, 1032, 1055, 1027, 1036, 1025, 1042, 1054, 1049, 1026, 1055, 1036, 1034, 1032, 913, 926, 916, 898, 927, 921, 916, 990, 896, 917, 898, 925, 921, 899, 899, 921, 927, 926, 990, 935, 930, 953, 932, 949, 943, 949, 936, 932, 949, 930, 958, 945, 956, 943, 931, 932, 959, 930, 945, 951, 949, 1771, 1761, 1771, 1772, 1789, 1781, 2502, 2508, 2502, 2497, 2512, 2520, 2642, 2648, 2642, 2645, 2628, 2636, 2809, 2803, 2809, 2814, 2799, 2791, 1787, 1784, 1751, 1784, 1764, 1769, 1777, 1751, 1791, 1760, 1761, 1788, 1773, 1751, 1764, 1761, 1787, 1788, 1751, 1788, 1761, 1784, 1787, 2354, 2334, 2326, 2321, 2366, 2332, 2315, 2326, 2313, 2326, 2315, 2310, 1415, 1414, 1444, 1415, 1439, 1445, 1421, 1413, 1415, 1434, 1425, 2710, 2746, 2738, 2741, 2714, 2744, 2735, 2738, 2733, 2738, 2735, 2722, 2004, 2003, 1990, 2005, 2003, 1927, 1992, 1993, 2039, 1990, 2002, 2004, 1986, 2009, 2009, 2009, 689, 669, 661, 658, 701, 671, 648, 661, 650, 661, 648, 645, 2186, 2189, 2200, 2187, 2189, 2265, 2198, 2199, 2219, 2204, 2186, 2189, 2200, 2187, 2189, 2183, 2183, 2183, 3074, 3118, 3110, 3105, 3086, 3116, 3131, 3110, 3129, 3110, 3131, 3126, 1093, 1090, 1111, 1092, 1090, 1046, 1113, 1112, 1124, 1107, 1093, 1091, 1115, 1107, 1096, 1096, 1096, 2546, 2542, 2542, 2538, 2537, 2464, 2485, 2485, 2537, 2546, 2555, 2536, 2559, 2484, 2541, 2559, 2547, 2531, 2543, 2548, 2484, 2553, 2549, 2551, 2485, 2538, 2509, 2556, 2519, 2498, 2551, 2477, 2536, 506, 470, 478, 473, 502, 468, 451, 478, 449, 478, 451, 462, 1146, 1149, 1128, 1147, 1149, 1065, 1126, 1127, 1114, 1149, 1128, 1147, 1149, 1143, 1143, 1143, 2035, 2015, 2007, 2000, 2047, 2013, 1994, 2007, 1992, 2007, 1994, 1991, 775, 768, 789, 774, 768, 852, 795, 794, 807, 768, 795, 772, 778, 778, 778, 1594, 1595, 1537, 1575, 1596, 1592, 1560, 1584, 1592, 1594, 1575, 1580, 1657, 1653, 1593, 1584, 1571, 1584, 1593, 1653, 1596, 1574, 1653, 1068, 1024, 1032, 1039, 1056, 1026, 1045, 1032, 1047, 1032, 1045, 1048, 3084, 3075, 3076, 3075, 3097, 3074, 3146, 3102, 3074, 3075, 3097, 3146, 3083, 3081, 3102, 3075, 3100, 3075, 3102, 3091, 3142, 3146, 3078, 3087, 3100, 3087, 3078, 3146, 3075, 3097, 3146, 2145, 2125, 2117, 2114, 2157, 2127, 2136, 2117, 2138, 2117, 2136, 2133, 932, 920, 917, 909, 980, 945, 898, 913, 922, 896, 974, 980, 932, 949, 929, 935, 945, 944, 2614, 2586, 2578, 2581, 2618, 2584, 2575, 2578, 2573, 2578, 2575, 2562, 2257, 2285, 2272, 2296, 2209, 2244, 2295, 2276, 2287, 2293, 2235, 2209, 2257, 2253, 2240, 2264, 2248, 2255, 2246, 2865, 2866, 2845, 2866, 2862, 2851, 2875, 2845, 2869, 2859, 2870, 2858, 2845, 2851, 2860, 2859, 2863, 2851, 2870, 2859, 2861, 2860, 2077, 2072, 2079, 2099, 2098, 2106, 2101, 2107, 2860, 2864, 2866, 2844, 2844, 2825, 2877, 2828, 2827, 2840, 2829, 2832, 2838, 2839};
    private static c.b w = new a();

    /* renamed from: a */
    private LinearLayout[] f3910a = new LinearLayout[4];

    /* renamed from: b */
    private ImageView[] f3911b = new ImageView[4];

    /* renamed from: c */
    private TextView[] f3912c = new TextView[4];

    /* renamed from: h */
    private d.e.d.h1.c[] f3917h = new d.e.d.h1.c[4];
    private com.duoduo.util.a o = null;
    a0.f p = new l();
    a0.f q = new m();

    /* loaded from: classes.dex */
    static class a implements c.b {

        /* renamed from: a */
        boolean f3921a = true;

        a() {
        }

        /* renamed from: ًًًًٌٍَََُِِِّّّٕٖٖ٘ٛٓٓٞ٘ٚٓٝٚٚٚٚٓٛٞٓٙٗٓٗ */
        private static int m2777(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 480176613;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٍَُُُُُُُُِِِْْٜٕٜٟٜٕٖٕٟٕٖٕٖٟٔٚٝٚٙٚٗٔ */
        private static String m2778(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 43226));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 28116));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 52713));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // j.a.c.b
        public void a(String str) {
        }

        @Override // j.a.c.b
        public void b() {
        }

        @Override // j.a.c.b
        public void onSuccess() {
            if (this.f3921a) {
                this.f3921a = false;
            } else {
                i.b.a.c.e().c(new u());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b extends TimerTask {

        /* renamed from: a */
        int f3922a = 0;

        /* loaded from: classes.dex */
        class a implements Runnable {
            a() {
                b.this = r1;
            }

            /* renamed from: ًًًًًٌٌٌٍُُُِّْْٟٕٕٟٕٟٖٟٕٙ٘ٝٛٙٛٔٝٗٙٔ٘ٔ٘٘ */
            private static String m2781(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 23933));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 47712));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 10882));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًًًٌٌٌٍَََُُُِِِِٟٖٖٜٜٕٜٟٗٗٓ٘٘ٔٔٝٞٞٙٗٔٞ */
            private static int m2782(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1974084620);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // java.lang.Runnable
            public void run() {
                RootActivity.this.b();
            }
        }

        b() {
            RootActivity.this = r1;
        }

        /* renamed from: ًًًٌٍٍَََُُُِِّّٖٟٕٖٕٖٗٙٙٚٝٔٝٗٛ٘ٝٗٙٝٔٚٔٛ */
        private static int m2779(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 745573085;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌََََُِّْْْٟٜٜٜٟٜٖٟٕٖٚٛٚٙٞٗ٘ٙٚٛٞٝٙٝ٘ٗٗ */
        private static String m2780(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 62725));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 46762));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 35146));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* JADX WARN: Type inference failed for: r0v6, types: [com.duoduo.dj.RootActivity, android.app.Activity] */
        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (!RootActivity.d() || RootActivity.c(RootActivity.this) == null) {
                this.f3922a++;
                if (this.f3922a > RootActivity.d(RootActivity.this)) {
                    if (RootActivity.c(RootActivity.this) != null) {
                        RootActivity.c(RootActivity.this).cancel();
                    }
                    RootActivity.this.runOnUiThread(new a());
                    return;
                }
                return;
            }
            RootActivity.c(RootActivity.this).cancel();
            RootActivity.a(RootActivity.this, (Timer) null);
        }
    }

    /* loaded from: classes.dex */
    class c implements a0.f {
        c() {
            RootActivity.this = r1;
        }

        /* renamed from: ًٌٌٌٍٍَُُّّّّْٕٖٖٖٕٖٕٕٕٖٕٕٝٚٝٓٚ٘ٗٔٓٙٝٝٝٚ */
        private static int m2783(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1862620319);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٍٍٍُِِِّّْْْْْْٕٖٖٟٕٕٜٓٓٞٞٞٚٚٗٚ٘ٔ٘ٞٛٔٗ */
        private static String m2784(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 34627));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 60450));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 56252));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // com.duoduo.util.a0.f
        public void a(int i2) {
            RootActivity rootActivity = RootActivity.this;
            String b2 = k0.b(m2783(510551031));
            d.e.d.o.a((FragmentActivity) rootActivity, b2, d.e.b.a.d() + m2784("蝬\uec41\udbd3ﾑ蜷\uec47\udbd2ﾋ蝬\uec53\udbdd\uffd1蜫\uec56\udbd1ﾓ").intern());
        }
    }

    /* loaded from: classes.dex */
    class d implements a0.f {
        d() {
            RootActivity.this = r1;
        }

        /* renamed from: ًًٍُُّْْْْْٟٖٜٖٟٖٖٕٖٟٝٓٙٙٞٝٗٛٚٛٛٔٝٗٛٓ٘ٗٓ */
        private static String m2785(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 7168));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 48001));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 19917));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌٍٍٍََُِّْْْْٟٖٜٕٕٖٟٖٟٜٜٚٗٓٝٙٞٞٓٔٝٚٝٔٔ */
        private static int m2786(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-304426367);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // com.duoduo.util.a0.f
        public void a(int i2) {
            f0.b(m2785("ᱳ믱䶒ﾏᱬ믠䶴ﾠᱷ믩䶤ﾋᱥ믞䶡ﾖᱳ믵䶒ﾋᱩ믱\u4dbe").intern(), true);
            n0.a(k0.b(m2786(-24214762)));
            RootActivity.e(RootActivity.this);
        }
    }

    /* loaded from: classes.dex */
    class e implements d0.g {
        e() {
            RootActivity.this = r1;
        }

        /* renamed from: ٌٌٍٍَُُِِّّّْْْٕٟٖٜٟٕٜٖٓٞٝٓٞٚٓٞٝٝٗٗٞٔٛٝٔ */
        private static String m2787(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 22522));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 30260));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 4227));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌٌٍَََُُِِِّّّّّْٜٜٟ٘ٞٙٔٚٞٞٓٗٝٔٛٝ٘ٝٙٚٙٓٝ */
        private static int m2788(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 742833309;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // com.duoduo.util.d0.g
        public void a(List<String> list) {
        }

        @Override // com.duoduo.util.d0.g
        public void a(List<String> list, boolean z) {
        }
    }

    /* loaded from: classes.dex */
    class f implements Runnable {
        f() {
            RootActivity.this = r1;
        }

        /* renamed from: ًًٌٌٍٍَُُُُِّْْٜٟٕٕٖٖٟٖٖٙٓٔٗٓٓٙٛ٘ٞٗٞٙٓٝ٘ */
        private static int m2789(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1532761810;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٌٌٍٍٍََُّّٜٖٕٖٕٟٖٔٝٞٔٚ٘ٗٚٚٞٓٓٛٔٔٞٝٓٔٝ */
        private static String m2790(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 41685));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 38729));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 25449));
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
            d.e.b.g.n.h().f();
        }
    }

    /* loaded from: classes.dex */
    static /* synthetic */ class g {

        /* renamed from: a */
        static final /* synthetic */ int[] f3929a;

        /* renamed from: b */
        static final /* synthetic */ int[] f3930b = new int[com.duoduo.media.i.values().length];

        static {
            try {
                f3930b[com.duoduo.media.i.DOWNLOAD_FILE_NOT_FOUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3930b[com.duoduo.media.i.NO_SDCARD_PERMISSION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3930b[com.duoduo.media.i.FILE_NOT_FOUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3930b[com.duoduo.media.i.MEDIA_TYPE_NOT_SUPPORTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f3930b[com.duoduo.media.i.NETWORK_UNAVAILABLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f3930b[com.duoduo.media.i.MEDIA_PLAYER_ERROR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f3930b[com.duoduo.media.i.SDCARD_ERROR.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f3930b[com.duoduo.media.i.NOT_ENOUGH_SPACE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f3930b[com.duoduo.media.i.GET_NET_STREAM_ERROR.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            f3929a = new int[com.duoduo.media.j.values().length];
            try {
                f3929a[com.duoduo.media.j.PLAYING.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f3929a[com.duoduo.media.j.PAUSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f3929a[com.duoduo.media.j.PREPARING.ordinal()] = 3;
            } catch (NoSuchFieldError unused12) {
            }
        }

        /* renamed from: ًًًًٌٌٍَََُُُُِِِّٟٜٜٕٜٝٔٞٙٓٚٔٛٚٓٔٙٛٗٗٚٞ */
        private static String m2791(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 20121));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 22878));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 48907));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌٍٍٍََُُِِّّّْْٕٜٕٟٕٜٛٙٙٓٚٓٞٞٚٞٝٝ٘ٙٛٞٓٛٞ */
        private static int m2792(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 767625991;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    /* loaded from: classes.dex */
    class h implements Runnable {
        h() {
            RootActivity.this = r1;
        }

        /* renamed from: ٌٌٌٌَََََِِِِّْْْٟٟٕٖٖٕٕٜٕٛٓٚٝٛٙٔٙٚٓٙٙٞٓ */
        private static int m2793(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 513627187;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ٌٍٍٍَُُُِِِّْْْٖٕٕٖ٘ٗٓٝٞٛٚٝٓٔٙٞٗ٘ٗٞٓٗٔٙٔ */
        private static String m2794(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 471));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 28067));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 28256));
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
            d.e.b.g.n.h().f();
        }
    }

    /* loaded from: classes.dex */
    class i extends c.d {
        i() {
            RootActivity.this = r1;
        }

        /* renamed from: ًًٌٌٍٍٍََُِِِّّّْْْٖٜٕٟٕٕٟٜٕٕٖ٘ٚٛٗٚٓٓ٘ٗٝ */
        private static String m2795(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 61800));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 51781));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 6787));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٍٍٍََُُُِْْٟٟٖٕٖٜٜٕٖٟٙٗٝٙٝٙٗٗٓ٘ٙٙٞ٘ٛٛٓ */
        private static int m2796(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 510741181;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // d.e.a.a.c.d, d.e.a.a.c.AbstractRunnableC0197c
        public void a() {
            if (!d.e.b.a.PlayOnStartCalled && !com.duoduo.media.e.x().q()) {
                com.duoduo.media.e.x().v();
                d.e.b.a.PlayOnStartCalled = true;
            }
        }
    }

    /* loaded from: classes.dex */
    class j implements d0.f {

        /* renamed from: a */
        final /* synthetic */ Uri f3933a;

        j(Uri uri) {
            RootActivity.this = r1;
            this.f3933a = uri;
        }

        /* renamed from: ٌٌٌٍٍٍَََُُّّّّّْٖٟٕٖٕٙٞٗٙٙٙ٘ٞٚٚٙٓٛٓٗٚٛٚ */
        private static String m2797(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 23709));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 32169));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 24704));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٍٍٍََُُّّّْْٖٟٜٖٜٕٟٜٖٚٚ٘ٚٛٔ٘ٙ٘ٙٞٗٚ٘ٙٔٚ */
        private static int m2798(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1865366789);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // com.duoduo.util.d0.f
        public void a() {
        }

        /* JADX WARN: Type inference failed for: r1v6, types: [com.duoduo.dj.RootActivity, android.app.Activity] */
        @Override // com.duoduo.util.d0.f
        public void onGranted() {
            r a2;
            try {
                File file = new File(this.f3933a.getPath());
                if (file.exists() && (a2 = d.e.b.g.n.h().a(file)) != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(a2);
                    if (DDService.k()) {
                        d.e.d.u0.c.a((Activity) RootActivity.this, m2797("峮緐想ﾋ峸緄").intern(), arrayList, 0, m2797("峮緐想ﾋ峸緄").intern(), m2797("峮緐想ﾋ峸緄").intern(), m2797("峮緐想ﾋ峸緄").intern());
                    } else {
                        RootActivity.a(RootActivity.this, a2);
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* loaded from: classes.dex */
    class k implements d.e {

        /* renamed from: a */
        final /* synthetic */ com.duoduo.ui.widgets.d f3935a;

        k(com.duoduo.ui.widgets.d dVar) {
            RootActivity.this = r1;
            this.f3935a = dVar;
        }

        /* renamed from: ًٌٌََُُّّّٜٜٟٖٟٜٖٜٕٟ٘ٔٞٓٙٓ٘ٗٛٚٚٔ٘ٓٝٔٞٓٔٚ */
        private static int m2799(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1198361803);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٍََُُّّّّّْٖٕٟٜٜٕٜٛٞٛٝٓٚٔٗ٘ٛ٘ٔٓٙٝ٘٘ٝ */
        private static String m2800(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 59689));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 4740));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 12267));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // com.duoduo.ui.widgets.d.e
        public void a() {
            this.f3935a.E0();
            RootActivity.a(RootActivity.this);
            n0.a(m2800("꜓専꼖꣗礳敡䟤鱘묟蕷憻魒谗\ued88룫百要烗烫濥黌症릻").intern());
        }

        @Override // com.duoduo.ui.widgets.d.e
        public void onCancel() {
        }
    }

    /* loaded from: classes.dex */
    class l implements a0.f {
        l() {
            RootActivity.this = r1;
        }

        /* renamed from: ًًًٌٌٌٌٍٍٍُِّّْْْٟٜٜٔٗٗٛٛٛٓٛٞٓٚٝ٘٘ٚٗٗٞٓٞ */
        private static String m2801(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 42252));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 30664));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 59569));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٌٌٌٌٌٍٍََْٕٟٕٟٚٓٞٞٞٝٚٝٚٓٝٚٙٙٓٝٔ٘ٛٞٛٗٗ */
        private static int m2802(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-148421222);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* JADX WARN: Type inference failed for: r3v3, types: [android.content.Context, com.duoduo.dj.RootActivity] */
        @Override // com.duoduo.util.a0.f
        public void a(int i2) {
            f0.b(m2801("ꕙ瞸\ue8d6ﾍꕭ瞬\ue8d4ﾳꕭ瞻\ue8c5ﾬꕤ瞧\ue8c6ﾫꕥ瞥\ue8d4ﾠ").intern() + com.duoduo.util.b.VERSION_CODE, System.currentTimeMillis());
            y.a(RootActivity.this, m2801("ꕯ瞧\ue8dc\uffd1ꕿ瞠\ue8deﾊꕦ瞡\ue8d5ﾊꕣ瞬\ue8c4ﾐꔢ瞬\ue8db").intern());
        }
    }

    /* loaded from: classes.dex */
    class m implements a0.f {
        m() {
            RootActivity.this = r1;
        }

        /* renamed from: ًًٌٌٌٍَُّّّْٕٖٖٟٖٜٜٜٜٙٛ٘ٔٛ٘ٞٔ٘ٗٓٓٚ٘ٚٞٛٙٗ */
        private static int m2803(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 753032938;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٍٍٍُِِِِِّْٟٜٕٜٜٜٖٕٟ٘ٚٝٓ٘ٝٛٝٓٗٓٙٓٙٞٔٛٙ */
        private static String m2804(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 56774));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 29642));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 45469));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // com.duoduo.util.a0.f
        public void a(int i2) {
            f0.b(m2804("\udd93玺뇺ﾍ\udda7玮뇸ﾳ\udda7玹뇩ﾬ\uddae玥뇪ﾫ\uddaf玧뇸ﾠ").intern() + com.duoduo.util.b.VERSION_CODE, System.currentTimeMillis());
        }
    }

    /* loaded from: classes.dex */
    class n implements d.e {

        /* renamed from: a */
        final /* synthetic */ com.duoduo.ui.widgets.d f3939a;

        /* renamed from: b */
        final /* synthetic */ Runnable f3940b;

        n(com.duoduo.ui.widgets.d dVar, Runnable runnable) {
            RootActivity.this = r1;
            this.f3939a = dVar;
            this.f3940b = runnable;
        }

        /* renamed from: ًٌٌٌَََََُِِِّّّْْٕٟٜٜٟٟٖٗٓٗٙٙٓٔ٘ٗٛٛ٘ٗٓٙ */
        private static int m2805(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-309699260);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٍٍََََُِْٜٖٕٕٖٟٖٜٕٞٚٗٙٛٚٙٞٓٗ٘ٛٔٗٝٝٙٞٗ */
        private static String m2806(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 18525));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 15266));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 60643));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // com.duoduo.ui.widgets.d.e
        public void a() {
            this.f3939a.E0();
            Runnable runnable = this.f3940b;
            if (runnable != null) {
                runnable.run();
            }
        }

        @Override // com.duoduo.ui.widgets.d.e
        public void onCancel() {
        }
    }

    /* loaded from: classes.dex */
    class o implements Runnable {

        /* renamed from: a */
        final /* synthetic */ File f3942a;

        o(File file) {
            RootActivity.this = r1;
            this.f3942a = file;
        }

        /* renamed from: ًًٌٌٍٍٍَََُُِّْٖٕٟٖٟٟٕٛٞٔٝٗٚٞٗٛٚٙٙٔ٘ٚٝٚ٘ */
        private static String m2807(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 28409));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 47169));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 57486));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٍََِْْْْْْٕٟٜٟٕٖٜٟٔٝٚٝٗٙٛ٘ٙٚٚٝٗٞٙٛٗٝ */
        private static int m2808(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-2095140097);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [android.content.Context, com.duoduo.dj.RootActivity] */
        @Override // java.lang.Runnable
        public void run() {
            com.duoduo.util.a.a((Context) RootActivity.this, this.f3942a);
        }
    }

    /* loaded from: classes.dex */
    class p implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f3944a;

        /* renamed from: b */
        final /* synthetic */ String f3945b;

        /* renamed from: c */
        final /* synthetic */ String f3946c;

        p(String str, String str2, String str3) {
            RootActivity.this = r1;
            this.f3944a = str;
            this.f3945b = str2;
            this.f3946c = str3;
        }

        /* renamed from: ًٌٌٌٌٌٍٍٍَََُُِّْٕٖٜٟٕٟٜٜٟٙٛٛٓٓٛ٘ٞٞٙ٘ٗٝٚ */
        private static String m2809(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 29073));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 53146));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 39559));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٌٌٌٌٌٌَُُّْْْٖٖٕٕٕٞٙٚٙٞٞٓٚٞٞٚٔٔٚٔٝٛٔ٘ */
        private static int m2810(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1541259760;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [com.duoduo.dj.RootActivity, android.app.Activity] */
        /* JADX WARN: Unknown variable types count: 1 */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                r5 = this;
                com.duoduo.dj.RootActivity r0 = com.duoduo.dj.RootActivity.this
                com.duoduo.util.a r1 = new com.duoduo.util.a
                r1.<init>(r0)
                com.duoduo.dj.RootActivity.a(r0, r1)
                com.duoduo.dj.RootActivity r0 = com.duoduo.dj.RootActivity.this
                com.duoduo.util.a r0 = com.duoduo.dj.RootActivity.b(r0)
                java.lang.String r1 = r5.f3944a
                java.lang.String r2 = r5.f3945b
                java.lang.String r3 = r5.f3946c
                java.lang.String r4 = "燕쿐쎝ꛥ"
                java.lang.String r4 = m2809(r4)
                java.lang.String r4 = r4.intern()
                r0.a(r1, r2, r4, r3)
                java.lang.String r0 = "⺑陑풌炂"
                java.lang.String r0 = m2809(r0)
                java.lang.String r0 = r0.intern()
                com.duoduo.util.n0.a(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.duoduo.dj.RootActivity.p.run():void");
        }
    }

    static {
        StubApp.interface11(4939);
        while (true) {
            int i2 = 1672110008 ^ 98859;
            while (true) {
                switch (i2) {
                    case 20380024:
                        return;
                    case 1672207763:
                        i2 = 20380024;
                }
            }
        }
    }

    public RootActivity() {
        com.duoduo.util.v0.a.b(C0355.m6070(f6short, 1737823 ^ C0355.m6068((Object) m2775("ᖀ췝棱").intern()), 1758900 ^ C0355.m6068((Object) m2775("ᖺ췓棲").intern()), 1759517 ^ C0355.m6068((Object) m2775("ᖺ췢棰").intern())), C0355.m6070(f6short, 1758034 ^ C0355.m6068((Object) m2775("ᖽ췜棼").intern()), 1740618 ^ C0355.m6068((Object) m2775("ᖏ췓棌").intern()), 1742853 ^ C0355.m6068((Object) m2775("ᖊ췒棏").intern())));
        while (true) {
            int i2 = 1669373266 ^ 39638;
            while (true) {
                switch (i2) {
                    case -1301683116:
                        return;
                    case 1669334916:
                        i2 = -1301683116;
                }
            }
        }
    }

    static /* synthetic */ r a(RootActivity rootActivity, r rVar) {
        rootActivity.m = rVar;
        while (true) {
            int i2 = 1669282033 ^ 56660;
            while (true) {
                switch (i2) {
                    case -1671881356:
                        return rVar;
                    case 1669326245:
                        i2 = -1671881356;
                }
            }
        }
    }

    static /* synthetic */ com.duoduo.util.a b(RootActivity rootActivity) {
        com.duoduo.util.a aVar = rootActivity.o;
        while (true) {
            int i2 = 1670158837 ^ 81203;
            while (true) {
                switch (i2) {
                    case 39434580:
                        return aVar;
                    case 1670227142:
                        i2 = 39434580;
                }
            }
        }
    }

    static /* synthetic */ Timer c(RootActivity rootActivity) {
        Timer timer = rootActivity.f3920k;
        while (true) {
            int i2 = 1669274717 ^ 73251;
            while (true) {
                switch (i2) {
                    case -1410571898:
                        return timer;
                    case 1669202558:
                        i2 = -1410571898;
                }
            }
        }
    }

    static /* synthetic */ boolean d() {
        while (true) {
            int i2 = 1669340096 ^ 38337;
            while (true) {
                switch (i2) {
                    case -2018341771:
                        boolean z2 = v;
                        while (true) {
                            int i3 = 1669340127 ^ 60436;
                            while (true) {
                                switch (i3) {
                                    case 1669396427:
                                        i3 = 1983237153;
                                    case 1983237153:
                                        return z2;
                                }
                            }
                        }
                    case 1669369345:
                        i2 = -2018341771;
                }
            }
        }
    }

    static /* synthetic */ void e(RootActivity rootActivity) {
        rootActivity.j();
        while (true) {
            int i2 = 1670212684 ^ 57236;
            while (true) {
                switch (i2) {
                    case -1875501304:
                        return;
                    case 1670231000:
                        i2 = -1875501304;
                }
            }
        }
    }

    private void f() {
        boolean l2 = NetworkStateUtil.l();
        while (true) {
            char c2 = 27755;
            while (true) {
                int i2 = c2 ^ 29153;
                while (true) {
                    switch (i2) {
                        case -1244371910:
                            break;
                        case 1670126986:
                            if (!l2) {
                                i2 = 1772297725;
                            }
                            break;
                        case 1772297725:
                            boolean o2 = NetworkStateUtil.o();
                            while (true) {
                                char c3 = 64740;
                                while (true) {
                                    int i3 = c3 ^ 47573;
                                    while (true) {
                                        switch (i3) {
                                            case -401382323:
                                                break;
                                            case 1166916684:
                                                n0.c(k0.b(m2776(260010394)));
                                                break;
                                            case 1670137137:
                                                if (!o2) {
                                                    i3 = 1166916684;
                                                }
                                                break;
                                        }
                                    }
                                    c3 = 56728;
                                }
                            }
                            break;
                    }
                }
                c2 = 5595;
            }
        }
        while (true) {
            int i4 = 1670276606 ^ 11886;
            while (true) {
                switch (i4) {
                    case 214497858:
                        return;
                    case 1670269840:
                        i4 = 214497858;
                }
            }
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find immediate dominator for block B:40:0x01d0 in {1, 26, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 41, 43, 47, 48} preds:[]
        	at jadx.core.dex.visitors.blocks.BlockProcessor.calcImmediateDominators(BlockProcessor.java:279)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:231)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:50)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    private void g() {
        /*
            Method dump skipped, instructions count: 554
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.duoduo.dj.RootActivity.g():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find immediate dominator for block B:24:0x00a0 in {1, 14, 18, 19, 20, 21, 23, 26} preds:[]
        	at jadx.core.dex.visitors.blocks.BlockProcessor.calcImmediateDominators(BlockProcessor.java:279)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:231)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:50)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    private void h() {
        /*
            r85 = this;
            r34 = r85
            r1 = r34
            com.duoduo.media.e r0 = com.duoduo.media.e.x()
            boolean r0 = r0.p()
        L_0x000c:
            r7 = 1670213676(0x638d702c, float:5.2181475E21)
            goto L_0x0010
        L_0x0010:
            r9 = 66348(0x1032c, float:9.2973E-41)
            r7 = r7 ^ r9
        L_0x0015:
            switch(r7) {
                case -893592272: goto L_0x009a;
                case -304891343: goto L_0x00a3;
                case 1670148864: goto L_0x0019;
                default: goto L_0x0018;
            }
        L_0x0018:
            goto L_0x000c
        L_0x0019:
            goto L_0x00a9
        L_0x001b:
            r1.q()
        L_0x001e:
            r7 = 1670185125(0x638d00a5, float:5.2020747E21)
            goto L_0x0022
        L_0x0022:
            r9 = 15457(0x3c61, float:2.166E-41)
            r7 = r7 ^ r9
        L_0x0027:
            switch(r7) {
                case 749394042: goto L_0x009f;
                case 1670200516: goto L_0x002b;
                default: goto L_0x002a;
            }
        L_0x002a:
            goto L_0x001e
        L_0x002b:
            goto L_0x009b
        L_0x002c:
            com.duoduo.media.e r0 = com.duoduo.media.e.x()
            boolean r0 = r0.q()
        L_0x0034:
            r7 = 1670277567(0x638e69bf, float:5.254115E21)
            goto L_0x0038
        L_0x0038:
            r9 = 49228(0xc04c, float:6.8983E-41)
            r7 = r7 ^ r9
        L_0x003d:
            switch(r7) {
                case 1059176096: goto L_0x0099;
                case 1531841767: goto L_0x0086;
                case 1670294003: goto L_0x0041;
                default: goto L_0x0040;
            }
        L_0x0040:
            goto L_0x0034
        L_0x0041:
            goto L_0x0096
        L_0x0042:
            r1.r()
        L_0x0045:
            r7 = 1670186334(0x638d055e, float:5.2027553E21)
            goto L_0x0049
        L_0x0049:
            r9 = 63828(0xf954, float:8.9442E-41)
            r7 = r7 ^ r9
        L_0x004e:
            switch(r7) {
                case -1000108321: goto L_0x00a1;
                case 1670249482: goto L_0x0052;
                default: goto L_0x0051;
            }
        L_0x0051:
            goto L_0x0045
        L_0x0052:
            goto L_0x00a5
        L_0x0053:
        L_0x0054:
            r7 = 1531890859(0x5b4eccab, float:5.820888E16)
            goto L_0x0038
        L_0x0070:
            r7 = -893526500(0xffffffffcabdde1c, float:-6221582.0)
            goto L_0x0010
        L_0x007e:
            r7 = -304891343(0xffffffffedd3ba31, float:-8.1908036E27)
            goto L_0x0015
        L_0x0082:
            r7 = 1059176096(0x3f21bea0, float:0.63181496)
            goto L_0x003d
        L_0x0086:
            goto L_0x0045
        L_0x0096:
            if (r0 == 0) goto L_0x0054
            goto L_0x0082
        L_0x0099:
            goto L_0x0042
        L_0x009a:
            goto L_0x002c
        L_0x009b:
            r7 = 749394042(0x2caad87a, float:4.8557243E-12)
            goto L_0x0027
        L_0x009f:
            goto L_0x0045
            goto L_0x002c
        L_0x00a1:
            return
            goto L_0x0053
        L_0x00a3:
            goto L_0x001b
        L_0x00a5:
            r7 = -1000108321(0xffffffffc4638edf, float:-910.23236)
            goto L_0x004e
        L_0x00a9:
            if (r0 == 0) goto L_0x0070
            goto L_0x007e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.duoduo.dj.RootActivity.h():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:50:0x02a9
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:90)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    private void i() {
        /*
            Method dump skipped, instructions count: 828
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.duoduo.dj.RootActivity.i():void");
    }

    /*  JADX ERROR: Failed to set jump: 0x01d1 -> 0x01c6
        java.lang.NullPointerException
        */
    private void j() {
        /*
            Method dump skipped, instructions count: 537
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.duoduo.dj.RootActivity.j():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find immediate dominator for block B:20:0x0073 in {1, 15, 21, 22, 24, 26, 28, 29} preds:[]
        	at jadx.core.dex.visitors.blocks.BlockProcessor.calcImmediateDominators(BlockProcessor.java:279)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:231)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:50)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    private void k() {
        /*
            r88 = this;
            r37 = r88
            r4 = r37
            d.e.b.g.q r0 = d.e.b.g.q.k()
            com.duoduo.data.model.v r0 = r0.f8059c
        L_0x000a:
            r10 = 1670215474(0x638d7732, float:5.2191597E21)
            goto L_0x000e
        L_0x000e:
            r12 = 58119(0xe307, float:8.1442E-41)
            r10 = r10 ^ r12
        L_0x0013:
            switch(r10) {
                case -1913634340: goto L_0x008f;
                case -269884835: goto L_0x0087;
                case 1670222901: goto L_0x0017;
                default: goto L_0x0016;
            }
        L_0x0016:
            goto L_0x000a
        L_0x0017:
            goto L_0x008c
        L_0x0018:
            d.e.b.g.q r0 = d.e.b.g.q.k()
            com.duoduo.data.model.v r0 = r0.f8059c
            java.lang.String r0 = r0.F
            boolean r0 = com.duoduo.util.k0.e(r0)
        L_0x0024:
            r10 = 1670215505(0x638d7751, float:5.219177E21)
            goto L_0x0028
        L_0x0028:
            r12 = 66599(0x10427, float:9.3325E-41)
            r10 = r10 ^ r12
        L_0x002d:
            switch(r10) {
                case 1536819387: goto L_0x007c;
                case 1670148982: goto L_0x0031;
                case 1947748988: goto L_0x0086;
                default: goto L_0x0030;
            }
        L_0x0030:
            goto L_0x0024
        L_0x0031:
            goto L_0x0083
        L_0x0032:
            d.e.d.a1.d r0 = d.e.d.a1.d.getInstance()     // Catch: Exception -> 0x0055
            d.e.d.a1.f r1 = new d.e.d.a1.f     // Catch: Exception -> 0x0055
            r1.<init>()     // Catch: Exception -> 0x0055
            d.e.b.g.q r2 = d.e.b.g.q.k()     // Catch: Exception -> 0x0055
            com.duoduo.data.model.v r2 = r2.f8059c     // Catch: Exception -> 0x0055
            java.lang.String r2 = r2.F     // Catch: Exception -> 0x0055
            r3 = 0
            r0.initWebSDK(r1, r2, r3)     // Catch: Exception -> 0x0055
        L_0x0047:
            r10 = 1670215536(0x638d7770, float:5.2191946E21)
            goto L_0x004b
        L_0x004b:
            r12 = 37890(0x9402, float:5.3095E-41)
            r10 = r10 ^ r12
        L_0x0050:
            switch(r10) {
                case 1604802503: goto L_0x007d;
                case 1670243186: goto L_0x0054;
                default: goto L_0x0053;
            }
        L_0x0053:
            goto L_0x0047
        L_0x0054:
            goto L_0x007f
        L_0x0055:
            r0 = move-exception
            r0.printStackTrace()
        L_0x0059:
            r10 = 1670215567(0x638d778f, float:5.219212E21)
            goto L_0x005d
        L_0x005d:
            r12 = 86745(0x152d9, float:1.21556E-40)
            r10 = r10 ^ r12
        L_0x0062:
            switch(r10) {
                case 1311479967: goto L_0x0072;
                case 1670128982: goto L_0x0066;
                default: goto L_0x0065;
            }
        L_0x0065:
            goto L_0x0059
        L_0x0066:
            goto L_0x0074
        L_0x0067:
        L_0x0072:
            return
            goto L_0x0067
        L_0x0074:
            r10 = 1311479967(0x4e2b989f, float:7.1972653E8)
            goto L_0x0062
        L_0x0078:
            r10 = -269942438(0xffffffffefe9015a, float:-1.4422328E29)
            goto L_0x000e
        L_0x007c:
            goto L_0x0032
        L_0x007d:
            goto L_0x0059
            goto L_0x0055
        L_0x007f:
            r10 = 1604802503(0x5fa757c7, float:2.411665E19)
            goto L_0x0050
        L_0x0083:
            if (r0 != 0) goto L_0x009e
            goto L_0x00ac
        L_0x0086:
            goto L_0x0059
        L_0x0087:
            goto L_0x0059
        L_0x0088:
            r10 = -1913634340(0xffffffff8df041dc, float:-1.4806997E-30)
            goto L_0x0013
        L_0x008c:
            if (r0 == 0) goto L_0x0078
            goto L_0x0088
        L_0x008f:
            goto L_0x0018
        L_0x009e:
            r10 = 1947815515(0x74194e5b, float:4.8584635E31)
            goto L_0x0028
        L_0x00ac:
            r10 = 1536819387(0x5b9a00bb, float:8.6695899E16)
            goto L_0x002d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.duoduo.dj.RootActivity.k():void");
    }

    /*  JADX ERROR: Failed to set jump: 0x00c2 -> 0x0078
        java.lang.NullPointerException
        */
    private void l() {
        /*
            r86 = this;
            r35 = r86
            r2 = r35
            android.content.Intent r0 = r2.f3919j
        L_0x0006:
            r8 = 1670215598(0x638d77ae, float:5.2192295E21)
            goto L_0x000a
        L_0x000a:
            r10 = 52263(0xcc27, float:7.3236E-41)
            r8 = r8 ^ r10
        L_0x000f:
            switch(r8) {
                case 428851809: goto L_0x0102;
                case 604322978: goto L_0x00c9;
                case 1670232969: goto L_0x0013;
                default: goto L_0x0012;
            }
        L_0x0012:
            goto L_0x0006
        L_0x0013:
            goto L_0x0104
        L_0x0015:
            r8 = 1670187047(0x638d0827, float:5.2031567E21)
            goto L_0x0019
        L_0x0019:
            r10 = 36779(0x8fab, float:5.1538E-41)
            r8 = r8 ^ r10
        L_0x001e:
            switch(r8) {
                case 485753775: goto L_0x00be;
                case 1670219660: goto L_0x0022;
                default: goto L_0x0021;
            }
        L_0x0021:
            goto L_0x0015
        L_0x0022:
            goto L_0x00ab
        L_0x0024:
            android.net.Uri r0 = r0.getData()
        L_0x0028:
            r8 = 1670279489(0x638e7141, float:5.255197E21)
            goto L_0x002c
        L_0x002c:
            r10 = 72118(0x119b6, float:1.01059E-40)
            r8 = r8 ^ r10
        L_0x0031:
            switch(r8) {
                case -1265121630: goto L_0x0091;
                case 1670342903: goto L_0x0035;
                case 1792855459: goto L_0x0090;
                default: goto L_0x0034;
            }
        L_0x0034:
            goto L_0x0028
        L_0x0035:
            goto L_0x0086
        L_0x0036:
            r8 = 1670188256(0x638d0ce0, float:5.2038373E21)
            goto L_0x003a
        L_0x003a:
            r10 = 2790(0xae6, float:3.91E-42)
            r8 = r8 ^ r10
        L_0x003f:
            switch(r8) {
                case -1263725166: goto L_0x008e;
                case 1670186502: goto L_0x0043;
                default: goto L_0x0042;
            }
        L_0x0042:
            goto L_0x0036
        L_0x0043:
            goto L_0x00ea
        L_0x0045:
            java.lang.String r1 = r0.getPath()
        L_0x0049:
            r8 = 1670188628(0x638d0e54, float:5.204047E21)
            goto L_0x004d
        L_0x004d:
            r10 = 75361(0x12661, float:1.05603E-40)
            r8 = r8 ^ r10
        L_0x0052:
            switch(r8) {
                case -1745587130: goto L_0x00c8;
                case 1670129717: goto L_0x0056;
                case 2110333383: goto L_0x00aa;
                default: goto L_0x0055;
            }
        L_0x0055:
            goto L_0x0049
        L_0x0056:
            goto L_0x00b0
        L_0x0057:
            com.duoduo.dj.RootActivity$j r1 = new com.duoduo.dj.RootActivity$j
            r1.<init>(r0)
            r0 = 260010602(0xf7f726a, float:1.2594506E-29)
            int r0 = m2776(r0)
            java.lang.String r0 = com.duoduo.util.k0.b(r0)
            com.duoduo.util.d0.a(r2, r1, r0)
        L_0x006a:
            r8 = 1670216404(0x638d7ad4, float:5.219683E21)
            goto L_0x006e
        L_0x006e:
            r10 = 33783(0x83f7, float:4.734E-41)
            r8 = r8 ^ r10
        L_0x0073:
            switch(r8) {
                case 198416299: goto L_0x00c1;
                case 1670248739: goto L_0x0077;
                default: goto L_0x0076;
            }
        L_0x0076:
            goto L_0x006a
        L_0x0077:
            goto L_0x00ef
        L_0x0086:
            if (r0 != 0) goto L_0x00cb
            goto L_0x00c3
        L_0x0089:
            r8 = 604369029(0x2405f085, float:2.9043506E-17)
            goto L_0x000a
        L_0x008e:
            return
            goto L_0x0045
        L_0x0090:
            goto L_0x0036
        L_0x0091:
            goto L_0x0045
        L_0x00aa:
            goto L_0x006a
        L_0x00ab:
            r8 = 485753775(0x1cf403af, float:1.6147518E-21)
            goto L_0x001e
        L_0x00b0:
            if (r1 == 0) goto L_0x00d0
            goto L_0x00da
        L_0x00be:
            return
            goto L_0x0024
        L_0x00c1:
            return
            goto L_0x0078
        L_0x00c3:
            r8 = 1792855459(0x6adccda3, float:1.3346739E26)
            goto L_0x0031
        L_0x00c8:
            goto L_0x0057
        L_0x00c9:
            goto L_0x0024
        L_0x00cb:
            r8 = -1265180908(0xffffffffb496df14, float:-2.8101988E-7)
            goto L_0x002c
        L_0x00d0:
            r8 = 2110261158(0x7dc807a6, float:3.3235664E37)
            goto L_0x004d
        L_0x00d5:
            r8 = 428851809(0x198fc261, float:1.4864362E-23)
            goto L_0x000f
        L_0x00da:
            r8 = -1745587130(0xffffffff97f47446, float:-1.5797482E-24)
            goto L_0x0052
        L_0x00ea:
            r8 = -1263725166(0xffffffffb4ad1592, float:-3.2239456E-7)
            goto L_0x003f
        L_0x00ef:
            r8 = 198416299(0xbd397ab, float:8.150245E-32)
            goto L_0x0073
        L_0x0102:
            goto L_0x0015
        L_0x0104:
            if (r0 != 0) goto L_0x0089
            goto L_0x00d5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.duoduo.dj.RootActivity.l():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void m() {
        f();
        com.duoduo.util.h.a((Activity) this);
        q.n();
        q.k().a();
        while (true) {
            int i2 = 1670216435 ^ 93428;
            while (true) {
                switch (i2) {
                    case -94931415:
                        return;
                    case 1670125063:
                        i2 = -94931415;
                }
            }
        }
    }

    /*  JADX ERROR: Failed to set jump: 0x0427 -> 0x03e8
        java.lang.NullPointerException
        */
    private void n() {
        /*
            Method dump skipped, instructions count: 1067
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.duoduo.dj.RootActivity.n():void");
    }

    private void o() {
        StringBuilder sb = new StringBuilder();
        sb.append(C0355.m6070(f6short, 1739192 ^ C0355.m6068((Object) m2775("ᖁ췭棊").intern()), 1759433 ^ C0355.m6068((Object) m2775("ᖺ췢棰").intern()), 1751427 ^ C0355.m6068((Object) m2775("ᖴ췚棉").intern())));
        while (true) {
            int i2 = 1670216559 ^ 39260;
            while (true) {
                switch (i2) {
                    case 173583316:
                        sb.append(com.duoduo.util.b.VERSION_NAME);
                        String sb2 = sb.toString();
                        int i3 = (f0.a(sb2, 0L) > 0L ? 1 : (f0.a(sb2, 0L) == 0L ? 0 : -1));
                        while (true) {
                            char c2 = 3048;
                            while (true) {
                                int i4 = c2 ^ 61762;
                                while (true) {
                                    switch (i4) {
                                        case 1670249130:
                                            if (i3 == 0) {
                                                i4 = 2041120134;
                                            }
                                            break;
                                        case 1798140353:
                                            break;
                                        case 2041120134:
                                            f0.b(sb2, System.currentTimeMillis());
                                            break;
                                    }
                                }
                                c2 = 32899;
                            }
                        }
                        boolean n2 = d.e.b.a.n();
                        while (true) {
                            char c3 = 29954;
                            while (true) {
                                int i5 = c3 ^ 58800;
                                while (true) {
                                    switch (i5) {
                                        case -914406683:
                                            break;
                                        case -284244826:
                                            p0.c();
                                            f0.b(C0355.m6070(f6short, 1737803 ^ C0355.m6068((Object) m2775("ᖁ췒棆").intern()), 1748636 ^ C0355.m6068((Object) m2775("ᖷ췥棆").intern()), 1740862 ^ C0355.m6068((Object) m2775("ᖊ췞棏").intern())), true);
                                            break;
                                        case 1670287538:
                                            if (n2) {
                                                i5 = -284244826;
                                            }
                                            break;
                                    }
                                }
                                c3 = 42837;
                            }
                        }
                        String str = C0355.m6070(f6short, 1747566 ^ C0355.m6068((Object) m2775("ᖶ췓棌").intern()), 1741907 ^ C0355.m6068((Object) m2775("ᖌ췥棵").intern()), 1748149 ^ C0355.m6068((Object) m2775("ᖉ췧棆").intern()));
                        long a2 = f0.a(str, 0L);
                        long currentTimeMillis = System.currentTimeMillis() / t.T_MS_DAY;
                        int i6 = (currentTimeMillis > a2 ? 1 : (currentTimeMillis == a2 ? 0 : -1));
                        while (true) {
                            char c4 = 4257;
                            while (true) {
                                int i7 = c4 ^ 50817;
                                while (true) {
                                    switch (i7) {
                                        case -1071451467:
                                            o0.a(d.e.b.g.n.h().f8027e, d.e.b.g.n.h().f8028f);
                                            f0.b(str, currentTimeMillis);
                                            break;
                                        case -990597774:
                                            break;
                                        case 1670239776:
                                            if (i6 != 0) {
                                                i7 = -1071451467;
                                            }
                                            break;
                                    }
                                }
                                c4 = 27635;
                            }
                        }
                        String str2 = C0355.m6070(f6short, 1756051 ^ C0355.m6068((Object) m2775("ᖾ췞棊").intern()), 1748517 ^ C0355.m6068((Object) m2775("ᖷ췙棼").intern()), 1743434 ^ C0355.m6068((Object) m2775("ᖍ췤棇").intern()));
                        int i8 = (f0.a(str2, 0L) > 0L ? 1 : (f0.a(str2, 0L) == 0L ? 0 : -1));
                        while (true) {
                            char c5 = 4629;
                            while (true) {
                                int i9 = c5 ^ 20622;
                                while (true) {
                                    switch (i9) {
                                        case -1833918615:
                                            break;
                                        case 472240038:
                                            f0.b(str2, currentTimeMillis);
                                            break;
                                        case 1670202011:
                                            if (i8 == 0) {
                                                i9 = 472240038;
                                            }
                                            break;
                                    }
                                }
                                c5 = 53223;
                            }
                        }
                        while (true) {
                            int i10 = 1670217365 ^ 47423;
                            while (true) {
                                switch (i10) {
                                    case -646066398:
                                        return;
                                    case 1670236074:
                                        i10 = -646066398;
                                }
                            }
                        }
                        break;
                    case 1670242867:
                        i2 = 173583316;
                }
            }
        }
    }

    private void p() {
        d.e.d.o.q(this);
        while (true) {
            int i2 = 1670217396 ^ 77308;
            while (true) {
                switch (i2) {
                    case -939437726:
                        return;
                    case 1670140744:
                        i2 = -939437726;
                }
            }
        }
    }

    private void q() {
        com.duoduo.util.v0.a.c(C0355.m6070(f6short, 1751408 ^ C0355.m6068((Object) m2775("ᖳ췒棰").intern()), 1758047 ^ C0355.m6068((Object) m2775("ᖽ췜棱").intern()), 1749869 ^ C0355.m6068((Object) m2775("ᖲ췮棸").intern())), C0355.m6070(f6short, 1754605 ^ C0355.m6068((Object) m2775("ᖱ췓棆").intern()), 1755073 ^ C0355.m6068((Object) m2775("ᖾ췒棲").intern()), 1760157 ^ C0355.m6068((Object) m2775("ᖺ췡棱").intern())));
        this.f3913d.clearAnimation();
        while (true) {
            int i2 = 1670217427 ^ 73484;
            while (true) {
                switch (i2) {
                    case -1232954349:
                        return;
                    case 1670144479:
                        i2 = -1232954349;
                }
            }
        }
    }

    /*  JADX ERROR: Failed to set jump: 0x0233 -> 0x0196
        java.lang.NullPointerException
        */
    private void r() {
        /*
            Method dump skipped, instructions count: 635
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.duoduo.dj.RootActivity.r():void");
    }

    /*  JADX ERROR: Failed to set jump: 0x0131 -> 0x010e
        java.lang.NullPointerException
        */
    private void s() {
        /*
            Method dump skipped, instructions count: 417
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.duoduo.dj.RootActivity.s():void");
    }

    /* renamed from: ًًٌٌٍٍٍٍٍَُُُِِّّْْْٟٜٕٕٟٜٗٚٚٛٓٔٝٞٝٗ٘ٚٝٛ */
    private static String m2775(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 4950));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 51973));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 28176));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٌٌٌٌٍٍٍَََِّّْٕٕٕٕٖٔٗٛٝٞٝٝٚٚٓٓٓٙٔٔٚٛ */
    private static int m2776(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 145125232;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /*  JADX ERROR: Failed to set jump: 0x0230 -> 0x014e
        java.lang.NullPointerException
        */
    protected void onActivityResult(int r87, int r88, android.content.Intent r89) {
        /*
            Method dump skipped, instructions count: 609
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.duoduo.dj.RootActivity.onActivityResult(int, int, android.content.Intent):void");
    }

    /*  JADX ERROR: Failed to set jump: 0x012f -> 0x00e0
        java.lang.NullPointerException
        */
    @Override // android.view.View.OnClickListener
    public void onClick(android.view.View r86) {
        /*
            Method dump skipped, instructions count: 475
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.duoduo.dj.RootActivity.onClick(android.view.View):void");
    }

    protected native void onCreate(Bundle bundle);

    /* JADX WARN: Multi-variable type inference failed */
    protected void onDestroy() {
        com.duoduo.util.v0.a.b(C0355.m6070(f6short, 1754203 ^ C0355.m6068((Object) m2775("ᖰ췒棷").intern()), 1738725 ^ C0355.m6068((Object) m2775("ᖁ췓棸").intern()), 1750537 ^ C0355.m6068((Object) m2775("ᖳ췠棵").intern())), C0355.m6070(f6short, 1750821 ^ C0355.m6068((Object) m2775("ᖴ췢棱").intern()), 1743950 ^ C0355.m6068((Object) m2775("ᖊ췡棴").intern()), 1739335 ^ C0355.m6068((Object) m2775("ᖁ췤棰").intern())));
        Timer timer = this.f3920k;
        while (true) {
            char c2 = 50634;
            while (true) {
                int i2 = c2 ^ 27221;
                while (true) {
                    switch (i2) {
                        case -1504617541:
                            timer.cancel();
                            this.f3920k = null;
                            break;
                        case -931603336:
                            break;
                        case 1642770335:
                            if (timer != null) {
                                i2 = -1504617541;
                            }
                            break;
                    }
                }
                c2 = 46637;
            }
        }
        boolean f2 = d.e.b.g.p.f();
        while (true) {
            char c3 = 50665;
            while (true) {
                int i3 = c3 ^ 4311;
                while (true) {
                    switch (i3) {
                        case 1286083577:
                            break;
                        case 1642845502:
                            if (f2) {
                                i3 = 1945797496;
                            }
                            break;
                        case 1945797496:
                            d.e.b.g.p.d().b((Context) this);
                            break;
                    }
                }
                c3 = 814;
            }
        }
        com.duoduo.util.a aVar = this.o;
        while (true) {
            char c4 = 50696;
            while (true) {
                int i4 = c4 ^ 14267;
                while (true) {
                    switch (i4) {
                        case -791058540:
                            break;
                        case 1101382347:
                            aVar.b();
                            break;
                        case 1642787251:
                            if (aVar != null) {
                                i4 = 1101382347;
                            }
                            break;
                    }
                }
                c4 = 20527;
            }
        }
        d.e.b.a.ActivityHasStart = false;
        UMShareAPI.get(this).release();
        RootActivity.super.onDestroy();
        while (true) {
            int i5 = 1642776103 ^ 63838;
            while (true) {
                switch (i5) {
                    case -1583605049:
                        return;
                    case 1642741625:
                        i5 = -1583605049;
                }
            }
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find immediate dominator for block B:35:0x0151 in {1, 13, 25, 29, 30, 31, 33, 34, 38, 39, 40, 41, 43, 44, 45, 47} preds:[]
        	at jadx.core.dex.visitors.blocks.BlockProcessor.calcImmediateDominators(BlockProcessor.java:279)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:231)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:50)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    @i.b.a.j(threadMode = i.b.a.o.MAIN)
    public void onEventPermissionsAcquired(d.e.b.f.o r87) {
        /*
            Method dump skipped, instructions count: 452
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.duoduo.dj.RootActivity.onEventPermissionsAcquired(d.e.b.f.o):void");
    }

    /*  JADX ERROR: Failed to set jump: 0x032d -> 0x0228
        java.lang.NullPointerException
        */
    @i.b.a.j(threadMode = i.b.a.o.MAIN)
    public void onEventPlayError(d.e.b.f.b0.b r89) {
        /*
            Method dump skipped, instructions count: 980
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.duoduo.dj.RootActivity.onEventPlayError(d.e.b.f.b0.b):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:36:0x009d
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:90)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:73)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    @i.b.a.j(threadMode = i.b.a.o.MAIN)
    public void onEventPlayStateChanged(d.e.b.f.b0.f r86) {
        /*
            Method dump skipped, instructions count: 331
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.duoduo.dj.RootActivity.onEventPlayStateChanged(d.e.b.f.b0.f):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find immediate dominator for block B:15:0x0166 in {1, 13, 14, 16, 17, 19, 20} preds:[]
        	at jadx.core.dex.visitors.blocks.BlockProcessor.calcImmediateDominators(BlockProcessor.java:279)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:231)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:50)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    @i.b.a.j(threadMode = i.b.a.o.MAIN)
    public void onEventServiceConnected(d.e.b.f.s r92) {
        /*
            Method dump skipped, instructions count: 401
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.duoduo.dj.RootActivity.onEventServiceConnected(d.e.b.f.s):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:36:0x015e
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:90)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:73)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    public final boolean onKeyDown(int r92, android.view.KeyEvent r93) {
        /*
            Method dump skipped, instructions count: 491
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.duoduo.dj.RootActivity.onKeyDown(int, android.view.KeyEvent):boolean");
    }

    public void onLowMemory() {
        com.duoduo.util.v0.a.b(C0355.m6070(f6short, 1753489 ^ C0355.m6068((Object) m2775("ᖱ췧棲").intern()), 1746438 ^ C0355.m6068((Object) m2775("ᖉ췒棲").intern()), 1744801 ^ C0355.m6068((Object) m2775("ᖍ췓棉").intern())), C0355.m6070(f6short, 1754340 ^ C0355.m6068((Object) m2775("ᖰ췡棴").intern()), 1746970 ^ C0355.m6068((Object) m2775("ᖉ췭棊").intern()), 1744264 ^ C0355.m6068((Object) m2775("ᖍ췧棷").intern())));
        RootActivity.super.onLowMemory();
        while (true) {
            int i2 = 1641894804 ^ 19679;
            while (true) {
                switch (i2) {
                    case -701918969:
                        return;
                    case 1641881419:
                        i2 = -701918969;
                }
            }
        }
    }

    protected void onNewIntent(Intent intent) {
        RootActivity.super.onNewIntent(intent);
        this.f3919j = intent;
        while (true) {
            int i2 = 1641894835 ^ 33718;
            while (true) {
                switch (i2) {
                    case -995334161:
                        return;
                    case 1641926661:
                        i2 = -995334161;
                }
            }
        }
    }

    /*  JADX ERROR: Failed to set jump: 0x00ad -> 0x00a2
        java.lang.NullPointerException
        */
    protected void onPause() {
        /*
            r86 = this;
            r35 = r86
            r2 = r35
            com.duoduo.dj.RootActivity.super.onPause()
            short[] r67 = com.duoduo.dj.RootActivity.f6short
            r70 = 1744168(0x1a9d28, float:2.4441E-39)
            java.lang.String r66 = "ᖍ췚棇"
            java.lang.String r66 = m2775(r66)
            java.lang.String r66 = r66.intern()
            int r66 = C0355.m6068(r66)
            r70 = r70 ^ r66
            r68 = 1748243(0x1aad13, float:2.44981E-39)
            java.lang.String r66 = "ᖉ췭棷"
            java.lang.String r66 = m2775(r66)
            java.lang.String r66 = r66.intern()
            int r66 = C0355.m6068(r66)
            r68 = r68 ^ r66
            r69 = 1743123(0x1a9913, float:2.442636E-39)
            java.lang.String r66 = "ᖍ췭棼"
            java.lang.String r66 = m2775(r66)
            java.lang.String r66 = r66.intern()
            int r66 = C0355.m6068(r66)
            r69 = r69 ^ r66
            java.lang.String r67 = C0355.m6070(r67, r68, r69, r70)
            r0 = r67
            short[] r44 = com.duoduo.dj.RootActivity.f6short
            r47 = 1754544(0x1ac5b0, float:2.45864E-39)
            java.lang.String r43 = "ᖰ췣棇"
            java.lang.String r43 = m2775(r43)
            java.lang.String r43 = r43.intern()
            int r43 = C0355.m6068(r43)
            r47 = r47 ^ r43
            r45 = 1748371(0x1aad93, float:2.44999E-39)
            java.lang.String r43 = "ᖉ췩棇"
            java.lang.String r43 = m2775(r43)
            java.lang.String r43 = r43.intern()
            int r43 = C0355.m6068(r43)
            r45 = r45 ^ r43
            r46 = 1753550(0x1ac1ce, float:2.457247E-39)
            java.lang.String r43 = "ᖰ췡棌"
            java.lang.String r43 = m2775(r43)
            java.lang.String r43 = r43.intern()
            int r43 = C0355.m6068(r43)
            r46 = r46 ^ r43
            java.lang.String r44 = C0355.m6070(r44, r45, r46, r47)
            r1 = r44
            com.duoduo.util.v0.a.b(r0, r1)
            android.widget.ImageView r0 = r2.f3913d
            r0.clearAnimation()
            com.duoduo.util.o0.a(r2)
        L_0x0094:
            r8 = 1641894866(0x61dd53d2, float:5.103463E20)
            goto L_0x0098
        L_0x0098:
            r10 = 44485(0xadc5, float:6.2337E-41)
            r8 = r8 ^ r10
        L_0x009d:
            switch(r8) {
                case 153437508: goto L_0x00ac;
                case 1641938455: goto L_0x00a1;
                default: goto L_0x00a0;
            }
        L_0x00a0:
            goto L_0x0094
        L_0x00a1:
            goto L_0x00ae
        L_0x00ac:
            return
            goto L_0x00a2
        L_0x00ae:
            r8 = 153437508(0x9254544, float:1.9893721E-33)
            goto L_0x009d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.duoduo.dj.RootActivity.onPause():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean onPrepareOptionsMenu(Menu menu) {
        boolean onPrepareOptionsMenu = RootActivity.super.onPrepareOptionsMenu(menu);
        while (true) {
            int i2 = 1641894897 ^ 35908;
            while (true) {
                switch (i2) {
                    case -139959482:
                        return onPrepareOptionsMenu;
                    case 1641930677:
                        i2 = -139959482;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onRestart() {
        RootActivity.super.onRestart();
        com.duoduo.util.v0.a.b(C0355.m6070(f6short, 1739479 ^ C0355.m6068((Object) m2775("ᖏ췞棰").intern()), 1752698 ^ C0355.m6068((Object) m2775("ᖳ췢棈").intern()), 1746039 ^ C0355.m6068((Object) m2775("ᖉ췞棷").intern())), C0355.m6070(f6short, 1747965 ^ C0355.m6068((Object) m2775("ᖷ췤棸").intern()), 1742696 ^ C0355.m6068((Object) m2775("ᖍ췞棊").intern()), 1745475 ^ C0355.m6068((Object) m2775("ᖶ췚棉").intern())));
        while (true) {
            int i2 = 1641894928 ^ 50278;
            while (true) {
                switch (i2) {
                    case -433376795:
                        return;
                    case 1641910390:
                        i2 = -433376795;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onResume() {
        RootActivity.super.onResume();
        com.duoduo.util.v0.a.b(C0355.m6070(f6short, 1760288 ^ C0355.m6068((Object) m2775("ᖺ췩棷").intern()), 1748489 ^ C0355.m6068((Object) m2775("ᖷ췞棏").intern()), 1755473 ^ C0355.m6068((Object) m2775("ᖱ췥棇").intern())), C0355.m6070(f6short, 1754302 ^ C0355.m6068((Object) m2775("ᖰ췡棻").intern()), 1749315 ^ C0355.m6068((Object) m2775("ᖴ췒棷").intern()), 1754441 ^ C0355.m6068((Object) m2775("ᖰ췤棊").intern())));
        u = false;
        o0.b((Activity) this);
        h();
        while (true) {
            int i2 = 1641866377 ^ 22436;
            while (true) {
                switch (i2) {
                    case -965548188:
                        return;
                    case 1641853741:
                        i2 = -965548188;
                }
            }
        }
    }

    protected void onSaveInstanceState(Bundle bundle) {
        while (true) {
            int i2 = (-543519839) ^ 92718;
            while (true) {
                switch (i2) {
                    case -543432305:
                        i2 = 1236114771;
                    case 1236114771:
                        return;
                }
            }
        }
    }

    /*  JADX ERROR: Failed to set jump: 0x00f7 -> 0x00ce
        java.lang.NullPointerException
        */
    protected void onStart() {
        /*
            r88 = this;
            r37 = r88
            r4 = r37
            com.duoduo.dj.RootActivity.super.onStart()
            short[] r58 = com.duoduo.dj.RootActivity.f6short
            short[] r48 = com.duoduo.dj.RootActivity.f6short
            r51 = 1757703(0x1ad207, float:2.463067E-39)
            java.lang.String r47 = "ᖽ췙棱"
            java.lang.String r47 = m2775(r47)
            java.lang.String r47 = r47.intern()
            int r47 = C0355.m6068(r47)
            r51 = r51 ^ r47
            r49 = 1755034(0x1ac79a, float:2.459326E-39)
            java.lang.String r47 = "ᖰ췣棏"
            java.lang.String r47 = m2775(r47)
            java.lang.String r47 = r47.intern()
            int r47 = C0355.m6068(r47)
            r49 = r49 ^ r47
            r50 = 1746468(0x1aa624, float:2.447323E-39)
            java.lang.String r47 = "ᖉ췝棱"
            java.lang.String r47 = m2775(r47)
            java.lang.String r47 = r47.intern()
            int r47 = C0355.m6068(r47)
            r50 = r50 ^ r47
            java.lang.String r48 = C0355.m6070(r48, r49, r50, r51)
            r0 = r48
            short[] r67 = com.duoduo.dj.RootActivity.f6short
            r70 = 1744080(0x1a9cd0, float:2.443977E-39)
            java.lang.String r66 = "ᖍ췣棴"
            java.lang.String r66 = m2775(r66)
            java.lang.String r66 = r66.intern()
            int r66 = C0355.m6068(r66)
            r70 = r70 ^ r66
            r68 = 1751114(0x1ab84a, float:2.453833E-39)
            java.lang.String r66 = "ᖳ췧棈"
            java.lang.String r66 = m2775(r66)
            java.lang.String r66 = r66.intern()
            int r66 = C0355.m6068(r66)
            r68 = r68 ^ r66
            r69 = 1743810(0x1a9bc2, float:2.443598E-39)
            java.lang.String r66 = "ᖊ췥棆"
            java.lang.String r66 = m2775(r66)
            java.lang.String r66 = r66.intern()
            int r66 = C0355.m6068(r66)
            r69 = r69 ^ r66
            java.lang.String r67 = C0355.m6070(r67, r68, r69, r70)
            r1 = r67
            com.duoduo.util.v0.a.b(r0, r1)
            i.b.a.c r0 = i.b.a.c.e()
            r0.e(r4)
            r0 = 1
            com.duoduo.dj.RootActivity.v = r0
            java.util.Timer r0 = r4.f3920k
        L_0x009a:
            r10 = -543611072(0xffffffffdf992740, float:-2.207172E19)
            goto L_0x009e
        L_0x009e:
            r12 = 71405(0x116ed, float:1.0006E-40)
            r10 = r10 ^ r12
        L_0x00a3:
            switch(r10) {
                case -1441371084: goto L_0x00dc;
                case -992284297: goto L_0x00f8;
                case -543673939: goto L_0x00a7;
                default: goto L_0x00a6;
            }
        L_0x00a6:
            goto L_0x009a
        L_0x00a7:
            goto L_0x00dd
        L_0x00a8:
            r0.cancel()
        L_0x00ab:
            long r0 = java.lang.System.currentTimeMillis()
            r2 = 2
            long r0 = r0 * r2
            r4.f3918i = r0
            r4.l()
            android.content.Intent r0 = r4.f3919j
            r4.a(r0)
            r0 = 0
            r4.f3919j = r0
        L_0x00c0:
            r10 = -543610700(0xffffffffdf9928b4, float:-2.2072538E19)
            goto L_0x00c4
        L_0x00c4:
            r12 = 9480(0x2508, float:1.3284E-41)
            r10 = r10 ^ r12
        L_0x00c9:
            switch(r10) {
                case -543617604: goto L_0x00cd;
                case 91803143: goto L_0x00f6;
                default: goto L_0x00cc;
            }
        L_0x00cc:
            goto L_0x00c0
        L_0x00cd:
            goto L_0x00e4
        L_0x00d8:
            r10 = -1441301799(0xffffffffaa177ad9, float:-1.3454115E-13)
            goto L_0x009e
        L_0x00dc:
            goto L_0x00ab
        L_0x00dd:
            if (r0 == 0) goto L_0x00d8
            goto L_0x00e0
        L_0x00e0:
            r10 = -992284297(0xffffffffc4daf177, float:-1751.5458)
            goto L_0x00a3
        L_0x00e4:
            r10 = 91803143(0x578ce07, float:1.1698745E-35)
            goto L_0x00c9
        L_0x00f6:
            return
            goto L_0x00ce
        L_0x00f8:
            goto L_0x00a8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.duoduo.dj.RootActivity.onStart():void");
    }

    /*  JADX ERROR: Failed to set jump: 0x00b3 -> 0x00a4
        java.lang.NullPointerException
        */
    protected void onStop() {
        /*
            r86 = this;
            r35 = r86
            r2 = r35
            com.duoduo.dj.RootActivity.super.onStop()
            short[] r52 = com.duoduo.dj.RootActivity.f6short
            r55 = 1757108(0x1acfb4, float:2.462233E-39)
            java.lang.String r51 = "ᖾ췜棋"
            java.lang.String r51 = m2775(r51)
            java.lang.String r51 = r51.intern()
            int r51 = C0355.m6068(r51)
            r55 = r55 ^ r51
            r53 = 1744656(0x1a9f10, float:2.444784E-39)
            java.lang.String r51 = "ᖊ췓棻"
            java.lang.String r51 = m2775(r51)
            java.lang.String r51 = r51.intern()
            int r51 = C0355.m6068(r51)
            r53 = r53 ^ r51
            r54 = 1752295(0x1abce7, float:2.455488E-39)
            java.lang.String r51 = "ᖳ췟棰"
            java.lang.String r51 = m2775(r51)
            java.lang.String r51 = r51.intern()
            int r51 = C0355.m6068(r51)
            r54 = r54 ^ r51
            java.lang.String r52 = C0355.m6070(r52, r53, r54, r55)
            r0 = r52
            short[] r50 = com.duoduo.dj.RootActivity.f6short
            r53 = 1740070(0x1a8d26, float:2.438357E-39)
            java.lang.String r49 = "ᖎ췩棶"
            java.lang.String r49 = m2775(r49)
            java.lang.String r49 = r49.intern()
            int r49 = C0355.m6068(r49)
            r53 = r53 ^ r49
            r51 = 1753893(0x1ac325, float:2.457728E-39)
            java.lang.String r49 = "ᖱ췮棼"
            java.lang.String r49 = m2775(r49)
            java.lang.String r49 = r49.intern()
            int r49 = C0355.m6068(r49)
            r51 = r51 ^ r49
            r52 = 1738240(0x1a8600, float:2.435793E-39)
            java.lang.String r49 = "ᖀ췣棏"
            java.lang.String r49 = m2775(r49)
            java.lang.String r49 = r49.intern()
            int r49 = C0355.m6068(r49)
            r52 = r52 ^ r49
            java.lang.String r50 = C0355.m6070(r50, r51, r52, r53)
            r1 = r50
            com.duoduo.util.v0.a.b(r0, r1)
            i.b.a.c r0 = i.b.a.c.e()
            r0.g(r2)
            r2.s()
        L_0x0096:
            r8 = -543582924(0xffffffffdf999534, float:-2.2133618E19)
            goto L_0x009a
        L_0x009a:
            r10 = 15277(0x3bad, float:2.1408E-41)
            r8 = r8 ^ r10
        L_0x009f:
            switch(r8) {
                case -1966926418: goto L_0x00b2;
                case -543576423: goto L_0x00a3;
                default: goto L_0x00a2;
            }
        L_0x00a2:
            goto L_0x0096
        L_0x00a3:
            goto L_0x00ae
        L_0x00ae:
            r8 = -1966926418(0xffffffff8ac315ae, float:-1.8785972E-32)
            goto L_0x009f
        L_0x00b2:
            return
            goto L_0x00a4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.duoduo.dj.RootActivity.onStop():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onTrimMemory(int i2) {
        RootActivity.super.onTrimMemory(i2);
        String str = C0355.m6070(f6short, 1750742 ^ C0355.m6068((Object) m2775("ᖴ췠棸").intern()), 1743821 ^ C0355.m6068((Object) m2775("ᖊ췚棴").intern()), 1750845 ^ C0355.m6068((Object) m2775("ᖴ췭棲").intern()));
        com.duoduo.util.v0.a.b(str, C0355.m6070(f6short, 1757583 ^ C0355.m6068((Object) m2775("ᖽ췥棸").intern()), 1749687 ^ C0355.m6068((Object) m2775("ᖴ췧棰").intern()), 1758543 ^ C0355.m6068((Object) m2775("ᖽ췒棶").intern())) + i2);
        while (true) {
            char c2 = 38227;
            while (true) {
                int i3 = c2 ^ 1791;
                while (true) {
                    switch (i3) {
                        case -1693780292:
                            int i4 = ((System.currentTimeMillis() - this.f3918i) > 300000L ? 1 : ((System.currentTimeMillis() - this.f3918i) == 300000L ? 0 : -1));
                            while (true) {
                                char c3 = 38258;
                                while (true) {
                                    int i5 = c3 ^ 53002;
                                    while (true) {
                                        switch (i5) {
                                            case -2096291127:
                                                break;
                                            case -543597960:
                                                if (i4 >= 0) {
                                                    i5 = 1756732686;
                                                }
                                                break;
                                            case 1756732686:
                                                b();
                                                com.duoduo.util.v0.a.b(str, C0355.m6070(f6short, 1755028 ^ C0355.m6068((Object) m2775("ᖰ췢棼").intern()), 1743046 ^ C0355.m6068((Object) m2775("ᖍ췣棴").intern()), 1743289 ^ C0355.m6068((Object) m2775("ᖌ췩棵").intern())) + i2);
                                                break;
                                        }
                                    }
                                    c3 = 60867;
                                }
                            }
                            break;
                        case -543583316:
                            if (i2 >= 60) {
                                i3 = -1693780292;
                            }
                            break;
                        case -19028419:
                            break;
                    }
                }
                c2 = 41154;
            }
        }
        while (true) {
            int i6 = (-543582831) ^ 88480;
            while (true) {
                switch (i6) {
                    case -1404868979:
                        return;
                    case -543634383:
                        i6 = -1404868979;
                }
            }
        }
    }

    /*  JADX ERROR: Failed to set jump: 0x002b -> 0x001c
        java.lang.NullPointerException
        */
    public void startActivity(android.content.Intent r85) {
        /*
            r84 = this;
            r34 = r85
            r33 = r84
            r0 = r33
            r1 = r34
            com.duoduo.dj.RootActivity.super.startActivity(r1)
            r1 = 1
            com.duoduo.dj.RootActivity.u = r1
        L_0x000e:
            r7 = -543582800(0xffffffffdf9995b0, float:-2.213389E19)
            goto L_0x0012
        L_0x0012:
            r9 = 11977(0x2ec9, float:1.6783E-41)
            r7 = r7 ^ r9
        L_0x0017:
            switch(r7) {
                case -1698337945: goto L_0x002a;
                case -543573127: goto L_0x001b;
                default: goto L_0x001a;
            }
        L_0x001a:
            goto L_0x000e
        L_0x001b:
            goto L_0x0026
        L_0x0026:
            r7 = -1698337945(0xffffffff9ac56b67, float:-8.165081E-23)
            goto L_0x0017
        L_0x002a:
            return
            goto L_0x001c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.duoduo.dj.RootActivity.startActivity(android.content.Intent):void");
    }

    static /* synthetic */ void a(RootActivity rootActivity) {
        rootActivity.i();
        while (true) {
            int i2 = 1670156543 ^ 73400;
            while (true) {
                switch (i2) {
                    case 1077031986:
                        return;
                    case 1670221383:
                        i2 = 1077031986;
                }
            }
        }
    }

    /*  JADX ERROR: Failed to set jump: 0x013a -> 0x0128
        java.lang.NullPointerException
        */
    public static void b(android.view.View r87, int r88) {
        /*
            Method dump skipped, instructions count: 469
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.duoduo.dj.RootActivity.b(android.view.View, int):void");
    }

    /*  JADX ERROR: Failed to set jump: 0x0021 -> 0x0012
        java.lang.NullPointerException
        */
    static /* synthetic */ int d(com.duoduo.dj.RootActivity r33) {
        /*
            r0 = r33
            int r0 = r0.l
        L_0x0004:
            r6 = 1669340065(0x63801ba1, float:4.726348E21)
            goto L_0x0008
        L_0x0008:
            r8 = 97337(0x17c39, float:1.36398E-40)
            r6 = r6 ^ r8
        L_0x000d:
            switch(r6) {
                case -1725010166: goto L_0x0020;
                case 1669425048: goto L_0x0011;
                default: goto L_0x0010;
            }
        L_0x0010:
            goto L_0x0004
        L_0x0011:
            goto L_0x001c
        L_0x001c:
            r6 = -1725010166(0xffffffff992e6f0a, float:-9.018013E-24)
            goto L_0x000d
        L_0x0020:
            return r0
            goto L_0x0012
        */
        throw new UnsupportedOperationException("Method not decompiled: com.duoduo.dj.RootActivity.d(com.duoduo.dj.RootActivity):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:76:0x0482
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:90)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:73)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    private void e() {
        /*
            Method dump skipped, instructions count: 1565
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.duoduo.dj.RootActivity.e():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find immediate dominator for block B:23:0x01c9 in {1, 14, 19, 21, 24, 25, 26} preds:[]
        	at jadx.core.dex.visitors.blocks.BlockProcessor.calcImmediateDominators(BlockProcessor.java:279)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:231)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:50)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    public void c() {
        /*
            Method dump skipped, instructions count: 519
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.duoduo.dj.RootActivity.c():void");
    }

    static /* synthetic */ com.duoduo.util.a a(RootActivity rootActivity, com.duoduo.util.a aVar) {
        rootActivity.o = aVar;
        while (true) {
            int i2 = 1669282405 ^ 74905;
            while (true) {
                switch (i2) {
                    case 1669209852:
                        i2 = 1848923789;
                    case 1848923789:
                        return aVar;
                }
            }
        }
    }

    /*  JADX ERROR: Failed to set jump: 0x0023 -> 0x0014
        java.lang.NullPointerException
        */
    static /* synthetic */ java.util.Timer a(com.duoduo.dj.RootActivity r33, java.util.Timer r34) {
        /*
            r0 = r33
            r1 = r34
            r0.f3920k = r1
        L_0x0006:
            r7 = 1669310181(0x637fa6e5, float:4.7159458E21)
            goto L_0x000a
        L_0x000a:
            r9 = 95354(0x1747a, float:1.3362E-40)
            r7 = r7 ^ r9
        L_0x000f:
            switch(r7) {
                case -209796750: goto L_0x0022;
                case 1669255839: goto L_0x0013;
                default: goto L_0x0012;
            }
        L_0x0012:
            goto L_0x0006
        L_0x0013:
            goto L_0x001e
        L_0x001e:
            r7 = -209796750(0xfffffffff37ec172, float:-2.0183822E31)
            goto L_0x000f
        L_0x0022:
            return r1
            goto L_0x0014
        */
        throw new UnsupportedOperationException("Method not decompiled: com.duoduo.dj.RootActivity.a(com.duoduo.dj.RootActivity, java.util.Timer):java.util.Timer");
    }

    /*  JADX ERROR: Failed to set jump: 0x014b -> 0x011a
        java.lang.NullPointerException
        */
    private void a(java.lang.String r86, java.lang.String r87, int r88, java.lang.Runnable r89) {
        /*
            Method dump skipped, instructions count: 399
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.duoduo.dj.RootActivity.a(java.lang.String, java.lang.String, int, java.lang.Runnable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:65:0x01ca
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:90)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:73)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    @android.annotation.SuppressLint({"ResourceType"})
    private static android.graphics.drawable.Drawable b(int r91) {
        /*
            Method dump skipped, instructions count: 741
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.duoduo.dj.RootActivity.b(int):android.graphics.drawable.Drawable");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:101:0x0326
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:90)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    private static void c(android.view.View r87, int r88) {
        /*
            Method dump skipped, instructions count: 1281
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.duoduo.dj.RootActivity.c(android.view.View, int):void");
    }

    /*  JADX ERROR: Failed to set jump: 0x0431 -> 0x0328
        java.lang.NullPointerException
        */
    private void a(int r90, int r91, java.lang.String r92, java.lang.String r93) {
        /*
            Method dump skipped, instructions count: 1076
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.duoduo.dj.RootActivity.a(int, int, java.lang.String, java.lang.String):void");
    }

    /*  JADX ERROR: Failed to set jump: 0x03a0 -> 0x0338
        java.lang.NullPointerException
        */
    private void b(java.lang.String r91) {
        /*
            Method dump skipped, instructions count: 1065
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.duoduo.dj.RootActivity.b(java.lang.String):void");
    }

    /*  JADX ERROR: Failed to set jump: 0x0027 -> 0x001c
        java.lang.NullPointerException
        */
    public static void a(android.view.View r85, int r86) {
        /*
            r35 = r86
            r34 = r85
            r1 = r34
            r2 = r35
            r0 = 0
            com.duoduo.dj.RootActivity.t = r0
            c(r1, r2)
        L_0x000e:
            r8 = 1670247776(0x638df560, float:5.237344E21)
            goto L_0x0012
        L_0x0012:
            r10 = 7354(0x1cba, float:1.0305E-41)
            r8 = r8 ^ r10
        L_0x0017:
            switch(r8) {
                case 1447228502: goto L_0x0026;
                case 1670244826: goto L_0x001b;
                default: goto L_0x001a;
            }
        L_0x001a:
            goto L_0x000e
        L_0x001b:
            goto L_0x0028
        L_0x0026:
            return
            goto L_0x001c
        L_0x0028:
            r8 = 1447228502(0x5642f456, float:5.3588668E13)
            goto L_0x0017
        */
        throw new UnsupportedOperationException("Method not decompiled: com.duoduo.dj.RootActivity.a(android.view.View, int):void");
    }

    /*  JADX ERROR: Failed to set jump: 0x023c -> 0x0118
        java.lang.NullPointerException
        */
    private static void a(int r91, android.view.View r92) {
        /*
            Method dump skipped, instructions count: 637
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.duoduo.dj.RootActivity.a(int, android.view.View):void");
    }

    private void c(int i2) {
        a(i2, -1);
        while (true) {
            int i3 = 1669302493 ^ 80922;
            while (true) {
                switch (i3) {
                    case 825687683:
                        return;
                    case 1669248199:
                        i3 = 825687683;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View a() {
        View findViewById = getWindow().findViewById(((m2776(259604968) ^ 6050) ^ C0355.m6068((Object) m2775("ᖷ췝棱").intern())) ^ C0355.m6068((Object) m2775("ᖁ췥棈").intern()));
        while (true) {
            int i2 = 1644702536 ^ 89530;
            while (true) {
                switch (i2) {
                    case -2118804358:
                        return findViewById;
                    case 1644787442:
                        i2 = -2118804358;
                }
            }
        }
    }

    /*  JADX ERROR: Failed to set jump: 0x006b -> 0x005c
        java.lang.NullPointerException
        */
    public static void a(android.view.View r86) {
        /*
            r35 = r86
            r2 = r35
            short[] r62 = com.duoduo.dj.RootActivity.f6short
            r65 = 1755166(0x1ac81e, float:2.459511E-39)
            java.lang.String r61 = "ᖱ췞棆"
            java.lang.String r61 = m2775(r61)
            java.lang.String r61 = r61.intern()
            int r61 = C0355.m6068(r61)
            r65 = r65 ^ r61
            r63 = 1748270(0x1aad2e, float:2.449848E-39)
            java.lang.String r61 = "ᖷ췟棉"
            java.lang.String r61 = m2775(r61)
            java.lang.String r61 = r61.intern()
            int r61 = C0355.m6068(r61)
            r63 = r63 ^ r61
            r64 = 1747361(0x1aa9a1, float:2.448574E-39)
            java.lang.String r61 = "ᖶ췓棵"
            java.lang.String r61 = m2775(r61)
            java.lang.String r61 = r61.intern()
            int r61 = C0355.m6068(r61)
            r64 = r64 ^ r61
            java.lang.String r62 = C0355.m6070(r62, r63, r64, r65)
            r0 = r62
            r1 = 0
            int r0 = com.duoduo.util.f0.a(r0, r1)
            c(r2, r0)
        L_0x004d:
            r8 = 1670155334(0x638c8c46, float:5.185304E21)
            goto L_0x0051
        L_0x0051:
            r10 = 78416(0x13250, float:1.09884E-40)
            r8 = r8 ^ r10
        L_0x0056:
            switch(r8) {
                case -1468291766: goto L_0x006a;
                case 1670233622: goto L_0x005a;
                default: goto L_0x0059;
            }
        L_0x0059:
            goto L_0x004d
        L_0x005a:
            goto L_0x0066
        L_0x0066:
            r8 = -1468291766(0xffffffffa87ba54a, float:-1.396914E-14)
            goto L_0x0056
        L_0x006a:
            return
            goto L_0x005c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.duoduo.dj.RootActivity.a(android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:47:0x023d
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:90)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:73)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    private void a(int r89, int r90) {
        /*
            Method dump skipped, instructions count: 783
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.duoduo.dj.RootActivity.a(int, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void b() {
        this.f3913d.clearAnimation();
        finish();
        com.duoduo.util.v0.a.b(C0355.m6070(f6short, 1746716 ^ C0355.m6068((Object) m2775("ᖉ췣棸").intern()), 1748614 ^ C0355.m6068((Object) m2775("ᖷ췚棸").intern()), 1736711 ^ C0355.m6068((Object) m2775("ᖎ췝棊").intern())), C0355.m6070(f6short, 1754323 ^ C0355.m6068((Object) m2775("ᖱ췣棉").intern()), 1747726 ^ C0355.m6068((Object) m2775("ᖶ췤棸").intern()), 1742246 ^ C0355.m6068((Object) m2775("ᖍ췝棼").intern())));
        while (true) {
            int i2 = 1641902554 ^ 88397;
            while (true) {
                switch (i2) {
                    case -882080835:
                        return;
                    case 1641818263:
                        i2 = -882080835;
                }
            }
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:41:0x00cd
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:90)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:73)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    public d.e.d.h1.c a(int r87) {
        /*
            Method dump skipped, instructions count: 452
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.duoduo.dj.RootActivity.a(int):d.e.d.h1.c");
    }

    /*  JADX ERROR: Failed to set jump: 0x0113 -> 0x0102
        java.lang.NullPointerException
        */
    public void a(android.content.Intent r87) {
        /*
            Method dump skipped, instructions count: 305
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.duoduo.dj.RootActivity.a(android.content.Intent):void");
    }

    public void a(String str) {
        while (true) {
            char c2 = 29084;
            while (true) {
                int i2 = c2 ^ 25069;
                while (true) {
                    switch (i2) {
                        case -1203252760:
                            break;
                        case 523504683:
                            b(str);
                            break;
                        case 1641812081:
                            if (str != null) {
                                i2 = 523504683;
                            }
                            break;
                    }
                }
                c2 = 45061;
            }
        }
        while (true) {
            int i3 = 1641902523 ^ 18854;
            while (true) {
                switch (i3) {
                    case -2030788754:
                        return;
                    case 1641887773:
                        i3 = -2030788754;
                }
            }
        }
    }
}
