package com;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* compiled from: ۢۢۢۖۢۖۖۢۢۢۢۢۖۖۖۢۢۢۖۢۢۖۢۖۢۢۖۢۢۢ */
/* renamed from: com.cg */
/* loaded from: classes6.dex */
public final class C3966cg {

    /* renamed from: a */
    public final String[] f11650a;

    public C3966cg(C3965cf cfVar) {
        List<String> list = cfVar.f11649a;
        this.f11650a = (String[]) list.toArray(new String[list.size()]);
    }

    /* renamed from: a */
    public C3965cf m57190a() {
        C3965cf cfVar = new C3965cf();
        Collections.addAll(cfVar.f11649a, this.f11650a);
        return cfVar;
    }

    /* renamed from: a */
    public String m57189a(int i) {
        return this.f11650a[i * 2];
    }

    /* renamed from: a */
    public String m57188a(String str) {
        String[] strArr = this.f11650a;
        int length = strArr.length;
        do {
            length -= 2;
            if (length < 0) {
                return null;
            }
        } while (!str.equalsIgnoreCase(strArr[length]));
        return strArr[length + 1];
    }

    /* renamed from: b */
    public int m57187b() {
        return this.f11650a.length / 2;
    }

    /* renamed from: b */
    public String m57186b(int i) {
        return this.f11650a[(i * 2) + 1];
    }

    public boolean equals(Object obj) {
        return (obj instanceof C3966cg) && Arrays.equals(((C3966cg) obj).f11650a, this.f11650a);
    }

    public int hashCode() {
        return Arrays.hashCode(this.f11650a);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        int b = m57187b();
        for (int i = 0; i < b; i++) {
            sb.append(m57189a(i));
            sb.append(": ");
            sb.append(m57186b(i));
            sb.append("\n");
        }
        return sb.toString();
    }
}
