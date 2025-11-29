package com.blankj.utilcode.util;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import androidx.exifinterface.media.ExifInterface;
import com.blankj.utilcode.constant.TimeConstants;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* compiled from: TimeUtils.java */
/* renamed from: com.blankj.utilcode.util.bc */
/* loaded from: classes.dex */
public final class C1956bc {

    /* renamed from: a */
    private static final ThreadLocal<Map<String, SimpleDateFormat>> f12751a = new ThreadLocal<Map<String, SimpleDateFormat>>() { // from class: com.blankj.utilcode.util.bc.1
        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public Map<String, SimpleDateFormat> initialValue() {
            return new HashMap();
        }
    };

    /* renamed from: b */
    private static final String[] f12752b = {"猴", "鸡", "狗", "猪", "鼠", "牛", "虎", "兔", "龙", "蛇", "马", "羊"};

    /* renamed from: c */
    private static final int[] f12753c = {20, 19, 21, 21, 21, 22, 23, 23, 23, 24, 23, 22};

    /* renamed from: d */
    private static final String[] f12754d = {"水瓶座", "双鱼座", "白羊座", "金牛座", "双子座", "巨蟹座", "狮子座", "处女座", "天秤座", "天蝎座", "射手座", "魔羯座"};

    /* renamed from: h */
    private static long m30084h(long j, int i) {
        return j * i;
    }

    /* renamed from: f */
    private static SimpleDateFormat m30097f() {
        return m30160a("yyyy-MM-dd HH:mm:ss");
    }

    @SuppressLint({"SimpleDateFormat"})
    /* renamed from: a */
    public static SimpleDateFormat m30160a(String str) {
        Map<String, SimpleDateFormat> map = f12751a.get();
        SimpleDateFormat simpleDateFormat = map.get(str);
        if (simpleDateFormat != null) {
            return simpleDateFormat;
        }
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(str);
        map.put(str, simpleDateFormat2);
        return simpleDateFormat2;
    }

    private C1956bc() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static String m30167a(long j) {
        return m30163a(j, m30097f());
    }

