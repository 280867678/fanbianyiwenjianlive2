package com;

import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: ۢۖۢۢۖۖۢۢۢۢۖۢۢۢۖۢۖۖۢۖۢۢۖۢۢۖۢۢۖۖ */
/* renamed from: com.qK */
/* loaded from: classes6.dex */
public final class C11378qK {

    /* renamed from: j */
    public static final Pattern f38936j = Pattern.compile("(\\d{2,4})[^\\d]*");

    /* renamed from: k */
    public static final Pattern f38937k = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");

    /* renamed from: l */
    public static final Pattern f38938l = Pattern.compile("(\\d{1,2})[^\\d]*");

    /* renamed from: m */
    public static final Pattern f38939m = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    /* renamed from: a */
    public final String f38940a;

    /* renamed from: b */
    public final String f38941b;

    /* renamed from: c */
    public final long f38942c;

    /* renamed from: d */
    public final String f38943d;

    /* renamed from: e */
    public final String f38944e;

    /* renamed from: f */
    public final boolean f38945f;

    /* renamed from: g */
    public final boolean f38946g;

    /* renamed from: h */
    public final boolean f38947h;

    /* renamed from: i */
    public final boolean f38948i;

    public C11378qK(String str, String str2, long j, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4) {
        this.f38940a = str;
        this.f38941b = str2;
        this.f38942c = j;
        this.f38943d = str3;
        this.f38944e = str4;
        this.f38945f = z;
        this.f38946g = z2;
        this.f38948i = z3;
        this.f38947h = z4;
    }

    /* renamed from: a */
    public static int m33710a(String str, int i, int i2, boolean z) {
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
    public static long m33711a(String str, int i, int i2) {
        int a = m33710a(str, i, i2, false);
        Matcher matcher = f38939m.matcher(str);
        int i3 = -1;
        int i4 = -1;
        int i5 = -1;
        int i6 = -1;
        int i7 = -1;
        int i8 = -1;
        while (a < i2) {
            int a2 = m33710a(str, a + 1, i2, true);
            matcher.region(a, a2);
            if (i4 == -1 && matcher.usePattern(f38939m).matches()) {
                i4 = Integer.parseInt(matcher.group(1));
                i7 = Integer.parseInt(matcher.group(2));
                i8 = Integer.parseInt(matcher.group(3));
            } else if (i5 == -1 && matcher.usePattern(f38938l).matches()) {
                i5 = Integer.parseInt(matcher.group(1));
            } else if (i6 == -1 && matcher.usePattern(f38937k).matches()) {
                i6 = f38937k.pattern().indexOf(matcher.group(1).toLowerCase(Locale.US)) / 4;
            } else if (i3 == -1 && matcher.usePattern(f38936j).matches()) {
                i3 = Integer.parseInt(matcher.group(1));
            }
            a = m33710a(str, a2 + 1, i2, false);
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
            GregorianCalendar gregorianCalendar = new GregorianCalendar(C8600oh.f27723e);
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

    /* JADX WARN: Code restructure failed: missing block: B:117:0x0215, code lost:
        if (r0 == null) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00d7, code lost:
        if (r19 <= 0) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01b4, code lost:
        if (r3 == false) goto L118;
     */
    /* JADX WARN: Removed duplicated region for block: B:133:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0259 A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.List<arm.vj> m33712a(arm.dk r33, arm.ck r34) {
        /*
            Method dump skipped, instructions count: 617
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.C11378qK.m33712a(com.dd, com.cg):java.util.List");
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C11378qK)) {
            return false;
        }
        C11378qK qKVar = (C11378qK) obj;
        return qKVar.f38940a.equals(this.f38940a) && qKVar.f38941b.equals(this.f38941b) && qKVar.f38943d.equals(this.f38943d) && qKVar.f38944e.equals(this.f38944e) && qKVar.f38942c == this.f38942c && qKVar.f38945f == this.f38945f && qKVar.f38946g == this.f38946g && qKVar.f38947h == this.f38947h && qKVar.f38948i == this.f38948i;
    }

    public int hashCode() {
        int hashCode = this.f38941b.hashCode();
        int hashCode2 = this.f38943d.hashCode();
        int hashCode3 = this.f38944e.hashCode();
        long j = this.f38942c;
        return ((((((((((hashCode3 + ((hashCode2 + ((hashCode + ((this.f38940a.hashCode() + 527) * 31)) * 31)) * 31)) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + (!this.f38945f ? 1 : 0)) * 31) + (!this.f38946g ? 1 : 0)) * 31) + (!this.f38947h ? 1 : 0)) * 31) + (!this.f38948i ? 1 : 0);
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f38940a);
        sb.append('=');
        sb.append(this.f38941b);
        if (this.f38947h) {
            if (this.f38942c == Long.MIN_VALUE) {
                str = "; max-age=0";
            } else {
                sb.append("; expires=");
                str = C5179gJ.f15415a.get().format(new Date(this.f38942c));
            }
            sb.append(str);
        }
        if (!this.f38948i) {
            sb.append("; domain=");
            sb.append(this.f38943d);
        }
        sb.append("; path=");
        sb.append(this.f38944e);
        if (this.f38945f) {
            sb.append("; secure");
        }
        if (this.f38946g) {
            sb.append("; httponly");
        }
        return sb.toString();
    }
}
