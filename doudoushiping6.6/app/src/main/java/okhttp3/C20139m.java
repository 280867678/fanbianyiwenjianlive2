package okhttp3;

import com.xiaomi.mipush.sdk.C16737c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import okhttp3.internal.C20026c;
import okhttp3.internal.p529d.C20046d;
import org.eclipse.jetty.http.C20552k;

/* renamed from: okhttp3.m */
/* loaded from: classes3.dex */
public final class C20139m {

    /* renamed from: a */
    private static final Pattern f62217a = Pattern.compile("(\\d{2,4})[^\\d]*");

    /* renamed from: b */
    private static final Pattern f62218b = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");

    /* renamed from: c */
    private static final Pattern f62219c = Pattern.compile("(\\d{1,2})[^\\d]*");

    /* renamed from: d */
    private static final Pattern f62220d = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    /* renamed from: e */
    private final String f62221e;

    /* renamed from: f */
    private final String f62222f;

    /* renamed from: g */
    private final long f62223g;

    /* renamed from: h */
    private final String f62224h;

    /* renamed from: i */
    private final String f62225i;

    /* renamed from: j */
    private final boolean f62226j;

    /* renamed from: k */
    private final boolean f62227k;

    /* renamed from: l */
    private final boolean f62228l;

    /* renamed from: m */
    private final boolean f62229m;

    private C20139m(String str, String str2, long j, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4) {
        this.f62221e = str;
        this.f62222f = str2;
        this.f62223g = j;
        this.f62224h = str3;
        this.f62225i = str4;
        this.f62226j = z;
        this.f62227k = z2;
        this.f62229m = z3;
        this.f62228l = z4;
    }

    C20139m(C20140a aVar) {
        if (aVar.f62230a == null) {
            throw new NullPointerException("builder.name == null");
        } else if (aVar.f62231b == null) {
            throw new NullPointerException("builder.value == null");
        } else if (aVar.f62233d != null) {
            this.f62221e = aVar.f62230a;
            this.f62222f = aVar.f62231b;
            this.f62223g = aVar.f62232c;
            this.f62224h = aVar.f62233d;
            this.f62225i = aVar.f62234e;
            this.f62226j = aVar.f62235f;
            this.f62227k = aVar.f62236g;
            this.f62228l = aVar.f62237h;
            this.f62229m = aVar.f62238i;
        } else {
            throw new NullPointerException("builder.domain == null");
        }
    }

    /* renamed from: a */
    public String m7842a() {
        return this.f62221e;
    }

    /* renamed from: b */
    public String m7832b() {
        return this.f62222f;
    }

    /* renamed from: c */
    public boolean m7829c() {
        return this.f62228l;
    }

    /* renamed from: d */
    public long m7828d() {
        return this.f62223g;
    }

    /* renamed from: e */
    public boolean m7827e() {
        return this.f62229m;
    }

    /* renamed from: f */
    public String m7826f() {
        return this.f62224h;
    }

    /* renamed from: g */
    public String m7825g() {
        return this.f62225i;
    }

    /* renamed from: h */
    public boolean m7824h() {
        return this.f62227k;
    }

    /* renamed from: i */
    public boolean m7823i() {
        return this.f62226j;
    }

    /* renamed from: a */
    public boolean m7836a(C20156v vVar) {
        boolean z;
        if (this.f62229m) {
            z = vVar.m7692i().equals(this.f62224h);
        } else {
            z = m7837a(vVar.m7692i(), this.f62224h);
        }
        if (z && m7830b(vVar, this.f62225i)) {
            return !this.f62226j || vVar.m7702d();
        }
        return false;
    }

    /* renamed from: a */
    private static boolean m7837a(String str, String str2) {
        if (str.equals(str2)) {
            return true;
        }
        return str.endsWith(str2) && str.charAt((str.length() - str2.length()) - 1) == '.' && !C20026c.m8306c(str);
    }

