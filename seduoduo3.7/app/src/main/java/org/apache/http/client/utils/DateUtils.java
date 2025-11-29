package org.apache.http.client.utils;

import com.shuyu.gsyvideoplayer.video.base.GSYVideoView;
import java.lang.ref.SoftReference;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public final class DateUtils {

    /* renamed from: b */
    public static final Date f42746b;

    /* renamed from: a */
    public static final String[] f42745a = {"EEE, dd MMM yyyy HH:mm:ss zzz", "EEE, dd-MMM-yy HH:mm:ss zzz", "EEE MMM d HH:mm:ss yyyy"};

    /* renamed from: c */
    public static final TimeZone f42747c = TimeZone.getTimeZone("GMT");

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public static final class DateFormatHolder {

        /* renamed from: a */
        public static final ThreadLocal<SoftReference<Map<String, SimpleDateFormat>>> f42748a = new ThreadLocal<>();

        /* renamed from: a */
        public static SimpleDateFormat m1950a(String str) {
            SoftReference<Map<String, SimpleDateFormat>> softReference = f42748a.get();
            Map<String, SimpleDateFormat> map = softReference == null ? null : softReference.get();
            if (map == null) {
                map = new HashMap<>();
                f42748a.set(new SoftReference<>(map));
            }
            SimpleDateFormat simpleDateFormat = map.get(str);
            if (simpleDateFormat != null) {
                return simpleDateFormat;
            }
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(str, Locale.US);
            simpleDateFormat2.setTimeZone(TimeZone.getTimeZone("GMT"));
            map.put(str, simpleDateFormat2);
            return simpleDateFormat2;
        }
    }

    static {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeZone(f42747c);
        calendar.set(GSYVideoView.CHANGE_DELAY_TIME, 0, 1, 0, 0, 0);
        calendar.set(14, 0);
        f42746b = calendar.getTime();
    }

    /* renamed from: a */
    public static Date m1955a(String str) {
        return m1953a(str, null, null);
    }

    /* renamed from: a */
    public static Date m1954a(String str, String[] strArr) {
        return m1953a(str, strArr, null);
    }

    /* renamed from: a */
    public static Date m1953a(String str, String[] strArr, Date date) {
        Args.m475a(str, "Date value");
        if (strArr == null) {
            strArr = f42745a;
        }
        if (date == null) {
            date = f42746b;
        }
        if (str.length() > 1 && str.startsWith("'") && str.endsWith("'")) {
            str = str.substring(1, str.length() - 1);
        }
        for (String str2 : strArr) {
            SimpleDateFormat a = DateFormatHolder.m1950a(str2);
            a.set2DigitYearStart(date);
            ParsePosition parsePosition = new ParsePosition(0);
            Date parse = a.parse(str, parsePosition);
            if (parsePosition.getIndex() != 0) {
                return parse;
            }
        }
        return null;
    }

    /* renamed from: a */
    public static String m1952a(Date date) {
        return m1951a(date, "EEE, dd MMM yyyy HH:mm:ss zzz");
    }

    /* renamed from: a */
    public static String m1951a(Date date, String str) {
        Args.m475a(date, "Date");
        Args.m475a(str, "Pattern");
        return DateFormatHolder.m1950a(str).format(date);
    }
}
