package com.duoduo.mobads.gdt.f;

import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: GdtVideoOption.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f4055a;

    /* renamed from: b  reason: collision with root package name */
    private final int f4056b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f4057c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f4058d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f4059e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f4060f;

    /* compiled from: GdtVideoOption.java */
    /* renamed from: com.duoduo.mobads.gdt.f.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class C0087a {
        /* renamed from: ًٌٌُُِِِّّّّّّْٜٖٕٕٜٖٟٜٜٖٟٟٕٕٛٔٔٔٚٙٝٛٙ٘ٚ  reason: not valid java name and contains not printable characters */
        private static String m3021(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 36342));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 31391));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 18339));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌٌٌٍََََُُُِِِّّْْْٜٜٟٕٛٗ٘ٗٗٚٝٔٞٝٞٞ٘ٙٝ٘ٗ  reason: not valid java name and contains not printable characters */
        private static int m3022(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-296296935);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    /* compiled from: GdtVideoOption.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private boolean f4061a = true;

        /* renamed from: b  reason: collision with root package name */
        private int f4062b = 1;

        /* renamed from: c  reason: collision with root package name */
        private boolean f4063c = true;

        /* renamed from: d  reason: collision with root package name */
        private boolean f4064d = true;

        /* renamed from: e  reason: collision with root package name */
        private boolean f4065e = true;

        /* renamed from: f  reason: collision with root package name */
        private boolean f4066f = false;

        /* renamed from: ًًٌٌٍٍَُُّٕٕٜٕٕٖٕٜٖٕٖٟٖٟٗٓٞٝٝٔٛٓٓٗ٘ٚٚ٘ٛٞ  reason: not valid java name and contains not printable characters */
        private static int m3023(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-934130603);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًًًًٌٍٍٍَََُِِِّْٕٕٕٟٙٙٛٞٛٛٙٙٛٝٓٚ٘ٛٝٛٝ  reason: not valid java name and contains not printable characters */
        private static String m3024(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 50224));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 31203));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 4998));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        public final b a(boolean z) {
            this.f4061a = z;
            return this;
        }

        public final b b(boolean z) {
            this.f4065e = z;
            return this;
        }

        public final b c(boolean z) {
            this.f4066f = z;
            return this;
        }

        public final b d(boolean z) {
            this.f4064d = z;
            return this;
        }

        public final b e(boolean z) {
            this.f4063c = z;
            return this;
        }

        public final b a(int i2) {
            if (i2 < 0 || i2 > 2) {
                i2 = 1;
            }
            this.f4062b = i2;
            return this;
        }

        public final a a() {
            return new a(this, null);
        }
    }

    /* synthetic */ a(b bVar, C0087a aVar) {
        this(bVar);
    }

    /* renamed from: ٌٌٌٍُُِِّْْٜٜٕٖٜٟٖٗٛٞ٘ٛٛٚٝٚٝٙ٘ٔٓٚٓٓٙٝٗٞٝ  reason: not valid java name and contains not printable characters */
    private static int m3019(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1993700491);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًًًٌٌُُِِِّّّّْْٕٟٜٜٟٖٙٔٗٝٔٝٗٝٗٝٗٞٓٝٛٙ  reason: not valid java name and contains not printable characters */
    private static String m3020(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 53085));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 53305));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 56668));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public int a() {
        return this.f4056b;
    }

    public boolean b() {
        return this.f4055a;
    }

    public boolean c() {
        return this.f4057c;
    }

    public boolean d() {
        return this.f4058d;
    }

    public boolean e() {
        return this.f4059e;
    }

    public boolean f() {
        return this.f4060f;
    }

    private a(b bVar) {
        this.f4055a = bVar.f4061a;
        this.f4056b = bVar.f4062b;
        this.f4057c = bVar.f4063c;
        this.f4058d = bVar.f4064d;
        this.f4059e = bVar.f4065e;
        this.f4060f = bVar.f4066f;
    }
}
