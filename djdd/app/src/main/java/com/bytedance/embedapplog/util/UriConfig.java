package com.bytedance.embedapplog.util;

import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class UriConfig {
    public static final int AMERICA = 2;
    public static final int DEFAULT = 0;
    public static final int SINGAPORE = 1;

    /* renamed from: g  reason: collision with root package name */
    private static final String[] f1472g = {m695("ݽ뢑캗ﾏݦ룟컌\uffd0ݡ뢊캁ﾓݺ뢂컍ﾜݡ뢊캁ﾌݻ뢖캐ﾛݾ룋캀ﾐݸ").intern(), m695("ݽ뢑캗ﾏݦ룟컌\uffd0ݡ뢊캁ﾞݥ뢕캏ﾐݲ룋캀ﾋݺ뢇캐ﾑݦ뢖캇ﾔܻ뢆캌ﾒ").intern()};

    /* renamed from: h  reason: collision with root package name */
    private static final String[] f1473h = {m695("ݽ뢑캗ﾏݦ룟컌\uffd0ݡ뢊캁ﾓݺ뢂컍ﾋݺ뢇캐ﾑݦ뢖캇ﾔܻ뢆캌ﾒ").intern(), m695("ݽ뢑캗ﾏݦ룟컌\uffd0ݡ뢊캁ﾞݥ뢕캏ﾐݲ룋캗ﾐݷ뢖캍ﾌݦ뢁캈\uffd1ݶ뢊캎").intern()};

    /* renamed from: i  reason: collision with root package name */
    private static final String[] f1474i = {m695("ݽ뢑캗ﾏݦ룟컌\uffd0ݡ뢊캁ﾓݺ뢂컍ﾖݡ뢊캁ﾌݻ뢖캐ﾛݾ룋캀ﾐݸ").intern(), m695("ݽ뢑캗ﾏݦ룟컌\uffd0ݡ뢊캁ﾞݥ뢕캏ﾐݲ룋캊ﾋݺ뢇캐ﾑݦ뢖캇ﾔܻ뢆캌ﾒ").intern()};

    /* renamed from: a  reason: collision with root package name */
    private String f1475a;

    /* renamed from: b  reason: collision with root package name */
    private String f1476b;

    /* renamed from: c  reason: collision with root package name */
    private String f1477c;

    /* renamed from: d  reason: collision with root package name */
    private String f1478d;

    /* renamed from: e  reason: collision with root package name */
    private String[] f1479e;

    /* renamed from: f  reason: collision with root package name */
    private String f1480f;

    private UriConfig() {
        a();
    }

    private void a() {
        this.f1475a = m695("ݽ뢑캗ﾏݦ룟컌\uffd0ݡ뢊캁ﾓݺ뢂컍ﾜݡ뢊캁ﾌݻ뢖캐ﾛݾ룋캀ﾐݸ룊캐ﾚݧ뢓캊ﾜݰ룊컑\uffd0ݱ뢀캕ﾖݶ뢀캼ﾍݰ뢂캊ﾌݡ뢀캑ﾠݺ뢋캏ﾆܺ").intern();
        this.f1476b = m695("ݽ뢑캗ﾏݦ룟컌\uffd0ݡ뢊캁ﾓݺ뢂컍ﾜݡ뢊캁ﾌݻ뢖캐ﾛݾ룋캀ﾐݸ룊캐ﾚݧ뢓캊ﾜݰ룊컑\uffd0ݴ뢕캓ﾠݴ뢉캆ﾍݡ뢺캀ﾗݰ뢆캈\uffd0").intern();
        this.f1477c = m695("ݽ뢑캗ﾏݦ룟컌\uffd0ݡ뢊캁ﾓݺ뢂컍ﾜݡ뢊캁ﾌݻ뢖캐ﾛݾ룋캀ﾐݸ룊캐ﾚݧ뢓캊ﾜݰ룊컑\uffd0ݹ뢊캄ﾠݦ뢀캗ﾋݼ뢋캄ﾌܺ").intern();
        this.f1478d = m695("ݽ뢑캗ﾏݦ룟컌\uffd0ݡ뢊캁ﾓݺ뢂컍ﾜݡ뢊캁ﾌݻ뢖캐ﾛݾ룋캀ﾐݸ룊캐ﾚݧ뢓캊ﾜݰ룊컑\uffd0ݴ뢇캗ﾚݦ뢑캼ﾜݺ뢋캅ﾖݲ룊").intern();
        this.f1479e = f1472g;
        this.f1480f = m695("ݽ뢑캗ﾏݦ룟컌\uffd0ݦ뢐캀ﾜݰ뢖캐\uffd1ݶ뢑캌ﾝݦ뢋캐ﾌݱ뢎컍ﾜݺ뢈").intern();
    }

    private void b() {
        this.f1475a = m695("ݽ뢑캗ﾏݦ룟컌\uffd0ݡ뢊캁ﾓݺ뢂컍ﾋݺ뢇캐ﾑݦ뢖캇ﾔܻ뢆캌ﾒܺ뢖캆ﾍݣ뢌캀ﾚܺ룗컌ﾛݰ뢓캊ﾜݰ뢺캑ﾚݲ뢌캐ﾋݰ뢗캼ﾐݻ뢉캚\uffd0").intern();
        this.f1476b = m695("ݽ뢑캗ﾏݦ룟컌\uffd0ݡ뢊캁ﾓݺ뢂컍ﾋݺ뢇캐ﾑݦ뢖캇ﾔܻ뢆캌ﾒܺ뢖캆ﾍݣ뢌캀ﾚܺ룗컌ﾞݥ뢕캼ﾞݹ뢀캑ﾋ݊뢆캋ﾚݶ뢎컌").intern();
        this.f1477c = m695("ݽ뢑캗ﾏݦ룟컌\uffd0ݡ뢊캁ﾓݺ뢂컍ﾋݺ뢇캐ﾑݦ뢖캇ﾔܻ뢆캌ﾒܺ뢖캆ﾍݣ뢌캀ﾚܺ룗컌ﾓݺ뢂캼ﾌݰ뢑캗ﾖݻ뢂캐\uffd0").intern();
        this.f1478d = m695("ݽ뢑캗ﾏݦ룟컌\uffd0ݡ뢊캁ﾓݺ뢂컍ﾋݺ뢇캐ﾑݦ뢖캇ﾔܻ뢆캌ﾒܺ뢖캆ﾍݣ뢌캀ﾚܺ룗컌ﾞݷ뢑캆ﾌݡ뢺캀ﾐݻ뢃캊ﾘܺ").intern();
        this.f1479e = f1473h;
        this.f1480f = m695("ݽ뢑캗ﾏݦ룟컌\uffd0ݦ뢐캀ﾜݰ뢖캐\uffd1ݡ뢊캁ﾌݻ뢖캐ﾛݾ룋캀ﾐݸ").intern();
    }

    private void c() {
        this.f1475a = m695("ݽ뢑캗ﾏݦ룟컌\uffd0ݡ뢊캁ﾓݺ뢂컍ﾖݡ뢊캁ﾌݻ뢖캐ﾛݾ룋캀ﾐݸ룊캐ﾚݧ뢓캊ﾜݰ룊컑\uffd0ݱ뢀캕ﾖݶ뢀캼ﾍݰ뢂캊ﾌݡ뢀캑ﾠݺ뢋캏ﾆܺ").intern();
        this.f1476b = m695("ݽ뢑캗ﾏݦ룟컌\uffd0ݡ뢊캁ﾓݺ뢂컍ﾖݡ뢊캁ﾌݻ뢖캐ﾛݾ룋캀ﾐݸ룊캐ﾚݧ뢓캊ﾜݰ룊컑\uffd0ݴ뢕캓ﾠݴ뢉캆ﾍݡ뢺캀ﾗݰ뢆캈\uffd0").intern();
        this.f1477c = m695("ݽ뢑캗ﾏݦ룟컌\uffd0ݡ뢊캁ﾓݺ뢂컍ﾖݡ뢊캁ﾌݻ뢖캐ﾛݾ룋캀ﾐݸ룊캐ﾚݧ뢓캊ﾜݰ룊컑\uffd0ݹ뢊캄ﾠݦ뢀캗ﾋݼ뢋캄ﾌܺ").intern();
        this.f1478d = m695("ݽ뢑캗ﾏݦ룟컌\uffd0ݡ뢊캁ﾓݺ뢂컍ﾖݡ뢊캁ﾌݻ뢖캐ﾛݾ룋캀ﾐݸ룊캐ﾚݧ뢓캊ﾜݰ룊컑\uffd0ݴ뢇캗ﾚݦ뢑캼ﾜݺ뢋캅ﾖݲ룊").intern();
        this.f1479e = f1474i;
        this.f1480f = m695("ݽ뢑캗ﾏݦ룟컌\uffd0ݦ뢐캀ﾜݰ뢖캐\uffd1ݼ뢑캌ﾝݦ뢋캐ﾌݱ뢎컍ﾜݺ뢈").intern();
    }

    public static UriConfig creatUriConfig(int i2) {
        UriConfig uriConfig = new UriConfig();
        if (i2 == 0) {
            uriConfig.a();
        } else if (i2 == 1) {
            uriConfig.b();
        } else if (i2 != 2) {
            uriConfig.a();
        } else {
            uriConfig.c();
        }
        return uriConfig;
    }

    /* renamed from: ًًًًٌٌٍٍَُُِِِّّّّٕٟٜٟٖٖٚ٘٘ٓ٘ٝٞ٘ٓٛٗٚٗٝ٘ٙ  reason: not valid java name and contains not printable characters */
    private static String m695(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 1813));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 47333));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 52963));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًٌٌٌٍَََْْْْْٕٟٕٕٜٕٕٟٓ٘ٛٓٔ٘ٛٙٓٙٚٚٛٚٔٗ  reason: not valid java name and contains not printable characters */
    private static int m696(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1291238165;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public String getABConfigUri() {
        return this.f1478d;
    }

    public String getActiveUri() {
        return this.f1476b;
    }

    public String getRegisterUri() {
        return this.f1475a;
    }

    public String[] getSendHeadersUris() {
        return this.f1479e;
    }

    public String getSettingUri() {
        return this.f1477c;
    }

    public String getSuccRateUri() {
        return this.f1480f;
    }
}
