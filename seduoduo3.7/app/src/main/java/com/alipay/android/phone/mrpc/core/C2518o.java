package com.alipay.android.phone.mrpc.core;

import com.lody.virtual.server.p371pm.VUserManagerService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.apache.http.Header;

/* renamed from: com.alipay.android.phone.mrpc.core.o */
/* loaded from: classes.dex */
public final class C2518o extends AbstractC2523t {

    /* renamed from: b */
    public String f8662b;

    /* renamed from: c */
    public byte[] f8663c;

    /* renamed from: g */
    public boolean f8667g;

    /* renamed from: e */
    public ArrayList<Header> f8665e = new ArrayList<>();

    /* renamed from: f */
    public Map<String, String> f8666f = new HashMap();

    /* renamed from: d */
    public String f8664d = "application/x-www-form-urlencoded";

    public C2518o(String str) {
        this.f8662b = str;
    }

    /* renamed from: a */
    public final String m35865a() {
        return this.f8662b;
    }

    /* renamed from: a */
    public final void m35864a(String str) {
        this.f8664d = str;
    }

    /* renamed from: a */
    public final void m35863a(String str, String str2) {
        if (this.f8666f == null) {
            this.f8666f = new HashMap();
        }
        this.f8666f.put(str, str2);
    }

    /* renamed from: a */
    public final void m35862a(Header header) {
        this.f8665e.add(header);
    }

    /* renamed from: a */
    public final void m35861a(boolean z) {
        this.f8667g = z;
    }

    /* renamed from: a */
    public final void m35860a(byte[] bArr) {
        this.f8663c = bArr;
    }

    /* renamed from: b */
    public final String m35858b(String str) {
        Map<String, String> map = this.f8666f;
        if (map == null) {
            return null;
        }
        return map.get(str);
    }

    /* renamed from: b */
    public final byte[] m35859b() {
        return this.f8663c;
    }

    /* renamed from: c */
    public final String m35857c() {
        return this.f8664d;
    }

    /* renamed from: d */
    public final ArrayList<Header> m35856d() {
        return this.f8665e;
    }

    /* renamed from: e */
    public final boolean m35855e() {
        return this.f8667g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2518o.class != obj.getClass()) {
            return false;
        }
        C2518o oVar = (C2518o) obj;
        byte[] bArr = this.f8663c;
        if (bArr == null) {
            if (oVar.f8663c != null) {
                return false;
            }
        } else if (!bArr.equals(oVar.f8663c)) {
            return false;
        }
        String str = this.f8662b;
        if (str == null) {
            if (oVar.f8662b != null) {
                return false;
            }
        } else if (!str.equals(oVar.f8662b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        Map<String, String> map = this.f8666f;
        int hashCode = ((map == null || !map.containsKey(VUserManagerService.ATTR_ID)) ? 1 : this.f8666f.get(VUserManagerService.ATTR_ID).hashCode() + 31) * 31;
        String str = this.f8662b;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return String.format("Url : %s,HttpHeader: %s", this.f8662b, this.f8665e);
    }
}
