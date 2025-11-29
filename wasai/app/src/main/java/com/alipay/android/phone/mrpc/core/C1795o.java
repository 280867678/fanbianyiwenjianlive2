package com.alipay.android.phone.mrpc.core;

import com.tencent.qcloud.core.http.HttpConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.apache.http.Header;

/* renamed from: com.alipay.android.phone.mrpc.core.o */
/* loaded from: classes.dex */
public final class C1795o extends AbstractC1800t {

    /* renamed from: b */
    private String f8013b;

    /* renamed from: c */
    private byte[] f8014c;

    /* renamed from: g */
    private boolean f8018g;

    /* renamed from: e */
    private ArrayList<Header> f8016e = new ArrayList<>();

    /* renamed from: f */
    private Map<String, String> f8017f = new HashMap();

    /* renamed from: d */
    private String f8015d = HttpConstants.ContentType.X_WWW_FORM_URLENCODED;

    public C1795o(String str) {
        this.f8013b = str;
    }

    /* renamed from: a */
    public final String m16773a() {
        return this.f8013b;
    }

    /* renamed from: a */
    public final void m16772a(String str) {
        this.f8015d = str;
    }

    /* renamed from: a */
    public final void m16771a(String str, String str2) {
        if (this.f8017f == null) {
            this.f8017f = new HashMap();
        }
        this.f8017f.put(str, str2);
    }

    /* renamed from: a */
    public final void m16770a(Header header) {
        this.f8016e.add(header);
    }

    /* renamed from: a */
    public final void m16769a(boolean z) {
        this.f8018g = z;
    }

    /* renamed from: a */
    public final void m16768a(byte[] bArr) {
        this.f8014c = bArr;
    }

    /* renamed from: b */
    public final String m16766b(String str) {
        Map<String, String> map = this.f8017f;
        if (map == null) {
            return null;
        }
        return map.get(str);
    }

    /* renamed from: b */
    public final byte[] m16767b() {
        return this.f8014c;
    }

    /* renamed from: c */
    public final String m16765c() {
        return this.f8015d;
    }

    /* renamed from: d */
    public final ArrayList<Header> m16764d() {
        return this.f8016e;
    }

    /* renamed from: e */
    public final boolean m16763e() {
        return this.f8018g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C1795o oVar = (C1795o) obj;
        byte[] bArr = this.f8014c;
        if (bArr == null) {
            if (oVar.f8014c != null) {
                return false;
            }
        } else if (!bArr.equals(oVar.f8014c)) {
            return false;
        }
        String str = this.f8013b;
        if (str == null) {
            if (oVar.f8013b != null) {
                return false;
            }
        } else if (!str.equals(oVar.f8013b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        Map<String, String> map = this.f8017f;
        int hashCode = ((map == null || !map.containsKey("id")) ? 1 : this.f8017f.get("id").hashCode() + 31) * 31;
        String str = this.f8013b;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return String.format("Url : %s,HttpHeader: %s", this.f8013b, this.f8016e);
    }
}
