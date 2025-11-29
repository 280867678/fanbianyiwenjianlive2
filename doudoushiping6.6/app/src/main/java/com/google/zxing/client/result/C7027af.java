package com.google.zxing.client.result;

import com.google.zxing.C7107k;
import com.tencent.smtt.sdk.WebView;
import java.util.List;

/* renamed from: com.google.zxing.client.result.af */
/* loaded from: classes4.dex */
public final class C7027af extends AbstractC7050t {
    /* renamed from: a */
    public C7037g mo46827b(C7107k kVar) {
        double d;
        String c = m46846c(kVar);
        if (c.indexOf("BEGIN:VEVENT") < 0) {
            return null;
        }
        String a = m46967a((CharSequence) "SUMMARY", c, true);
        String a2 = m46967a((CharSequence) "DTSTART", c, true);
        if (a2 == null) {
            return null;
        }
        String a3 = m46967a((CharSequence) "DTEND", c, true);
        String a4 = m46967a((CharSequence) "DURATION", c, true);
        String a5 = m46967a((CharSequence) "LOCATION", c, true);
        String a6 = m46966a(m46967a((CharSequence) "ORGANIZER", c, true));
        String[] b = m46965b("ATTENDEE", c, true);
        if (b != null) {
            for (int i = 0; i < b.length; i++) {
                b[i] = m46966a(b[i]);
            }
        }
        String a7 = m46967a((CharSequence) "DESCRIPTION", c, true);
        String a8 = m46967a((CharSequence) "GEO", c, true);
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
            } catch (NumberFormatException | IllegalArgumentException unused) {
                return null;
            }
        }
        return new C7037g(a, a2, a3, a4, a5, a6, b, a7, d2, d);
    }

    /* renamed from: a */
    private static String m46967a(CharSequence charSequence, String str, boolean z) {
        List<String> b = C7026ae.m46970b(charSequence, str, z, false);
        if (b == null || b.isEmpty()) {
            return null;
        }
        return b.get(0);
    }

    /* renamed from: b */
    private static String[] m46965b(CharSequence charSequence, String str, boolean z) {
        List<List<String>> a = C7026ae.m46975a(charSequence, str, z, false);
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
    private static String m46966a(String str) {
        return str != null ? (str.startsWith(WebView.SCHEME_MAILTO) || str.startsWith("MAILTO:")) ? str.substring(7) : str : str;
    }
}
