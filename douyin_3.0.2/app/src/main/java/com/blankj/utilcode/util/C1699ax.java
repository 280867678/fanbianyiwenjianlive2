package com.blankj.utilcode.util;

import androidx.annotation.NonNull;
import androidx.exifinterface.media.ExifInterface;
import com.blankj.utilcode.constant.TimeConstants;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* compiled from: TimeUtils.java */
/* renamed from: com.blankj.utilcode.util.ax */
/* loaded from: classes.dex */
public final class C1699ax {

    /* renamed from: a */
    private static final ThreadLocal<SimpleDateFormat> f11050a = new ThreadLocal<>();

    /* renamed from: b */
    private static final String[] f11051b = {"猴", "鸡", "狗", "猪", "鼠", "牛", "虎", "兔", "龙", "蛇", "马", "羊"};

    /* renamed from: c */
    private static final int[] f11052c = {20, 19, 21, 21, 21, 22, 23, 23, 23, 24, 23, 22};

    /* renamed from: d */
    private static final String[] f11053d = {"水瓶座", "双鱼座", "白羊座", "金牛座", "双子座", "巨蟹座", "狮子座", "处女座", "天秤座", "天蝎座", "射手座", "魔羯座"};

    /* renamed from: g */
    private static long m26620g(long j, int i) {
        return j * i;
    }

    /* renamed from: d */
    private static SimpleDateFormat m26640d() {
        SimpleDateFormat simpleDateFormat = f11050a.get();
        if (simpleDateFormat != null) {
            return simpleDateFormat;
        }
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
        f11050a.set(simpleDateFormat2);
        return simpleDateFormat2;
    }

    private C1699ax() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static String m26691a(long j) {
        return m26688a(j, m26640d());
    }

