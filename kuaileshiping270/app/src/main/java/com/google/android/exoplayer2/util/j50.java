package com.google.android.exoplayer2.util;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.Nullable;

/* loaded from: classes5.dex */
public final class j50 {
    public static final Pattern OooOO0 = Pattern.compile("(\\d{2,4})[^\\d]*");
    public static final Pattern OooOO0O = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");
    public static final Pattern OooOO0o = Pattern.compile("(\\d{1,2})[^\\d]*");
    public static final Pattern OooOOO0 = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");
    public final boolean OooO;
    public final String OooO00o;
    public final String OooO0O0;
    public final long OooO0OO;
    public final String OooO0Oo;
    public final boolean OooO0o;
    public final String OooO0o0;
    public final boolean OooO0oO;
    public final boolean OooO0oo;

    public j50(String str, String str2, long j, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4) {
        this.OooO00o = str;
        this.OooO0O0 = str2;
        this.OooO0OO = j;
        this.OooO0Oo = str3;
        this.OooO0o0 = str4;
        this.OooO0o = z;
        this.OooO0oO = z2;
        this.OooO = z3;
        this.OooO0oo = z4;
    }

    public static long OooO(String str) {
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

    public static int OooO00o(String str, int i, int i2, boolean z) {
        while (i < i2) {
            char charAt = str.charAt(i);
            if (((charAt < ' ' && charAt != '\t') || charAt >= 127 || (charAt >= '0' && charAt <= '9') || ((charAt >= 'a' && charAt <= 'z') || ((charAt >= 'A' && charAt <= 'Z') || charAt == ':'))) == (!z)) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static boolean OooO0O0(String str, String str2) {
        if (str.equals(str2)) {
            return true;
        }
        return str.endsWith(str2) && str.charAt((str.length() - str2.length()) - 1) == '.' && !j60.Oooo0o0(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0128  */
    @javax.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.exoplayer2.util.j50 OooO0Oo(long r23, com.google.android.exoplayer2.util.s50 r25, java.lang.String r26) {
        /*
            Method dump skipped, instructions count: 311
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.util.j50.OooO0Oo(long, com.google.android.exoplayer2.util.s50, java.lang.String):com.google.android.exoplayer2.util.j50");
    }

    public static List<j50> OooO0o(s50 s50Var, r50 r50Var) {
        List<String> OooOO02 = r50Var.OooOO0("Set-Cookie");
        int size = OooOO02.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            j50 OooO0o0 = OooO0o0(s50Var, OooOO02.get(i));
            if (OooO0o0 != null) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(OooO0o0);
            }
        }
        if (arrayList != null) {
            return Collections.unmodifiableList(arrayList);
        }
        return Collections.emptyList();
    }

    @Nullable
    public static j50 OooO0o0(s50 s50Var, String str) {
        return OooO0Oo(System.currentTimeMillis(), s50Var, str);
    }

    public static String OooO0oO(String str) {
        if (!str.endsWith(".")) {
            if (str.startsWith(".")) {
                str = str.substring(1);
            }
            String OooO0OO = j60.OooO0OO(str);
            if (OooO0OO != null) {
                return OooO0OO;
            }
            throw new IllegalArgumentException();
        }
        throw new IllegalArgumentException();
    }

    public static long OooO0oo(String str, int i, int i2) {
        int OooO00o = OooO00o(str, i, i2, false);
        Matcher matcher = OooOOO0.matcher(str);
        int i3 = -1;
        int i4 = -1;
        int i5 = -1;
        int i6 = -1;
        int i7 = -1;
        int i8 = -1;
        while (OooO00o < i2) {
            int OooO00o2 = OooO00o(str, OooO00o + 1, i2, true);
            matcher.region(OooO00o, OooO00o2);
            if (i4 == -1 && matcher.usePattern(OooOOO0).matches()) {
                i4 = Integer.parseInt(matcher.group(1));
                i7 = Integer.parseInt(matcher.group(2));
                i8 = Integer.parseInt(matcher.group(3));
            } else if (i5 == -1 && matcher.usePattern(OooOO0o).matches()) {
                i5 = Integer.parseInt(matcher.group(1));
            } else if (i6 == -1 && matcher.usePattern(OooOO0O).matches()) {
                i6 = OooOO0O.pattern().indexOf(matcher.group(1).toLowerCase(Locale.US)) / 4;
            } else if (i3 == -1 && matcher.usePattern(OooOO0).matches()) {
                i3 = Integer.parseInt(matcher.group(1));
            }
            OooO00o = OooO00o(str, OooO00o2 + 1, i2, false);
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
            GregorianCalendar gregorianCalendar = new GregorianCalendar(j60.OooO0oo);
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

    public String OooO0OO() {
        return this.OooO00o;
    }

    public String OooOO0(boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.OooO00o);
        sb.append('=');
        sb.append(this.OooO0O0);
        if (this.OooO0oo) {
            if (this.OooO0OO == Long.MIN_VALUE) {
                sb.append("; max-age=0");
            } else {
                sb.append("; expires=");
                sb.append(f70.OooO00o(new Date(this.OooO0OO)));
            }
        }
        if (!this.OooO) {
            sb.append("; domain=");
            if (z) {
                sb.append(".");
            }
            sb.append(this.OooO0Oo);
        }
        sb.append("; path=");
        sb.append(this.OooO0o0);
        if (this.OooO0o) {
            sb.append("; secure");
        }
        if (this.OooO0oO) {
            sb.append("; httponly");
        }
        return sb.toString();
    }

    public String OooOO0O() {
        return this.OooO0O0;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof j50)) {
            return false;
        }
        j50 j50Var = (j50) obj;
        return j50Var.OooO00o.equals(this.OooO00o) && j50Var.OooO0O0.equals(this.OooO0O0) && j50Var.OooO0Oo.equals(this.OooO0Oo) && j50Var.OooO0o0.equals(this.OooO0o0) && j50Var.OooO0OO == this.OooO0OO && j50Var.OooO0o == this.OooO0o && j50Var.OooO0oO == this.OooO0oO && j50Var.OooO0oo == this.OooO0oo && j50Var.OooO == this.OooO;
    }

    public int hashCode() {
        long j = this.OooO0OO;
        return ((((((((((((((((527 + this.OooO00o.hashCode()) * 31) + this.OooO0O0.hashCode()) * 31) + this.OooO0Oo.hashCode()) * 31) + this.OooO0o0.hashCode()) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + (!this.OooO0o ? 1 : 0)) * 31) + (!this.OooO0oO ? 1 : 0)) * 31) + (!this.OooO0oo ? 1 : 0)) * 31) + (!this.OooO ? 1 : 0);
    }

    public String toString() {
        return OooOO0(false);
    }
}
