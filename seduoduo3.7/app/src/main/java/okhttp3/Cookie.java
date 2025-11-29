package okhttp3;

import com.shuyu.gsyvideoplayer.video.base.GSYVideoView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okhttp3.internal.Util;
import okhttp3.internal.http.HttpDate;

/* loaded from: classes3.dex */
public final class Cookie {

    /* renamed from: a */
    public static final Pattern f41474a = Pattern.compile("(\\d{2,4})[^\\d]*");

    /* renamed from: b */
    public static final Pattern f41475b = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");

    /* renamed from: c */
    public static final Pattern f41476c = Pattern.compile("(\\d{1,2})[^\\d]*");

    /* renamed from: d */
    public static final Pattern f41477d = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    /* renamed from: e */
    public final String f41478e;

    /* renamed from: f */
    public final String f41479f;

    /* renamed from: g */
    public final long f41480g;

    /* renamed from: h */
    public final String f41481h;

    /* renamed from: i */
    public final String f41482i;

    /* renamed from: j */
    public final boolean f41483j;

    /* renamed from: k */
    public final boolean f41484k;

    /* renamed from: l */
    public final boolean f41485l;

    /* renamed from: m */
    public final boolean f41486m;

    /* loaded from: classes3.dex */
    public static final class Builder {

        /* renamed from: a */
        public long f41487a = 253402300799999L;

        /* renamed from: b */
        public String f41488b = "/";
    }

    public Cookie(String str, String str2, long j, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4) {
        this.f41478e = str;
        this.f41479f = str2;
        this.f41480g = j;
        this.f41481h = str3;
        this.f41482i = str4;
        this.f41483j = z;
        this.f41484k = z2;
        this.f41486m = z3;
        this.f41485l = z4;
    }

    /* renamed from: a */
    public String m3367a() {
        return this.f41478e;
    }