    /* renamed from: b */
    private static boolean m7830b(C20156v vVar, String str) {
        String l = vVar.m7689l();
        if (l.equals(str)) {
            return true;
        }
        if (l.startsWith(str)) {
            return str.endsWith("/") || l.charAt(str.length()) == '/';
        }
        return false;
    }

    @Nullable
    /* renamed from: a */
    public static C20139m m7835a(C20156v vVar, String str) {
        return m7841a(System.currentTimeMillis(), vVar, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0131  */
    @javax.annotation.Nullable
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static okhttp3.C20139m m7841a(long r24, okhttp3.C20156v r26, java.lang.String r27) {
        /*
            Method dump skipped, instructions count: 328
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.C20139m.m7841a(long, okhttp3.v, java.lang.String):okhttp3.m");
    }

    /* renamed from: a */
    private static long m7839a(String str, int i, int i2) {
        int a = m7838a(str, i, i2, false);
        Matcher matcher = f62220d.matcher(str);
        int i3 = -1;
        int i4 = -1;
        int i5 = -1;
        int i6 = -1;
        int i7 = -1;
        int i8 = -1;
        while (a < i2) {
            int a2 = m7838a(str, a + 1, i2, true);
            matcher.region(a, a2);
            if (i4 == -1 && matcher.usePattern(f62220d).matches()) {
                i4 = Integer.parseInt(matcher.group(1));
                i7 = Integer.parseInt(matcher.group(2));
                i8 = Integer.parseInt(matcher.group(3));
            } else if (i5 == -1 && matcher.usePattern(f62219c).matches()) {
                i5 = Integer.parseInt(matcher.group(1));
            } else if (i6 == -1 && matcher.usePattern(f62218b).matches()) {
                i6 = f62218b.pattern().indexOf(matcher.group(1).toLowerCase(Locale.US)) / 4;
            } else if (i3 == -1 && matcher.usePattern(f62217a).matches()) {
                i3 = Integer.parseInt(matcher.group(1));
            }
            a = m7838a(str, a2 + 1, i2, false);
        }
        if (i3 >= 70 && i3 <= 99) {
            i3 += 1900;
        }
        if (i3 >= 0 && i3 <= 69) {
            i3 += 2000;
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
            GregorianCalendar gregorianCalendar = new GregorianCalendar(C20026c.f61680g);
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
    private static int m7838a(String str, int i, int i2, boolean z) {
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
    private static long m7840a(String str) {
        try {
            long parseLong = Long.parseLong(str);
            if (parseLong <= 0) {
                return Long.MIN_VALUE;
            }
            return parseLong;
        } catch (NumberFormatException e) {
            if (str.matches("-?\\d+")) {
                return str.startsWith(C16737c.f52603s) ? Long.MIN_VALUE : Long.MAX_VALUE;
            }
            throw e;
        }
    }

    /* renamed from: b */
    private static String m7831b(String str) {
        if (!str.endsWith(".")) {
            if (str.startsWith(".")) {
                str = str.substring(1);
            }
            String a = C20026c.m8333a(str);
            if (a != null) {
                return a;
            }
            throw new IllegalArgumentException();
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: a */
    public static List<C20139m> m7834a(C20156v vVar, C20154u uVar) {
        List<String> c = uVar.m7739c(C20552k.f63511ag);
        int size = c.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            C20139m a = m7835a(vVar, c.get(i));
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

    /* renamed from: okhttp3.m$a */
    /* loaded from: classes3.dex */
    public static final class C20140a {
        @Nullable

        /* renamed from: a */
        String f62230a;
        @Nullable

        /* renamed from: b */
        String f62231b;
        @Nullable

        /* renamed from: d */
        String f62233d;

        /* renamed from: f */
        boolean f62235f;

        /* renamed from: g */
        boolean f62236g;

        /* renamed from: h */
        boolean f62237h;

        /* renamed from: i */
        boolean f62238i;

        /* renamed from: c */
        long f62232c = C20046d.f61769a;

        /* renamed from: e */
        String f62234e = "/";

        /* renamed from: a */
        public C20140a m7820a(String str) {
            if (str == null) {
                throw new NullPointerException("name == null");
            } else if (str.trim().equals(str)) {
                this.f62230a = str;
                return this;
            } else {
                throw new IllegalArgumentException("name is not trimmed");
            }
        }

        /* renamed from: b */
        public C20140a m7817b(String str) {
            if (str == null) {
                throw new NullPointerException("value == null");
            } else if (str.trim().equals(str)) {
                this.f62231b = str;
                return this;
            } else {
                throw new IllegalArgumentException("value is not trimmed");
            }
        }

        /* renamed from: a */
        public C20140a m7821a(long j) {
            if (j <= 0) {
                j = Long.MIN_VALUE;
            }
            if (j > C20046d.f61769a) {
                j = 253402300799999L;
            }
            this.f62232c = j;
            this.f62237h = true;
            return this;
        }

        /* renamed from: c */
        public C20140a m7815c(String str) {
            return m7819a(str, false);
        }

        /* renamed from: d */
        public C20140a m7814d(String str) {
            return m7819a(str, true);
        }

        /* renamed from: a */
        private C20140a m7819a(String str, boolean z) {
            if (str != null) {
                String a = C20026c.m8333a(str);
                if (a != null) {
                    this.f62233d = a;
                    this.f62238i = z;
                    return this;
                }
                throw new IllegalArgumentException("unexpected domain: " + str);
            }
            throw new NullPointerException("domain == null");
        }

        /* renamed from: e */
        public C20140a m7813e(String str) {
            if (str.startsWith("/")) {
                this.f62234e = str;
                return this;
            }
            throw new IllegalArgumentException("path must start with '/'");
        }

        /* renamed from: a */
        public C20140a m7822a() {
            this.f62235f = true;
            return this;
        }

        /* renamed from: b */
        public C20140a m7818b() {
            this.f62236g = true;
            return this;
        }

        /* renamed from: c */
        public C20139m m7816c() {
            return new C20139m(this);
        }
    }

    public String toString() {
        return m7833a(false);
    }

    /* renamed from: a */
    String m7833a(boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f62221e);
        sb.append('=');
        sb.append(this.f62222f);
        if (this.f62228l) {
            if (this.f62223g == Long.MIN_VALUE) {
                sb.append("; max-age=0");
            } else {
                sb.append("; expires=");
                sb.append(C20046d.m8237a(new Date(this.f62223g)));
            }
        }
        if (!this.f62229m) {
            sb.append("; domain=");
            if (z) {
                sb.append(".");
            }
            sb.append(this.f62224h);
        }
        sb.append("; path=");
        sb.append(this.f62225i);
        if (this.f62226j) {
            sb.append("; secure");
        }
        if (this.f62227k) {
            sb.append("; httponly");
        }
        return sb.toString();
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof C20139m)) {
            return false;
        }
        C20139m mVar = (C20139m) obj;
        return mVar.f62221e.equals(this.f62221e) && mVar.f62222f.equals(this.f62222f) && mVar.f62224h.equals(this.f62224h) && mVar.f62225i.equals(this.f62225i) && mVar.f62223g == this.f62223g && mVar.f62226j == this.f62226j && mVar.f62227k == this.f62227k && mVar.f62228l == this.f62228l && mVar.f62229m == this.f62229m;
    }

    public int hashCode() {
        long j = this.f62223g;
        return ((((((((((((((((527 + this.f62221e.hashCode()) * 31) + this.f62222f.hashCode()) * 31) + this.f62224h.hashCode()) * 31) + this.f62225i.hashCode()) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + (!this.f62226j ? 1 : 0)) * 31) + (!this.f62227k ? 1 : 0)) * 31) + (!this.f62228l ? 1 : 0)) * 31) + (!this.f62229m ? 1 : 0);
    }
}
