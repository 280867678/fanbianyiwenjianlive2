package com.google.zxing.client.result;

import com.alipay.sdk.util.g;
import com.google.zxing.k;
import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: VCardResultParser.java */
/* loaded from: classes.dex */
public final class e0 extends t {
    private static final Pattern f = Pattern.compile("BEGIN:VCARD", 2);
    private static final Pattern g = Pattern.compile("\\d{4}-?\\d{2}-?\\d{2}");
    private static final Pattern h = Pattern.compile("\r\n[ \t]");
    private static final Pattern i = Pattern.compile("\\\\[nN]");
    private static final Pattern j = Pattern.compile("\\\\([,;\\\\])");
    private static final Pattern k = Pattern.compile("=");
    private static final Pattern l = Pattern.compile(g.f3193b);
    private static final Pattern m = Pattern.compile("(?<!\\\\);+");
    private static final Pattern n = Pattern.compile(",");
    private static final Pattern o = Pattern.compile("[;,]");

    /* JADX INFO: Access modifiers changed from: package-private */
    public static List<List<String>> b(CharSequence charSequence, String str, boolean z, boolean z2) {
        String str2;
        String str3;
        boolean z3;
        ArrayList arrayList;
        int indexOf;
        String str4;
        int length = str.length();
        int i2 = 0;
        int i3 = 0;
        ArrayList arrayList2 = null;
        while (i3 < length) {
            int i4 = 2;
            Matcher matcher = Pattern.compile("(?:^|\n)" + ((Object) charSequence) + "(?:;([^:]*))?:", 2).matcher(str);
            if (i3 > 0) {
                i3--;
            }
            if (!matcher.find(i3)) {
                break;
            }
            int end = matcher.end(i2);
            String group = matcher.group(1);
            if (group != null) {
                String[] split = l.split(group);
                int length2 = split.length;
                int i5 = 0;
                arrayList = null;
                z3 = false;
                str3 = null;
                str2 = null;
                while (i5 < length2) {
                    String str5 = split[i5];
                    if (arrayList == null) {
                        arrayList = new ArrayList(1);
                    }
                    arrayList.add(str5);
                    String[] split2 = k.split(str5, i4);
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
                    i5++;
                    i4 = 2;
                }
            } else {
                arrayList = null;
                z3 = false;
                str3 = null;
                str2 = null;
            }
            int i6 = end;
            while (true) {
                indexOf = str.indexOf(10, i6);
                if (indexOf < 0) {
                    break;
                }
                if (indexOf < str.length() - 1) {
                    int i7 = indexOf + 1;
                    if (str.charAt(i7) == ' ' || str.charAt(i7) == '\t') {
                        i6 = indexOf + 2;
                    }
                }
                if (!z3) {
                    break;
                }
                if (indexOf > 0) {
                    if (str.charAt(indexOf - 1) == '=') {
                        i6 = indexOf + 1;
                    }
                }
                if (indexOf < 2) {
                    break;
                }
                if (str.charAt(indexOf - 2) != '=') {
                    break;
                }
                i6 = indexOf + 1;
            }
            if (indexOf < 0) {
                i3 = length;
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
                        str4 = a(substring, str3);
                        if (z2) {
                            str4 = m.matcher(str4).replaceAll("\n").trim();
                        }
                    } else {
                        if (z2) {
                            substring = m.matcher(substring).replaceAll("\n").trim();
                        }
                        str4 = j.matcher(i.matcher(h.matcher(substring).replaceAll("")).replaceAll("\n")).replaceAll("$1");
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
                        i3 = indexOf + 1;
                    }
                }
                i3 = indexOf + 1;
            }
            i2 = 0;
        }
        return arrayList2;
    }

    @Override // com.google.zxing.client.result.t
    public d a(k kVar) {
        String b2 = t.b(kVar);
        Matcher matcher = f.matcher(b2);
        if (!matcher.find() || matcher.start() != 0) {
            return null;
        }
        List<List<String>> b3 = b((CharSequence) "FN", b2, true, false);
        if (b3 == null) {
            b3 = b((CharSequence) "N", b2, true, false);
            a((Iterable<List<String>>) b3);
        }
        List<String> a2 = a((CharSequence) "NICKNAME", b2, true, false);
        String[] split = a2 == null ? null : n.split(a2.get(0));
        List<List<String>> b4 = b((CharSequence) "TEL", b2, true, false);
        List<List<String>> b5 = b((CharSequence) "EMAIL", b2, true, false);
        List<String> a3 = a((CharSequence) "NOTE", b2, false, false);
        List<List<String>> b6 = b((CharSequence) "ADR", b2, true, true);
        List<String> a4 = a((CharSequence) "ORG", b2, true, true);
        List<String> a5 = a((CharSequence) "BDAY", b2, true, false);
        List<String> list = (a5 == null || a((CharSequence) a5.get(0))) ? a5 : null;
        List<String> a6 = a((CharSequence) "TITLE", b2, true, false);
        List<List<String>> b7 = b((CharSequence) "URL", b2, true, false);
        List<String> a7 = a((CharSequence) "IMPP", b2, true, false);
        List<String> a8 = a((CharSequence) "GEO", b2, true, false);
        String[] split2 = a8 == null ? null : o.split(a8.get(0));
        return new d(a((Collection<List<String>>) b3), split, null, a((Collection<List<String>>) b4), b(b4), a((Collection<List<String>>) b5), b(b5), a(a7), a(a3), a((Collection<List<String>>) b6), b(b6), a(a4), a(list), a(a6), a((Collection<List<String>>) b7), (split2 == null || split2.length == 2) ? split2 : null);
    }

    private static String a(CharSequence charSequence, String str) {
        char charAt;
        int length = charSequence.length();
        StringBuilder sb = new StringBuilder(length);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i2 = 0;
        while (i2 < length) {
            char charAt2 = charSequence.charAt(i2);
            if (!(charAt2 == '\n' || charAt2 == '\r')) {
                if (charAt2 != '=') {
                    a(byteArrayOutputStream, str, sb);
                    sb.append(charAt2);
                } else if (!(i2 >= length - 2 || (charAt = charSequence.charAt(i2 + 1)) == '\r' || charAt == '\n')) {
                    i2 += 2;
                    char charAt3 = charSequence.charAt(i2);
                    int a2 = t.a(charAt);
                    int a3 = t.a(charAt3);
                    if (a2 >= 0 && a3 >= 0) {
                        byteArrayOutputStream.write((a2 << 4) + a3);
                    }
                }
            }
            i2++;
        }
        a(byteArrayOutputStream, str, sb);
        return sb.toString();
    }

    private static String[] b(Collection<List<String>> collection) {
        String str;
        if (collection == null || collection.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList(collection.size());
        for (List<String> list : collection) {
            String str2 = list.get(0);
            if (str2 != null && !str2.isEmpty()) {
                int i2 = 1;
                while (true) {
                    if (i2 >= list.size()) {
                        str = null;
                        break;
                    }
                    String str3 = list.get(i2);
                    int indexOf = str3.indexOf(61);
                    if (indexOf < 0) {
                        str = str3;
                        break;
                    } else if ("TYPE".equalsIgnoreCase(str3.substring(0, indexOf))) {
                        str = str3.substring(indexOf + 1);
                        break;
                    } else {
                        i2++;
                    }
                }
                arrayList.add(str);
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    private static void a(ByteArrayOutputStream byteArrayOutputStream, String str, StringBuilder sb) {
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
    public static List<String> a(CharSequence charSequence, String str, boolean z, boolean z2) {
        List<List<String>> b2 = b(charSequence, str, z, z2);
        if (b2 == null || b2.isEmpty()) {
            return null;
        }
        return b2.get(0);
    }

    private static String a(List<String> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    private static String[] a(Collection<List<String>> collection) {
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
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    private static boolean a(CharSequence charSequence) {
        return charSequence == null || g.matcher(charSequence).matches();
    }

    private static void a(Iterable<List<String>> iterable) {
        int indexOf;
        if (iterable != null) {
            for (List<String> list : iterable) {
                String str = list.get(0);
                String[] strArr = new String[5];
                int i2 = 0;
                int i3 = 0;
                while (i2 < 4 && (indexOf = str.indexOf(59, i3)) >= 0) {
                    strArr[i2] = str.substring(i3, indexOf);
                    i2++;
                    i3 = indexOf + 1;
                }
                strArr[i2] = str.substring(i3);
                StringBuilder sb = new StringBuilder(100);
                a(strArr, 3, sb);
                a(strArr, 1, sb);
                a(strArr, 2, sb);
                a(strArr, 0, sb);
                a(strArr, 4, sb);
                list.set(0, sb.toString().trim());
            }
        }
    }

    private static void a(String[] strArr, int i2, StringBuilder sb) {
        if (strArr[i2] != null && !strArr[i2].isEmpty()) {
            if (sb.length() > 0) {
                sb.append(' ');
            }
            sb.append(strArr[i2]);
        }
    }
}
