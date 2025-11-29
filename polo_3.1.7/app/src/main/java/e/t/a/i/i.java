package e.t.a.i;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.format.DateFormat;
import com.slzhibo.library.R$array;
import com.slzhibo.library.R$string;
import com.slzhibo.library.utils.NumberUtils;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import e.b.a.b.r;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Formatter;
import java.util.Locale;

/* compiled from: DateUtils.java */
/* loaded from: classes2.dex */
public class i {

    /* renamed from: a  reason: collision with root package name */
    public static String f13887a = "yyyy-MM-dd";

    /* renamed from: b  reason: collision with root package name */
    public static String f13888b = "yyyy-MM-dd HH:mm:ss";

    /* renamed from: c  reason: collision with root package name */
    public static StringBuilder f13889c = new StringBuilder();

    /* renamed from: d  reason: collision with root package name */
    public static Formatter f13890d = new Formatter(f13889c, Locale.getDefault());

    public static String a(Date date, String str) {
        return new SimpleDateFormat(str).format(date);
    }

    public static String b(String str) {
        Calendar instance = Calendar.getInstance();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(f13888b);
        instance.add(13, NumberUtils.string2int(str));
        return simpleDateFormat.format(instance.getTime());
    }

    public static String c(long j) {
        long j2 = j / 1000;
        long j3 = j2 % 60;
        long j4 = (j2 / 60) % 60;
        long j5 = j2 / 3600;
        f13889c.setLength(0);
        return j5 > 0 ? f13890d.format("%d'%02d'%02d'", Long.valueOf(j5), Long.valueOf(j4), Long.valueOf(j3)).toString() : f13890d.format("%02d'%02d'", Long.valueOf(j4), Long.valueOf(j3)).toString();
    }

    public static String d(long j) {
        f13889c.setLength(0);
        return f13890d.format("%02d:%02d", Long.valueOf(j / 60), Long.valueOf(j % 60)).toString();
    }

    public static String e(long j) {
        long j2 = j % 60;
        long j3 = (j / 60) % 60;
        long j4 = j / 3600;
        f13889c.setLength(0);
        return j4 > 0 ? f13890d.format("%d:%02d:%02d", Long.valueOf(j4), Long.valueOf(j3), Long.valueOf(j2)).toString() : f13890d.format("%02d:%02d", Long.valueOf(j3), Long.valueOf(j2)).toString();
    }

    public static String f(long j) {
        long j2 = j / 1000;
        long j3 = j2 % 60;
        long j4 = (j2 / 60) % 60;
        long j5 = j2 / 3600;
        f13889c.setLength(0);
        return j5 > 0 ? f13890d.format("%d:%02d:%02d", Long.valueOf(j5), Long.valueOf(j4), Long.valueOf(j3)).toString() : f13890d.format("%02d:%02d", Long.valueOf(j4), Long.valueOf(j3)).toString();
    }

