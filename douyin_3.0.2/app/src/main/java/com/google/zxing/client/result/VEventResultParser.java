package com.google.zxing.client.result;

import com.google.android.gms.stats.CodePackage;
import com.google.zxing.Result;
import java.util.List;

/* renamed from: com.google.zxing.client.result.af */
/* loaded from: classes.dex */
public final class VEventResultParser extends ResultParser {
    /* renamed from: a */
    public CalendarParsedResult mo13138b(Result kVar) {
        double d;
        String c = m13157c(kVar);
        if (c.indexOf("BEGIN:VEVENT") < 0) {
            return null;
        }
        String a = m13280a((CharSequence) "SUMMARY", c, true);
        String a2 = m13280a((CharSequence) "DTSTART", c, true);
        if (a2 == null) {
            return null;
        }
        String a3 = m13280a((CharSequence) "DTEND", c, true);
        String a4 = m13280a((CharSequence) "DURATION", c, true);
        String a5 = m13280a((CharSequence) CodePackage.LOCATION, c, true);
        String a6 = m13279a(m13280a((CharSequence) "ORGANIZER", c, true));
        String[] b = m13278b("ATTENDEE", c, true);
        if (b != null) {
            for (int i = 0; i < b.length; i++) {
                b[i] = m13279a(b[i]);
            }
        }
        String a7 = m13280a((CharSequence) "DESCRIPTION", c, true);
        String a8 = m13280a((CharSequence) "GEO", c, true);
        double d2 = Double.NaN;
        if (a8 == null) {
            d = Double.NaN;
        } else {
            int indexOf = a8.indexOf(59);
            if (indexOf < 0) {
                return null;
            }
            try {
                d2 = Double.parseDouble(a8.substring(0, indexOf));
                d = Double.parseDouble(a8.substring(indexOf + 1));
            } catch (NumberFormatException unused) {
                return null;
            }
        }
        try {
            return new CalendarParsedResult(a, a2, a3, a4, a5, a6, b, a7, d2, d);
        } catch (IllegalArgumentException unused2) {
            return null;
        }
    }

    /* renamed from: a */
    private static String m13280a(CharSequence charSequence, String str, boolean z) {
        List<String> b = VCardResultParser.m13283b(charSequence, str, z, false);
        if (b == null || b.isEmpty()) {
            return null;
        }
        return b.get(0);
    }

    /* renamed from: b */
    private static String[] m13278b(CharSequence charSequence, String str, boolean z) {
        List<List<String>> a = VCardResultParser.m13288a(charSequence, str, z, false);
        if (a == null || a.isEmpty()) {
            return null;
        }
        int size = a.size();
        String[] strArr = new String[size];
        for (int i = 0; i < size; i++) {
            strArr[i] = a.get(i).get(0);
        }
        return strArr;
    }

    /* renamed from: a */
    private static String m13279a(String str) {
        return str != null ? (str.startsWith("mailto:") || str.startsWith("MAILTO:")) ? str.substring(7) : str : str;
    }
}
