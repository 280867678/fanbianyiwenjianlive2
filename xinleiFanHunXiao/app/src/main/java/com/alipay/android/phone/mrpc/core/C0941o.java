package com.alipay.android.phone.mrpc.core;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.apache.http.Header;

/* renamed from: com.alipay.android.phone.mrpc.core.o */
/* loaded from: classes.dex */
public final class C0941o extends AbstractC0946t {

    /* renamed from: b */
    private String f144b;

    /* renamed from: c */
    private byte[] f145c;

    /* renamed from: g */
    private boolean f149g;

    /* renamed from: e */
    private ArrayList<Header> f147e = new ArrayList<>();

    /* renamed from: f */
    private Map<String, String> f148f = new HashMap();

    /* renamed from: d */
    private String f146d = "application/x-www-form-urlencoded";

    public C0941o(String str) {
        this.f144b = str;
    }

    /* renamed from: a */
    public final String m2581a() {
        return this.f144b;
    }

    /* renamed from: a */
    public final void m2580a(String str) {
        this.f146d = str;
    }

    /* renamed from: a */
    public final void m2579a(String str, String str2) {
        if (this.f148f == null) {
            this.f148f = new HashMap();
        }
        this.f148f.put(str, str2);
    }

    /* renamed from: a */
    public final void m2578a(Header header) {
        this.f147e.add(header);
    }

    /* renamed from: a */
    public final void m2577a(boolean z) {
        this.f149g = z;
    }

    /* renamed from: a */
    public final void m2576a(byte[] bArr) {
        this.f145c = bArr;
    }

    /* renamed from: b */
    public final String m2574b(String str) {
        Map<String, String> map = this.f148f;
        if (map == null) {
            return null;
        }
        return map.get(str);
    }

    /* renamed from: b */
    public final byte[] m2575b() {
        return this.f145c;
    }

    /* renamed from: c */
    public final String m2573c() {
        return this.f146d;
    }

    /* renamed from: d */
    public final ArrayList<Header> m2572d() {
        return this.f147e;
    }

    /* renamed from: e */
    public final boolean m2571e() {
        return this.f149g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0941o.class != obj.getClass()) {
            return false;
        }
        C0941o oVar = (C0941o) obj;
        byte[] bArr = this.f145c;
        if (bArr == null) {
            if (oVar.f145c != null) {
                return false;
            }
        } else if (!bArr.equals(oVar.f145c)) {
            return false;
        }
        String str = this.f144b;
        String str2 = oVar.f144b;
        if (str == null) {
            if (str2 != null) {
                return false;
            }
        } else if (!str.equals(str2)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        Map<String, String> map = this.f148f;
        int hashCode = ((map == null || !map.containsKey("id")) ? 1 : this.f148f.get("id").hashCode() + 31) * 31;
        String str = this.f144b;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return String.format("Url : %s,HttpHeader: %s", this.f144b, this.f147e);
    }
}
