package com.ali.auth.third.core.cookies;

import com.pgl.sys.ces.out.ISdkLite;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.TimeZone;

/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public String f941a;

    /* renamed from: b  reason: collision with root package name */
    public String f942b;

    /* renamed from: c  reason: collision with root package name */
    public String f943c;

    /* renamed from: d  reason: collision with root package name */
    public String f944d;

    /* renamed from: e  reason: collision with root package name */
    public long f945e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f946f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f947g;

    /* renamed from: ًًٌٌٍٍَُُِِِِِْٕٟٕٕٟٟٔٞٝٛٓٙٗٚٝ٘ٛٙٔٙٙٔٗٝٙ  reason: not valid java name and contains not printable characters */
    private static String m46(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 36928));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 64006));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 53616));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٍٍٍََُُُِّّّْْٕٕٜٜٖٟٖٙٔٝٔٚٝٓٔٗٙٔٝٚٗ٘ٛٝ  reason: not valid java name and contains not printable characters */
    private static int m47(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 883349356;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f943c);
        sb.append(m46("遽").intern());
        sb.append(this.f944d);
        String intern = m46("遻都").intern();
        sb.append(intern);
        sb.append(m46("逄響턝ﾞ逩難텍").intern());
        sb.append(this.f941a);
        if (this.f945e > 0) {
            sb.append(intern);
            sb.append(m46("逅奄턀ﾖ進謹턃ￂ").intern());
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(m46("逅暑턵ￓ遠謁턔ￒ逍碑턽ￒ逹奔턉ﾆ遠祈털ￅ逭恵텊ﾌ逳都텗ﾸ逍禍텗").intern(), Locale.ENGLISH);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone(m46("逇碑턤ￔ選").intern()));
            sb.append(simpleDateFormat.format(Long.valueOf(this.f945e)));
        }
        sb.append(intern);
        sb.append(m46("逐逸턄ﾗ遽").intern());
        sb.append(this.f942b);
        if (this.f946f) {
            sb.append(intern);
            sb.append(m46("逓謹턓ﾊ進謹").intern());
        }
        if (this.f947g) {
            sb.append(intern);
            sb.append(m46("逈全턄ﾏ透難턜ﾆ").intern());
        }
        return sb.toString();
    }
}
