package com.bytedance.sdk.openadsdk.core.e;

import a.b.a.g0;
import com.pgl.sys.ces.out.ISdkLite;
import org.json.JSONObject;

/* compiled from: ClickEventModel.java */
/* loaded from: classes.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    private final int[] f2014a;

    /* renamed from: b  reason: collision with root package name */
    private final int[] f2015b;

    /* renamed from: c  reason: collision with root package name */
    private final int[] f2016c;

    /* renamed from: d  reason: collision with root package name */
    private final int[] f2017d;

    /* renamed from: e  reason: collision with root package name */
    private final int f2018e;

    /* renamed from: f  reason: collision with root package name */
    private final int f2019f;

    /* renamed from: g  reason: collision with root package name */
    private final int f2020g;

    /* renamed from: h  reason: collision with root package name */
    private final int f2021h;

    /* renamed from: i  reason: collision with root package name */
    private final long f2022i;

    /* renamed from: j  reason: collision with root package name */
    private final long f2023j;

    /* renamed from: k  reason: collision with root package name */
    private final int f2024k;
    private final int l;
    private final int m;

    /* compiled from: ClickEventModel.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.e.e$1  reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass1 {
        /* renamed from: ًًًًٍََََُُِِّْْْٕٕٜٖٟٟٟٖٟٟٖٜٚ٘ٞٝٙٗٞٝٛٗٛ  reason: not valid java name and contains not printable characters */
        private static int m1303(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1824653422);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٌٍٍََُُُِِّْْٜٟٟٜٟٚٗٛٙٛٔٚٛٝٙٙٓٞٛٙٞٙٔٚ  reason: not valid java name and contains not printable characters */
        private static String m1304(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 21130));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 25794));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 25982));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }
    }

    /* compiled from: ClickEventModel.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private long f2025a;

        /* renamed from: b  reason: collision with root package name */
        private long f2026b;

        /* renamed from: c  reason: collision with root package name */
        private int f2027c;

        /* renamed from: d  reason: collision with root package name */
        private int f2028d;

        /* renamed from: e  reason: collision with root package name */
        private int f2029e;

        /* renamed from: f  reason: collision with root package name */
        private int f2030f;

        /* renamed from: g  reason: collision with root package name */
        private int[] f2031g;

        /* renamed from: h  reason: collision with root package name */
        private int[] f2032h;

        /* renamed from: i  reason: collision with root package name */
        private int[] f2033i;

        /* renamed from: j  reason: collision with root package name */
        private int[] f2034j;

        /* renamed from: k  reason: collision with root package name */
        private int f2035k;
        private int l;
        private int m;

        /* renamed from: ًًًًًٌٌََََُِْْْٟٕٟٟٜٜٕٜٜٓٚٓٞٞٝٛٝٛٗٗٝٞٞٔ  reason: not valid java name and contains not printable characters */
        private static String m1305(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 222));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 50437));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 52185));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌٍٍٍٍَُُّْْْٜٕٕٟٜٟٖٟٜٕٛٚٗٔٞٞٙٛٓٙٓٝٛٔٓٓ  reason: not valid java name and contains not printable characters */
        private static int m1306(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1024881569);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        public a a(long j2) {
            this.f2025a = j2;
            return this;
        }

        public a b(long j2) {
            this.f2026b = j2;
            return this;
        }

        public a c(int i2) {
            this.f2029e = i2;
            return this;
        }

        public a d(int i2) {
            this.f2030f = i2;
            return this;
        }

        public a e(int i2) {
            this.f2035k = i2;
            return this;
        }

        public a f(int i2) {
            this.l = i2;
            return this;
        }

        public a g(int i2) {
            this.m = i2;
            return this;
        }

        public a a(int i2) {
            this.f2027c = i2;
            return this;
        }

        public a b(int i2) {
            this.f2028d = i2;
            return this;
        }

        public a c(int[] iArr) {
            this.f2033i = iArr;
            return this;
        }

        public a d(int[] iArr) {
            this.f2034j = iArr;
            return this;
        }

        public a a(int[] iArr) {
            this.f2031g = iArr;
            return this;
        }

        public a b(int[] iArr) {
            this.f2032h = iArr;
            return this;
        }

        public e a() {
            return new e(this, null);
        }
    }

    /* synthetic */ e(a aVar, AnonymousClass1 r2) {
        this(aVar);
    }

    /* renamed from: ًًٌٌٌٍٍٍٍٍُِْْْْٜٜٜٜٕٓٗٝٙٝٔٝٙٞٚٚٝٗٔٓٗٛٙٝ  reason: not valid java name and contains not printable characters */
    private static int m1301(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1015442870);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٌٍٍٍَّْْْٖٟٕٟٜٟٟٖٗ٘ٔٙٓٞٝٞٓٔٓٙٝ٘ٝٔٗٔ٘ٙ  reason: not valid java name and contains not printable characters */
    private static String m1302(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 9612));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 30476));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 13826));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (this.f2014a != null && this.f2014a.length == 2) {
                jSONObject.putOpt(m1302("◭睨㙝ﾇ").intern(), Integer.valueOf(this.f2014a[0])).putOpt(m1302("◭睨㙝ﾆ").intern(), Integer.valueOf(this.f2014a[1]));
            }
            if (this.f2015b != null && this.f2015b.length == 2) {
                jSONObject.putOpt(m1302("◻睥㙦ﾋ◤").intern(), Integer.valueOf(this.f2015b[0])).putOpt(m1302("◤睩㙫ﾘ◤睸").intern(), Integer.valueOf(this.f2015b[1]));
            }
            if (this.f2016c != null && this.f2016c.length == 2) {
                jSONObject.putOpt(m1302("◮睹㙶ﾋ◣睢㙝ﾇ").intern(), Integer.valueOf(this.f2016c[0])).putOpt(m1302("◮睹㙶ﾋ◣睢㙝ﾆ").intern(), Integer.valueOf(this.f2016c[1]));
            }
            if (this.f2017d != null && this.f2017d.length == 2) {
                jSONObject.putOpt(m1302("◮睹㙶ﾋ◣睢㙝ﾈ◥睨㙶ﾗ").intern(), Integer.valueOf(this.f2017d[0])).putOpt(m1302("◮睹㙶ﾋ◣睢㙝ﾗ◩睥㙥ﾗ◸").intern(), Integer.valueOf(this.f2017d[1]));
            }
            jSONObject.putOpt(m1302("◨督㙵ﾑ◓睴").intern(), Integer.valueOf(this.f2018e)).putOpt(m1302("◨督㙵ﾑ◓睵").intern(), Integer.valueOf(this.f2019f)).putOpt(m1302("◹睼㙝ﾇ").intern(), Integer.valueOf(this.f2020g)).putOpt(m1302("◹睼㙝ﾆ").intern(), Integer.valueOf(this.f2021h)).putOpt(m1302("◨督㙵ﾑ◓睸㙫ﾒ◩").intern(), Long.valueOf(this.f2022i)).putOpt(m1302("◹睼㙝ﾋ◥睡㙧").intern(), Long.valueOf(this.f2023j)).putOpt(m1302("◸督㙭ﾓ◘睵㙲ﾚ").intern(), Integer.valueOf(this.f2024k)).putOpt(m1302("◨睩㙴ﾖ◯睩㙋ﾛ").intern(), Integer.valueOf(this.l)).putOpt(m1302("◿督㙷ﾍ◯睩").intern(), Integer.valueOf(this.m));
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private e(@g0 a aVar) {
        this.f2014a = aVar.f2032h;
        this.f2015b = aVar.f2033i;
        this.f2017d = aVar.f2034j;
        this.f2016c = aVar.f2031g;
        this.f2018e = aVar.f2030f;
        this.f2019f = aVar.f2029e;
        this.f2020g = aVar.f2028d;
        this.f2021h = aVar.f2027c;
        this.f2022i = aVar.f2026b;
        this.f2023j = aVar.f2025a;
        this.f2024k = aVar.f2035k;
        this.l = aVar.l;
        this.m = aVar.m;
    }
}
