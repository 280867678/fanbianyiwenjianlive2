package com.alipay.android.phone.mrpc.core;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.apache.http.Header;

/* renamed from: com.alipay.android.phone.mrpc.core.o */
/* loaded from: classes.dex */
public final class C1567o extends AbstractC1572t {

    /* renamed from: b */
    private String f10949b;

    /* renamed from: c */
    private byte[] f10950c;

    /* renamed from: g */
    private boolean f10954g;

    /* renamed from: e */
    private ArrayList<Header> f10952e = new ArrayList<>();

    /* renamed from: f */
    private Map<String, String> f10953f = new HashMap();

    /* renamed from: d */
    private String f10951d = "application/x-www-form-urlencoded";

    public C1567o(String str) {
        this.f10949b = str;
    }

    /* renamed from: a */
    public final String m33102a() {
        return this.f10949b;
    }

    /* renamed from: a */
    public final void m33101a(String str) {
        this.f10951d = str;
    }

    /* renamed from: a */
    public final void m33100a(String str, String str2) {
        if (this.f10953f == null) {
            this.f10953f = new HashMap();
        }
        this.f10953f.put(str, str2);
    }

    /* renamed from: a */
    public final void m33099a(Header header) {
        this.f10952e.add(header);
    }

    /* renamed from: a */
    public final void m33098a(boolean z) {
        this.f10954g = z;
    }

    /* renamed from: a */
    public final void m33097a(byte[] bArr) {
        this.f10950c = bArr;
    }

    /* renamed from: b */
    public final String m33095b(String str) {
        Map<String, String> map = this.f10953f;
        if (map == null) {
            return null;
        }
        return map.get(str);
    }

    /* renamed from: b */
    public final byte[] m33096b() {
        return this.f10950c;
    }

    /* renamed from: c */
    public final String m33094c() {
        return this.f10951d;
    }

    /* renamed from: d */
    public final ArrayList<Header> m33093d() {
        return this.f10952e;
    }

    /* renamed from: e */
    public final boolean m33092e() {
        return this.f10954g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C1567o oVar = (C1567o) obj;
        byte[] bArr = this.f10950c;
        if (bArr == null) {
            if (oVar.f10950c != null) {
                return false;
            }
        } else if (!bArr.equals(oVar.f10950c)) {
            return false;
        }
        String str = this.f10949b;
        if (str == null) {
            if (oVar.f10949b != null) {
                return false;
            }
        } else if (!str.equals(oVar.f10949b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        Map<String, String> map = this.f10953f;
        int hashCode = ((map == null || !map.containsKey("id")) ? 1 : this.f10953f.get("id").hashCode() + 31) * 31;
        String str = this.f10949b;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return String.format("Url : %s,HttpHeader: %s", this.f10949b, this.f10952e);
    }
}
