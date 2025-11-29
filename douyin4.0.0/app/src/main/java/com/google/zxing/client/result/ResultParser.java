package com.google.zxing.client.result;

import com.alipay.sdk.p121g.C1685a;
import com.google.zxing.Result;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

/* renamed from: com.google.zxing.client.result.t */
/* loaded from: classes2.dex */
public abstract class ResultParser {

    /* renamed from: a */
    private static final ResultParser[] f25865a = {new BookmarkDoCoMoResultParser(), new AddressBookDoCoMoResultParser(), new EmailDoCoMoResultParser(), new AddressBookAUResultParser(), new VCardResultParser(), new BizcardResultParser(), new VEventResultParser(), new EmailAddressResultParser(), new SMTPResultParser(), new TelResultParser(), new SMSMMSResultParser(), new SMSTOMMSTOResultParser(), new GeoResultParser(), new WifiResultParser(), new URLTOResultParser(), new URIResultParser(), new ISBNResultParser(), new ProductResultParser(), new ExpandedProductResultParser(), new VINResultParser()};

    /* renamed from: b */
    private static final Pattern f25866b = Pattern.compile("\\d+");

    /* renamed from: c */
    private static final Pattern f25867c = Pattern.compile(C1685a.f11438b);

    /* renamed from: d */
    private static final Pattern f25868d = Pattern.compile("=");

    /* renamed from: e */
    private static final String f25869e = "\ufeff";

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static int m15752a(char c) {
        if (c >= '0' && c <= '9') {
            return c - '0';
        }
        if (c >= 'a' && c <= 'f') {
            return (c - 'a') + 10;
        }
        if (c < 'A' || c > 'F') {
            return -1;
        }
        return (c - 'A') + 10;
    }

    /* renamed from: b */
    public abstract ParsedResult mo15723b(Result kVar);

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public static String m15742c(Result kVar) {
        String a = kVar.m15263a();
        return a.startsWith(f25869e) ? a.substring(1) : a;
    }

    /* renamed from: d */
    public static ParsedResult m15740d(Result kVar) {
        for (ResultParser tVar : f25865a) {
            ParsedResult b = tVar.mo15723b(kVar);
            if (b != null) {
                return b;
            }
        }
        return new TextParsedResult(kVar.m15263a(), null);
    }

    /* renamed from: a */
    protected static void m15747a(String str, StringBuilder sb) {
        if (str != null) {
            sb.append('\n');
            sb.append(str);
        }
    }

    /* renamed from: a */
    protected static void m15746a(String[] strArr, StringBuilder sb) {
        if (strArr != null) {
            for (String str : strArr) {
                sb.append('\n');
                sb.append(str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public static String[] m15744b(String str) {
        if (str == null) {
            return null;
        }
        return new String[]{str};
    }

    /* renamed from: c */
    protected static String m15741c(String str) {
        int indexOf = str.indexOf(92);
        if (indexOf < 0) {
            return str;
        }
        int length = str.length();
        StringBuilder sb = new StringBuilder(length - 1);
        sb.append(str.toCharArray(), 0, indexOf);
        boolean z = false;
        while (indexOf < length) {
            char charAt = str.charAt(indexOf);
            if (z || charAt != '\\') {
                sb.append(charAt);
                z = false;
            } else {
                z = true;
            }
            indexOf++;
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static boolean m15751a(CharSequence charSequence, int i) {
        return charSequence != null && i > 0 && i == charSequence.length() && f25866b.matcher(charSequence).matches();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static boolean m15750a(CharSequence charSequence, int i, int i2) {
        int i3;
        return charSequence != null && i2 > 0 && charSequence.length() >= (i3 = i2 + i) && f25866b.matcher(charSequence.subSequence(i, i3)).matches();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static Map<String, String> m15739d(String str) {
        int indexOf = str.indexOf(63);
        if (indexOf < 0) {
            return null;
        }
        HashMap hashMap = new HashMap(3);
        for (String str2 : f25867c.split(str.substring(indexOf + 1))) {
            m15749a(str2, hashMap);
        }
        return hashMap;
    }

    /* renamed from: a */
    private static void m15749a(CharSequence charSequence, Map<String, String> map) {
        String[] split = f25868d.split(charSequence, 2);
        if (split.length == 2) {
            try {
                map.put(split[0], m15738e(split[1]));
            } catch (IllegalArgumentException unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static String m15738e(String str) {
        try {
            return URLDecoder.decode(str, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            throw new IllegalStateException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String[] m15748a(String str, String str2, char c, boolean z) {
        int i;
        int length = str2.length();
        ArrayList arrayList = null;
        for (int i2 = 0; i2 < length; i2 = i) {
            int indexOf = str2.indexOf(str, i2);
            if (indexOf < 0) {
                break;
            }
            int length2 = indexOf + str.length();
            boolean z2 = true;
            i = length2;
            while (z2) {
                int indexOf2 = str2.indexOf(c, i);
                if (indexOf2 < 0) {
                    i = str2.length();
                    z2 = false;
                } else if (m15745b(str2, indexOf2) % 2 != 0) {
                    i = indexOf2 + 1;
                } else {
                    if (arrayList == null) {
                        arrayList = new ArrayList(3);
                    }
                    String c2 = m15741c(str2.substring(length2, indexOf2));
                    if (z) {
                        c2 = c2.trim();
                    }
                    if (!c2.isEmpty()) {
                        arrayList.add(c2);
                    }
                    i = indexOf2 + 1;
                    z2 = false;
                }
            }
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    /* renamed from: b */
    private static int m15745b(CharSequence charSequence, int i) {
        int i2 = 0;
        for (int i3 = i - 1; i3 >= 0 && charSequence.charAt(i3) == '\\'; i3--) {
            i2++;
        }
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static String m15743b(String str, String str2, char c, boolean z) {
        String[] a = m15748a(str, str2, c, z);
        if (a == null) {
            return null;
        }
        return a[0];
    }
}
