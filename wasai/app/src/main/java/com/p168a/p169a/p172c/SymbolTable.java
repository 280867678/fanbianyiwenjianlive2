package com.p168a.p169a.p172c;

import com.p168a.p169a.JSON;

/* renamed from: com.a.a.c.j */
/* loaded from: classes.dex */
public class SymbolTable {

    /* renamed from: a */
    private final String[] f7603a;

    /* renamed from: b */
    private final int f7604b;

    public SymbolTable(int i) {
        this.f7604b = i - 1;
        this.f7603a = new String[i];
        m17128a("$ref", 0, 4, "$ref".hashCode());
        m17128a(JSON.f7382c, 0, JSON.f7382c.length(), JSON.f7382c.hashCode());
    }

    /* renamed from: a */
    public String m17127a(char[] cArr, int i, int i2, int i3) {
        int i4 = this.f7604b & i3;
        String str = this.f7603a[i4];
        if (str != null) {
            boolean z = false;
            if (i3 == str.hashCode() && i2 == str.length()) {
                int i5 = 0;
                while (true) {
                    if (i5 >= i2) {
                        z = true;
                        break;
                    } else if (cArr[i + i5] != str.charAt(i5)) {
                        break;
                    } else {
                        i5++;
                    }
                }
            }
            return z ? str : new String(cArr, i, i2);
        }
        String intern = new String(cArr, i, i2).intern();
        this.f7603a[i4] = intern;
        return intern;
    }

    /* renamed from: a */
    public String m17128a(String str, int i, int i2, int i3) {
        int i4 = this.f7604b & i3;
        String str2 = this.f7603a[i4];
        if (str2 != null) {
            return (i3 == str2.hashCode() && i2 == str2.length() && str.startsWith(str2, i)) ? str2 : m17129a(str, i, i2);
        }
        if (i2 != str.length()) {
            str = m17129a(str, i, i2);
        }
        String intern = str.intern();
        this.f7603a[i4] = intern;
        return intern;
    }

    /* renamed from: a */
    private static String m17129a(String str, int i, int i2) {
        char[] cArr = new char[i2];
        str.getChars(i, i2 + i, cArr, 0);
        return new String(cArr);
    }
}
