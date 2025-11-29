package com.duoduo.mobads.toutiao;

import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: TTAdSlot.java */
/* loaded from: classes.dex */
public class b {
    public static final int TYPE_BANNER = 1;
    public static final int TYPE_CACHED_SPLASH = 4;
    public static final int TYPE_FEED = 5;
    public static final int TYPE_INTERACTION_AD = 2;
    public static final int TYPE_REWARD_VIDEO = 7;
    public static final int TYPE_SPLASH = 3;

    /* renamed from: a  reason: collision with root package name */
    private String f4086a;

    /* renamed from: b  reason: collision with root package name */
    private int f4087b;

    /* renamed from: c  reason: collision with root package name */
    private int f4088c;

    /* renamed from: d  reason: collision with root package name */
    private int f4089d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f4090e;

    /* renamed from: f  reason: collision with root package name */
    private String f4091f;

    /* renamed from: g  reason: collision with root package name */
    private int f4092g;

    /* renamed from: h  reason: collision with root package name */
    private String f4093h;

    /* renamed from: i  reason: collision with root package name */
    private String f4094i;

    /* renamed from: j  reason: collision with root package name */
    private int f4095j;

    /* compiled from: TTAdSlot.java */
    /* loaded from: classes.dex */
    static /* synthetic */ class a {
        /* renamed from: ًًًًًًًٌٍَُُُِٕٕٜٖٜٖٟٖٕ٘ٔٝٞٚٝٛ٘ٛٗٛٔٞٝٓ٘ٚ  reason: not valid java name and contains not printable characters */
        private static int m3095(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-396879115);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٍٍٍٍٍٍَََِِّّّّّْْْٜٟٖٕٖٞٔٞٝٝٓٛٔٚٔٔٔٝ٘ٔ  reason: not valid java name and contains not printable characters */
        private static String m3096(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 15547));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 18398));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 8357));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }
    }

    /* compiled from: TTAdSlot.java */
    /* renamed from: com.duoduo.mobads.toutiao.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0088b {

        /* renamed from: a  reason: collision with root package name */
        private String f4096a;

        /* renamed from: b  reason: collision with root package name */
        private int f4097b;

        /* renamed from: c  reason: collision with root package name */
        private int f4098c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f4099d;

        /* renamed from: e  reason: collision with root package name */
        private int f4100e = 1;

        /* renamed from: f  reason: collision with root package name */
        private String f4101f;

        /* renamed from: g  reason: collision with root package name */
        private int f4102g;

        /* renamed from: h  reason: collision with root package name */
        private String f4103h;

        /* renamed from: i  reason: collision with root package name */
        private String f4104i;

        /* renamed from: j  reason: collision with root package name */
        private int f4105j;

        /* renamed from: ًًًٌٌٌٌٍٍٍٍٍَُُِِِِّْْٕٟٖٖٕٕٕٜٓٞ٘ٝٙٞٓ٘ٙ٘  reason: not valid java name and contains not printable characters */
        private static String m3097(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 29293));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 935));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 46311));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٌٌٌٍٍٍٍٍَُِِِِّْْٜٜٖٜٙٗٝٝٓٔٓ٘ٚٗٚٓٚٞٙ  reason: not valid java name and contains not printable characters */
        private static int m3098(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 48189785;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        public C0088b a(String str) {
            this.f4096a = str;
            return this;
        }

        public C0088b b(String str) {
            this.f4103h = str;
            return this;
        }

        public C0088b c(String str) {
            this.f4101f = str;
            return this;
        }

        public C0088b d(String str) {
            this.f4104i = str;
            return this;
        }

        public C0088b a(int i2, int i3) {
            this.f4097b = i2;
            this.f4098c = i3;
            return this;
        }

        public C0088b b(int i2) {
            this.f4105j = i2;
            return this;
        }

        public C0088b c(int i2) {
            this.f4102g = i2;
            return this;
        }

        public C0088b a(boolean z) {
            this.f4099d = z;
            return this;
        }

        public C0088b a(int i2) {
            this.f4100e = i2;
            return this;
        }

        public b a() {
            b bVar = new b(null);
            bVar.f4086a = this.f4096a;
            bVar.f4089d = this.f4100e;
            bVar.f4090e = this.f4099d;
            bVar.f4087b = this.f4097b;
            bVar.f4088c = this.f4098c;
            bVar.f4091f = this.f4101f;
            bVar.f4092g = this.f4102g;
            bVar.f4093h = this.f4103h;
            bVar.f4094i = this.f4104i;
            bVar.f4095j = this.f4105j;
            return bVar;
        }
    }

    /* synthetic */ b(a aVar) {
        this();
    }

    public static int a(int i2) {
        if (i2 == 1) {
            return 2;
        }
        if (i2 != 2) {
            return (i2 == 3 || i2 == 4 || (i2 != 5 && i2 == 7)) ? 5 : 3;
        }
        return 4;
    }

    /* renamed from: ٌٌٍٍَُِّّّّْْٕٟٕٕٟٟٜٕٟٙٙٛٞٔٙٚٛٙٙ٘ٓٙٚٚٛٔٔ  reason: not valid java name and contains not printable characters */
    private static int m3093(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1116527170;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٍٍُُِّْْٜٜٖٟٟٖٖٞٗٞٔٝٓ٘٘ٔٚٔٙٛٝٓٙٚٝٚٛٔٗٗ  reason: not valid java name and contains not printable characters */
    private static String m3094(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 48891));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 18691));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 21350));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public int f() {
        return this.f4088c;
    }

    public int g() {
        return this.f4087b;
    }

    public String h() {
        return this.f4093h;
    }

    public int i() {
        return this.f4095j;
    }

    public int j() {
        return this.f4092g;
    }

    public String k() {
        return this.f4091f;
    }

    public String l() {
        return this.f4094i;
    }

    public boolean m() {
        return this.f4090e;
    }

    private b() {
        this.f4095j = 2;
    }

    public boolean e() {
        return this.f4090e;
    }

    public int b() {
        return this.f4087b;
    }

    public int c() {
        return this.f4088c;
    }

    public String d() {
        return this.f4086a;
    }

    public int a() {
        return this.f4089d;
    }
}
