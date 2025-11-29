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
/* loaded from: classes.dex */
public final class d1 {

    /* renamed from: a  reason: collision with root package name */
    private static final ThreadLocal<Map<String, SimpleDateFormat>> f3563a = new a();

    /* renamed from: b  reason: collision with root package name */
    private static final String[] f3564b = {"猴", "鸡", "狗", "猪", "鼠", "牛", "虎", "兔", "龙", "蛇", "马", "羊"};

    /* renamed from: c  reason: collision with root package name */
    private static final int[] f3565c = {20, 19, 21, 21, 21, 22, 23, 23, 23, 24, 23, 22};

    /* renamed from: d  reason: collision with root package name */
    private static final String[] f3566d = {"水瓶座", "双鱼座", "白羊座", "金牛座", "双子座", "巨蟹座", "狮子座", "处女座", "天秤座", "天蝎座", "射手座", "摩羯座"};

    /* compiled from: TimeUtils.java */
    /* loaded from: classes.dex */
    static class a extends ThreadLocal<Map<String, SimpleDateFormat>> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        public Map<String, SimpleDateFormat> initialValue() {
            return new HashMap();
        }
    }

    private d1() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    private static SimpleDateFormat a() {
        return d("yyyy-MM-dd HH:mm:ss");
    }

    public static long b(String str, @NonNull String str2) {
        if (str2 != null) {
            return k(str, d(str2));
        }
        throw new NullPointerException("Argument 'pattern' of type String (#1 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static long c() {
        return System.currentTimeMillis();
    }

    @SuppressLint({"SimpleDateFormat"})
    public static SimpleDateFormat d(String str) {
        Map<String, SimpleDateFormat> map = f3563a.get();
        SimpleDateFormat simpleDateFormat = map.get(str);
        if (simpleDateFormat != null) {
            return simpleDateFormat;
        }
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(str);
        map.put(str, simpleDateFormat2);
        return simpleDateFormat2;
    }

    public static long e(long j, long j2, int i) {
        return h(j - j2, i);
    }

    public static String f(Date date) {
        return new SimpleDateFormat("EEEE", Locale.US).format(date);
    }

    public static boolean g(String str, @NonNull DateFormat dateFormat) {
        if (dateFormat != null) {
            return i(j(str, dateFormat));
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static boolean h(String str) {
        return i(j(str, a()));
    }

    private static long i(long j, int i) {
        return j * i;
    }

    public static boolean i(String str, @NonNull DateFormat dateFormat) {
        if (dateFormat != null) {
            return i(k(str, dateFormat));
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static Date j(String str, @NonNull DateFormat dateFormat) {
        if (dateFormat != null) {
            try {
                return dateFormat.parse(str);
            } catch (ParseException e) {
                e.printStackTrace();
                return null;
            }
        } else {
            throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public static String k(long j) {
        return a(j, a());
    }

    public static long l(String str) {
        return k(str, a());
    }

    public static String a(long j, @NonNull String str) {
        if (str != null) {
            return a(j, d(str));
        }
        throw new NullPointerException("Argument 'pattern' of type String (#1 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static String c(String str) {
        return c(str, a());
    }

    public static long e(long j, int i) {
        return e(j, System.currentTimeMillis(), i);
    }

    public static boolean f() {
        return Calendar.getInstance().get(9) == 0;
    }

    public static boolean h(Date date) {
        return c(date, 9) == 0;
    }

    public static long k(String str, @NonNull DateFormat dateFormat) {
        if (dateFormat != null) {
            try {
                return dateFormat.parse(str).getTime();
            } catch (ParseException e) {
                e.printStackTrace();
                return -1L;
            }
        } else {
            throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public static String b(Date date) {
        return a(date, a());
    }

    public static String c(String str, @NonNull DateFormat dateFormat) {
        if (dateFormat != null) {
            return c(k(str, dateFormat));
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static String e(Date date) {
        return c(date.getTime());
    }

    public static boolean g(long j) {
        return i(j(j));
    }

    public static boolean h(String str, @NonNull DateFormat dateFormat) {
        if (dateFormat != null) {
            return !f(str, dateFormat);
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static boolean i(long j) {
        long e = e();
        return j >= e && j < e + 86400000;
    }

    public static String a(long j, @NonNull DateFormat dateFormat) {
        if (dateFormat != null) {
            return dateFormat.format(new Date(j));
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static long b(String str, String str2, int i) {
        return b(str, str2, a(), i);
    }

    private static long e() {
        Calendar instance = Calendar.getInstance();
        instance.set(11, 0);
        instance.set(13, 0);
        instance.set(12, 0);
        instance.set(14, 0);
        return instance.getTimeInMillis();
    }

    public static boolean f(String str, @NonNull DateFormat dateFormat) {
        if (dateFormat != null) {
            return c(str, dateFormat, 9) == 0;
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static boolean g(String str) {
        return c(str, a(), 9) == 0;
    }

    public static boolean i(Date date) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(date);
        return c(instance.get(1));
    }

    public static Date j(long j) {
        return new Date(j);
    }

    public static long b(String str, String str2, @NonNull DateFormat dateFormat, int i) {
        if (dateFormat != null) {
            return h(k(str, dateFormat) - k(str2, dateFormat), i);
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#2 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static String c(long j) {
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
        long e = e();
        return j >= e ? String.format("今天%tR", Long.valueOf(j)) : j >= e - 86400000 ? String.format("昨天%tR", Long.valueOf(j)) : String.format("%tF", Long.valueOf(j));
    }

    public static String d() {
        return a(System.currentTimeMillis(), a());
    }

    public static boolean g() {
        return !f();
    }

    public static boolean h(long j) {
        return !f(j);
    }

    public static boolean j(String str) {
        return i(k(str, a()));
    }

    public static Date k(String str) {
        return j(str, a());
    }

    public static Date a(String str, @NonNull String str2) {
        if (str2 != null) {
            return j(str, d(str2));
        }
        throw new NullPointerException("Argument 'pattern' of type String (#1 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static String d(long j, long j2, int i) {
        return a(j, a(), j2, i);
    }

    public static boolean f(long j) {
        return f(j, 9) == 0;
    }

    public static String g(Date date) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(date);
        return a(instance.get(2) + 1, instance.get(5));
    }

    private static long h(long j, int i) {
        return j / i;
    }

    public static boolean j(Date date) {
        return !h(date);
    }

    public static boolean k(Date date) {
        return i(date.getTime());
    }

    public static long b(Date date, Date date2, int i) {
        return h(a(date) - a(date2), i);
    }

    public static String d(long j, int i) {
        return a(j, a(), i);
    }

    public static int f(long j, int i) {
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis(j);
        return instance.get(i);
    }

    public static String a(Date date, @NonNull String str) {
        if (str != null) {
            return d(str).format(date);
        }
        throw new NullPointerException("Argument 'pattern' of type String (#1 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static String b(long j, long j2, int i) {
        return g(j - j2, i);
    }

    public static String d(String str, @NonNull DateFormat dateFormat) {
        if (dateFormat != null) {
            return f(j(str, dateFormat));
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static boolean i(String str) {
        return !g(str);
    }

    public static Date b() {
        return new Date();
    }

    public static String a(Date date, @NonNull DateFormat dateFormat) {
        if (dateFormat != null) {
            return dateFormat.format(date);
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static long b(String str, int i) {
        return b(str, d(), a(), i);
    }

    public static String d(long j) {
        return f(new Date(j));
    }

    public static String e(String str) {
        return f(j(str, a()));
    }

    public static String f(String str) {
        return g(j(str, a()));
    }

    public static long b(String str, @NonNull DateFormat dateFormat, int i) {
        if (dateFormat != null) {
            return b(str, a(dateFormat), dateFormat, i);
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static String d(Date date) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(date);
        return f3564b[instance.get(1) % 12];
    }

    public static String e(String str, @NonNull DateFormat dateFormat) {
        if (dateFormat != null) {
            return g(j(str, dateFormat));
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String g(long j, int i) {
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
        int[] iArr = {TimeConstants.e, TimeConstants.f3444d, TimeConstants.f3443c, 1000, 1};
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

    public static long a(Date date) {
        return date.getTime();
    }

    public static String a(String str, String str2, int i) {
        return g(k(str, a()) - k(str2, a()), i);
    }

    public static long b(Date date, int i) {
        return b(date, new Date(), i);
    }

    public static long c(long j, long j2, int i) {
        return j + i(j2, i);
    }

    public static String e(long j) {
        return g(j(j));
    }

    public static String b(long j, int i) {
        return b(j, System.currentTimeMillis(), i);
    }

    public static String c(String str, long j, int i) {
        return c(str, a(), j, i);
    }

    public static String a(String str, String str2, @NonNull DateFormat dateFormat, int i) {
        if (dateFormat != null) {
            return g(k(str, dateFormat) - k(str2, dateFormat), i);
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#2 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static long b(String str, long j, int i) {
        return b(str, a(), j, i);
    }

    public static String c(String str, @NonNull DateFormat dateFormat, long j, int i) {
        if (dateFormat != null) {
            return a(k(str, dateFormat) + i(j, i), dateFormat);
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static long b(String str, @NonNull DateFormat dateFormat, long j, int i) {
        if (dateFormat != null) {
            return k(str, dateFormat) + i(j, i);
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static String c(Date date, long j, int i) {
        return a(date, a(), j, i);
    }

    public static String a(Date date, Date date2, int i) {
        return g(a(date) - a(date2), i);
    }

    public static long b(Date date, long j, int i) {
        return a(date) + i(j, i);
    }

    public static long c(long j, int i) {
        return c(c(), j, i);
    }

    public static String a(@NonNull DateFormat dateFormat) {
        if (dateFormat != null) {
            return a(System.currentTimeMillis(), dateFormat);
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static int b(int i) {
        return Calendar.getInstance().get(i);
    }

    public static boolean c(int i) {
        return (i % 4 == 0 && i % 100 != 0) || i % 400 == 0;
    }

    public static String c(Date date) {
        return new SimpleDateFormat(ExifInterface.S4, Locale.CHINA).format(date);
    }

    public static String a(String str, int i) {
        return a(str, d(), a(), i);
    }

    public static String b(String str) {
        return d(j(str, a()));
    }

    public static int c(String str, int i) {
        return c(j(str, a()), i);
    }

    public static String a(String str, @NonNull DateFormat dateFormat, int i) {
        if (dateFormat != null) {
            return a(str, a(dateFormat), dateFormat, i);
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static String b(String str, @NonNull DateFormat dateFormat) {
        if (dateFormat != null) {
            return d(j(str, dateFormat));
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static int c(String str, @NonNull DateFormat dateFormat, int i) {
        if (dateFormat != null) {
            return c(j(str, dateFormat), i);
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static String a(Date date, int i) {
        return a(date, b(), i);
    }

    public static String b(long j) {
        return d(j(j));
    }

    public static int c(Date date, int i) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(date);
        return instance.get(i);
    }

    public static String a(long j, @NonNull DateFormat dateFormat, long j2, int i) {
        if (dateFormat != null) {
            return a(j + i(j2, i), dateFormat);
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static String a(Date date, @NonNull DateFormat dateFormat, long j, int i) {
        if (dateFormat != null) {
            return a(a(date) + i(j, i), dateFormat);
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static Date a(long j, long j2, int i) {
        return j(j + i(j2, i));
    }

    public static Date a(String str, long j, int i) {
        return a(str, a(), j, i);
    }

    public static Date a(String str, @NonNull DateFormat dateFormat, long j, int i) {
        if (dateFormat != null) {
            return j(k(str, dateFormat) + i(j, i));
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static Date a(Date date, long j, int i) {
        return j(a(date) + i(j, i));
    }

    public static String a(long j, @NonNull DateFormat dateFormat, int i) {
        if (dateFormat != null) {
            return a(c(), dateFormat, j, i);
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static Date a(long j, int i) {
        return a(c(), j, i);
    }

    public static String a(String str) {
        return c(j(str, a()));
    }

    public static String a(String str, @NonNull DateFormat dateFormat) {
        if (dateFormat != null) {
            return c(j(str, dateFormat));
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static String a(long j) {
        return c(new Date(j));
    }

    public static String a(int i) {
        return f3564b[i % 12];
    }

    public static String a(int i, int i2) {
        String[] strArr = f3566d;
        int i3 = i - 1;
        if (i2 < f3565c[i3]) {
            i3 = (i + 10) % 12;
        }
        return strArr[i3];
    }
}
