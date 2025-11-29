package com.bytedance.sdk.openadsdk.core.e;

import a.b.a.g0;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: DynamicClickInfo.java */
/* loaded from: classes.dex */
public class i {

    /* renamed from: a  reason: collision with root package name */
    public final int f2047a;

    /* renamed from: b  reason: collision with root package name */
    public final int f2048b;

    /* renamed from: c  reason: collision with root package name */
    public final int f2049c;

    /* renamed from: d  reason: collision with root package name */
    public final int f2050d;

    /* renamed from: e  reason: collision with root package name */
    public final long f2051e;

    /* renamed from: f  reason: collision with root package name */
    public final long f2052f;

    /* renamed from: g  reason: collision with root package name */
    public final int f2053g;

    /* renamed from: h  reason: collision with root package name */
    public final int f2054h;

    /* renamed from: i  reason: collision with root package name */
    public final int f2055i;

    /* renamed from: j  reason: collision with root package name */
    public final int f2056j;

    /* compiled from: DynamicClickInfo.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.e.i$1  reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass1 {
        /* renamed from: ًًٍٍٍٍَََُِّّّْٟٟٟٜٜٟٚٞٛٛٛٝ٘ٗٚٞٙٔٙٝٔٞٔٚٙ  reason: not valid java name and contains not printable characters */
        private static String m1315(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 35293));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 8170));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 47259));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٍٍَِِّّّْْْٜٖٕٖٖٟٜٟٜٛٚٚٛٙٙ٘ٔٙٝٚٗٙٔٛٗ  reason: not valid java name and contains not printable characters */
        private static int m1316(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1524271441;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    /* compiled from: DynamicClickInfo.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private long f2057a;

        /* renamed from: b  reason: collision with root package name */
        private long f2058b;

        /* renamed from: c  reason: collision with root package name */
        private int f2059c;

        /* renamed from: d  reason: collision with root package name */
        private int f2060d;

        /* renamed from: e  reason: collision with root package name */
        private int f2061e;

        /* renamed from: f  reason: collision with root package name */
        private int f2062f;

        /* renamed from: g  reason: collision with root package name */
        private int f2063g;

        /* renamed from: h  reason: collision with root package name */
        private int f2064h;

        /* renamed from: i  reason: collision with root package name */
        private int f2065i;

        /* renamed from: j  reason: collision with root package name */
        private int f2066j;

        /* renamed from: ًًًٌٌٍٍٍََُِِّّْْٜٟٟٕٟٟٕٖٞٓٓٛٗٞٔٚٗٝٝٓ٘٘٘  reason: not valid java name and contains not printable characters */
        private static String m1317(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 5716));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 14209));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 45474));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٌٌٌٌٍَََّّْٟٖٕٕٟٕٖٟٝٔٛٛٛٙٞٚٔٔٝٙٚٙ٘ٛٝ٘  reason: not valid java name and contains not printable characters */
        private static int m1318(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1554808090;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        public a a(long j2) {
            this.f2057a = j2;
            return this;
        }

        public a b(long j2) {
            this.f2058b = j2;
            return this;
        }

        public a c(int i2) {
            this.f2061e = i2;
            return this;
        }

        public a d(int i2) {
            this.f2062f = i2;
            return this;
        }

        public a e(int i2) {
            this.f2063g = i2;
            return this;
        }

        public a f(int i2) {
            this.f2064h = i2;
            return this;
        }

        public a g(int i2) {
            this.f2065i = i2;
            return this;
        }

        public a h(int i2) {
            this.f2066j = i2;
            return this;
        }

        public a a(int i2) {
            this.f2059c = i2;
            return this;
        }

        public a b(int i2) {
            this.f2060d = i2;
            return this;
        }

        public i a() {
            return new i(this, null);
        }
    }

    /* synthetic */ i(a aVar, AnonymousClass1 r2) {
        this(aVar);
    }

    /* renamed from: ًًًًًٌٍٍٍَُُِِّّْْْٕٟٕٕٖٕٓٗٗٔ٘ٞٙ٘ٗ٘ٝٚٙٙٗ  reason: not valid java name and contains not printable characters */
    private static String m1313(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 45805));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 39206));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 43877));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٍََُِِِِِّّْْٖٜٜٖٟٕٜٟ٘ٝٚٛٓٛٝٚٓ٘٘ٙ٘ٔٓٓٗٓ  reason: not valid java name and contains not printable characters */
    private static int m1314(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1821554124;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    private i(@g0 a aVar) {
        this.f2047a = aVar.f2062f;
        this.f2048b = aVar.f2061e;
        this.f2049c = aVar.f2060d;
        this.f2050d = aVar.f2059c;
        this.f2051e = aVar.f2058b;
        this.f2052f = aVar.f2057a;
        this.f2053g = aVar.f2063g;
        this.f2054h = aVar.f2064h;
        this.f2055i = aVar.f2065i;
        this.f2056j = aVar.f2066j;
    }
}
