package com.google.zxing.client.result;

import com.google.zxing.Result;
import java.util.List;

/* renamed from: com.google.zxing.client.result.af */
/* loaded from: classes2.dex */
public final class VEventResultParser extends ResultParser {
    /* renamed from: a */
    public CalendarParsedResult mo15723b(Result kVar) {
        double d;
        String c = m15742c(kVar);
        if (c.indexOf("BEGIN:VEVENT") < 0) {
            return null;
        }
        String a = m15865a((CharSequence) "SUMMARY", c, true);
        String a2 = m15865a((CharSequence) "DTSTART", c, true);
        if (a2 == null) {
            return null;
        }
        String a3 = m15865a((CharSequence) "DTEND", c, true);
        String a4 = m15865a((CharSequence) "DURATION", c, true);
        String a5 = m15865a((CharSequence) "LOCATION", c, true);
        String a6 = m15864a(m15865a((CharSequence) "ORGANIZER", c, true));
        String[] b = m15863b("ATTENDEE", c, true);
        if (b != null) {
            for (int i = 0; i < b.length; i++) {
                b[i] = m15864a(b[i]);
            }
        }
        String a7 = m15865a((CharSequence) "DESCRIPTION", c, true);
        String a8 = m15865a((CharSequence) "GEO", c, true);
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
    private static String m15865a(CharSequence charSequence, String str, boolean z) {
        List<String> b = VCardResultParser.m15868b(charSequence, str, z, false);
        if (b == null || b.isEmpty()) {
            return null;
        }
        return b.get(0);
    }

    /* renamed from: b */
    private static String[] m15863b(CharSequence charSequence, String str, boolean z) {
        List<List<String>> a = VCardResultParser.m15873a(charSequence, str, z, false);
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
    private static String m15864a(String str) {
        return str != null ? (str.startsWith("mailto:") || str.startsWith("MAILTO:")) ? str.substring(7) : str : str;
    }
}
