package p067e.blankj.utilcode.util;

import android.support.annotation.NonNull;
import com.amazonaws.mobileconnectors.p009s3.transferutility.TransferUtilityOptions;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* renamed from: e.b.a.b.r */
/* loaded from: classes.dex */
public final class TimeUtils {

    /* renamed from: a */
    public static final ThreadLocal<SimpleDateFormat> f12160a = new ThreadLocal<>();

    static {
        new String[]{"猴", "鸡", "狗", "猪", "鼠", "牛", "虎", "兔", "龙", "蛇", "马", "羊"};
        new String[]{"水瓶座", "双鱼座", "白羊座", "金牛座", "双子座", "巨蟹座", "狮子座", "处女座", "天秤座", "天蝎座", "射手座", "魔羯座"};
    }

    /* renamed from: a */
    public static SimpleDateFormat m10224a() {
        return m10218a("yyyy-MM-dd HH:mm:ss");
    }

    /* renamed from: b */
    public static long m10217b() {
        Calendar instance = Calendar.getInstance();
        instance.set(11, 0);
        instance.set(13, 0);
        instance.set(12, 0);
        instance.set(14, 0);
        return instance.getTimeInMillis();
    }

    /* renamed from: c */
    public static String m10214c(long j) {
        return m10219a(j, m10224a());
    }

    /* renamed from: a */
    public static SimpleDateFormat m10218a(String str) {
        SimpleDateFormat simpleDateFormat = f12160a.get();
        if (simpleDateFormat == null) {
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(str, Locale.getDefault());
            f12160a.set(simpleDateFormat2);
            return simpleDateFormat2;
        }
        simpleDateFormat.applyPattern(str);
        return simpleDateFormat;
    }

    /* renamed from: a */
    public static String m10220a(long j, @NonNull String str) {
        if (str != null) {
            return m10219a(j, m10218a(str));
        }
        throw new NullPointerException("Argument 'pattern' of type String (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static boolean m10216b(long j) {
        long b = m10217b();
        return j >= b && j < b + 86400000;
    }

    /* renamed from: a */
    public static String m10219a(long j, @NonNull DateFormat dateFormat) {
        if (dateFormat != null) {
            return dateFormat.format(new Date(j));
        }
        throw new NullPointerException("Argument 'format' of type DateFormat (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static String m10215b(long j, int i) {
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
            sb.append("-");
            j = -j;
        }
        int[] iArr = {86400000, 3600000, TransferUtilityOptions.MILLIS_IN_MINUTE, 1000, 1};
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

    /* renamed from: a */
    public static String m10221a(long j, long j2, int i) {
        return m10215b(j - j2, i);
    }

    /* renamed from: a */
    public static String m10222a(long j, int i) {
        return m10221a(j, System.currentTimeMillis(), i);
    }

    /* renamed from: a */
    public static String m10223a(long j) {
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
        long b = m10217b();
        return j >= b ? String.format("今天%tR", Long.valueOf(j)) : j >= b - 86400000 ? String.format("昨天%tR", Long.valueOf(j)) : String.format("%tF", Long.valueOf(j));
    }
}
