package com.alipay.android.phone.mrpc.core;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.apache.http.Header;

/* renamed from: com.alipay.android.phone.mrpc.core.o */
/* loaded from: classes2.dex */
public final class C2652o extends AbstractC2657t {

    /* renamed from: b */
    private String f5191b;

    /* renamed from: c */
    private byte[] f5192c;

    /* renamed from: g */
    private boolean f5196g;

    /* renamed from: e */
    private ArrayList<Header> f5194e = new ArrayList<>();

    /* renamed from: f */
    private Map<String, String> f5195f = new HashMap();

    /* renamed from: d */
    private String f5193d = "application/x-www-form-urlencoded";

    public C2652o(String str) {
        this.f5191b = str;
    }

    /* renamed from: a */
    public final String m67148a() {
        return this.f5191b;
    }

    /* renamed from: a */
    public final void m67147a(String str) {
        this.f5193d = str;
    }

    /* renamed from: a */
    public final void m67146a(String str, String str2) {
        if (this.f5195f == null) {
            this.f5195f = new HashMap();
        }
        this.f5195f.put(str, str2);
    }

    /* renamed from: a */
    public final void m67145a(Header header) {
        this.f5194e.add(header);
    }

    /* renamed from: a */
    public final void m67144a(boolean z) {
        this.f5196g = z;
    }

    /* renamed from: a */
    public final void m67143a(byte[] bArr) {
        this.f5192c = bArr;
    }

    /* renamed from: b */
    public final String m67141b(String str) {
        Map<String, String> map = this.f5195f;
        if (map == null) {
            return null;
        }
        return map.get(str);
    }

    /* renamed from: b */
    public final byte[] m67142b() {
        return this.f5192c;
    }

    /* renamed from: c */
    public final String m67140c() {
        return this.f5193d;
    }

    /* renamed from: d */
    public final ArrayList<Header> m67139d() {
        return this.f5194e;
    }

    /* renamed from: e */
    public final boolean m67138e() {
        return this.f5196g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C2652o oVar = (C2652o) obj;
        byte[] bArr = this.f5192c;
        if (bArr == null) {
            if (oVar.f5192c != null) {
                return false;
            }
        } else if (!bArr.equals(oVar.f5192c)) {
            return false;
        }
        String str = this.f5191b;
        if (str == null) {
            if (oVar.f5191b != null) {
                return false;
            }
        } else if (!str.equals(oVar.f5191b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        Map<String, String> map = this.f5195f;
        int hashCode = ((map == null || !map.containsKey("id")) ? 1 : this.f5195f.get("id").hashCode() + 31) * 31;
        String str = this.f5191b;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return String.format("Url : %s,HttpHeader: %s", this.f5191b, this.f5194e);
    }
}