    public static Date a(Date date, int i2) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(date);
        instance.add(5, i2);
        return instance.getTime();
    }

    public static Date d(String str, String str2) {
        Date date = new Date();
        try {
            return new SimpleDateFormat(str2).parse(str);
        } catch (ParseException e2) {
            e2.printStackTrace();
            return date;
        }
    }

    public static String b(long j) {
        if (j == 0) {
            return "";
        }
        Date date = new Date(j);
        Date date2 = new Date();
        long time = date2.getTime() - date.getTime();
        int a2 = a(date, new Date());
        if (time <= 600000) {
            return e0.a(R$string.fq_just_now);
        }
        if (time < 3600000) {
            return (time / 60000) + e0.a(R$string.fq_minute_ago);
        } else if (a2 == 0) {
            return (time / 3600000) + e0.a(R$string.fq_hour_ago);
        } else if (a2 == -1) {
            return (time / 3600000) + e0.a(R$string.fq_hour_ago);
        } else if (!b(date, date2) || a2 >= -1) {
            return DateFormat.format("yyyy-MM-dd", date).toString();
        } else {
            return (time / 86400000) + e0.a(R$string.fq_day_ago);
        }
    }

    public static long a(Object obj, Object obj2) {
        Date a2 = a(obj);
        Date a3 = a(obj2);
        return (a3.getTime() - a2.getTime()) / 86400000;
    }

    public static String e(String str) {
        long string2long = NumberUtils.string2long(str) * 1000;
        if (string2long == 0) {
            return "";
        }
        return new SimpleDateFormat(f13888b).format(new Date(string2long));
    }

    public static String c(String str) {
        return new SimpleDateFormat(str).format(new Date());
    }

    public static Date f(String str) {
        if (str == null || str.equals("")) {
            return null;
        }
        try {
            return new SimpleDateFormat(f13887a).parse(str);
        } catch (ParseException unused) {
            return d(str, "yyyyMMdd");
        }
    }

    @SuppressLint({"SimpleDateFormat"})
    public static SimpleDateFormat d(String str) {
        if (str == null) {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        }
        return new SimpleDateFormat(str);
    }

    public static String c(String str, String str2) {
        return a(str, str2);
    }

    public static Date a(Object obj) {
        if (obj instanceof Date) {
            return (Date) obj;
        }
        if (obj instanceof String) {
            return f((String) obj);
        }
        return new Date();
    }

    public static String a(long j) {
        String str;
        long j2 = j / TbsDownloadConfig.DEFAULT_RETRY_INTERVAL_SEC;
        long j3 = (j % TbsDownloadConfig.DEFAULT_RETRY_INTERVAL_SEC) / 3600;
        long j4 = (j % 3600) / 60;
        long j5 = j % 60;
        if (j2 > 0) {
            str = j2 + "天";
        } else if (j3 > 0) {
            str = j3 + "小时";
        } else if (j4 > 0) {
            str = j4 + "分钟";
        } else {
            str = j5 + "秒";
        }
        return "剩余" + str;
    }

    public static boolean b(Date date, Date date2) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(date);
        int i2 = instance.get(1);
        Calendar instance2 = Calendar.getInstance();
        instance2.setTime(date2);
        return i2 == instance2.get(1);
    }

    public static Date b(String str, String str2) {
        if (str == null) {
            return null;
        }
        if (str2 == null || str2.equals("")) {
            str2 = "yyyy-MM-dd HH:mm:ss";
        }
        return d(str2).parse(str, new ParsePosition(0));
    }

    public static int a(Date date, Date date2) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(date);
        int i2 = instance.get(6);
        Calendar instance2 = Calendar.getInstance();
        instance2.setTime(date2);
        return i2 - instance2.get(6);
    }

    public static String b(Context context, long j) {
        if (context == null) {
            return "";
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy年MM月dd日");
        Calendar instance = Calendar.getInstance();
        instance.set(11, 0);
        instance.set(13, 0);
        instance.set(12, 0);
        instance.set(14, 0);
        long timeInMillis = instance.getTimeInMillis();
        String[] stringArray = context.getResources().getStringArray(R$array.fq_date_time_format_label_tips);
        if (j >= timeInMillis) {
            return stringArray[0];
        }
        if (j >= timeInMillis - 86400000) {
            return stringArray[1];
        }
        if (b(new Date(timeInMillis), new Date(j))) {
            return new SimpleDateFormat("MM月dd日").format(new Date(j));
        }
        return simpleDateFormat.format(new Date(j));
    }

    public static Calendar a(String str) {
        Date b2 = b(str, "yyyy-MM-dd");
        Calendar instance = Calendar.getInstance();
        instance.setTime(b2);
        return instance;
    }

    public static String a(Context context, long j) {
        if (context == null) {
            return "";
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MM月dd日 HH:mm");
        Calendar instance = Calendar.getInstance();
        instance.set(11, 0);
        instance.set(13, 0);
        instance.set(12, 0);
        instance.set(14, 0);
        long timeInMillis = instance.getTimeInMillis();
        String[] stringArray = context.getResources().getStringArray(R$array.fq_date_time_format_tips);
        if (j >= timeInMillis) {
            return String.format(stringArray[0], Long.valueOf(j));
        }
        if (j >= timeInMillis - 86400000) {
            return String.format(stringArray[1], Long.valueOf(j));
        }
        long j2 = timeInMillis - 172800000;
        return j >= j2 ? String.format(stringArray[2], Long.valueOf(j)) : (j >= j2 || j < timeInMillis - 1471228928) ? String.format(stringArray[3], Long.valueOf(j)) : simpleDateFormat.format(new Date(j));
    }

    public static String b(long j, String str) {
        return a(j * 1000, str);
    }

    public static String a(String str, String str2) {
        return b(NumberUtils.string2long(str), str2);
    }

    public static String a(long j, String str) {
        return r.a(j, new SimpleDateFormat(str));
    }
}