    /* renamed from: a */
    public static String m26688a(long j, @NonNull DateFormat dateFormat) {
        if (dateFormat != null) {
            return dateFormat.format(new Date(j));
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static long m26685a(String str) {
        return m26680a(str, m26640d());
    }

    /* renamed from: a */
    public static long m26680a(String str, @NonNull DateFormat dateFormat) {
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
    public static Date m26665b(String str) {
        return m26660b(str, m26640d());
    }

    /* renamed from: b */
    public static Date m26660b(String str, @NonNull DateFormat dateFormat) {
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
    public static String m26676a(Date date) {
        return m26673a(date, m26640d());
    }

    /* renamed from: a */
    public static String m26673a(Date date, @NonNull DateFormat dateFormat) {
        if (dateFormat != null) {
            return dateFormat.format(date);
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static long m26657b(Date date) {
        return date.getTime();
    }

    /* renamed from: b */
    public static Date m26668b(long j) {
        return new Date(j);
    }

    /* renamed from: a */
    public static long m26682a(String str, String str2, int i) {
        return m26681a(str, str2, m26640d(), i);
    }

    /* renamed from: a */
    public static long m26681a(String str, String str2, @NonNull DateFormat dateFormat, int i) {
        if (dateFormat != null) {
            return m26615h(m26680a(str, dateFormat) - m26680a(str2, dateFormat), i);
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#2 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static long m26671a(Date date, Date date2, int i) {
        return m26615h(m26657b(date) - m26657b(date2), i);
    }

    /* renamed from: a */
    public static long m26689a(long j, long j2, int i) {
        return m26615h(j - j2, i);
    }

    /* renamed from: b */
    public static String m26662b(String str, String str2, int i) {
        return m26610i(m26680a(str, m26640d()) - m26680a(str2, m26640d()), i);
    }

    /* renamed from: b */
    public static String m26661b(String str, String str2, @NonNull DateFormat dateFormat, int i) {
        if (dateFormat != null) {
            return m26610i(m26680a(str, dateFormat) - m26680a(str2, dateFormat), i);
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#2 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static String m26654b(Date date, Date date2, int i) {
        return m26610i(m26657b(date) - m26657b(date2), i);
    }

    /* renamed from: b */
    public static String m26666b(long j, long j2, int i) {
        return m26610i(j - j2, i);
    }

    /* renamed from: a */
    public static long m26694a() {
        return System.currentTimeMillis();
    }

    /* renamed from: b */
    public static String m26670b() {
        return m26688a(System.currentTimeMillis(), m26640d());
    }

    /* renamed from: a */
    public static String m26677a(@NonNull DateFormat dateFormat) {
        if (dateFormat != null) {
            return m26688a(System.currentTimeMillis(), dateFormat);
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: c */
    public static Date m26653c() {
        return new Date();
    }

    /* renamed from: a */
    public static long m26684a(String str, int i) {
        return m26681a(str, m26670b(), m26640d(), i);
    }

    /* renamed from: a */
    public static long m26679a(String str, @NonNull DateFormat dateFormat, int i) {
        if (dateFormat != null) {
            return m26681a(str, m26677a(dateFormat), dateFormat, i);
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static long m26675a(Date date, int i) {
        return m26671a(date, new Date(), i);
    }

    /* renamed from: a */
    public static long m26690a(long j, int i) {
        return m26689a(j, System.currentTimeMillis(), i);
    }

    /* renamed from: b */
    public static String m26664b(String str, int i) {
        return m26661b(str, m26670b(), m26640d(), i);
    }

    /* renamed from: b */
    public static String m26659b(String str, @NonNull DateFormat dateFormat, int i) {
        if (dateFormat != null) {
            return m26661b(str, m26677a(dateFormat), dateFormat, i);
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static String m26656b(Date date, int i) {
        return m26654b(date, m26653c(), i);
    }

    /* renamed from: b */
    public static String m26667b(long j, int i) {
        return m26666b(j, System.currentTimeMillis(), i);
    }

    /* renamed from: c */
    public static String m26649c(String str) {
        return m26646c(str, m26640d());
    }

    /* renamed from: c */
    public static String m26646c(String str, @NonNull DateFormat dateFormat) {
        if (dateFormat != null) {
            return m26652c(m26680a(str, dateFormat));
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: c */
    public static String m26643c(Date date) {
        return m26652c(date.getTime());
    }

    /* renamed from: c */
    public static String m26652c(long j) {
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
        long e = m26633e();
        return j >= e ? String.format("今天%tR", Long.valueOf(j)) : j >= e - 86400000 ? String.format("昨天%tR", Long.valueOf(j)) : String.format("%tF", Long.valueOf(j));
    }

    /* renamed from: e */
    private static long m26633e() {
        Calendar instance = Calendar.getInstance();
        instance.set(11, 0);
        instance.set(13, 0);
        instance.set(12, 0);
        instance.set(14, 0);
        return instance.getTimeInMillis();
    }

    /* renamed from: c */
    public static long m26650c(long j, long j2, int i) {
        return j + m26620g(j2, i);
    }

    /* renamed from: a */
    public static long m26683a(String str, long j, int i) {
        return m26678a(str, m26640d(), j, i);
    }

    /* renamed from: a */
    public static long m26678a(String str, @NonNull DateFormat dateFormat, long j, int i) {
        if (dateFormat != null) {
            return m26680a(str, dateFormat) + m26620g(j, i);
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static long m26674a(Date date, long j, int i) {
        return m26657b(date) + m26620g(j, i);
    }

    /* renamed from: d */
    public static String m26637d(long j, long j2, int i) {
        return m26686a(j, m26640d(), j2, i);
    }

    /* renamed from: a */
    public static String m26686a(long j, @NonNull DateFormat dateFormat, long j2, int i) {
        if (dateFormat != null) {
            return m26688a(j + m26620g(j2, i), dateFormat);
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static String m26663b(String str, long j, int i) {
        return m26658b(str, m26640d(), j, i);
    }

    /* renamed from: b */
    public static String m26658b(String str, @NonNull DateFormat dateFormat, long j, int i) {
        if (dateFormat != null) {
            return m26688a(m26680a(str, dateFormat) + m26620g(j, i), dateFormat);
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static String m26655b(Date date, long j, int i) {
        return m26672a(date, m26640d(), j, i);
    }

    /* renamed from: a */
    public static String m26672a(Date date, @NonNull DateFormat dateFormat, long j, int i) {
        if (dateFormat != null) {
            return m26688a(m26657b(date) + m26620g(j, i), dateFormat);
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: e */
    public static Date m26630e(long j, long j2, int i) {
        return m26668b(j + m26620g(j2, i));
    }

    /* renamed from: c */
    public static Date m26647c(String str, long j, int i) {
        return m26644c(str, m26640d(), j, i);
    }

    /* renamed from: c */
    public static Date m26644c(String str, @NonNull DateFormat dateFormat, long j, int i) {
        if (dateFormat != null) {
            return m26668b(m26680a(str, dateFormat) + m26620g(j, i));
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: c */
    public static Date m26641c(Date date, long j, int i) {
        return m26668b(m26657b(date) + m26620g(j, i));
    }

    /* renamed from: c */
    public static long m26651c(long j, int i) {
        return m26650c(m26694a(), j, i);
    }

    /* renamed from: d */
    public static String m26638d(long j, int i) {
        return m26687a(j, m26640d(), i);
    }

    /* renamed from: a */
    public static String m26687a(long j, @NonNull DateFormat dateFormat, int i) {
        if (dateFormat != null) {
            return m26686a(m26694a(), dateFormat, j, i);
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: e */
    public static Date m26631e(long j, int i) {
        return m26630e(m26694a(), j, i);
    }

    /* renamed from: d */
    public static boolean m26636d(String str) {
        return m26639d(m26680a(str, m26640d()));
    }

    /* renamed from: d */
    public static boolean m26635d(String str, @NonNull DateFormat dateFormat) {
        if (dateFormat != null) {
            return m26639d(m26680a(str, dateFormat));
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: d */
    public static boolean m26634d(Date date) {
        return m26639d(date.getTime());
    }

    /* renamed from: d */
    public static boolean m26639d(long j) {
        long e = m26633e();
        return j >= e && j < e + 86400000;
    }

    /* renamed from: e */
    public static boolean m26629e(String str) {
        return m26627e(m26660b(str, m26640d()));
    }

    /* renamed from: e */
    public static boolean m26628e(String str, @NonNull DateFormat dateFormat) {
        if (dateFormat != null) {
            return m26627e(m26660b(str, dateFormat));
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: e */
    public static boolean m26627e(Date date) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(date);
        return m26693a(instance.get(1));
    }

    /* renamed from: e */
    public static boolean m26632e(long j) {
        return m26627e(m26668b(j));
    }

    /* renamed from: a */
    public static boolean m26693a(int i) {
        return (i % 4 == 0 && i % 100 != 0) || i % 400 == 0;
    }

    /* renamed from: f */
    public static String m26624f(String str) {
        return m26622f(m26660b(str, m26640d()));
    }

    /* renamed from: f */
    public static String m26623f(String str, @NonNull DateFormat dateFormat) {
        if (dateFormat != null) {
            return m26622f(m26660b(str, dateFormat));
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: f */
    public static String m26622f(Date date) {
        return new SimpleDateFormat(ExifInterface.f4742eg, Locale.CHINA).format(date);
    }

    /* renamed from: f */
    public static String m26626f(long j) {
        return m26622f(new Date(j));
    }

    /* renamed from: g */
    public static String m26619g(String str) {
        return m26617g(m26660b(str, m26640d()));
    }

    /* renamed from: g */
    public static String m26618g(String str, @NonNull DateFormat dateFormat) {
        if (dateFormat != null) {
            return m26617g(m26660b(str, dateFormat));
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: g */
    public static String m26617g(Date date) {
        return new SimpleDateFormat("EEEE", Locale.US).format(date);
    }

    /* renamed from: g */
    public static String m26621g(long j) {
        return m26617g(new Date(j));
    }

    /* renamed from: c */
    public static int m26648c(String str, int i) {
        return m26642c(m26660b(str, m26640d()), i);
    }

    /* renamed from: c */
    public static int m26645c(String str, @NonNull DateFormat dateFormat, int i) {
        if (dateFormat != null) {
            return m26642c(m26660b(str, dateFormat), i);
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: c */
    public static int m26642c(Date date, int i) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(date);
        return instance.get(i);
    }

    /* renamed from: f */
    public static int m26625f(long j, int i) {
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis(j);
        return instance.get(i);
    }

    /* renamed from: h */
    public static String m26614h(String str) {
        return m26612h(m26660b(str, m26640d()));
    }

    /* renamed from: h */
    public static String m26613h(String str, @NonNull DateFormat dateFormat) {
        if (dateFormat != null) {
            return m26612h(m26660b(str, dateFormat));
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: h */
    public static String m26612h(Date date) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(date);
        return f11051b[instance.get(1) % 12];
    }

    /* renamed from: h */
    public static String m26616h(long j) {
        return m26612h(m26668b(j));
    }

    /* renamed from: b */
    public static String m26669b(int i) {
        return f11051b[i % 12];
    }

    /* renamed from: i */
    public static String m26609i(String str) {
        return m26607i(m26660b(str, m26640d()));
    }

    /* renamed from: i */
    public static String m26608i(String str, @NonNull DateFormat dateFormat) {
        if (dateFormat != null) {
            return m26607i(m26660b(str, dateFormat));
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: i */
    public static String m26607i(Date date) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(date);
        return m26692a(instance.get(2) + 1, instance.get(5));
    }

    /* renamed from: i */
    public static String m26611i(long j) {
        return m26607i(m26668b(j));
    }

    /* renamed from: a */
    public static String m26692a(int i, int i2) {
        String[] strArr = f11053d;
        int i3 = i - 1;
        if (i2 < f11052c[i3]) {
            i3 = (i + 10) % 12;
        }
        return strArr[i3];
    }

    /* renamed from: h */
    private static long m26615h(long j, int i) {
        return j / i;
    }

    /* renamed from: i */
    private static String m26610i(long j, int i) {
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
        int[] iArr = {TimeConstants.f10731e, TimeConstants.f10730d, TimeConstants.f10729c, 1000, 1};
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
