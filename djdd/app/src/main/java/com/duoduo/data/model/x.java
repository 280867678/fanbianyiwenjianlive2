package com.duoduo.data.model;

import com.pgl.sys.ces.out.ISdkLite;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: YKShortVideo.java */
/* loaded from: classes.dex */
public class x implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    public b f3737a;

    /* renamed from: b  reason: collision with root package name */
    public a f3738b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f3739c = false;

    /* compiled from: YKShortVideo.java */
    /* loaded from: classes.dex */
    public static class a implements Serializable {

        /* renamed from: a  reason: collision with root package name */
        public d f3740a;

        /* renamed from: b  reason: collision with root package name */
        public int f3741b;

        /* renamed from: c  reason: collision with root package name */
        public e f3742c;

        /* renamed from: d  reason: collision with root package name */
        public C0079a f3743d;

        /* renamed from: e  reason: collision with root package name */
        public String f3744e;

        /* renamed from: f  reason: collision with root package name */
        public c f3745f;

        /* renamed from: g  reason: collision with root package name */
        public b f3746g;

        /* compiled from: YKShortVideo.java */
        /* renamed from: com.duoduo.data.model.x$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0079a implements Serializable {

            /* renamed from: a  reason: collision with root package name */
            public String f3747a;

            /* renamed from: b  reason: collision with root package name */
            public String f3748b;

            /* renamed from: c  reason: collision with root package name */
            public String f3749c;

            /* renamed from: ٌٌٍٍََُُِِّّْْٖٜٜٕٖٟٟٗٗٔ٘ٗٝٓٙٙٞ٘ٔٛٓٝٗٞٙٙ  reason: not valid java name and contains not printable characters */
            private static int m2619(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 2060357828;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًٌٍٍٍٍٍَََُُِِِِّْٟٕٖٕٕٙٝٓٞٗٚٞٗٚٗٚ٘ٞ٘ٓٗ  reason: not valid java name and contains not printable characters */
            private static String m2620(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 23707));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 4611));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 64549));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }
        }

        /* compiled from: YKShortVideo.java */
        /* loaded from: classes.dex */
        public static class b implements Serializable {

            /* renamed from: a  reason: collision with root package name */
            public String f3750a;

            /* renamed from: b  reason: collision with root package name */
            public String f3751b;

            /* renamed from: c  reason: collision with root package name */
            public String f3752c;

            /* renamed from: d  reason: collision with root package name */
            public String f3753d;

            /* renamed from: e  reason: collision with root package name */
            public String f3754e;

            /* renamed from: f  reason: collision with root package name */
            public String f3755f;

            /* renamed from: g  reason: collision with root package name */
            public String f3756g;

            /* renamed from: h  reason: collision with root package name */
            public int f3757h;

            /* renamed from: i  reason: collision with root package name */
            public String f3758i;

            /* renamed from: j  reason: collision with root package name */
            public int f3759j;

            /* renamed from: k  reason: collision with root package name */
            public int f3760k;
            public String l;
            public List<String> m;
            public List<String> n;
            public List<String> o;
            public List<C0080a> p;

            /* compiled from: YKShortVideo.java */
            /* renamed from: com.duoduo.data.model.x$a$b$a  reason: collision with other inner class name */
            /* loaded from: classes.dex */
            public static class C0080a implements Serializable {

                /* renamed from: a  reason: collision with root package name */
                public String f3761a;

                /* renamed from: b  reason: collision with root package name */
                public int f3762b;

                /* renamed from: ٌٍٍٍََََُُِِّّّّْْٟٕٟٕٜٖٟ٘٘ٛ٘ٞٗٓٔٔ٘ٚ٘ٓٞٓ  reason: not valid java name and contains not printable characters */
                private static String m2623(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 60432));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 18241));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 4674));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ًًًًٌٌٍََُُُِِّْْْٖٕٟٟٖٟٟٓ٘ٗٚٔٝٞ٘ٚٗٙٙٗ٘ٓ  reason: not valid java name and contains not printable characters */
                private static int m2624(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ 174492448;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }
            }

            /* renamed from: ًٍٍٍَََُُُُِِِّّْْٕٖٕٖٖٖٜٕٗ٘ٞٛٝٞٚٝٔٗٝٙ٘ٚ  reason: not valid java name and contains not printable characters */
            private static int m2621(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 973932662;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًٌٌٍََُُّّّّٖٕٟٕٕٟٖٜٔٙٞٔٓٓ٘ٙٝٛٚٗ٘٘ٔٞٗٚٞٞ  reason: not valid java name and contains not printable characters */
            private static String m2622(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 46302));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 52827));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 39340));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }
        }

        /* compiled from: YKShortVideo.java */
        /* loaded from: classes.dex */
        public static class c implements Serializable {

            /* renamed from: a  reason: collision with root package name */
            public String f3763a;

            /* renamed from: b  reason: collision with root package name */
            public String f3764b;

            /* renamed from: ًًًًٌُُُِِِّّٖٕٟٟٜٟٕٓٓٓٛ٘ٝٔٞٞ٘ٙٛٓٞٔٛٗٙٗٗ  reason: not valid java name and contains not printable characters */
            private static String m2625(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 16317));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 39548));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 7993));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًٌٌٌٌٍُُُّْْْْْٕٕٜٜٟٜٟٟٛٚ٘ٙٓ٘ٙٝٝٝٓٞٔ٘ٞٙ  reason: not valid java name and contains not printable characters */
            private static int m2626(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1461231357);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }
        }

        /* compiled from: YKShortVideo.java */
        /* loaded from: classes.dex */
        public static class d implements Serializable {

            /* renamed from: a  reason: collision with root package name */
            public String f3765a;

            /* renamed from: b  reason: collision with root package name */
            public int f3766b;

            /* renamed from: c  reason: collision with root package name */
            public String f3767c;

            /* renamed from: ًًٌٌَُُُِِّّّْٖٕٖٜٖٜٖٕٟٔٙٔٝٙٝٙٞٓٚٚٚٚٛٗٞٞ  reason: not valid java name and contains not printable characters */
            private static int m2627(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1863829713);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًٌٌٍٍََُِِّْْٟٟٟٕٜٜٖٜٜٟ٘ٞ٘ٞٗٔٔٞٙ٘٘ٞٗٝٓٚٙ  reason: not valid java name and contains not printable characters */
            private static String m2628(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 55618));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 63614));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 37315));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }
        }

        /* compiled from: YKShortVideo.java */
        /* loaded from: classes.dex */
        public static class e implements Serializable {

            /* renamed from: a  reason: collision with root package name */
            public int f3768a;

            /* renamed from: b  reason: collision with root package name */
            public String f3769b;

            /* renamed from: c  reason: collision with root package name */
            public String f3770c;

            /* renamed from: d  reason: collision with root package name */
            public String f3771d;

            /* renamed from: e  reason: collision with root package name */
            public String f3772e;

            /* renamed from: ًًًٌٌٌٌٍََُُِِِّّْٖٜٜٜٜٖٟٖٖٙٚٓٙٝٛ٘ٛٝٝٗٔٔ  reason: not valid java name and contains not printable characters */
            private static String m2629(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 43856));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 54807));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 44014));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ٌٍٍٍٍَُُُِِّّّْٜٕٕٖٟٖٝٝٞٞٗ٘ٝٙٗٞٝٓٝٗٙٝٞٗ٘  reason: not valid java name and contains not printable characters */
            private static int m2630(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1713233480);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }
        }

        /* renamed from: ًٌٌٌٍَُُُُِِِِِِّّْٖٟٜٖٟٖٜٟٕٛٛٗٛٗٙٔٓٚٔٗٓ  reason: not valid java name and contains not printable characters */
        private static int m2617(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 2090608590;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٍٍََُُُِِِّّْْْْٖٕٜٕٖٜٖٖٕٚٞٛٙٓ٘ٙٔٝٛٗٗ  reason: not valid java name and contains not printable characters */
        private static String m2618(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 48860));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 63203));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 23070));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }
    }

    /* compiled from: YKShortVideo.java */
    /* loaded from: classes.dex */
    public static class b implements Serializable {

        /* renamed from: a  reason: collision with root package name */
        public a f3773a;

        /* renamed from: b  reason: collision with root package name */
        public String f3774b;

        /* renamed from: c  reason: collision with root package name */
        public String f3775c;

        /* compiled from: YKShortVideo.java */
        /* loaded from: classes.dex */
        public static class a {

            /* renamed from: a  reason: collision with root package name */
            public String f3776a;

            /* renamed from: ًًًٌٌٍٍَََُُِِٟٜٜٖٕٖٟٕٟٔٙٚ٘ٚ٘ٓٙ٘ٞٞٞٙ٘ٙٞ٘  reason: not valid java name and contains not printable characters */
            private static String m2633(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 44468));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 60606));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 4048));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ٍََُِّٟٖٜٕٜٜٟٕٟٜٚٗٙٗٓٙٓٙٙٞٓٗٗٚٓٙٚٚٗٛٚٚ٘ٓ  reason: not valid java name and contains not printable characters */
            private static int m2634(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 58878227;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }
        }

        /* renamed from: ًًٌٌٌٍَََُِّْْٜٜٜٟٜٟٗٞٚ٘ٞٔٙٛٔٓٙٗٓٝٝٓٗٞٔٞ  reason: not valid java name and contains not printable characters */
        private static String m2631(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 31831));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 48030));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 3660));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٍَِّّّْْْٟٕٟٖٖٟ٘ٚٓٓٝٙٓٞٛٞٛٔ٘ٛٔٛٛٝٙٛٙٚٙٓ  reason: not valid java name and contains not printable characters */
        private static int m2632(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1160934646);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    public static x a(JSONObject jSONObject) {
        x xVar = new x();
        try {
            JSONObject optJSONObject = jSONObject.optJSONObject(m2616("疾ࡃ竸ﾏ疦ࡇ竡ﾚ").intern());
            String intern = m2616("疾\u085f童ﾚ").intern();
            if (optJSONObject != null) {
                b bVar = new b();
                xVar.f3737a = bVar;
                bVar.f3774b = optJSONObject.optString(m2616("疾ࡇ竲").intern());
                bVar.f3775c = optJSONObject.optString(intern);
            }
            JSONObject optJSONObject2 = jSONObject.optJSONObject(m2616("疣ࡒ竰ﾒ疘ࡃ竦ﾊ疦ࡒ").intern());
            if (optJSONObject2 != null) {
                a aVar = new a();
                xVar.f3738b = aVar;
                JSONObject optJSONObject3 = optJSONObject2.optJSONObject(m2616("疺ࡔ竰ﾉ疣ࡃ竢").intern());
                String intern2 = m2616("疮ࡓ竧ﾞ疾ࡏ竺ﾑ").intern();
                if (optJSONObject3 != null) {
                    a.d dVar = new a.d();
                    aVar.f3740a = dVar;
                    dVar.f3765a = optJSONObject3.optString(m2616("疼ࡏ竱").intern());
                    dVar.f3766b = optJSONObject3.optInt(intern2);
                    dVar.f3767c = optJSONObject3.optString(m2616("疹ࡏ端ﾚ").intern());
                }
                JSONObject optJSONObject4 = optJSONObject2.optJSONObject(m2616("疿ࡖ竹ﾐ疫ࡂ竰ﾍ").intern());
                String intern3 = m2616("疣ࡂ").intern();
                if (optJSONObject4 != null) {
                    a.e eVar = new a.e();
                    aVar.f3742c = eVar;
                    eVar.f3768a = optJSONObject4.optInt(m2616("疬ࡊ竴ﾘ").intern());
                    eVar.f3769b = optJSONObject4.optString(m2616("疣ࡅ竺ﾑ").intern());
                    eVar.f3770c = optJSONObject4.optString(m2616("疤ࡇ竸ﾚ").intern());
                    eVar.f3771d = optJSONObject4.optString(intern3);
                    eVar.f3772e = optJSONObject4.optString(m2616("疮ࡃ竦ﾜ").intern());
                }
                JSONObject optJSONObject5 = optJSONObject2.optJSONObject(m2616("疫ࡅ竡ﾖ疥ࡈ").intern());
                if (optJSONObject5 != null) {
                    a.C0079a aVar2 = new a.C0079a();
                    aVar.f3743d = aVar2;
                    if (optJSONObject5.optJSONObject(m2616("疯࡞竡ﾍ疫").intern()) != null) {
                        aVar2.f3748b = optJSONObject5.optString(m2616("疼ࡇ竹ﾊ疯").intern());
                    }
                    aVar2.f3749c = optJSONObject5.optString(intern);
                    aVar2.f3747a = optJSONObject5.optString(m2616("疾ࡔ竴ﾜ疡\u086f竻ﾙ疥").intern());
                }
                JSONObject optJSONObject6 = optJSONObject2.optJSONObject(m2616("疺ࡉ竦ﾋ疯ࡔ").intern());
                String intern4 = m2616("疿ࡔ竹").intern();
                String intern5 = m2616("疾ࡏ竡ﾓ疯").intern();
                if (optJSONObject6 != null) {
                    a.c cVar = new a.c();
                    aVar.f3745f = cVar;
                    JSONObject optJSONObject7 = optJSONObject6.optJSONObject(m2616("疩ࡉ竣ﾚ疸").intern());
                    if (optJSONObject7 != null) {
                        cVar.f3763a = optJSONObject7.optString(intern4);
                    }
                    JSONObject optJSONObject8 = optJSONObject6.optJSONObject(m2616("疸\u0864竺ﾋ疾ࡉ竸").intern());
                    if (optJSONObject8 != null) {
                        cVar.f3764b = optJSONObject8.optString(intern5);
                    }
                }
                JSONObject optJSONObject9 = optJSONObject2.optJSONObject(m2616("疨ࡏ竱").intern());
                if (optJSONObject9 != null) {
                    a.b bVar2 = new a.b();
                    aVar.f3746g = bVar2;
                    bVar2.f3750a = optJSONObject9.optString(m2616("疫ࡂ竼ﾛ").intern());
                    bVar2.f3758i = optJSONObject9.optString(intern3);
                    bVar2.f3759j = optJSONObject9.optInt(m2616("疫ࡂ竊ﾏ疥ࡕ").intern());
                    bVar2.f3760k = optJSONObject9.optInt(m2616("疣ࡋ童ﾖ疮").intern());
                    JSONObject optJSONObject10 = optJSONObject9.optJSONObject(m2616("疤ࡇ竡ﾖ疼ࡃ").intern());
                    if (optJSONObject10 != null) {
                        bVar2.f3751b = optJSONObject10.optString(m2616("疬ࡓ竧ﾓ").intern());
                        bVar2.f3752c = optJSONObject10.optString(m2616("疾ࡓ竧ﾓ").intern());
                        bVar2.f3757h = optJSONObject10.optInt(m2616("疤ࡇ竡ﾖ疼ࡃ竊ﾋ疯ࡋ童ﾓ疫ࡒ竰ﾠ疣ࡂ").intern());
                        bVar2.f3753d = optJSONObject10.optString(m2616("疮ࡉ竢ﾑ疦ࡉ竴ﾛ疕ࡓ竧ﾓ").intern());
                        bVar2.l = optJSONObject10.optString(m2616("疼ࡏ竱ﾚ疥\u0879童ﾓ疫\u085f竊ﾊ疸ࡊ").intern());
                        JSONArray optJSONArray = optJSONObject10.optJSONArray(m2616("疼ࡓ竧ﾓ").intern());
                        if (optJSONArray != null) {
                            bVar2.m = new ArrayList();
                            for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                                bVar2.m.add(optJSONArray.optString(i2));
                            }
                        }
                        JSONArray optJSONArray2 = optJSONObject10.optJSONArray(m2616("疩ࡓ竧ﾓ").intern());
                        if (optJSONArray2 != null) {
                            bVar2.n = new ArrayList();
                            for (int i3 = 0; i3 < optJSONArray2.length(); i3++) {
                                bVar2.n.add(optJSONArray2.optString(i3));
                            }
                        }
                        JSONObject optJSONObject11 = optJSONObject10.optJSONObject(m2616("疩ࡉ竻ﾋ疯ࡈ竡").intern());
                        if (optJSONObject11 != null) {
                            bVar2.f3754e = optJSONObject11.optString(m2616("疦ࡉ竲ﾐ疕ࡓ竧ﾓ").intern());
                            bVar2.f3755f = optJSONObject11.optString(m2616("疹ࡉ章ﾍ疩ࡃ").intern());
                            bVar2.f3756g = optJSONObject11.optString(intern5);
                            JSONArray optJSONArray3 = optJSONObject11.optJSONArray(m2616("疣ࡋ竴ﾘ疯").intern());
                            if (optJSONArray3 != null) {
                                bVar2.o = new ArrayList();
                                for (int i4 = 0; i4 < optJSONArray3.length(); i4++) {
                                    bVar2.o.add(optJSONArray3.optJSONObject(i4).optString(intern4));
                                }
                            }
                            JSONArray optJSONArray4 = optJSONObject11.optJSONArray(m2616("疼ࡏ竱ﾚ疥").intern());
                            if (optJSONArray4 != null) {
                                bVar2.p = new ArrayList();
                                for (int i5 = 0; i5 < optJSONArray4.length(); i5++) {
                                    JSONObject optJSONObject12 = optJSONArray4.optJSONObject(i5);
                                    a.b.C0080a aVar3 = new a.b.C0080a();
                                    aVar3.f3761a = optJSONObject12.optString(intern4);
                                    aVar3.f3762b = optJSONObject12.optInt(intern2);
                                    bVar2.p.add(aVar3);
                                }
                            }
                        }
                    }
                }
                aVar.f3741b = optJSONObject2.optInt(m2616("疺ࡓ竷ﾓ疣ࡕ竽ﾫ疣ࡋ竰").intern());
                aVar.f3744e = optJSONObject2.optString(intern5);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return xVar;
    }

    public static List<x> b(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        if (jSONObject == null) {
            return arrayList;
        }
        try {
            JSONObject optJSONObject = jSONObject.optJSONObject(m2616("疸ࡃ竦ﾊ疦ࡒ").intern());
            if (optJSONObject != null) {
                JSONArray jSONArray = optJSONObject.getJSONArray(m2616("疩ࡉ竸ﾏ疥ࡈ竰ﾑ疾ࡕ").intern());
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    arrayList.add(a(jSONArray.optJSONObject(i2)));
                }
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return arrayList;
    }

    /* renamed from: ٌٍٍٍٍٍَََُُِِّّّْْْْٜٖٖٖٕٚٞٗٝٝٔٓٚٛٙٗٚٔ٘ٛ  reason: not valid java name and contains not printable characters */
    private static int m2615(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-929778844);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًًٌٍٍٍٍُِّْٕٕٜٜٜٕٟٚٔٛٓٚٞٙٗٝٓٙٗ٘ٚٝٗٔٙٗٞ  reason: not valid java name and contains not printable characters */
    private static String m2616(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 30154));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 2086));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 31381));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }
}
