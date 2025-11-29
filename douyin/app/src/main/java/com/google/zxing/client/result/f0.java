package com.google.zxing.client.result;

import com.google.zxing.k;
import java.util.List;

/* compiled from: VEventResultParser.java */
/* loaded from: classes.dex */
public final class f0 extends t {
    private static String[] b(CharSequence charSequence, String str, boolean z) {
        List<List<String>> b2 = e0.b(charSequence, str, z, false);
        if (b2 == null || b2.isEmpty()) {
            return null;
        }
        int size = b2.size();
        String[] strArr = new String[size];
        for (int i = 0; i < size; i++) {
            strArr[i] = b2.get(i).get(0);
        }
        return strArr;
    }

    private static String e(String str) {
        return str != null ? (str.startsWith("mailto:") || str.startsWith("MAILTO:")) ? str.substring(7) : str : str;
    }

    @Override // com.google.zxing.client.result.t
    public g a(k kVar) {
        double d2;
        String b2 = t.b(kVar);
        if (b2.indexOf("BEGIN:VEVENT") < 0) {
            return null;
        }
        String a2 = a((CharSequence) "SUMMARY", b2, true);
        String a3 = a((CharSequence) "DTSTART", b2, true);
        if (a3 == null) {
            return null;
        }
        String a4 = a((CharSequence) "DTEND", b2, true);
        String a5 = a((CharSequence) "DURATION", b2, true);
        String a6 = a((CharSequence) "LOCATION", b2, true);
        String e = e(a((CharSequence) "ORGANIZER", b2, true));
        String[] b3 = b("ATTENDEE", b2, true);
        if (b3 != null) {
            for (int i = 0; i < b3.length; i++) {
                b3[i] = e(b3[i]);
            }
        }
        String a7 = a((CharSequence) "DESCRIPTION", b2, true);
        String a8 = a((CharSequence) "GEO", b2, true);
        double d3 = Double.NaN;
        if (a8 == null) {
            d2 = Double.NaN;
        } else {
            int indexOf = a8.indexOf(59);
            if (indexOf < 0) {
                return null;
            }
            try {
                d3 = Double.parseDouble(a8.substring(0, indexOf));
                d2 = Double.parseDouble(a8.substring(indexOf + 1));
            } catch (NumberFormatException | IllegalArgumentException unused) {
                return null;
            }
        }
        return new g(a2, a3, a4, a5, a6, e, b3, a7, d3, d2);
    }

    private static String a(CharSequence charSequence, String str, boolean z) {
        List<String> a2 = e0.a(charSequence, str, z, false);
        if (a2 == null || a2.isEmpty()) {
            return null;
        }
        return a2.get(0);
    }
}
