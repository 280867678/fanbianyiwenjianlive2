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
/* loaded from: classes2.dex */
public final class CalendarParsedResult extends ParsedResult {

    /* renamed from: a */
    private static final Pattern f25818a = Pattern.compile("P(?:(\\d+)W)?(?:(\\d+)D)?(?:T(?:(\\d+)H)?(?:(\\d+)M)?(?:(\\d+)S)?)?");

    /* renamed from: b */
    private static final long[] f25819b = {604800000, 86400000, 3600000, 60000, 1000};

    /* renamed from: c */
    private static final Pattern f25820c = Pattern.compile("[0-9]{8}(T[0-9]{6}Z?)?");

    /* renamed from: d */
    private final String f25821d;

    /* renamed from: e */
    private final long f25822e;

    /* renamed from: f */
    private final boolean f25823f;

    /* renamed from: g */
    private final long f25824g;

    /* renamed from: h */
    private final boolean f25825h;

    /* renamed from: i */
    private final String f25826i;

    /* renamed from: j */
    private final String f25827j;

    /* renamed from: k */
    private final String[] f25828k;

    /* renamed from: l */
    private final String f25829l;

    /* renamed from: m */
    private final double f25830m;

    /* renamed from: n */
    private final double f25831n;

    public CalendarParsedResult(String str, String str2, String str3, String str4, String str5, String str6, String[] strArr, String str7, double d, double d2) {
        super(ParsedResultType.CALENDAR);
        this.f25821d = str;
        try {
            this.f25822e = m15811a(str2);
            if (str3 == null) {
                long a = m15812a((CharSequence) str4);
                this.f25824g = a < 0 ? -1L : a + this.f25822e;
            } else {
                try {
                    this.f25824g = m15811a(str3);
                } catch (ParseException e) {
                    throw new IllegalArgumentException(e.toString());
                }
            }
            boolean z = false;
            this.f25823f = str2.length() == 8;
            if (str3 != null && str3.length() == 8) {
                z = true;
            }
            this.f25825h = z;
            this.f25826i = str5;
            this.f25827j = str6;
            this.f25828k = strArr;
            this.f25829l = str7;
            this.f25830m = d;
            this.f25831n = d2;
        } catch (ParseException e2) {
            throw new IllegalArgumentException(e2.toString());
        }
    }

    /* renamed from: a */
    public String m15813a() {
        return this.f25821d;
    }

    @Deprecated
    /* renamed from: b */
    public Date m15809b() {
        return new Date(this.f25822e);
    }

    /* renamed from: c */
    public long m15807c() {
        return this.f25822e;
    }

    /* renamed from: d */
    public boolean m15806d() {
        return this.f25823f;
    }

    @Deprecated
    /* renamed from: e */
    public Date m15805e() {
        long j = this.f25824g;
        if (j < 0) {
            return null;
        }
        return new Date(j);
    }

    /* renamed from: f */
    public long m15804f() {
        return this.f25824g;
    }

    /* renamed from: g */
    public boolean m15803g() {
        return this.f25825h;
    }

    /* renamed from: h */
    public String m15802h() {
        return this.f25826i;
    }

    /* renamed from: i */
    public String m15801i() {
        return this.f25827j;
    }

    /* renamed from: j */
    public String[] m15800j() {
        return this.f25828k;
    }

    /* renamed from: k */
    public String m15799k() {
        return this.f25829l;
    }

    /* renamed from: l */
    public double m15798l() {
        return this.f25830m;
    }

    /* renamed from: m */
    public double m15797m() {
        return this.f25831n;
    }

    @Override // com.google.zxing.client.result.ParsedResult
    /* renamed from: q */
    public String mo15725q() {
        StringBuilder sb = new StringBuilder(100);
        m15758a(this.f25821d, sb);
        m15758a(m15810a(this.f25823f, this.f25822e), sb);
        m15758a(m15810a(this.f25825h, this.f25824g), sb);
        m15758a(this.f25826i, sb);
        m15758a(this.f25827j, sb);
        m15757a(this.f25828k, sb);
        m15758a(this.f25829l, sb);
        return sb.toString();
    }

    /* renamed from: a */
    private static long m15811a(String str) throws ParseException {
        if (!f25820c.matcher(str).matches()) {
            throw new ParseException(str, 0);
        } else if (str.length() == 8) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd", Locale.ENGLISH);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
            return simpleDateFormat.parse(str).getTime();
        } else if (str.length() != 16 || str.charAt(15) != 'Z') {
            return m15808b(str);
        } else {
            long b = m15808b(str.substring(0, 15));
            GregorianCalendar gregorianCalendar = new GregorianCalendar();
            long j = b + gregorianCalendar.get(15);
            gregorianCalendar.setTime(new Date(j));
            return j + gregorianCalendar.get(16);
        }
    }

    /* renamed from: a */
    private static String m15810a(boolean z, long j) {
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
    private static long m15812a(CharSequence charSequence) {
        if (charSequence == null) {
            return -1L;
        }
        Matcher matcher = f25818a.matcher(charSequence);
        if (!matcher.matches()) {
            return -1L;
        }
        long j = 0;
        int i = 0;
        while (i < f25819b.length) {
            int i2 = i + 1;
            String group = matcher.group(i2);
            if (group != null) {
                j += f25819b[i] * Integer.parseInt(group);
            }
            i = i2;
        }
        return j;
    }

    /* renamed from: b */
    private static long m15808b(String str) throws ParseException {
        return new SimpleDateFormat("yyyyMMdd'T'HHmmss", Locale.ENGLISH).parse(str).getTime();
    }
}
