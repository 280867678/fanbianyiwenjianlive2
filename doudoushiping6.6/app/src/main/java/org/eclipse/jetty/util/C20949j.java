package org.eclipse.jetty.util;

import com.blankj.utilcode.p116a.C3550e;
import java.text.DateFormatSymbols;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* renamed from: org.eclipse.jetty.util.j */
/* loaded from: classes.dex */
public class C20949j {

    /* renamed from: a */
    private static long f65273a = 3600;

    /* renamed from: c */
    public static String f65274c = "EEE MMM dd HH:mm:ss zzz yyyy";

    /* renamed from: b */
    private String f65275b;

    /* renamed from: d */
    private String f65276d;

    /* renamed from: e */
    private SimpleDateFormat f65277e;

    /* renamed from: f */
    private String f65278f;

    /* renamed from: g */
    private SimpleDateFormat f65279g;

    /* renamed from: h */
    private String f65280h;

    /* renamed from: i */
    private String f65281i;

    /* renamed from: j */
    private String f65282j;

    /* renamed from: k */
    private long f65283k;

    /* renamed from: l */
    private long f65284l;

    /* renamed from: m */
    private int f65285m;

    /* renamed from: n */
    private String f65286n;

    /* renamed from: o */
    private Locale f65287o;

    /* renamed from: p */
    private DateFormatSymbols f65288p;

    public C20949j() {
        this(f65274c);
        m3105b().setTimeZone(TimeZone.getDefault());
    }

    public C20949j(String str) {
        this.f65283k = -1L;
        this.f65284l = -1L;
        this.f65285m = -1;
        this.f65286n = null;
        this.f65287o = null;
        this.f65288p = null;
        this.f65275b = str;
        m3106a(TimeZone.getDefault());
    }

    public C20949j(String str, Locale locale) {
        this.f65283k = -1L;
        this.f65284l = -1L;
        this.f65285m = -1;
        this.f65286n = null;
        this.f65287o = null;
        this.f65288p = null;
        this.f65275b = str;
        this.f65287o = locale;
        m3106a(TimeZone.getDefault());
    }

    public C20949j(String str, DateFormatSymbols dateFormatSymbols) {
        this.f65283k = -1L;
        this.f65284l = -1L;
        this.f65285m = -1;
        this.f65286n = null;
        this.f65287o = null;
        this.f65288p = null;
        this.f65275b = str;
        this.f65288p = dateFormatSymbols;
        m3106a(TimeZone.getDefault());
    }

    /* renamed from: a */
    public synchronized void m3106a(TimeZone timeZone) {
        m3103b(timeZone);
        if (this.f65287o != null) {
            this.f65277e = new SimpleDateFormat(this.f65276d, this.f65287o);
            this.f65279g = new SimpleDateFormat(this.f65278f, this.f65287o);
        } else if (this.f65288p != null) {
            this.f65277e = new SimpleDateFormat(this.f65276d, this.f65288p);
            this.f65279g = new SimpleDateFormat(this.f65278f, this.f65288p);
        } else {
            this.f65277e = new SimpleDateFormat(this.f65276d);
            this.f65279g = new SimpleDateFormat(this.f65278f);
        }
        this.f65277e.setTimeZone(timeZone);
        this.f65279g.setTimeZone(timeZone);
        this.f65284l = -1L;
        this.f65283k = -1L;
    }

    /* renamed from: a */
    public TimeZone m3110a() {
        return this.f65277e.getTimeZone();
    }

    /* renamed from: a */
    public void m3108a(String str) {
        m3106a(TimeZone.getTimeZone(str));
    }

    /* renamed from: b */
    private synchronized void m3103b(TimeZone timeZone) {
        int indexOf = this.f65275b.indexOf("ZZZ");
        if (indexOf >= 0) {
            String substring = this.f65275b.substring(0, indexOf);
            String substring2 = this.f65275b.substring(indexOf + 3);
            int rawOffset = timeZone.getRawOffset();
            StringBuilder sb = new StringBuilder(this.f65275b.length() + 10);
            sb.append(substring);
            sb.append("'");
            if (rawOffset >= 0) {
                sb.append('+');
            } else {
                rawOffset = -rawOffset;
                sb.append('-');
            }
            int i = rawOffset / C3550e.f10643c;
            int i2 = i / 60;
            int i3 = i % 60;
            if (i2 < 10) {
                sb.append('0');
            }
            sb.append(i2);
            if (i3 < 10) {
                sb.append('0');
            }
            sb.append(i3);
            sb.append('\'');
            sb.append(substring2);
            this.f65276d = sb.toString();
        } else {
            this.f65276d = this.f65275b;
        }
        m3099f();
    }

    /* renamed from: f */
    private void m3099f() {
        if (this.f65276d.indexOf("ss.SSS") < 0) {
            int indexOf = this.f65276d.indexOf("ss");
            String substring = this.f65276d.substring(0, indexOf);
            String substring2 = this.f65276d.substring(indexOf + 2);
            this.f65278f = substring + "'ss'" + substring2;
            return;
        }
        throw new IllegalStateException("ms not supported");
    }

    /* renamed from: a */
    public synchronized String m3107a(Date date) {
        return m3104b(date.getTime());
    }

    /* renamed from: b */
    public synchronized String m3104b(long j) {
        long j2 = j / 1000;
        if (j2 >= this.f65284l && (this.f65284l <= 0 || j2 <= this.f65284l + f65273a)) {
            if (this.f65284l == j2) {
                return this.f65286n;
            }
            Date date = new Date(j);
            long j3 = j2 / 60;
            if (this.f65283k != j3) {
                this.f65283k = j3;
                this.f65280h = this.f65279g.format(date);
                int indexOf = this.f65280h.indexOf("ss");
                this.f65281i = this.f65280h.substring(0, indexOf);
                this.f65282j = this.f65280h.substring(indexOf + 2);
            }
            this.f65284l = j2;
            StringBuilder sb = new StringBuilder(this.f65280h.length());
            sb.append(this.f65281i);
            int i = (int) (j2 % 60);
            if (i < 10) {
                sb.append('0');
            }
            sb.append(i);
            sb.append(this.f65282j);
            this.f65286n = sb.toString();
            return this.f65286n;
        }
        return this.f65277e.format(new Date(j));
    }

    /* renamed from: a */
    public void m3109a(long j, StringBuilder sb) {
        sb.append(m3104b(j));
    }

    /* renamed from: b */
    public SimpleDateFormat m3105b() {
        return this.f65279g;
    }

    /* renamed from: c */
    public String m3102c() {
        return this.f65275b;
    }

    /* renamed from: d */
    public String m3101d() {
        long currentTimeMillis = System.currentTimeMillis();
        this.f65285m = (int) (currentTimeMillis % 1000);
        return m3104b(currentTimeMillis);
    }

    /* renamed from: e */
    public int m3100e() {
        return this.f65285m;
    }
}
