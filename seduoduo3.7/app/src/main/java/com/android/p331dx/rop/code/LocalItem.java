package com.android.p331dx.rop.code;

import com.android.p331dx.rop.cst.CstString;

/* renamed from: com.android.dx.rop.code.LocalItem */
/* loaded from: classes.dex */
public class LocalItem implements Comparable<LocalItem> {

    /* renamed from: a */
    public final CstString f10517a;

    /* renamed from: b */
    public final CstString f10518b;

    public LocalItem(CstString cstString, CstString cstString2) {
        this.f10517a = cstString;
        this.f10518b = cstString2;
    }

    /* renamed from: a */
    public static int m33998a(CstString cstString, CstString cstString2) {
        if (cstString == cstString2) {
            return 0;
        }
        if (cstString == null) {
            return -1;
        }
        if (cstString2 == null) {
            return 1;
        }
        return cstString.compareTo(cstString2);
    }

    /* renamed from: b */
    public static LocalItem m33997b(CstString cstString, CstString cstString2) {
        if (cstString == null && cstString2 == null) {
            return null;
        }
        return new LocalItem(cstString, cstString2);
    }

    /* renamed from: c */
    public CstString m33996c() {
        return this.f10518b;
    }

    public boolean equals(Object obj) {
        return (obj instanceof LocalItem) && compareTo((LocalItem) obj) == 0;
    }

    public int hashCode() {
        CstString cstString = this.f10517a;
        int i = 0;
        int hashCode = (cstString == null ? 0 : cstString.hashCode()) * 31;
        CstString cstString2 = this.f10518b;
        if (cstString2 != null) {
            i = cstString2.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        CstString cstString = this.f10517a;
        if (cstString != null && this.f10518b == null) {
            return cstString.m33769q();
        }
        String str = "";
        if (this.f10517a == null && this.f10518b == null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        CstString cstString2 = this.f10517a;
        sb.append(cstString2 == null ? str : cstString2.m33769q());
        sb.append("|");
        CstString cstString3 = this.f10518b;
        if (cstString3 != null) {
            str = cstString3.m33769q();
        }
        sb.append(str);
        return sb.toString();
    }

    /* renamed from: a */
    public int compareTo(LocalItem localItem) {
        int a = m33998a(this.f10517a, localItem.f10517a);
        return a != 0 ? a : m33998a(this.f10518b, localItem.f10518b);
    }

    /* renamed from: a */
    public CstString m34000a() {
        return this.f10517a;
    }
}
