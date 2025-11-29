package com.bytedance.sdk.openadsdk;

import com.pgl.sys.ces.out.ISdkLite;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class AdSlot {
    public static final int TYPE_BANNER = 1;
    public static final int TYPE_CACHED_SPLASH = 4;
    public static final int TYPE_DRAW_FEED = 9;
    public static final int TYPE_FEED = 5;
    public static final int TYPE_FULL_SCREEN_VIDEO = 8;
    public static final int TYPE_INTERACTION_AD = 2;
    public static final int TYPE_REWARD_VIDEO = 7;
    public static final int TYPE_SPLASH = 3;

    /* renamed from: a  reason: collision with root package name */
    private String f1492a;

    /* renamed from: b  reason: collision with root package name */
    private int f1493b;

    /* renamed from: c  reason: collision with root package name */
    private int f1494c;

    /* renamed from: d  reason: collision with root package name */
    private float f1495d;

    /* renamed from: e  reason: collision with root package name */
    private float f1496e;

    /* renamed from: f  reason: collision with root package name */
    private int f1497f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f1498g;

    /* renamed from: h  reason: collision with root package name */
    private String f1499h;

    /* renamed from: i  reason: collision with root package name */
    private int f1500i;

    /* renamed from: j  reason: collision with root package name */
    private String f1501j;

    /* renamed from: k  reason: collision with root package name */
    private String f1502k;
    private int l;
    private int m;
    private boolean n;

    /* renamed from: com.bytedance.sdk.openadsdk.AdSlot$1  reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass1 {
        /* renamed from: ًٌٍَََُُُُّْْٖٕٟٟٜٟٜٕٕٟٖٗٝٓٙٔٙ٘ٞٞٓٝٞٝٝٝٙ  reason: not valid java name and contains not printable characters */
        private static int m717(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-639335932);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًًٍََََََُُِِِّّْْٕٖٖٜٜٜٓٞٗٓٓٗٛٙٝٗٝٓٞٚ  reason: not valid java name and contains not printable characters */
        private static String m718(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 27233));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 36452));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 36645));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }
    }

    /* loaded from: classes.dex */
    public static class Builder {

        /* renamed from: a  reason: collision with root package name */
        private String f1503a;

        /* renamed from: d  reason: collision with root package name */
        private boolean f1506d;

        /* renamed from: f  reason: collision with root package name */
        private String f1508f;

        /* renamed from: g  reason: collision with root package name */
        private int f1509g;

        /* renamed from: h  reason: collision with root package name */
        private String f1510h;

        /* renamed from: i  reason: collision with root package name */
        private String f1511i;

        /* renamed from: j  reason: collision with root package name */
        private int f1512j;

        /* renamed from: k  reason: collision with root package name */
        private int f1513k;
        private float l;
        private float m;

        /* renamed from: b  reason: collision with root package name */
        private int f1504b = 640;

        /* renamed from: c  reason: collision with root package name */
        private int f1505c = 320;

        /* renamed from: e  reason: collision with root package name */
        private int f1507e = 1;
        private boolean n = true;

        /* renamed from: ًٌٌٍٍَُِِِّْْٕٖٜٟٕٞٛٞ٘ٚٝٗٝ٘ٓٔٞ٘ٛٙٓٔٗٓٙٗٙ  reason: not valid java name and contains not printable characters */
        private static String m719(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 32997));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 24800));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 23965));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌٍٍٍٍَُِِِّّْٖٟٕٖٟٜٜٜٟٜ٘ٙٙٝٝٙٛٚٞٗٛ٘ٙ٘ٓ  reason: not valid java name and contains not printable characters */
        private static int m720(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1831170461);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        public AdSlot build() {
            AdSlot adSlot = new AdSlot(null);
            adSlot.f1492a = this.f1503a;
            adSlot.f1497f = this.f1507e;
            adSlot.f1498g = this.f1506d;
            adSlot.f1493b = this.f1504b;
            adSlot.f1494c = this.f1505c;
            adSlot.f1495d = this.l;
            adSlot.f1496e = this.m;
            adSlot.f1499h = this.f1508f;
            adSlot.f1500i = this.f1509g;
            adSlot.f1501j = this.f1510h;
            adSlot.f1502k = this.f1511i;
            adSlot.l = this.f1512j;
            adSlot.m = this.f1513k;
            adSlot.n = this.n;
            return adSlot;
        }

        public Builder setAdCount(int i2) {
            this.f1507e = i2;
            return this;
        }

        public Builder setCodeId(String str) {
            this.f1503a = str;
            return this;
        }

        public Builder setExpressViewAcceptedSize(float f2, float f3) {
            this.l = f2;
            this.m = f3;
            return this;
        }

        public Builder setImageAcceptedSize(int i2, int i3) {
            this.f1504b = i2;
            this.f1505c = i3;
            return this;
        }

        public Builder setIsAutoPlay(boolean z) {
            this.n = z;
            return this;
        }

        public Builder setMediaExtra(String str) {
            this.f1510h = str;
            return this;
        }

        public Builder setNativeAdType(int i2) {
            this.f1513k = i2;
            return this;
        }

        public Builder setOrientation(int i2) {
            this.f1512j = i2;
            return this;
        }

        public Builder setRewardAmount(int i2) {
            this.f1509g = i2;
            return this;
        }

        public Builder setRewardName(String str) {
            this.f1508f = str;
            return this;
        }

        public Builder setSupportDeepLink(boolean z) {
            this.f1506d = z;
            return this;
        }

        public Builder setUserID(String str) {
            this.f1511i = str;
            return this;
        }
    }

    /* synthetic */ AdSlot(AnonymousClass1 r1) {
        this();
    }

    public static int getPosition(int i2) {
        switch (i2) {
            case 1:
                return 2;
            case 2:
                return 4;
            case 3:
            case 4:
            case 7:
            case 8:
                return 5;
            case 5:
            case 6:
            case 9:
            default:
                return 3;
        }
    }

    /* renamed from: ًٌٌٍٍَُّْْٖٟٕٜٟٟٕٕٜٟٓٚٔٙٙٛ٘ٚٔٓٚٗٚٗٞٓٚ٘ٙٚ  reason: not valid java name and contains not printable characters */
    private static String m715(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 15188));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 35609));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 5915));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٍََُُِِِِْْٟٕٜٟٟٜٕٕٟٕٝٝٛٞٓٚٓٓٓٔٙ٘ٔٗٗٗ  reason: not valid java name and contains not printable characters */
    private static int m716(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1000317991;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public int getAdCount() {
        return this.f1497f;
    }

    public String getCodeId() {
        return this.f1492a;
    }

    public float getExpressViewAcceptedHeight() {
        return this.f1496e;
    }

    public float getExpressViewAcceptedWidth() {
        return this.f1495d;
    }

    public int getImgAcceptedHeight() {
        return this.f1494c;
    }

    public int getImgAcceptedWidth() {
        return this.f1493b;
    }

    public String getMediaExtra() {
        return this.f1501j;
    }

    public int getNativeAdType() {
        return this.m;
    }

    public int getOrientation() {
        return this.l;
    }

    public int getRewardAmount() {
        return this.f1500i;
    }

    public String getRewardName() {
        return this.f1499h;
    }

    public String getUserID() {
        return this.f1502k;
    }

    public boolean isAutoPlay() {
        return this.n;
    }

    public boolean isSupportDeepLink() {
        return this.f1498g;
    }

    public void setAdCount(int i2) {
        this.f1497f = i2;
    }

    public void setNativeAdType(int i2) {
        this.m = i2;
    }

    public JSONObject toJsonObj() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(m715("㬹譚\u1774ﾛ㬱譐\u177f").intern(), this.f1492a);
            jSONObject.put(m715("㬹譐ᝨﾾ㬡譭\u1774ﾯ㬸譸ᝢ").intern(), this.n);
            jSONObject.put(m715("㬹譐\u1776ﾘ㬕譺\u1778ﾚ㬤譭\u177eﾛ㬃議\u177fﾋ㬼").intern(), this.f1493b);
            jSONObject.put(m715("㬹譐\u1776ﾘ㬕譺\u1778ﾚ㬤譭\u177eﾛ㬜譼ᝲﾘ㬼譭").intern(), this.f1494c);
            jSONObject.put(m715("㬹譜ᝣﾏ㬦譼ᝨﾌ㬂議\u177eﾈ㬕譺\u1778ﾚ㬤譭\u177eﾛ㬃議\u177fﾋ㬼").intern(), this.f1495d);
            jSONObject.put(m715("㬹譜ᝣﾏ㬦譼ᝨﾌ㬂議\u177eﾈ㬕譺\u1778ﾚ㬤譭\u177eﾛ㬜譼ᝲﾘ㬼譭").intern(), this.f1496e);
            jSONObject.put(m715("㬹識\u177fﾼ㬻譬\u1775ﾋ").intern(), this.f1497f);
            jSONObject.put(m715("㬹譊ᝮﾏ㬤譶ᝩﾋ㬐譼\u177eﾏ㬘議\u1775ﾔ").intern(), this.f1498g);
            jSONObject.put(m715("㬹譋\u177eﾈ㬵譫\u177fﾱ㬵譴\u177e").intern(), this.f1499h);
            jSONObject.put(m715("㬹譋\u177eﾈ㬵譫\u177fﾾ㬹譶ᝮﾑ㬠").intern(), this.f1500i);
            jSONObject.put(m715("㬹譔\u177eﾛ㬽譸\u175eﾇ㬠譫\u177a").intern(), this.f1501j);
            jSONObject.put(m715("㬹譌ᝨﾚ㬦譐\u175f").intern(), this.f1502k);
            jSONObject.put(m715("㬹譖ᝩﾖ㬱護ᝯﾞ㬠議\u1774ﾑ").intern(), this.l);
            jSONObject.put(m715("㬹譗\u177aﾋ㬽譯\u177eﾾ㬰譍ᝢﾏ㬱").intern(), this.m);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public String toString() {
        return m715("㬕譽ᝈﾓ㬻譭ᝠﾒ㬗譶\u177fﾚ㬝譽ᜦ\uffd8").intern() + this.f1492a + '\'' + m715("㭸謹\u1776ﾶ㬹譾\u175aﾜ㬷譼ᝫﾋ㬱譽ᝌﾖ㬰譭ᝳￂ").intern() + this.f1493b + m715("㭸謹\u1776ﾶ㬹譾\u175aﾜ㬷譼ᝫﾋ㬱譽ᝓﾚ㬽譾ᝳﾋ㭩").intern() + this.f1494c + m715("㭸謹\u1776ﾺ㬬譩ᝩﾚ㬧譪ᝍﾖ㬱譮\u175aﾜ㬷譼ᝫﾋ㬱譽ᝌﾖ㬰譭ᝳￂ").intern() + this.f1495d + m715("㭸謹\u1776ﾺ㬬譩ᝩﾚ㬧譪ᝍﾖ㬱譮\u175aﾜ㬷譼ᝫﾋ㬱譽ᝓﾚ㬽譾ᝳﾋ㭩").intern() + this.f1496e + m715("㭸謹\u1776ﾾ㬰譚\u1774ﾊ㬺譭ᜦ").intern() + this.f1497f + m715("㭸謹\u1776ﾬ㬡譩ᝫﾐ㬦譭\u175fﾚ㬱譩\u1757ﾖ㬺譲ᜦ").intern() + this.f1498g + m715("㭸謹\u1776ﾭ㬱譮\u177aﾍ㬰譗\u177aﾒ㬱謤\u173c").intern() + this.f1499h + '\'' + m715("㭸謹\u1776ﾭ㬱譮\u177aﾍ㬰識\u1776ﾐ㬡護ᝯￂ").intern() + this.f1500i + m715("㭸謹\u1776ﾲ㬱譽ᝲﾞ㬑譡ᝯﾍ㬵謤\u173c").intern() + this.f1501j + '\'' + m715("㭸謹\u1776ﾪ㬧譼ᝩﾶ㬐謤\u173c").intern() + this.f1502k + '\'' + m715("㭸謹\u1776ﾰ㬦議\u177eﾑ㬠譸ᝯﾖ㬻護ᜦ").intern() + this.l + m715("㭸謹\u1776ﾱ㬵譭ᝲﾉ㬱識\u177fﾫ㬭譩\u177eￂ").intern() + this.m + m715("㭸謹\u1776ﾶ㬧識ᝮﾋ㬻證\u1777ﾞ㬭謤").intern() + this.n + '}';
    }

    private AdSlot() {
        this.l = 2;
        this.n = true;
    }
}