    /* renamed from: a */
    public static String m30164a(long j, @NonNull String str) {
        if (str != null) {
            return m30163a(j, m30160a(str));
        }
        throw new NullPointerException("Argument 'pattern' of type String (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static String m30163a(long j, @NonNull DateFormat dateFormat) {
        if (dateFormat != null) {
            return dateFormat.format(new Date(j));
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static long m30138b(String str) {
        return m30154a(str, m30097f());
    }

    /* renamed from: a */
    public static long m30157a(String str, @NonNull String str2) {
        if (str2 != null) {
            return m30154a(str, m30160a(str2));
        }
        throw new NullPointerException("Argument 'pattern' of type String (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static long m30154a(String str, @NonNull DateFormat dateFormat) {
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

    /* renamed from: c */
    public static Date m30120c(String str) {
        return m30132b(str, m30097f());
    }

    /* renamed from: b */
    public static Date m30135b(String str, @NonNull String str2) {
        if (str2 != null) {
            return m30132b(str, m30160a(str2));
        }
        throw new NullPointerException("Argument 'pattern' of type String (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static Date m30132b(String str, @NonNull DateFormat dateFormat) {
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
    public static String m30150a(Date date) {
        return m30146a(date, m30097f());
    }

    /* renamed from: a */
    public static String m30147a(Date date, @NonNull String str) {
        if (str != null) {
            return m30160a(str).format(date);
        }
        throw new NullPointerException("Argument 'pattern' of type String (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static String m30146a(Date date, @NonNull DateFormat dateFormat) {
        if (dateFormat != null) {
            return dateFormat.format(date);
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static long m30129b(Date date) {
        return date.getTime();
    }

    /* renamed from: b */
    public static Date m30141b(long j) {
        return new Date(j);
    }

    /* renamed from: a */
    public static long m30156a(String str, String str2, int i) {
        return m30155a(str, str2, m30097f(), i);
    }

    /* renamed from: a */
    public static long m30155a(String str, String str2, @NonNull DateFormat dateFormat, int i) {
        if (dateFormat != null) {
            return m30079i(m30154a(str, dateFormat) - m30154a(str2, dateFormat), i);
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#2 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static long m30144a(Date date, Date date2, int i) {
        return m30079i(m30129b(date) - m30129b(date2), i);
    }

    /* renamed from: a */
    public static long m30165a(long j, long j2, int i) {
        return m30079i(j - j2, i);
    }

    /* renamed from: b */
    public static String m30134b(String str, String str2, int i) {
        return m30089g(m30154a(str, m30097f()) - m30154a(str2, m30097f()), i);
    }

    /* renamed from: b */
    public static String m30133b(String str, String str2, @NonNull DateFormat dateFormat, int i) {
        if (dateFormat != null) {
            return m30089g(m30154a(str, dateFormat) - m30154a(str2, dateFormat), i);
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#2 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static String m30126b(Date date, Date date2, int i) {
        return m30089g(m30129b(date) - m30129b(date2), i);
    }

    /* renamed from: b */
    public static String m30139b(long j, long j2, int i) {
        return m30089g(j - j2, i);
    }

    /* renamed from: a */
    public static long m30170a() {
        return System.currentTimeMillis();
    }

    /* renamed from: b */
    public static String m30143b() {
        return m30163a(System.currentTimeMillis(), m30097f());
    }

    /* renamed from: a */
    public static String m30151a(@NonNull DateFormat dateFormat) {
        if (dateFormat != null) {
            return m30163a(System.currentTimeMillis(), dateFormat);
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: c */
    public static Date m30125c() {
        return new Date();
    }

    /* renamed from: a */
    public static long m30159a(String str, int i) {
        return m30155a(str, m30143b(), m30097f(), i);
    }

    /* renamed from: a */
    public static long m30153a(String str, @NonNull DateFormat dateFormat, int i) {
        if (dateFormat != null) {
            return m30155a(str, m30151a(dateFormat), dateFormat, i);
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static long m30149a(Date date, int i) {
        return m30144a(date, new Date(), i);
    }

    /* renamed from: a */
    public static long m30166a(long j, int i) {
        return m30165a(j, System.currentTimeMillis(), i);
    }

    /* renamed from: b */
    public static String m30137b(String str, int i) {
        return m30133b(str, m30143b(), m30097f(), i);
    }

    /* renamed from: b */
    public static String m30131b(String str, @NonNull DateFormat dateFormat, int i) {
        if (dateFormat != null) {
            return m30133b(str, m30151a(dateFormat), dateFormat, i);
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static String m30128b(Date date, int i) {
        return m30126b(date, m30125c(), i);
    }

    /* renamed from: b */
    public static String m30140b(long j, int i) {
        return m30139b(j, System.currentTimeMillis(), i);
    }

    /* renamed from: d */
    public static String m30107d(String str) {
        return m30117c(str, m30097f());
    }

    /* renamed from: c */
    public static String m30117c(String str, @NonNull DateFormat dateFormat) {
        if (dateFormat != null) {
            return m30123c(m30154a(str, dateFormat));
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: c */
    public static String m30114c(Date date) {
        return m30123c(date.getTime());
    }

    /* renamed from: c */
    public static String m30123c(long j) {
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
        if (currentTimeMillis < 3600000) {
            return String.format(Locale.getDefault(), "%d分钟前", Long.valueOf(currentTimeMillis / 60000));
        }
        long g = m30091g();
        return j >= g ? String.format("今天%tR", Long.valueOf(j)) : j >= g - 86400000 ? String.format("昨天%tR", Long.valueOf(j)) : String.format("%tF", Long.valueOf(j));
    }

    /* renamed from: g */
    private static long m30091g() {
        Calendar instance = Calendar.getInstance();
        instance.set(11, 0);
        instance.set(13, 0);
        instance.set(12, 0);
        instance.set(14, 0);
        return instance.getTimeInMillis();
    }

    /* renamed from: c */
    public static long m30121c(long j, long j2, int i) {
        return j + m30084h(j2, i);
    }

    /* renamed from: a */
    public static long m30158a(String str, long j, int i) {
        return m30152a(str, m30097f(), j, i);
    }

    /* renamed from: a */
    public static long m30152a(String str, @NonNull DateFormat dateFormat, long j, int i) {
        if (dateFormat != null) {
            return m30154a(str, dateFormat) + m30084h(j, i);
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static long m30148a(Date date, long j, int i) {
        return m30129b(date) + m30084h(j, i);
    }

    /* renamed from: d */
    public static String m30108d(long j, long j2, int i) {
        return m30161a(j, m30097f(), j2, i);
    }

    /* renamed from: a */
    public static String m30161a(long j, @NonNull DateFormat dateFormat, long j2, int i) {
        if (dateFormat != null) {
            return m30163a(j + m30084h(j2, i), dateFormat);
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static String m30136b(String str, long j, int i) {
        return m30130b(str, m30097f(), j, i);
    }

    /* renamed from: b */
    public static String m30130b(String str, @NonNull DateFormat dateFormat, long j, int i) {
        if (dateFormat != null) {
            return m30163a(m30154a(str, dateFormat) + m30084h(j, i), dateFormat);
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static String m30127b(Date date, long j, int i) {
        return m30145a(date, m30097f(), j, i);
    }

    /* renamed from: a */
    public static String m30145a(Date date, @NonNull DateFormat dateFormat, long j, int i) {
        if (dateFormat != null) {
            return m30163a(m30129b(date) + m30084h(j, i), dateFormat);
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: e */
    public static Date m30101e(long j, long j2, int i) {
        return m30141b(j + m30084h(j2, i));
    }

    /* renamed from: c */
    public static Date m30118c(String str, long j, int i) {
        return m30115c(str, m30097f(), j, i);
    }

    /* renamed from: c */
    public static Date m30115c(String str, @NonNull DateFormat dateFormat, long j, int i) {
        if (dateFormat != null) {
            return m30141b(m30154a(str, dateFormat) + m30084h(j, i));
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: c */
    public static Date m30112c(Date date, long j, int i) {
        return m30141b(m30129b(date) + m30084h(j, i));
    }

    /* renamed from: c */
    public static long m30122c(long j, int i) {
        return m30121c(m30170a(), j, i);
    }

    /* renamed from: d */
    public static String m30109d(long j, int i) {
        return m30162a(j, m30097f(), i);
    }

    /* renamed from: a */
    public static String m30162a(long j, @NonNull DateFormat dateFormat, int i) {
        if (dateFormat != null) {
            return m30161a(m30170a(), dateFormat, j, i);
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: e */
    public static Date m30102e(long j, int i) {
        return m30101e(m30170a(), j, i);
    }

    /* renamed from: e */
    public static boolean m30100e(String str) {
        return m30110d(m30154a(str, m30097f()));
    }

    /* renamed from: d */
    public static boolean m30106d(String str, @NonNull DateFormat dateFormat) {
        if (dateFormat != null) {
            return m30110d(m30154a(str, dateFormat));
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: d */
    public static boolean m30105d(Date date) {
        return m30110d(date.getTime());
    }

    /* renamed from: d */
    public static boolean m30110d(long j) {
        long g = m30091g();
        return j >= g && j < g + 86400000;
    }

    /* renamed from: f */
    public static boolean m30094f(String str) {
        return m30098e(m30132b(str, m30097f()));
    }

    /* renamed from: e */
    public static boolean m30099e(String str, @NonNull DateFormat dateFormat) {
        if (dateFormat != null) {
            return m30098e(m30132b(str, dateFormat));
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: e */
    public static boolean m30098e(Date date) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(date);
        return m30169a(instance.get(1));
    }

    /* renamed from: e */
    public static boolean m30103e(long j) {
        return m30098e(m30141b(j));
    }

    /* renamed from: a */
    public static boolean m30169a(int i) {
        return (i % 4 == 0 && i % 100 != 0) || i % 400 == 0;
    }

    /* renamed from: g */
    public static String m30088g(String str) {
        return m30092f(m30132b(str, m30097f()));
    }

    /* renamed from: f */
    public static String m30093f(String str, @NonNull DateFormat dateFormat) {
        if (dateFormat != null) {
            return m30092f(m30132b(str, dateFormat));
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: f */
    public static String m30092f(Date date) {
        return new SimpleDateFormat(ExifInterface.f6153em, Locale.CHINA).format(date);
    }

    /* renamed from: f */
    public static String m30096f(long j) {
        return m30092f(new Date(j));
    }

    /* renamed from: h */
    public static String m30083h(String str) {
        return m30086g(m30132b(str, m30097f()));
    }

    /* renamed from: g */
    public static String m30087g(String str, @NonNull DateFormat dateFormat) {
        if (dateFormat != null) {
            return m30086g(m30132b(str, dateFormat));
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: g */
    public static String m30086g(Date date) {
        return new SimpleDateFormat("EEEE", Locale.US).format(date);
    }

    /* renamed from: g */
    public static String m30090g(long j) {
        return m30086g(new Date(j));
    }

    /* renamed from: d */
    public static boolean m30111d() {
        return Calendar.getInstance().get(9) == 0;
    }

    /* renamed from: i */
    public static boolean m30078i(String str) {
        return m30116c(str, m30097f(), 9) == 0;
    }

    /* renamed from: h */
    public static boolean m30082h(String str, @NonNull DateFormat dateFormat) {
        if (dateFormat != null) {
            return m30116c(str, dateFormat, 9) == 0;
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: h */
    public static boolean m30081h(Date date) {
        return m30113c(date, 9) == 0;
    }

    /* renamed from: h */
    public static boolean m30085h(long j) {
        return m30095f(j, 9) == 0;
    }

    /* renamed from: e */
    public static boolean m30104e() {
        return !m30111d();
    }

    /* renamed from: j */
    public static boolean m30074j(String str) {
        return !m30078i(str);
    }

    /* renamed from: i */
    public static boolean m30077i(String str, @NonNull DateFormat dateFormat) {
        if (dateFormat != null) {
            return !m30082h(str, dateFormat);
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: i */
    public static boolean m30076i(Date date) {
        return !m30081h(date);
    }

    /* renamed from: i */
    public static boolean m30080i(long j) {
        return !m30085h(j);
    }

    /* renamed from: b */
    public static int m30142b(int i) {
        return Calendar.getInstance().get(i);
    }

    /* renamed from: c */
    public static int m30119c(String str, int i) {
        return m30113c(m30132b(str, m30097f()), i);
    }

    /* renamed from: c */
    public static int m30116c(String str, @NonNull DateFormat dateFormat, int i) {
        if (dateFormat != null) {
            return m30113c(m30132b(str, dateFormat), i);
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: c */
    public static int m30113c(Date date, int i) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(date);
        return instance.get(i);
    }

    /* renamed from: f */
    public static int m30095f(long j, int i) {
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis(j);
        return instance.get(i);
    }

    /* renamed from: k */
    public static String m30070k(String str) {
        return m30072j(m30132b(str, m30097f()));
    }

    /* renamed from: j */
    public static String m30073j(String str, @NonNull DateFormat dateFormat) {
        if (dateFormat != null) {
            return m30072j(m30132b(str, dateFormat));
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: j */
    public static String m30072j(Date date) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(date);
        return f12752b[instance.get(1) % 12];
    }

    /* renamed from: j */
    public static String m30075j(long j) {
        return m30072j(m30141b(j));
    }

    /* renamed from: c */
    public static String m30124c(int i) {
        return f12752b[i % 12];
    }

    /* renamed from: l */
    public static String m30067l(String str) {
        return m30068k(m30132b(str, m30097f()));
    }

    /* renamed from: k */
    public static String m30069k(String str, @NonNull DateFormat dateFormat) {
        if (dateFormat != null) {
            return m30068k(m30132b(str, dateFormat));
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: k */
    public static String m30068k(Date date) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(date);
        return m30168a(instance.get(2) + 1, instance.get(5));
    }

    /* renamed from: k */
    public static String m30071k(long j) {
        return m30068k(m30141b(j));
    }

    /* renamed from: a */
    public static String m30168a(int i, int i2) {
        String[] strArr = f12754d;
        int i3 = i - 1;
        if (i2 < f12753c[i3]) {
            i3 = (i + 10) % 12;
        }
        return strArr[i3];
    }

    /* renamed from: i */
    private static long m30079i(long j, int i) {
        return j / i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public static String m30089g(long j, int i) {
        if (i <= 0) {
            return null;
        }
        int min = Math.min(i, 5);
        String[] strArr = {"天", "小时", "分钟", "秒", "毫秒"};
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i2 == 0) {
            return 0 + strArr[min - 1];
        }
        StringBuilder sb = new StringBuilder();
        if (i2 < 0) {
            sb.append("-");
            j = -j;
        }
        int[] iArr = {TimeConstants.f12256e, TimeConstants.f12255d, TimeConstants.f12254c, 1000, 1};
        for (int i3 = 0; i3 < min; i3++) {
            if (j >= iArr[i3]) {
                long j2 = j / iArr[i3];
                j -= iArr[i3] * j2;
                sb.append(j2);
                sb.append(strArr[i3]);
            }
        }
        return sb.toString();
    }
}
