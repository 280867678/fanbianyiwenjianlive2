package com.google.zxing.client.result;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.google.zxing.client.result.g */
/* loaded from: classes.dex */
public final class CalendarParsedResult extends ParsedResult {

    /* renamed from: a */
    private static final Pattern f23792a = Pattern.compile("P(?:(\\d+)W)?(?:(\\d+)D)?(?:T(?:(\\d+)H)?(?:(\\d+)M)?(?:(\\d+)S)?)?");

    /* renamed from: b */
    private static final long[] f23793b = {604800000, 86400000, 3600000, 60000, 1000};

    /* renamed from: c */
    private static final Pattern f23794c = Pattern.compile("[0-9]{8}(T[0-9]{6}Z?)?");

    /* renamed from: d */
    private final String f23795d;

    /* renamed from: e */
    private final long f23796e;

    /* renamed from: f */
    private final boolean f23797f;

    /* renamed from: g */
    private final long f23798g;

    /* renamed from: h */
    private final boolean f23799h;

    /* renamed from: i */
    private final String f23800i;

    /* renamed from: j */
    private final String f23801j;

    /* renamed from: k */
    private final String[] f23802k;

    /* renamed from: l */
    private final String f23803l;

    /* renamed from: m */
    private final double f23804m;

    /* renamed from: n */
    private final double f23805n;

    public CalendarParsedResult(String str, String str2, String str3, String str4, String str5, String str6, String[] strArr, String str7, double d, double d2) {
        super(ParsedResultType.CALENDAR);
        this.f23795d = str;
        try {
            this.f23796e = m13226a(str2);
            if (str3 == null) {
                long a = m13227a((CharSequence) str4);
                this.f23798g = a < 0 ? -1L : a + this.f23796e;
            } else {
                try {
                    this.f23798g = m13226a(str3);
                } catch (ParseException e) {
                    throw new IllegalArgumentException(e.toString());
                }
            }
            boolean z = false;
            this.f23797f = str2.length() == 8;
            if (str3 != null && str3.length() == 8) {
                z = true;
            }
            this.f23799h = z;
            this.f23800i = str5;
            this.f23801j = str6;
            this.f23802k = strArr;
            this.f23803l = str7;
            this.f23804m = d;
            this.f23805n = d2;
        } catch (ParseException e2) {
            throw new IllegalArgumentException(e2.toString());
        }
    }

    /* renamed from: a */
    public String m13228a() {
        return this.f23795d;
    }

    @Deprecated
    /* renamed from: b */
    public Date m13224b() {
        return new Date(this.f23796e);
    }

    /* renamed from: c */
    public long m13222c() {
        return this.f23796e;
    }

    /* renamed from: d */
    public boolean m13221d() {
        return this.f23797f;
    }

    @Deprecated
    /* renamed from: e */
    public Date m13220e() {
        long j = this.f23798g;
        if (j < 0) {
            return null;
        }
        return new Date(j);
    }

    /* renamed from: f */
    public long m13219f() {
        return this.f23798g;
    }

    /* renamed from: g */
    public boolean m13218g() {
        return this.f23799h;
    }

    /* renamed from: h */
    public String m13217h() {
        return this.f23800i;
    }

    /* renamed from: i */
    public String m13216i() {
        return this.f23801j;
    }

    /* renamed from: j */
    public String[] m13215j() {
        return this.f23802k;
    }

    /* renamed from: k */
    public String m13214k() {
        return this.f23803l;
    }

    /* renamed from: l */
    public double m13213l() {
        return this.f23804m;
    }

    /* renamed from: m */
    public double m13212m() {
        return this.f23805n;
    }

    @Override // com.google.zxing.client.result.ParsedResult
    /* renamed from: q */
    public String mo13140q() {
        StringBuilder sb = new StringBuilder(100);
        m13173a(this.f23795d, sb);
        m13173a(m13225a(this.f23797f, this.f23796e), sb);
        m13173a(m13225a(this.f23799h, this.f23798g), sb);
        m13173a(this.f23800i, sb);
        m13173a(this.f23801j, sb);
        m13172a(this.f23802k, sb);
        m13173a(this.f23803l, sb);
        return sb.toString();
    }

    /* renamed from: a */
    private static long m13226a(String str) throws ParseException {
        if (!f23794c.matcher(str).matches()) {
            throw new ParseException(str, 0);
        } else if (str.length() == 8) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd", Locale.ENGLISH);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
            return simpleDateFormat.parse(str).getTime();
        } else if (str.length() != 16 || str.charAt(15) != 'Z') {
            return m13223b(str);
        } else {
            long b = m13223b(str.substring(0, 15));
            GregorianCalendar gregorianCalendar = new GregorianCalendar();
            long j = b + gregorianCalendar.get(15);
            gregorianCalendar.setTime(new Date(j));
            return j + gregorianCalendar.get(16);
        }
    }

    /* renamed from: a */
    private static String m13225a(boolean z, long j) {
        DateFormat dateFormat;
        if (j < 0) {
            return null;
        }
        if (z) {
            dateFormat = DateFormat.getDateInstance(2);
        } else {
            dateFormat = DateFormat.getDateTimeInstance(2, 2);
        }
        return dateFormat.format(Long.valueOf(j));
    }

    /* renamed from: a */
    private static long m13227a(CharSequence charSequence) {
        if (charSequence == null) {
            return -1L;
        }
        Matcher matcher = f23792a.matcher(charSequence);
        if (!matcher.matches()) {
            return -1L;
        }
        long j = 0;
        int i = 0;
        while (i < f23793b.length) {
            int i2 = i + 1;
            String group = matcher.group(i2);
            if (group != null) {
                j += f23793b[i] * Integer.parseInt(group);
            }
            i = i2;
        }
        return j;
    }

    /* renamed from: b */
    private static long m13223b(String str) throws ParseException {
        return new SimpleDateFormat("yyyyMMdd'T'HHmmss", Locale.ENGLISH).parse(str).getTime();
    }
}
