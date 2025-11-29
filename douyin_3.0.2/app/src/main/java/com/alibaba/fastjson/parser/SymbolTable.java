package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSON;

/* renamed from: com.alibaba.fastjson.parser.n */
/* loaded from: classes.dex */
public class SymbolTable {

    /* renamed from: a */
    private final C1311a[] f9285a;

    /* renamed from: b */
    private final int f9286b;

    public SymbolTable(int i) {
        this.f9286b = i - 1;
        this.f9285a = new C1311a[i];
        m29400a("$ref", 0, 4, "$ref".hashCode());
        m29400a(JSON.DEFAULT_TYPE_KEY, 0, 5, JSON.DEFAULT_TYPE_KEY.hashCode());
    }

    /* renamed from: a */
    public String m29399a(char[] cArr, int i, int i2, int i3) {
        int i4 = this.f9286b & i3;
        C1311a aVar = this.f9285a[i4];
        if (aVar != null) {
            boolean z = false;
            if (i3 == aVar.f9289c && i2 == aVar.f9288b.length) {
                int i5 = 0;
                while (true) {
                    if (i5 >= i2) {
                        z = true;
                        break;
                    } else if (cArr[i + i5] != aVar.f9288b[i5]) {
                        break;
                    } else {
                        i5++;
                    }
                }
            }
            if (z) {
                return aVar.f9287a;
            }
            return new String(cArr, i, i2);
        }
        String intern = new String(cArr, i, i2).intern();
        this.f9285a[i4] = new C1311a(intern, i3);
        return intern;
    }

    /* renamed from: a */
    public String m29400a(String str, int i, int i2, int i3) {
        int i4 = this.f9286b & i3;
        C1311a aVar = this.f9285a[i4];
        if (aVar == null) {
            if (i2 != str.length()) {
                str = m29401a(str, i, i2);
            }
            String intern = str.intern();
            this.f9285a[i4] = new C1311a(intern, i3);
            return intern;
        } else if (i3 == aVar.f9289c && i2 == aVar.f9288b.length && str.regionMatches(i, aVar.f9287a, 0, i2)) {
            return aVar.f9287a;
        } else {
            return m29401a(str, i, i2);
        }
    }

    /* renamed from: a */
    private static String m29401a(String str, int i, int i2) {
        char[] cArr = new char[i2];
        str.getChars(i, i2 + i, cArr, 0);
        return new String(cArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SymbolTable.java */
    /* renamed from: com.alibaba.fastjson.parser.n$a */
    /* loaded from: classes.dex */
    public static class C1311a {

        /* renamed from: a */
        final String f9287a;

        /* renamed from: b */
        final char[] f9288b;

        /* renamed from: c */
        final int f9289c;

        C1311a(String str, int i) {
            this.f9287a = str;
            this.f9288b = str.toCharArray();
            this.f9289c = i;
        }
    }
}
