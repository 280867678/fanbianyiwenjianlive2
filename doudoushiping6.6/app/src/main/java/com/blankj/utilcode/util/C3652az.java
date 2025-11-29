package com.blankj.utilcode.util;

import android.support.annotation.AbstractC0208af;
import com.blankj.utilcode.p116a.C3550e;
import com.tomatolive.library.utils.DateUtils;
import com.xiaomi.mipush.sdk.C16737c;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* renamed from: com.blankj.utilcode.util.az */
/* loaded from: classes2.dex */
public final class C3652az {

    /* renamed from: a */
    private static final ThreadLocal<SimpleDateFormat> f10990a = new ThreadLocal<>();

    /* renamed from: b */
    private static final String[] f10991b = {"猴", "鸡", "狗", "猪", "鼠", "牛", "虎", "兔", "龙", "蛇", "马", "羊"};

    /* renamed from: c */
    private static final int[] f10992c = {20, 19, 21, 21, 21, 22, 23, 23, 23, 24, 23, 22};

    /* renamed from: d */
    private static final String[] f10993d = {"水瓶座", "双鱼座", "白羊座", "金牛座", "双子座", "巨蟹座", "狮子座", "处女座", "天秤座", "天蝎座", "射手座", "魔羯座"};

    /* renamed from: g */
    private static long m58893g(long j, int i) {
        return j * i;
    }

    /* renamed from: d */
    private static SimpleDateFormat m58913d() {
        return m58879j("yyyy-MM-dd HH:mm:ss");
    }

    @AbstractC0208af
    /* renamed from: j */
    private static SimpleDateFormat m58879j(String str) {
        SimpleDateFormat simpleDateFormat = f10990a.get();
        if (simpleDateFormat == null) {
            simpleDateFormat = new SimpleDateFormat(str, Locale.getDefault());
            f10990a.set(simpleDateFormat);
        } else {
            simpleDateFormat.applyPattern(str);
        }
        if (simpleDateFormat != null) {
            return simpleDateFormat;
        }
        throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.TimeUtils.getDateFormat() marked by @android.support.annotation.NonNull");
    }

    private C3652az() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static String m58968a(long j) {
        return m58964a(j, m58913d());
    }

