package com.google.zxing.client.result;

import com.alipay.sdk.util.C2794j;
import com.google.zxing.C7107k;
import com.uuzuche.lib_zxing.decoding.C16580f;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.google.zxing.client.result.ae */
/* loaded from: classes4.dex */
public final class C7026ae extends AbstractC7050t {

    /* renamed from: b */
    private static final Pattern f23100b = Pattern.compile("BEGIN:VCARD", 2);

    /* renamed from: c */
    private static final Pattern f23101c = Pattern.compile("\\d{4}-?\\d{2}-?\\d{2}");

    /* renamed from: d */
    private static final Pattern f23102d = Pattern.compile("\r\n[ \t]");

    /* renamed from: e */
    private static final Pattern f23103e = Pattern.compile("\\\\[nN]");

    /* renamed from: f */
    private static final Pattern f23104f = Pattern.compile("\\\\([,;\\\\])");

    /* renamed from: g */
    private static final Pattern f23105g = Pattern.compile("=");

    /* renamed from: h */
    private static final Pattern f23106h = Pattern.compile(C2794j.f5764b);

    /* renamed from: i */
    private static final Pattern f23107i = Pattern.compile("(?<!\\\\);+");

    /* renamed from: j */
    private static final Pattern f23108j = Pattern.compile(C16737c.f52602r);

    /* renamed from: k */
    private static final Pattern f23109k = Pattern.compile("[;,]");

