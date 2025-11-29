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

/* compiled from: CalendarParsedResult.java */
/* loaded from: classes.dex */
public final class g extends q {
    private static final Pattern m = Pattern.compile("P(?:(\\d+)W)?(?:(\\d+)D)?(?:T(?:(\\d+)H)?(?:(\\d+)M)?(?:(\\d+)S)?)?");
    private static final long[] n = {604800000, 86400000, 3600000, 60000, 1000};
    private static final Pattern o = Pattern.compile("[0-9]{8}(T[0-9]{6}Z?)?");

    /* renamed from: b  reason: collision with root package name */
    private final String f7318b;

    /* renamed from: c  reason: collision with root package name */
    private final long f7319c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f7320d;
    private final long e;
    private final boolean f;
    private final String g;
    private final String h;
    private final String[] i;
    private final String j;
    private final double k;
    private final double l;

    public g(String str, String str2, String str3, String str4, String str5, String str6, String[] strArr, String str7, double d2, double d3) {
        super(ParsedResultType.CALENDAR);
        this.f7318b = str;
        try {
            this.f7319c = a(str2);
            if (str3 == null) {
                long a2 = a((CharSequence) str4);
                this.e = a2 < 0 ? -1L : a2 + this.f7319c;
            } else {
                try {
                    this.e = a(str3);
                } catch (ParseException e) {
                    throw new IllegalArgumentException(e.toString());
                }
            }
            boolean z = false;
            this.f7320d = str2.length() == 8;
            if (str3 != null && str3.length() == 8) {
                z = true;
            }
            this.f = z;
            this.g = str5;
            this.h = str6;
            this.i = strArr;
            this.j = str7;
            this.k = d2;
            this.l = d3;
        } catch (ParseException e2) {
            throw new IllegalArgumentException(e2.toString());
        }
    }

    private static long b(String str) throws ParseException {
        return new SimpleDateFormat("yyyyMMdd'T'HHmmss", Locale.ENGLISH).parse(str).getTime();
    }

    @Override // com.google.zxing.client.result.q
    public String a() {
        StringBuilder sb = new StringBuilder(100);
        q.a(this.f7318b, sb);
        q.a(a(this.f7320d, this.f7319c), sb);
        q.a(a(this.f, this.e), sb);
        q.a(this.g, sb);
        q.a(this.h, sb);
        q.a(this.i, sb);
        q.a(this.j, sb);
        return sb.toString();
    }

    public String[] c() {
        return this.i;
    }

    public String d() {
        return this.j;
    }

    @Deprecated
    public Date e() {
        long j = this.e;
        if (j < 0) {
            return null;
        }
        return new Date(j);
    }

    public long f() {
        return this.e;
    }

    public double g() {
        return this.k;
    }

    public String h() {
        return this.g;
    }

    public double i() {
        return this.l;
    }

    public String j() {
        return this.h;
    }

    @Deprecated
    public Date k() {
        return new Date(this.f7319c);
    }

    public long l() {
        return this.f7319c;
    }

    public String m() {
        return this.f7318b;
    }

    public boolean n() {
        return this.f;
    }

    public boolean o() {
        return this.f7320d;
    }

    private static long a(String str) throws ParseException {
        if (!o.matcher(str).matches()) {
            throw new ParseException(str, 0);
        } else if (str.length() == 8) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd", Locale.ENGLISH);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
            return simpleDateFormat.parse(str).getTime();
        } else if (str.length() != 16 || str.charAt(15) != 'Z') {
            return b(str);
        } else {
            long b2 = b(str.substring(0, 15));
            GregorianCalendar gregorianCalendar = new GregorianCalendar();
            long j = b2 + gregorianCalendar.get(15);
            gregorianCalendar.setTime(new Date(j));
            return j + gregorianCalendar.get(16);
        }
    }

    private static String a(boolean z, long j) {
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

    private static long a(CharSequence charSequence) {
        if (charSequence == null) {
            return -1L;
        }
        Matcher matcher = m.matcher(charSequence);
        if (!matcher.matches()) {
            return -1L;
        }
        long j = 0;
        int i = 0;
        while (i < n.length) {
            int i2 = i + 1;
            String group = matcher.group(i2);
            if (group != null) {
                j += n[i] * Integer.parseInt(group);
            }
            i = i2;
        }
        return j;
    }
}