    /* renamed from: a */
    public static String m58965a(long j, @AbstractC0208af String str) {
        if (str != null) {
            return m58964a(j, m58879j(str));
        }
        throw new NullPointerException("Argument 'pattern' of type String (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static String m58964a(long j, @AbstractC0208af DateFormat dateFormat) {
        if (dateFormat != null) {
            return dateFormat.format(new Date(j));
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static long m58961a(String str) {
        return m58955a(str, m58913d());
    }

    /* renamed from: a */
    public static long m58958a(String str, @AbstractC0208af String str2) {
        if (str2 != null) {
            return m58955a(str, m58879j(str2));
        }
        throw new NullPointerException("Argument 'pattern' of type String (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static long m58955a(String str, @AbstractC0208af DateFormat dateFormat) {
        if (dateFormat != null) {
            try {
                return dateFormat.parse(str).getTime();
            } catch (ParseException e) {
                e.printStackTrace();
                return -1L;
            }
        } else {
            throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static Date m58939b(String str) {
        return m58933b(str, m58913d());
    }

    /* renamed from: b */
    public static Date m58936b(String str, @AbstractC0208af String str2) {
        if (str2 != null) {
            return m58933b(str, m58879j(str2));
        }
        throw new NullPointerException("Argument 'pattern' of type String (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static Date m58933b(String str, @AbstractC0208af DateFormat dateFormat) {
        if (dateFormat != null) {
            try {
                return dateFormat.parse(str);
            } catch (ParseException e) {
                e.printStackTrace();
                return null;
            }
        } else {
            throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static String m58951a(Date date) {
        return m58947a(date, m58913d());
    }

    /* renamed from: a */
    public static String m58948a(Date date, @AbstractC0208af String str) {
        if (str != null) {
            return m58879j(str).format(date);
        }
        throw new NullPointerException("Argument 'pattern' of type String (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static String m58947a(Date date, @AbstractC0208af DateFormat dateFormat) {
        if (dateFormat != null) {
            return dateFormat.format(date);
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static long m58930b(Date date) {
        return date.getTime();
    }

    /* renamed from: b */
    public static Date m58942b(long j) {
        return new Date(j);
    }

    /* renamed from: a */
    public static long m58957a(String str, String str2, int i) {
        return m58956a(str, str2, m58913d(), i);
    }

    /* renamed from: a */
    public static long m58956a(String str, String str2, @AbstractC0208af DateFormat dateFormat, int i) {
        if (dateFormat != null) {
            return m58888h(m58955a(str, dateFormat) - m58955a(str2, dateFormat), i);
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#2 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static long m58945a(Date date, Date date2, int i) {
        return m58888h(m58930b(date) - m58930b(date2), i);
    }

    /* renamed from: a */
    public static long m58966a(long j, long j2, int i) {
        return m58888h(j - j2, i);
    }

    /* renamed from: b */
    public static String m58935b(String str, String str2, int i) {
        return m58883i(m58955a(str, m58913d()) - m58955a(str2, m58913d()), i);
    }

    /* renamed from: b */
    public static String m58934b(String str, String str2, @AbstractC0208af DateFormat dateFormat, int i) {
        if (dateFormat != null) {
            return m58883i(m58955a(str, dateFormat) - m58955a(str2, dateFormat), i);
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#2 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static String m58927b(Date date, Date date2, int i) {
        return m58883i(m58930b(date) - m58930b(date2), i);
    }

    /* renamed from: b */
    public static String m58940b(long j, long j2, int i) {
        return m58883i(j - j2, i);
    }

    /* renamed from: a */
    public static long m58971a() {
        return System.currentTimeMillis();
    }

    /* renamed from: b */
    public static String m58944b() {
        return m58964a(System.currentTimeMillis(), m58913d());
    }

    /* renamed from: a */
    public static String m58952a(@AbstractC0208af DateFormat dateFormat) {
        if (dateFormat != null) {
            return m58964a(System.currentTimeMillis(), dateFormat);
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: c */
    public static Date m58926c() {
        return new Date();
    }

    /* renamed from: a */
    public static long m58960a(String str, int i) {
        return m58956a(str, m58944b(), m58913d(), i);
    }

    /* renamed from: a */
    public static long m58954a(String str, @AbstractC0208af DateFormat dateFormat, int i) {
        if (dateFormat != null) {
            return m58956a(str, m58952a(dateFormat), dateFormat, i);
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static long m58950a(Date date, int i) {
        return m58945a(date, new Date(), i);
    }

    /* renamed from: a */
    public static long m58967a(long j, int i) {
        return m58966a(j, System.currentTimeMillis(), i);
    }

    /* renamed from: b */
    public static String m58938b(String str, int i) {
        return m58934b(str, m58944b(), m58913d(), i);
    }

    /* renamed from: b */
    public static String m58932b(String str, @AbstractC0208af DateFormat dateFormat, int i) {
        if (dateFormat != null) {
            return m58934b(str, m58952a(dateFormat), dateFormat, i);
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static String m58929b(Date date, int i) {
        return m58927b(date, m58926c(), i);
    }

    /* renamed from: b */
    public static String m58941b(long j, int i) {
        return m58940b(j, System.currentTimeMillis(), i);
    }

    /* renamed from: c */
    public static String m58922c(String str) {
        return m58919c(str, m58913d());
    }

    /* renamed from: c */
    public static String m58919c(String str, @AbstractC0208af DateFormat dateFormat) {
        if (dateFormat != null) {
            return m58925c(m58955a(str, dateFormat));
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: c */
    public static String m58916c(Date date) {
        return m58925c(date.getTime());
    }

    /* renamed from: c */
    public static String m58925c(long j) {
        long currentTimeMillis = System.currentTimeMillis() - j;
        if (currentTimeMillis < 0) {
            return String.format("%tc", Long.valueOf(j));
        }
        if (currentTimeMillis < 1000) {
            return "刚刚";
        }
        if (currentTimeMillis < 60000) {
            return String.format(Locale.getDefault(), "%d秒前", Long.valueOf(currentTimeMillis / 1000));
        }
        if (currentTimeMillis < DateUtils.ONE_HOUR_MILLIONS) {
            return String.format(Locale.getDefault(), "%d分钟前", Long.valueOf(currentTimeMillis / 60000));
        }
        long e = m58906e();
        return j >= e ? String.format("今天%tR", Long.valueOf(j)) : j >= e - 86400000 ? String.format("昨天%tR", Long.valueOf(j)) : String.format("%tF", Long.valueOf(j));
    }

    /* renamed from: e */
    private static long m58906e() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 0);
        calendar.set(13, 0);
        calendar.set(12, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    /* renamed from: c */
    public static long m58923c(long j, long j2, int i) {
        return j + m58893g(j2, i);
    }

    /* renamed from: a */
    public static long m58959a(String str, long j, int i) {
        return m58953a(str, m58913d(), j, i);
    }

    /* renamed from: a */
    public static long m58953a(String str, @AbstractC0208af DateFormat dateFormat, long j, int i) {
        if (dateFormat != null) {
            return m58955a(str, dateFormat) + m58893g(j, i);
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static long m58949a(Date date, long j, int i) {
        return m58930b(date) + m58893g(j, i);
    }

    /* renamed from: d */
    public static String m58910d(long j, long j2, int i) {
        return m58962a(j, m58913d(), j2, i);
    }

    /* renamed from: a */
    public static String m58962a(long j, @AbstractC0208af DateFormat dateFormat, long j2, int i) {
        if (dateFormat != null) {
            return m58964a(j + m58893g(j2, i), dateFormat);
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static String m58937b(String str, long j, int i) {
        return m58931b(str, m58913d(), j, i);
    }

    /* renamed from: b */
    public static String m58931b(String str, @AbstractC0208af DateFormat dateFormat, long j, int i) {
        if (dateFormat != null) {
            return m58964a(m58955a(str, dateFormat) + m58893g(j, i), dateFormat);
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static String m58928b(Date date, long j, int i) {
        return m58946a(date, m58913d(), j, i);
    }

    /* renamed from: a */
    public static String m58946a(Date date, @AbstractC0208af DateFormat dateFormat, long j, int i) {
        if (dateFormat != null) {
            return m58964a(m58930b(date) + m58893g(j, i), dateFormat);
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: e */
    public static Date m58903e(long j, long j2, int i) {
        return m58942b(j + m58893g(j2, i));
    }

    /* renamed from: c */
    public static Date m58920c(String str, long j, int i) {
        return m58917c(str, m58913d(), j, i);
    }

    /* renamed from: c */
    public static Date m58917c(String str, @AbstractC0208af DateFormat dateFormat, long j, int i) {
        if (dateFormat != null) {
            return m58942b(m58955a(str, dateFormat) + m58893g(j, i));
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: c */
    public static Date m58914c(Date date, long j, int i) {
        return m58942b(m58930b(date) + m58893g(j, i));
    }

    /* renamed from: c */
    public static long m58924c(long j, int i) {
        return m58923c(m58971a(), j, i);
    }

    /* renamed from: d */
    public static String m58911d(long j, int i) {
        return m58963a(j, m58913d(), i);
    }

    /* renamed from: a */
    public static String m58963a(long j, @AbstractC0208af DateFormat dateFormat, int i) {
        if (dateFormat != null) {
            return m58962a(m58971a(), dateFormat, j, i);
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: e */
    public static Date m58904e(long j, int i) {
        return m58903e(m58971a(), j, i);
    }

    /* renamed from: d */
    public static boolean m58909d(String str) {
        return m58912d(m58955a(str, m58913d()));
    }

    /* renamed from: d */
    public static boolean m58908d(String str, @AbstractC0208af DateFormat dateFormat) {
        if (dateFormat != null) {
            return m58912d(m58955a(str, dateFormat));
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: d */
    public static boolean m58907d(Date date) {
        return m58912d(date.getTime());
    }

    /* renamed from: d */
    public static boolean m58912d(long j) {
        long e = m58906e();
        return j >= e && j < e + 86400000;
    }

    /* renamed from: e */
    public static boolean m58902e(String str) {
        return m58900e(m58933b(str, m58913d()));
    }

    /* renamed from: e */
    public static boolean m58901e(String str, @AbstractC0208af DateFormat dateFormat) {
        if (dateFormat != null) {
            return m58900e(m58933b(str, dateFormat));
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: e */
    public static boolean m58900e(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        return m58970a(calendar.get(1));
    }

    /* renamed from: e */
    public static boolean m58905e(long j) {
        return m58900e(m58942b(j));
    }

    /* renamed from: a */
    public static boolean m58970a(int i) {
        return (i % 4 == 0 && i % 100 != 0) || i % 400 == 0;
    }

    /* renamed from: f */
    public static String m58897f(String str) {
        return m58895f(m58933b(str, m58913d()));
    }

    /* renamed from: f */
    public static String m58896f(String str, @AbstractC0208af DateFormat dateFormat) {
        if (dateFormat != null) {
            return m58895f(m58933b(str, dateFormat));
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: f */
    public static String m58895f(Date date) {
        return new SimpleDateFormat("E", Locale.CHINA).format(date);
    }

    /* renamed from: f */
    public static String m58899f(long j) {
        return m58895f(new Date(j));
    }

    /* renamed from: g */
    public static String m58892g(String str) {
        return m58890g(m58933b(str, m58913d()));
    }

    /* renamed from: g */
    public static String m58891g(String str, @AbstractC0208af DateFormat dateFormat) {
        if (dateFormat != null) {
            return m58890g(m58933b(str, dateFormat));
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: g */
    public static String m58890g(Date date) {
        return new SimpleDateFormat("EEEE", Locale.US).format(date);
    }

    /* renamed from: g */
    public static String m58894g(long j) {
        return m58890g(new Date(j));
    }

    /* renamed from: c */
    public static int m58921c(String str, int i) {
        return m58915c(m58933b(str, m58913d()), i);
    }

    /* renamed from: c */
    public static int m58918c(String str, @AbstractC0208af DateFormat dateFormat, int i) {
        if (dateFormat != null) {
            return m58915c(m58933b(str, dateFormat), i);
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: c */
    public static int m58915c(Date date, int i) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        return calendar.get(i);
    }

    /* renamed from: f */
    public static int m58898f(long j, int i) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        return calendar.get(i);
    }

    /* renamed from: h */
    public static String m58887h(String str) {
        return m58885h(m58933b(str, m58913d()));
    }

    /* renamed from: h */
    public static String m58886h(String str, @AbstractC0208af DateFormat dateFormat) {
        if (dateFormat != null) {
            return m58885h(m58933b(str, dateFormat));
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: h */
    public static String m58885h(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        return f10991b[calendar.get(1) % 12];
    }

    /* renamed from: h */
    public static String m58889h(long j) {
        return m58885h(m58942b(j));
    }

    /* renamed from: b */
    public static String m58943b(int i) {
        return f10991b[i % 12];
    }

    /* renamed from: i */
    public static String m58882i(String str) {
        return m58880i(m58933b(str, m58913d()));
    }

    /* renamed from: i */
    public static String m58881i(String str, @AbstractC0208af DateFormat dateFormat) {
        if (dateFormat != null) {
            return m58880i(m58933b(str, dateFormat));
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: i */
    public static String m58880i(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        return m58969a(calendar.get(2) + 1, calendar.get(5));
    }

    /* renamed from: i */
    public static String m58884i(long j) {
        return m58880i(m58942b(j));
    }

    /* renamed from: a */
    public static String m58969a(int i, int i2) {
        String[] strArr = f10993d;
        int i3 = i - 1;
        if (i2 < f10992c[i3]) {
            i3 = (i + 10) % 12;
        }
        return strArr[i3];
    }

    /* renamed from: h */
    private static long m58888h(long j, int i) {
        return j / i;
    }

    /* renamed from: i */
    private static String m58883i(long j, int i) {
        if (i <= 0) {
            return null;
        }
        int min = Math.min(i, 5);
        String[] strArr = {"天", "小时", "分钟", "秒", "毫秒"};
        if (j == 0) {
            return 0 + strArr[min - 1];
        }
        StringBuilder sb = new StringBuilder();
        if (j < 0) {
            sb.append(C16737c.f52603s);
            j = -j;
        }
        int[] iArr = {C3550e.f10645e, C3550e.f10644d, C3550e.f10643c, 1000, 1};
        for (int i2 = 0; i2 < min; i2++) {
            if (j >= iArr[i2]) {
                long j2 = j / iArr[i2];
                j -= iArr[i2] * j2;
                sb.append(j2);
                sb.append(strArr[i2]);
            }
        }
        return sb.toString();
    }
}
