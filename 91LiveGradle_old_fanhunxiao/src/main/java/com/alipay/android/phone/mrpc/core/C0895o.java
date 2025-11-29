package com.alipay.android.phone.mrpc.core;

import com.j256.ormlite.field.DatabaseFieldConfigLoader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.apache.http.Header;

/* renamed from: com.alipay.android.phone.mrpc.core.o */
public final class C0895o extends AbstractC0900t {

    /* renamed from: b */
    private String f811b;

    /* renamed from: c */
    private byte[] f812c;

    /* renamed from: d */
    private String f813d = "application/x-www-form-urlencoded";

    /* renamed from: e */
    private ArrayList<Header> f814e = new ArrayList<>();

    /* renamed from: f */
    private Map<String, String> f815f = new HashMap();

    /* renamed from: g */
    private boolean f816g;

    public C0895o(String str) {
        this.f811b = str;
    }

    /* renamed from: a */
    public final String mo12560a() {
        return this.f811b;
    }

    /* renamed from: a */
    public final void mo12561a(String str) {
        this.f813d = str;
    }

    /* renamed from: a */
    public final void mo12562a(String str, String str2) {
        if (this.f815f == null) {
            this.f815f = new HashMap();
        }
        this.f815f.put(str, str2);
    }

    /* renamed from: a */
    public final void mo12563a(Header header) {
        this.f814e.add(header);
    }

    /* renamed from: a */
    public final void mo12564a(boolean z) {
        this.f816g = z;
    }

    /* renamed from: a */
    public final void mo12565a(byte[] bArr) {
        this.f812c = bArr;
    }

    /* renamed from: b */
    public final String mo12566b(String str) {
        Map<String, String> map = this.f815f;
        if (map == null) {
            return null;
        }
        return map.get(str);
    }

    /* renamed from: b */
    public final byte[] mo12567b() {
        return this.f812c;
    }

    /* renamed from: c */
    public final String mo12568c() {
        return this.f813d;
    }

    /* renamed from: d */
    public final ArrayList<Header> mo12569d() {
        return this.f814e;
    }

    /* renamed from: e */
    public final boolean mo12570e() {
        return this.f816g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0895o.class != obj.getClass()) {
            return false;
        }
        C0895o oVar = (C0895o) obj;
        byte[] bArr = this.f812c;
        if (bArr == null) {
            if (oVar.f812c != null) {
                return false;
            }
        } else if (!bArr.equals(oVar.f812c)) {
            return false;
        }
        String str = this.f811b;
        String str2 = oVar.f811b;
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
        Map<String, String> map = this.f815f;
        int hashCode = ((map == null || !map.containsKey(DatabaseFieldConfigLoader.FIELD_NAME_ID)) ? 1 : this.f815f.get(DatabaseFieldConfigLoader.FIELD_NAME_ID).hashCode() + 31) * 31;
        String str = this.f811b;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return String.format("Url : %s,HttpHeader: %s", this.f811b, this.f814e);
    }
}
