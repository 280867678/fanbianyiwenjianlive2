package com;

import com.fasterxml.jackson.core.C4781d;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.text.C19749ac;
import org.slf4j.Marker;

/* compiled from: ۖۖۢۖۢۢۢۖۖۢۢۢۖۖۖۖۖۢۖۖۖۢۢۢۖۖۢۖۖۖ */
/* renamed from: com.dd */
/* loaded from: classes6.dex */
public final class C4490dd {

    /* renamed from: i */
    public static final char[] f13102i = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: a */
    public final String f13103a;

    /* renamed from: b */
    public final String f13104b;

    /* renamed from: c */
    public final String f13105c;

    /* renamed from: d */
    public final String f13106d;

    /* renamed from: e */
    public final int f13107e;

    /* renamed from: f */
    public final List<String> f13108f;

    /* renamed from: g */
    public final String f13109g;

    /* renamed from: h */
    public final String f13110h;

    public C4490dd(C4489dc dcVar) {
        this.f13103a = dcVar.f13094a;
        this.f13104b = m55568a(dcVar.f13095b, false);
        this.f13105c = m55568a(dcVar.f13096c, false);
        this.f13106d = dcVar.f13097d;
        int i = dcVar.f13098e;
        this.f13107e = i == -1 ? m55573a(dcVar.f13094a) : i;
        m55566a(dcVar.f13099f, false);
        List<String> list = dcVar.f13100g;
        String str = null;
        this.f13108f = list != null ? m55566a(list, true) : null;
        String str2 = dcVar.f13101h;
        this.f13109g = str2 != null ? m55570a(str2, 0, str2.length(), false) : str;
        this.f13110h = dcVar.toString();
    }

    /* renamed from: a */
    public static int m55574a(char c) {
        if (c >= '0' && c <= '9') {
            return c - '0';
        }
        char c2 = 'a';
        if (c < 'a' || c > 'f') {
            c2 = 'A';
            if (c < 'A' || c > 'F') {
                return -1;
            }
        }
        return (c - c2) + 10;
    }

    /* renamed from: a */
    public static int m55573a(String str) {
        if (str.equals("http")) {
            return 80;
        }
        return str.equals("https") ? 443 : -1;
    }

    /* renamed from: a */
    public static String m55571a(String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4) {
        int i3 = i;
        while (i3 < i2) {
            int codePointAt = str.codePointAt(i3);
            if (codePointAt < 32 || codePointAt == 127 || ((codePointAt >= 128 && z4) || str2.indexOf(codePointAt) != -1 || ((codePointAt == 37 && (!z || (z2 && !m55572a(str, i3, i2)))) || (codePointAt == 43 && z3)))) {
                C13445tf tfVar = new C13445tf();
                tfVar.m26146a(str, i, i3);
                C13445tf tfVar2 = null;
                while (i3 < i2) {
                    int codePointAt2 = str.codePointAt(i3);
                    if (!z || !(codePointAt2 == 9 || codePointAt2 == 10 || codePointAt2 == 12 || codePointAt2 == 13)) {
                        if (codePointAt2 == 43 && z3) {
                            tfVar.mo26147a(z ? Marker.ANY_NON_NULL_MARKER : "%2B");
                        } else if (codePointAt2 < 32 || codePointAt2 == 127 || ((codePointAt2 >= 128 && z4) || str2.indexOf(codePointAt2) != -1 || (codePointAt2 == 37 && (!z || (z2 && !m55572a(str, i3, i2)))))) {
                            if (tfVar2 == null) {
                                tfVar2 = new C13445tf();
                            }
                            tfVar2.m26142b(codePointAt2);
                            while (!tfVar2.mo26130g()) {
                                int readByte = tfVar2.readByte() & 255;
                                tfVar.writeByte(37);
                                tfVar.writeByte((int) f13102i[(readByte >> 4) & 15]);
                                tfVar.writeByte((int) f13102i[readByte & 15]);
                            }
                        } else {
                            tfVar.m26142b(codePointAt2);
                        }
                    }
                    i3 += Character.charCount(codePointAt2);
                }
                return tfVar.m26125l();
            }
            i3 += Character.charCount(codePointAt);
        }
        return str.substring(i, i2);
    }

    /* renamed from: a */
    public static String m55569a(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4) {
        return m55571a(str, 0, str.length(), str2, z, z2, z3, z4);
    }

    /* renamed from: a */
    public static String m55568a(String str, boolean z) {
        return m55570a(str, 0, str.length(), z);
    }

