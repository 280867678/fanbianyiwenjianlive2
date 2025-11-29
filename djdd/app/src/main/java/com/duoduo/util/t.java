package com.duoduo.util;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import com.duoduo.util.v0.a;
import com.pgl.sys.ces.out.ISdkLite;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* compiled from: KwDate.java */
/* loaded from: classes.dex */
public class t extends Date {
    public static final int COMPARE_AFTER_TODAY = 2;
    public static final int COMPARE_BEFORE_TODAY = 0;
    public static final int COMPARE_FORMAT_ERROR = -1;
    public static final int COMPARE_TODAY = 1;
    public static final int T_DAY = 86400;
    public static final int T_HOUR = 3600;
    public static final int T_MINUTE = 60;
    public static final int T_MONTH = 2592000;
    public static final long T_MS_DAY = 86400000;
    public static final long T_MS_HOUR = 3600000;
    public static final long T_MS_MINUTE = 60000;
    public static final long T_MS_MONTH = -1702967296;
    public static final long T_MS_SECOND = 1000;
    public static final long T_MS_WEEK = 604800000;
    public static final long T_MS_YEAR = 1471228928;
    public static final int T_SECOND = 1;
    public static final int T_WEEK = 604800;
    public static final int T_YEAR = 31536000;

    /* renamed from: a  reason: collision with root package name */
    private static final long f4993a = 1;

    public t() {
    }

    public static String f(String str) {
        t tVar = new t(str);
        t tVar2 = new t();
        Long valueOf = Long.valueOf(tVar2.a(tVar, 1));
        if (valueOf.longValue() < 60) {
            return k0.b(m4088(-1946421876));
        }
        if (valueOf.longValue() < 3600) {
            return (valueOf.longValue() / 60) + k0.b(m4088(-1946421885));
        } else if (valueOf.longValue() < 86400) {
            return (valueOf.longValue() / 3600) + k0.b(m4088(-1946421886));
        } else if (valueOf.longValue() < 259200) {
            return (valueOf.longValue() / 86400) + k0.b(m4088(-1946421887));
        } else if (tVar.getYear() == tVar2.getYear()) {
            return tVar.d();
        } else {
            return tVar.b();
        }
    }

    /* renamed from: ًًٌٍٍٍَِِّّّْْٕٖٟٟٕٟٟٜٜٕٛٚٞ٘ٝٚ٘ٙٔٞٞٝٛٝٝٓ  reason: not valid java name and contains not printable characters */
    private static String m4087(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 43460));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 41476));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 30709));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٍٍٍََََََُُِّّّْْٖٕٕٝٔٛٙٞٛ٘ٔٗٔ٘ٙٗٓٛٝٚ  reason: not valid java name and contains not printable characters */
    private static int m4088(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-2013183756);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public final t a(int i2) {
        setTime(getTime() - (i2 * 1000));
        return this;
    }

    public final t b(int i2) {
        setTime(getTime() + (i2 * 1000));
        return this;
    }

    public final String c(String str) {
        return new SimpleDateFormat(str, Locale.CHINA).format((Date) this);
    }

    public final String d() {
        return c(m4087("ꦉꉉ矘ﾛꦠ").intern());
    }

    @SuppressLint({"SimpleDateFormat"})
    public String e() {
        return new SimpleDateFormat(m4087("ꦽꉽ瞌ﾆꦉꉉ瞑ﾛ").intern()).format(Calendar.getInstance().getTime());
    }

    public t(String str) {
        b(str);
    }

    public static String d(String str) {
        return str.startsWith(new t().b().substring(0, 4)) ? str.substring(5) : str;
    }

    public final t a(int i2, int i3) {
        a(i2 * i3);
        return this;
    }

    public final t b(int i2, int i3) {
        b(i2 * i3);
        return this;
    }

    public static String e(String str) {
        return new SimpleDateFormat(str, Locale.getDefault()).format(new Date());
    }

    public final long a(Date date, int i2) {
        return a(this, date, i2);
    }

    public final String b() {
        return c(m4087("ꦽꉽ瞌ﾆ\ua9e9ꉉ瞸ￒꦠꉠ").intern());
    }

    public final String c() {
        return c(m4087("ꦽꉽ瞌ﾆ\ua9e9ꉉ瞸ￒꦠꉠ矕ﾷꦌꈾ瞘ﾒ\ua9feꉷ瞆").intern());
    }

    public static long a(Date date, Date date2, int i2) {
        return ((date.getTime() - date2.getTime()) / 1000) / i2;
    }

    public final String b(long j2) {
        return new SimpleDateFormat(m4087("ꦉꉉჽﾛꦠ쟡矕ﾷꦌꈾ瞘ﾒ").intern(), Locale.CHINA).format(new Date(j2));
    }

    public final boolean a(String str, String str2) {
        try {
            setTime(new SimpleDateFormat(str2, Locale.CHINA).parse(str).getTime());
            return true;
        } catch (ParseException e2) {
            e2.printStackTrace();
            System.out.println(str);
            return false;
        }
    }

    public final boolean b(String str) {
        return a(str, str.length() > 10 ? m4087("ꦽꉽ瞌ﾆ\ua9e9ꉉ瞸ￒꦠꉠ矕ﾷꦌꈾ瞘ﾒ\ua9feꉷ瞆").intern() : m4087("ꦽꉽ瞌ﾆ\ua9e9ꉉ瞸ￒꦠꉠ").intern());
    }

    public final String a(long j2) {
        return new SimpleDateFormat(m4087("ꦌꉌ矏ﾒꦩ").intern(), Locale.CHINA).format(new Date(j2));
    }

    public long a() {
        Calendar instance = Calendar.getInstance();
        instance.setTime(new Date());
        instance.set(11, 0);
        instance.set(12, 0);
        instance.set(13, 0);
        return instance.getTime().getTime();
    }

    public static String f() {
        return e(m4087("ꦽꉽ瞌ﾆ\ua9e9ꉉ瞸ￒꦠꉠ矕\uffdfꦌꉌ矏ﾒꦩꈾ瞆ﾌ").intern());
    }

    public int a(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        try {
            long parseLong = Long.parseLong(str);
            long parseLong2 = Long.parseLong(e());
            if (parseLong < f4993a) {
                return -1;
            }
            if (parseLong2 == parseLong) {
                return 1;
            }
            return parseLong2 > parseLong ? 0 : 2;
        } catch (Exception e2) {
            a.a(m4087("ꦏꉳ瞱ﾞꦰꉡ").intern(), e2);
            return -1;
        }
    }
}
