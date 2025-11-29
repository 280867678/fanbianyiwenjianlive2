package com.google.zxing.client.result;

import com.tomatolive.library.utils.DateUtils;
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
/* loaded from: classes4.dex */
public final class C7037g extends AbstractC7047q {

    /* renamed from: a */
    private static final Pattern f23145a = Pattern.compile("P(?:(\\d+)W)?(?:(\\d+)D)?(?:T(?:(\\d+)H)?(?:(\\d+)M)?(?:(\\d+)S)?)?");

    /* renamed from: b */
    private static final long[] f23146b = {604800000, 86400000, DateUtils.ONE_HOUR_MILLIONS, 60000, 1000};

    /* renamed from: c */
    private static final Pattern f23147c = Pattern.compile("[0-9]{8}(T[0-9]{6}Z?)?");

    /* renamed from: d */
    private final String f23148d;

    /* renamed from: e */
    private final long f23149e;

    /* renamed from: f */
    private final boolean f23150f;

    /* renamed from: g */
    private final long f23151g;

    /* renamed from: h */
    private final boolean f23152h;

    /* renamed from: i */
    private final String f23153i;

    /* renamed from: j */
    private final String f23154j;

    /* renamed from: k */
    private final String[] f23155k;

    /* renamed from: l */
    private final String f23156l;

    /* renamed from: m */
    private final double f23157m;

    /* renamed from: n */
    private final double f23158n;

    public C7037g(String str, String str2, String str3, String str4, String str5, String str6, String[] strArr, String str7, double d, double d2) {
        super(ParsedResultType.CALENDAR);
        this.f23148d = str;
        try {
            this.f23149e = m46913a(str2);
            if (str3 == null) {
                long a = m46914a((CharSequence) str4);
                this.f23151g = a < 0 ? -1L : a + this.f23149e;
            } else {
                try {
                    this.f23151g = m46913a(str3);
                } catch (ParseException e) {
                    throw new IllegalArgumentException(e.toString());
                }
            }
            boolean z = false;
            this.f23150f = str2.length() == 8;
            if (str3 != null && str3.length() == 8) {
                z = true;
            }
            this.f23152h = z;
            this.f23153i = str5;
            this.f23154j = str6;
            this.f23155k = strArr;
            this.f23156l = str7;
            this.f23157m = d;
            this.f23158n = d2;
        } catch (ParseException e2) {
            throw new IllegalArgumentException(e2.toString());
        }
    }

    /* renamed from: a */
    public String m46915a() {
        return this.f23148d;
    }

    @Deprecated
    /* renamed from: b */
    public Date m46911b() {
        return new Date(this.f23149e);
    }

    /* renamed from: c */
    public long m46909c() {
        return this.f23149e;
    }

    /* renamed from: d */
    public boolean m46908d() {
        return this.f23150f;
    }

    @Deprecated
    /* renamed from: e */
    public Date m46907e() {
        long j = this.f23151g;
        if (j < 0) {
            return null;
        }
        return new Date(j);
    }

    /* renamed from: f */
    public long m46906f() {
        return this.f23151g;
    }

    /* renamed from: g */
    public boolean m46905g() {
        return this.f23152h;
    }

    /* renamed from: h */
    public String m46904h() {
        return this.f23153i;
    }

    /* renamed from: i */
    public String m46903i() {
        return this.f23154j;
    }

    /* renamed from: j */
    public String[] m46902j() {
        return this.f23155k;
    }

    /* renamed from: k */
    public String m46901k() {
        return this.f23156l;
    }

    /* renamed from: l */
    public double m46900l() {
        return this.f23157m;
    }

    /* renamed from: m */
    public double m46899m() {
        return this.f23158n;
    }

    @Override // com.google.zxing.client.result.AbstractC7047q
    /* renamed from: q */
    public String mo46829q() {
        StringBuilder sb = new StringBuilder(100);
        m46862a(this.f23148d, sb);
        m46862a(m46912a(this.f23150f, this.f23149e), sb);
        m46862a(m46912a(this.f23152h, this.f23151g), sb);
        m46862a(this.f23153i, sb);
        m46862a(this.f23154j, sb);
        m46861a(this.f23155k, sb);
        m46862a(this.f23156l, sb);
        return sb.toString();
    }

    /* renamed from: a */
    private static long m46913a(String str) throws ParseException {
        if (!f23147c.matcher(str).matches()) {
            throw new ParseException(str, 0);
        } else if (str.length() == 8) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd", Locale.ENGLISH);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
            return simpleDateFormat.parse(str).getTime();
        } else if (str.length() != 16 || str.charAt(15) != 'Z') {
            return m46910b(str);
        } else {
            long b = m46910b(str.substring(0, 15));
            GregorianCalendar gregorianCalendar = new GregorianCalendar();
            long j = b + gregorianCalendar.get(15);
            gregorianCalendar.setTime(new Date(j));
            return j + gregorianCalendar.get(16);
        }
    }

    /* renamed from: a */
    private static String m46912a(boolean z, long j) {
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
    private static long m46914a(CharSequence charSequence) {
        if (charSequence == null) {
            return -1L;
        }
        Matcher matcher = f23145a.matcher(charSequence);
        if (!matcher.matches()) {
            return -1L;
        }
        long j = 0;
        int i = 0;
        while (i < f23146b.length) {
            int i2 = i + 1;
            String group = matcher.group(i2);
            if (group != null) {
                j += f23146b[i] * Integer.parseInt(group);
            }
            i = i2;
        }
        return j;
    }

    /* renamed from: b */
    private static long m46910b(String str) throws ParseException {
        return new SimpleDateFormat("yyyyMMdd'T'HHmmss", Locale.ENGLISH).parse(str).getTime();
    }
}
