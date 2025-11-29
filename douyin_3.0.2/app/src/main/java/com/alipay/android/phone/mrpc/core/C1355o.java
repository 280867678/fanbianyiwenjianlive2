package com.alipay.android.phone.mrpc.core;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.apache.http.Header;

/* renamed from: com.alipay.android.phone.mrpc.core.o */
/* loaded from: classes.dex */
public final class C1355o extends AbstractC1360t {

    /* renamed from: b */
    private String f9419b;

    /* renamed from: c */
    private byte[] f9420c;

    /* renamed from: g */
    private boolean f9424g;

    /* renamed from: e */
    private ArrayList<Header> f9422e = new ArrayList<>();

    /* renamed from: f */
    private Map<String, String> f9423f = new HashMap();

    /* renamed from: d */
    private String f9421d = "application/x-www-form-urlencoded";

    public C1355o(String str) {
        this.f9419b = str;
    }

    /* renamed from: a */
    public final String m29258a() {
        return this.f9419b;
    }

    /* renamed from: a */
    public final void m29257a(String str) {
        this.f9421d = str;
    }

    /* renamed from: a */
    public final void m29256a(String str, String str2) {
        if (this.f9423f == null) {
            this.f9423f = new HashMap();
        }
        this.f9423f.put(str, str2);
    }

    /* renamed from: a */
    public final void m29255a(Header header) {
        this.f9422e.add(header);
    }

    /* renamed from: a */
    public final void m29254a(boolean z) {
        this.f9424g = z;
    }

    /* renamed from: a */
    public final void m29253a(byte[] bArr) {
        this.f9420c = bArr;
    }

    /* renamed from: b */
    public final String m29251b(String str) {
        Map<String, String> map = this.f9423f;
        if (map == null) {
            return null;
        }
        return map.get(str);
    }

    /* renamed from: b */
    public final byte[] m29252b() {
        return this.f9420c;
    }

    /* renamed from: c */
    public final String m29250c() {
        return this.f9421d;
    }

    /* renamed from: d */
    public final ArrayList<Header> m29249d() {
        return this.f9422e;
    }

    /* renamed from: e */
    public final boolean m29248e() {
        return this.f9424g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C1355o oVar = (C1355o) obj;
        byte[] bArr = this.f9420c;
        if (bArr == null) {
            if (oVar.f9420c != null) {
                return false;
            }
        } else if (!bArr.equals(oVar.f9420c)) {
            return false;
        }
        String str = this.f9419b;
        if (str == null) {
            if (oVar.f9419b != null) {
                return false;
            }
        } else if (!str.equals(oVar.f9419b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        Map<String, String> map = this.f9423f;
        int hashCode = ((map == null || !map.containsKey("id")) ? 1 : this.f9423f.get("id").hashCode() + 31) * 31;
        String str = this.f9419b;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return String.format("Url : %s,HttpHeader: %s", this.f9419b, this.f9422e);
    }
}