    /* renamed from: b */
    public String m3358b() {
        return this.f41479f;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Cookie)) {
            return false;
        }
        Cookie cookie = (Cookie) obj;
        return cookie.f41478e.equals(this.f41478e) && cookie.f41479f.equals(this.f41479f) && cookie.f41481h.equals(this.f41481h) && cookie.f41482i.equals(this.f41482i) && cookie.f41480g == this.f41480g && cookie.f41483j == this.f41483j && cookie.f41484k == this.f41484k && cookie.f41485l == this.f41485l && cookie.f41486m == this.f41486m;
    }

    public int hashCode() {
        long j = this.f41480g;
        return ((((((((((((((((527 + this.f41478e.hashCode()) * 31) + this.f41479f.hashCode()) * 31) + this.f41481h.hashCode()) * 31) + this.f41482i.hashCode()) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + (!this.f41483j ? 1 : 0)) * 31) + (!this.f41484k ? 1 : 0)) * 31) + (!this.f41485l ? 1 : 0)) * 31) + (!this.f41486m ? 1 : 0);
    }

    public String toString() {
        return m3359a(false);
    }

    /* renamed from: a */
    public static boolean m3362a(String str, String str2) {
        if (str.equals(str2)) {
            return true;
        }
        return str.endsWith(str2) && str.charAt((str.length() - str2.length()) - 1) == '.' && !Util.m3038d(str);
    }

    /* renamed from: b */
    public static long m3357b(String str) {
        try {
            long parseLong = Long.parseLong(str);
            if (parseLong <= 0) {
                return Long.MIN_VALUE;
            }
            return parseLong;
        } catch (NumberFormatException e) {
            if (str.matches("-?\\d+")) {
                return str.startsWith("-") ? Long.MIN_VALUE : Long.MAX_VALUE;
            }
            throw e;
        }
    }

    /* renamed from: a */
    public static Cookie m3361a(HttpUrl httpUrl, String str) {
        return m3366a(System.currentTimeMillis(), httpUrl, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0131  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static okhttp3.Cookie m3366a(long r24, okhttp3.HttpUrl r26, java.lang.String r27) {
        /*
            Method dump skipped, instructions count: 328
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.Cookie.m3366a(long, okhttp3.HttpUrl, java.lang.String):okhttp3.Cookie");
    }

    /* renamed from: a */
    public static long m3364a(String str, int i, int i2) {
        int a = m3363a(str, i, i2, false);
        Matcher matcher = f41477d.matcher(str);
        int i3 = -1;
        int i4 = -1;
        int i5 = -1;
        int i6 = -1;
        int i7 = -1;
        int i8 = -1;
        while (a < i2) {
            int a2 = m3363a(str, a + 1, i2, true);
            matcher.region(a, a2);
            if (i4 == -1 && matcher.usePattern(f41477d).matches()) {
                i4 = Integer.parseInt(matcher.group(1));
                i7 = Integer.parseInt(matcher.group(2));
                i8 = Integer.parseInt(matcher.group(3));
            } else if (i5 == -1 && matcher.usePattern(f41476c).matches()) {
                i5 = Integer.parseInt(matcher.group(1));
            } else if (i6 == -1 && matcher.usePattern(f41475b).matches()) {
                i6 = f41475b.pattern().indexOf(matcher.group(1).toLowerCase(Locale.US)) / 4;
            } else if (i3 == -1 && matcher.usePattern(f41474a).matches()) {
                i3 = Integer.parseInt(matcher.group(1));
            }
            a = m3363a(str, a2 + 1, i2, false);
        }
        if (i3 >= 70 && i3 <= 99) {
            i3 += 1900;
        }
        if (i3 >= 0 && i3 <= 69) {
            i3 += GSYVideoView.CHANGE_DELAY_TIME;
        }
        if (i3 < 1601) {
            throw new IllegalArgumentException();
        } else if (i6 == -1) {
            throw new IllegalArgumentException();
        } else if (i5 < 1 || i5 > 31) {
            throw new IllegalArgumentException();
        } else if (i4 < 0 || i4 > 23) {
            throw new IllegalArgumentException();
        } else if (i7 < 0 || i7 > 59) {
            throw new IllegalArgumentException();
        } else if (i8 < 0 || i8 > 59) {
            throw new IllegalArgumentException();
        } else {
            GregorianCalendar gregorianCalendar = new GregorianCalendar(Util.f41700i);
            gregorianCalendar.setLenient(false);
            gregorianCalendar.set(1, i3);
            gregorianCalendar.set(2, i6 - 1);
            gregorianCalendar.set(5, i5);
            gregorianCalendar.set(11, i4);
            gregorianCalendar.set(12, i7);
            gregorianCalendar.set(13, i8);
            gregorianCalendar.set(14, 0);
            return gregorianCalendar.getTimeInMillis();
        }
    }

    /* renamed from: a */
    public static int m3363a(String str, int i, int i2, boolean z) {
        while (i < i2) {
            char charAt = str.charAt(i);
            if (((charAt < ' ' && charAt != '\t') || charAt >= 127 || (charAt >= '0' && charAt <= '9') || ((charAt >= 'a' && charAt <= 'z') || ((charAt >= 'A' && charAt <= 'Z') || charAt == ':'))) == (!z)) {
                return i;
            }
            i++;
        }
        return i2;
    }

    /* renamed from: a */
    public static String m3365a(String str) {
        if (!str.endsWith(".")) {
            if (str.startsWith(".")) {
                str = str.substring(1);
            }
            String a = Util.m3069a(str);
            if (a != null) {
                return a;
            }
            throw new IllegalArgumentException();
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: a */
    public static List<Cookie> m3360a(HttpUrl httpUrl, Headers headers) {
        List<String> c = headers.m3297c("Set-Cookie");
        int size = c.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            Cookie a = m3361a(httpUrl, c.get(i));
            if (a != null) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(a);
            }
        }
        if (arrayList != null) {
            return Collections.unmodifiableList(arrayList);
        }
        return Collections.emptyList();
    }

    /* renamed from: a */
    public String m3359a(boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f41478e);
        sb.append('=');
        sb.append(this.f41479f);
        if (this.f41485l) {
            if (this.f41480g == Long.MIN_VALUE) {
                sb.append("; max-age=0");
            } else {
                sb.append("; expires=");
                sb.append(HttpDate.m2885a(new Date(this.f41480g)));
            }
        }
        if (!this.f41486m) {
            sb.append("; domain=");
            if (z) {
                sb.append(".");
            }
            sb.append(this.f41481h);
        }
        sb.append("; path=");
        sb.append(this.f41482i);
        if (this.f41483j) {
            sb.append("; secure");
        }
        if (this.f41484k) {
            sb.append("; httponly");
        }
        return sb.toString();
    }
}