    /* renamed from: a */
    public C7034d mo46827b(C7107k kVar) {
        String c = m46846c(kVar);
        Matcher matcher = f23100b.matcher(c);
        if (!matcher.find() || matcher.start() != 0) {
            return null;
        }
        List<List<String>> a = m46975a((CharSequence) "FN", c, true, false);
        if (a == null) {
            a = m46975a((CharSequence) "N", c, true, false);
            m46974a((Iterable<List<String>>) a);
        }
        List<String> b = m46970b((CharSequence) "NICKNAME", c, true, false);
        String[] split = b == null ? null : f23108j.split(b.get(0));
        List<List<String>> a2 = m46975a((CharSequence) "TEL", c, true, false);
        List<List<String>> a3 = m46975a((CharSequence) "EMAIL", c, true, false);
        List<String> b2 = m46970b((CharSequence) "NOTE", c, false, false);
        List<List<String>> a4 = m46975a((CharSequence) "ADR", c, true, true);
        List<String> b3 = m46970b((CharSequence) "ORG", c, true, true);
        List<String> b4 = m46970b((CharSequence) "BDAY", c, true, false);
        List<String> list = (b4 == null || m46977a(b4.get(0))) ? b4 : null;
        List<String> b5 = m46970b((CharSequence) "TITLE", c, true, false);
        List<List<String>> a5 = m46975a((CharSequence) "URL", c, true, false);
        List<String> b6 = m46970b((CharSequence) "IMPP", c, true, false);
        List<String> b7 = m46970b((CharSequence) "GEO", c, true, false);
        String[] split2 = b7 == null ? null : f23109k.split(b7.get(0));
        return new C7034d(m46973a((Collection<List<String>>) a), split, null, m46973a((Collection<List<String>>) a2), m46969b(a2), m46973a((Collection<List<String>>) a3), m46969b(a3), m46972a(b6), m46972a(b2), m46973a((Collection<List<String>>) a4), m46969b(a4), m46972a(b3), m46972a(list), m46972a(b5), m46973a((Collection<List<String>>) a5), (split2 == null || split2.length == 2) ? split2 : null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static List<List<String>> m46975a(CharSequence charSequence, String str, boolean z, boolean z2) {
        String str2;
        String str3;
        boolean z3;
        ArrayList arrayList;
        int indexOf;
        String str4;
        int length = str.length();
        int i = 0;
        int i2 = 0;
        ArrayList arrayList2 = null;
        while (i2 < length) {
            int i3 = 2;
            Matcher matcher = Pattern.compile("(?:^|\n)" + ((Object) charSequence) + "(?:;([^:]*))?:", 2).matcher(str);
            if (i2 > 0) {
                i2--;
            }
            if (!matcher.find(i2)) {
                break;
            }
            int end = matcher.end(i);
            String group = matcher.group(1);
            if (group != null) {
                String[] split = f23106h.split(group);
                int length2 = split.length;
                int i4 = 0;
                arrayList = null;
                z3 = false;
                str3 = null;
                str2 = null;
                while (i4 < length2) {
                    String str5 = split[i4];
                    if (arrayList == null) {
                        arrayList = new ArrayList(1);
                    }
                    arrayList.add(str5);
                    String[] split2 = f23105g.split(str5, i3);
                    if (split2.length > 1) {
                        String str6 = split2[0];
                        String str7 = split2[1];
                        if ("ENCODING".equalsIgnoreCase(str6) && "QUOTED-PRINTABLE".equalsIgnoreCase(str7)) {
                            z3 = true;
                        } else if ("CHARSET".equalsIgnoreCase(str6)) {
                            str3 = str7;
                        } else if ("VALUE".equalsIgnoreCase(str6)) {
                            str2 = str7;
                        }
                    }
                    i4++;
                    i3 = 2;
                }
            } else {
                arrayList = null;
                z3 = false;
                str3 = null;
                str2 = null;
            }
            int i5 = end;
            while (true) {
                indexOf = str.indexOf(10, i5);
                if (indexOf < 0) {
                    break;
                }
                if (indexOf < str.length() - 1) {
                    int i6 = indexOf + 1;
                    if (str.charAt(i6) == ' ' || str.charAt(i6) == '\t') {
                        i5 = indexOf + 2;
                    }
                }
                if (!z3) {
                    break;
                }
                if (indexOf > 0) {
                    if (str.charAt(indexOf - 1) == '=') {
                        i5 = indexOf + 1;
                    }
                }
                if (indexOf < 2) {
                    break;
                }
                if (str.charAt(indexOf - 2) != '=') {
                    break;
                }
                i5 = indexOf + 1;
            }
            if (indexOf < 0) {
                i2 = length;
            } else {
                if (indexOf > end) {
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList(1);
                    }
                    if (indexOf > 0 && str.charAt(indexOf - 1) == '\r') {
                        indexOf--;
                    }
                    String substring = str.substring(end, indexOf);
                    if (z) {
                        substring = substring.trim();
                    }
                    if (z3) {
                        str4 = m46976a(substring, str3);
                        if (z2) {
                            str4 = f23107i.matcher(str4).replaceAll("\n").trim();
                        }
                    } else {
                        if (z2) {
                            substring = f23107i.matcher(substring).replaceAll("\n").trim();
                        }
                        str4 = f23104f.matcher(f23103e.matcher(f23102d.matcher(substring).replaceAll("")).replaceAll("\n")).replaceAll("$1");
                    }
                    if ("uri".equals(str2)) {
                        try {
                            str4 = URI.create(str4).getSchemeSpecificPart();
                        } catch (IllegalArgumentException unused) {
                        }
                    }
                    if (arrayList == null) {
                        ArrayList arrayList3 = new ArrayList(1);
                        arrayList3.add(str4);
                        arrayList2.add(arrayList3);
                    } else {
                        arrayList.add(0, str4);
                        arrayList2.add(arrayList);
                        i2 = indexOf + 1;
                    }
                }
                i2 = indexOf + 1;
            }
            i = 0;
        }
        return arrayList2;
    }

    /* renamed from: a */
    private static String m46976a(CharSequence charSequence, String str) {
        char charAt;
        int length = charSequence.length();
        StringBuilder sb = new StringBuilder(length);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i = 0;
        while (i < length) {
            char charAt2 = charSequence.charAt(i);
            if (!(charAt2 == '\n' || charAt2 == '\r')) {
                if (charAt2 != '=') {
                    m46978a(byteArrayOutputStream, str, sb);
                    sb.append(charAt2);
                } else if (!(i >= length - 2 || (charAt = charSequence.charAt(i + 1)) == '\r' || charAt == '\n')) {
                    i += 2;
                    char charAt3 = charSequence.charAt(i);
                    int a = m46856a(charAt);
                    int a2 = m46856a(charAt3);
                    if (a >= 0 && a2 >= 0) {
                        byteArrayOutputStream.write((a << 4) + a2);
                    }
                }
            }
            i++;
        }
        m46978a(byteArrayOutputStream, str, sb);
        return sb.toString();
    }

    /* renamed from: a */
    private static void m46978a(ByteArrayOutputStream byteArrayOutputStream, String str, StringBuilder sb) {
        String str2;
        if (byteArrayOutputStream.size() > 0) {
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (str == null) {
                str2 = new String(byteArray, StandardCharsets.UTF_8);
            } else {
                try {
                    str2 = new String(byteArray, str);
                } catch (UnsupportedEncodingException unused) {
                    str2 = new String(byteArray, StandardCharsets.UTF_8);
                }
            }
            byteArrayOutputStream.reset();
            sb.append(str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static List<String> m46970b(CharSequence charSequence, String str, boolean z, boolean z2) {
        List<List<String>> a = m46975a(charSequence, str, z, z2);
        if (a == null || a.isEmpty()) {
            return null;
        }
        return a.get(0);
    }

    /* renamed from: a */
    private static String m46972a(List<String> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    /* renamed from: a */
    private static String[] m46973a(Collection<List<String>> collection) {
        if (collection == null || collection.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList(collection.size());
        for (List<String> list : collection) {
            String str = list.get(0);
            if (str != null && !str.isEmpty()) {
                arrayList.add(str);
            }
        }
        return (String[]) arrayList.toArray(f23192a);
    }

    /* renamed from: b */
    private static String[] m46969b(Collection<List<String>> collection) {
        String str;
        if (collection == null || collection.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList(collection.size());
        for (List<String> list : collection) {
            String str2 = list.get(0);
            if (str2 != null && !str2.isEmpty()) {
                int i = 1;
                while (true) {
                    if (i >= list.size()) {
                        str = null;
                        break;
                    }
                    String str3 = list.get(i);
                    int indexOf = str3.indexOf(61);
                    if (indexOf < 0) {
                        str = str3;
                        break;
                    } else if (C16580f.C16585e.f52105c.equalsIgnoreCase(str3.substring(0, indexOf))) {
                        str = str3.substring(indexOf + 1);
                        break;
                    } else {
                        i++;
                    }
                }
                arrayList.add(str);
            }
        }
        return (String[]) arrayList.toArray(f23192a);
    }

    /* renamed from: a */
    private static boolean m46977a(CharSequence charSequence) {
        return charSequence == null || f23101c.matcher(charSequence).matches();
    }

    /* renamed from: a */
    private static void m46974a(Iterable<List<String>> iterable) {
        int indexOf;
        if (iterable != null) {
            for (List<String> list : iterable) {
                String str = list.get(0);
                String[] strArr = new String[5];
                int i = 0;
                int i2 = 0;
                while (i < 4 && (indexOf = str.indexOf(59, i2)) >= 0) {
                    strArr[i] = str.substring(i2, indexOf);
                    i++;
                    i2 = indexOf + 1;
                }
                strArr[i] = str.substring(i2);
                StringBuilder sb = new StringBuilder(100);
                m46971a(strArr, 3, sb);
                m46971a(strArr, 1, sb);
                m46971a(strArr, 2, sb);
                m46971a(strArr, 0, sb);
                m46971a(strArr, 4, sb);
                list.set(0, sb.toString().trim());
            }
        }
    }

    /* renamed from: a */
    private static void m46971a(String[] strArr, int i, StringBuilder sb) {
        if (strArr[i] != null && !strArr[i].isEmpty()) {
            if (sb.length() > 0) {
                sb.append(' ');
            }
            sb.append(strArr[i]);
        }
    }
}
