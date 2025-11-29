package com.google.android.material.datepicker;

import android.annotation.TargetApi;
import android.content.res.Resources;
import android.icu.text.DateFormat;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.C3162R;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public class UtcDates {

    /* renamed from: a */
    public static AtomicReference<TimeSource> f22784a = new AtomicReference<>();

    /* renamed from: a */
    public static Calendar m20893a(Calendar calendar) {
        Calendar b = m20890b(calendar);
        Calendar f = m20882f();
        f.set(b.get(1), b.get(2), b.get(5));
        return f;
    }

    /* renamed from: b */
    public static TimeSource m20891b() {
        TimeSource timeSource = f22784a.get();
        return timeSource == null ? TimeSource.m20901b() : timeSource;
    }

    /* renamed from: c */
    public static TimeZone m20888c() {
        return TimeZone.getTimeZone("UTC");
    }

    /* renamed from: d */
    public static Calendar m20886d() {
        Calendar a = m20891b().m20903a();
        a.set(11, 0);
        a.set(12, 0);
        a.set(13, 0);
        a.set(14, 0);
        a.setTimeZone(m20888c());
        return a;
    }

    @TargetApi(24)
    /* renamed from: e */
    public static android.icu.util.TimeZone m20884e() {
        return android.icu.util.TimeZone.getTimeZone("UTC");
    }

    /* renamed from: f */
    public static Calendar m20882f() {
        return m20890b((Calendar) null);
    }

    @TargetApi(24)
    /* renamed from: g */
    public static DateFormat m20880g(Locale locale) {
        return m20894a("yMMMEd", locale);
    }

    /* renamed from: c */
    public static java.text.DateFormat m20887c(Locale locale) {
        return m20899a(0, locale);
    }

    /* renamed from: e */
    public static java.text.DateFormat m20883e(Locale locale) {
        SimpleDateFormat simpleDateFormat = (SimpleDateFormat) m20885d(locale);
        simpleDateFormat.applyPattern(m20896a(simpleDateFormat.toPattern()));
        return simpleDateFormat;
    }

    @TargetApi(24)
    /* renamed from: f */
    public static DateFormat m20881f(Locale locale) {
        return m20894a("yMMMd", locale);
    }

    /* renamed from: b */
    public static Calendar m20890b(@Nullable Calendar calendar) {
        Calendar calendar2 = Calendar.getInstance(m20888c());
        if (calendar == null) {
            calendar2.clear();
        } else {
            calendar2.setTimeInMillis(calendar.getTimeInMillis());
        }
        return calendar2;
    }

    @TargetApi(24)
    /* renamed from: b */
    public static DateFormat m20889b(Locale locale) {
        return m20894a("MMMEd", locale);
    }

    /* renamed from: a */
    public static long m20898a(long j) {
        Calendar f = m20882f();
        f.setTimeInMillis(j);
        return m20893a(f).getTimeInMillis();
    }

    /* renamed from: d */
    public static java.text.DateFormat m20885d(Locale locale) {
        return m20899a(2, locale);
    }

    @TargetApi(24)
    /* renamed from: a */
    public static DateFormat m20894a(String str, Locale locale) {
        DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton(str, locale);
        instanceForSkeleton.setTimeZone(m20884e());
        return instanceForSkeleton;
    }

    /* renamed from: a */
    public static java.text.DateFormat m20899a(int i, Locale locale) {
        java.text.DateFormat dateInstance = java.text.DateFormat.getDateInstance(i, locale);
        dateInstance.setTimeZone(m20888c());
        return dateInstance;
    }

    /* renamed from: a */
    public static SimpleDateFormat m20900a() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(((SimpleDateFormat) java.text.DateFormat.getDateInstance(3, Locale.getDefault())).toLocalizedPattern().replaceAll("\\s+", ""), Locale.getDefault());
        simpleDateFormat.setTimeZone(m20888c());
        simpleDateFormat.setLenient(false);
        return simpleDateFormat;
    }

    /* renamed from: a */
    public static String m20897a(Resources resources, SimpleDateFormat simpleDateFormat) {
        String localizedPattern = simpleDateFormat.toLocalizedPattern();
        return localizedPattern.replaceAll("d", resources.getString(C3162R.string.mtrl_picker_text_input_day_abbr)).replaceAll("M", resources.getString(C3162R.string.mtrl_picker_text_input_month_abbr)).replaceAll("y", resources.getString(C3162R.string.mtrl_picker_text_input_year_abbr));
    }

    @TargetApi(24)
    /* renamed from: a */
    public static DateFormat m20892a(Locale locale) {
        return m20894a("MMMd", locale);
    }

    @NonNull
    /* renamed from: a */
    public static String m20896a(@NonNull String str) {
        int a = m20895a(str, "yY", 1, 0);
        if (a >= str.length()) {
            return str;
        }
        String str2 = "EMd";
        int a2 = m20895a(str, str2, 1, a);
        if (a2 < str.length()) {
            str2 = str2 + ",";
        }
        return str.replace(str.substring(m20895a(str, str2, -1, a) + 1, a2), " ").trim();
    }

    /* renamed from: a */
    public static int m20895a(@NonNull String str, @NonNull String str2, int i, int i2) {
        while (i2 >= 0 && i2 < str.length() && str2.indexOf(str.charAt(i2)) == -1) {
            if (str.charAt(i2) == '\'') {
                do {
                    i2 += i;
                    if (i2 >= 0 && i2 < str.length()) {
                    }
                } while (str.charAt(i2) != '\'');
            }
            i2 += i;
        }
        return i2;
    }
}