    /* renamed from: a */
    public static void m55567a(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i = 0; i < size; i += 2) {
            String str = list.get(i);
            String str2 = list.get(i + 1);
            if (i > 0) {
                sb.append(C19749ac.f60353c);
            }
            sb.append(str);
            if (str2 != null) {
                sb.append('=');
                sb.append(str2);
            }
        }
    }

    /* renamed from: a */
    public static boolean m55572a(String str, int i, int i2) {
        int i3 = i + 2;
        return i3 < i2 && str.charAt(i) == '%' && m55574a(str.charAt(i + 1)) != -1 && m55574a(str.charAt(i3)) != -1;
    }

    /* renamed from: b */
    public static List<String> m55564b(String str) {
        String str2;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i <= str.length()) {
            int indexOf = str.indexOf(38, i);
            if (indexOf == -1) {
                indexOf = str.length();
            }
            int indexOf2 = str.indexOf(61, i);
            if (indexOf2 == -1 || indexOf2 > indexOf) {
                arrayList.add(str.substring(i, indexOf));
                str2 = null;
            } else {
                arrayList.add(str.substring(i, indexOf2));
                str2 = str.substring(indexOf2 + 1, indexOf);
            }
            arrayList.add(str2);
            i = indexOf + 1;
        }
        return arrayList;
    }

    /* renamed from: a */
    public String m55575a() {
        if (this.f13105c.isEmpty()) {
            return "";
        }
        int indexOf = this.f13110h.indexOf(64);
        return this.f13110h.substring(this.f13110h.indexOf(58, this.f13103a.length() + 3) + 1, indexOf);
    }

    /* renamed from: b */
    public String m55565b() {
        int indexOf = this.f13110h.indexOf(47, this.f13103a.length() + 3);
        String str = this.f13110h;
        return this.f13110h.substring(indexOf, C8600oh.m42074a(str, indexOf, str.length(), "?#"));
    }

    /* renamed from: c */
    public List<String> m55563c() {
        int indexOf = this.f13110h.indexOf(47, this.f13103a.length() + 3);
        String str = this.f13110h;
        int a = C8600oh.m42074a(str, indexOf, str.length(), "?#");
        ArrayList arrayList = new ArrayList();
        while (indexOf < a) {
            int i = indexOf + 1;
            int a2 = C8600oh.m42075a(this.f13110h, i, a, (char) C4781d.f14060a);
            arrayList.add(this.f13110h.substring(i, a2));
            indexOf = a2;
        }
        return arrayList;
    }

    /* renamed from: d */
    public String m55562d() {
        if (this.f13108f == null) {
            return null;
        }
        int indexOf = this.f13110h.indexOf(63) + 1;
        String str = this.f13110h;
        return this.f13110h.substring(indexOf, C8600oh.m42075a(str, indexOf + 1, str.length(), '#'));
    }

    /* renamed from: e */
    public String m55561e() {
        if (this.f13104b.isEmpty()) {
            return "";
        }
        int length = this.f13103a.length() + 3;
        String str = this.f13110h;
        return this.f13110h.substring(length, C8600oh.m42074a(str, length, str.length(), ":@"));
    }

    public boolean equals(Object obj) {
        return (obj instanceof C4490dd) && ((C4490dd) obj).f13110h.equals(this.f13110h);
    }

    /* renamed from: f */
    public URI m55560f() {
        C4489dc dcVar = new C4489dc();
        dcVar.f13094a = this.f13103a;
        dcVar.f13095b = m55561e();
        dcVar.f13096c = m55575a();
        dcVar.f13097d = this.f13106d;
        dcVar.f13098e = this.f13107e != m55573a(this.f13103a) ? this.f13107e : -1;
        dcVar.f13099f.clear();
        dcVar.f13099f.addAll(m55563c());
        dcVar.m55578a(m55562d());
        dcVar.f13101h = this.f13109g == null ? null : this.f13110h.substring(this.f13110h.indexOf(35) + 1);
        int size = dcVar.f13099f.size();
        for (int i = 0; i < size; i++) {
            dcVar.f13099f.set(i, m55569a(dcVar.f13099f.get(i), "[]", true, true, false, true));
        }
        List<String> list = dcVar.f13100g;
        if (list != null) {
            int size2 = list.size();
            for (int i2 = 0; i2 < size2; i2++) {
                String str = dcVar.f13100g.get(i2);
                if (str != null) {
                    dcVar.f13100g.set(i2, m55569a(str, "\\^`{|}", true, true, true, true));
                }
            }
        }
        String str2 = dcVar.f13101h;
        if (str2 != null) {
            dcVar.f13101h = m55569a(str2, " \"#<>\\^`{|}", true, true, false, false);
        }
        String dcVar2 = dcVar.toString();
        try {
            return new URI(dcVar2);
        } catch (URISyntaxException e) {
            try {
                return URI.create(dcVar2.replaceAll("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]", ""));
            } catch (Exception unused) {
                throw new RuntimeException(e);
            }
        }
    }

    public int hashCode() {
        return this.f13110h.hashCode();
    }

    public String toString() {
        return this.f13110h;
    }

    /* renamed from: a */
    public static String m55570a(String str, int i, int i2, boolean z) {
        int i3;
        int i4 = i;
        while (i4 < i2) {
            char charAt = str.charAt(i4);
            if (charAt == '%' || (charAt == '+' && z)) {
                C13445tf tfVar = new C13445tf();
                tfVar.m26146a(str, i, i4);
                while (i4 < i2) {
                    int codePointAt = str.codePointAt(i4);
                    if (codePointAt != 37 || (i3 = i4 + 2) >= i2) {
                        if (codePointAt == 43 && z) {
                            tfVar.writeByte(32);
                            i4 += Character.charCount(codePointAt);
                        }
                        tfVar.m26142b(codePointAt);
                        i4 += Character.charCount(codePointAt);
                    } else {
                        int a = m55574a(str.charAt(i4 + 1));
                        int a2 = m55574a(str.charAt(i3));
                        if (!(a == -1 || a2 == -1)) {
                            tfVar.writeByte((a << 4) + a2);
                            i4 = i3;
                            i4 += Character.charCount(codePointAt);
                        }
                        tfVar.m26142b(codePointAt);
                        i4 += Character.charCount(codePointAt);
                    }
                }
                return tfVar.m26125l();
            }
            i4++;
        }
        return str.substring(i, i2);
    }

    /* renamed from: a */
    public final List<String> m55566a(List<String> list, boolean z) {
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            String str = list.get(i);
            arrayList.add(str != null ? m55570a(str, 0, str.length(), z) : null);
        }
        return Collections.unmodifiableList(arrayList);
    }
}
