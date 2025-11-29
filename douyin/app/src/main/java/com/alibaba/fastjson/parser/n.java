package com.alibaba.fastjson.parser;

/* compiled from: SymbolTable.java */
/* loaded from: classes.dex */
public class n {

    /* renamed from: a  reason: collision with root package name */
    private final a[] f2974a;

    /* renamed from: b  reason: collision with root package name */
    private final int f2975b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SymbolTable.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        final String f2976a;

        /* renamed from: b  reason: collision with root package name */
        final char[] f2977b;

        /* renamed from: c  reason: collision with root package name */
        final int f2978c;

        a(String str, int i) {
            this.f2976a = str;
            this.f2977b = str.toCharArray();
            this.f2978c = i;
        }
    }

    public n(int i) {
        this.f2975b = i - 1;
        this.f2974a = new a[i];
        a("$ref", 0, 4, "$ref".hashCode());
        a(com.alibaba.fastjson.a.DEFAULT_TYPE_KEY, 0, 5, com.alibaba.fastjson.a.DEFAULT_TYPE_KEY.hashCode());
    }

    public String a(char[] cArr, int i, int i2, int i3) {
        int i4 = this.f2975b & i3;
        a aVar = this.f2974a[i4];
        if (aVar != null) {
            boolean z = false;
            if (i3 == aVar.f2978c && i2 == aVar.f2977b.length) {
                int i5 = 0;
                while (true) {
                    if (i5 >= i2) {
                        z = true;
                        break;
                    } else if (cArr[i + i5] != aVar.f2977b[i5]) {
                        break;
                    } else {
                        i5++;
                    }
                }
            }
            if (z) {
                return aVar.f2976a;
            }
            return new String(cArr, i, i2);
        }
        String intern = new String(cArr, i, i2).intern();
        this.f2974a[i4] = new a(intern, i3);
        return intern;
    }

    public String a(String str, int i, int i2, int i3) {
        int i4 = this.f2975b & i3;
        a aVar = this.f2974a[i4];
        if (aVar == null) {
            if (i2 != str.length()) {
                str = a(str, i, i2);
            }
            String intern = str.intern();
            this.f2974a[i4] = new a(intern, i3);
            return intern;
        } else if (i3 == aVar.f2978c && i2 == aVar.f2977b.length && str.regionMatches(i, aVar.f2976a, 0, i2)) {
            return aVar.f2976a;
        } else {
            return a(str, i, i2);
        }
    }

    private static String a(String str, int i, int i2) {
        char[] cArr = new char[i2];
        str.getChars(i, i2 + i, cArr, 0);
        return new String(cArr);
    }
}
