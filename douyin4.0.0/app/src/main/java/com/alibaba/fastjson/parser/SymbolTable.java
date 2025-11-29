package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSON;

/* renamed from: com.alibaba.fastjson.parser.n */
/* loaded from: classes.dex */
public class SymbolTable {

    /* renamed from: a */
    private final C1523a[] f10815a;

    /* renamed from: b */
    private final int f10816b;

    public SymbolTable(int i) {
        this.f10816b = i - 1;
        this.f10815a = new C1523a[i];
        m33244a("$ref", 0, 4, "$ref".hashCode());
        m33244a(JSON.DEFAULT_TYPE_KEY, 0, 5, JSON.DEFAULT_TYPE_KEY.hashCode());
    }

    /* renamed from: a */
    public String m33243a(char[] cArr, int i, int i2, int i3) {
        int i4 = this.f10816b & i3;
        C1523a aVar = this.f10815a[i4];
        if (aVar != null) {
            boolean z = false;
            if (i3 == aVar.f10819c && i2 == aVar.f10818b.length) {
                int i5 = 0;
                while (true) {
                    if (i5 >= i2) {
                        z = true;
                        break;
                    } else if (cArr[i + i5] != aVar.f10818b[i5]) {
                        break;
                    } else {
                        i5++;
                    }
                }
            }
            if (z) {
                return aVar.f10817a;
            }
            return new String(cArr, i, i2);
        }
        String intern = new String(cArr, i, i2).intern();
        this.f10815a[i4] = new C1523a(intern, i3);
        return intern;
    }

    /* renamed from: a */
    public String m33244a(String str, int i, int i2, int i3) {
        int i4 = this.f10816b & i3;
        C1523a aVar = this.f10815a[i4];
        if (aVar == null) {
            if (i2 != str.length()) {
                str = m33245a(str, i, i2);
            }
            String intern = str.intern();
            this.f10815a[i4] = new C1523a(intern, i3);
            return intern;
        } else if (i3 == aVar.f10819c && i2 == aVar.f10818b.length && str.regionMatches(i, aVar.f10817a, 0, i2)) {
            return aVar.f10817a;
        } else {
            return m33245a(str, i, i2);
        }
    }

    /* renamed from: a */
    private static String m33245a(String str, int i, int i2) {
        char[] cArr = new char[i2];
        str.getChars(i, i2 + i, cArr, 0);
        return new String(cArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SymbolTable.java */
    /* renamed from: com.alibaba.fastjson.parser.n$a */
    /* loaded from: classes.dex */
    public static class C1523a {

        /* renamed from: a */
        final String f10817a;

        /* renamed from: b */
        final char[] f10818b;

        /* renamed from: c */
        final int f10819c;

        C1523a(String str, int i) {
            this.f10817a = str;
            this.f10818b = str.toCharArray();
            this.f10819c = i;
        }
    }
}
