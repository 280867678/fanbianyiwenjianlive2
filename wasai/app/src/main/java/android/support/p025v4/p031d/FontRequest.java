package android.support.p025v4.p031d;

import android.support.p025v4.p033f.Preconditions;
import android.util.Base64;
import java.util.List;

/* renamed from: android.support.v4.d.a */
/* loaded from: classes.dex */
public final class FontRequest {

    /* renamed from: a */
    private final String f1954a;

    /* renamed from: b */
    private final String f1955b;

    /* renamed from: c */
    private final String f1956c;

    /* renamed from: d */
    private final List<List<byte[]>> f1957d;

    /* renamed from: e */
    private final int f1958e = 0;

    /* renamed from: f */
    private final String f1959f;

    public FontRequest(String str, String str2, String str3, List<List<byte[]>> list) {
        this.f1954a = (String) Preconditions.m24265a(str);
        this.f1955b = (String) Preconditions.m24265a(str2);
        this.f1956c = (String) Preconditions.m24265a(str3);
        this.f1957d = (List) Preconditions.m24265a(list);
        this.f1959f = this.f1954a + "-" + this.f1955b + "-" + this.f1956c;
    }

    /* renamed from: a */
    public String m24381a() {
        return this.f1954a;
    }

    /* renamed from: b */
    public String m24380b() {
        return this.f1955b;
    }

    /* renamed from: c */
    public String m24379c() {
        return this.f1956c;
    }

    /* renamed from: d */
    public List<List<byte[]>> m24378d() {
        return this.f1957d;
    }

    /* renamed from: e */
    public int m24377e() {
        return this.f1958e;
    }

    /* renamed from: f */
    public String m24376f() {
        return this.f1959f;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FontRequest {mProviderAuthority: " + this.f1954a + ", mProviderPackage: " + this.f1955b + ", mQuery: " + this.f1956c + ", mCertificates:");
        for (int i = 0; i < this.f1957d.size(); i++) {
            sb.append(" [");
            List<byte[]> list = this.f1957d.get(i);
            for (int i2 = 0; i2 < list.size(); i2++) {
                sb.append(" \"");
                sb.append(Base64.encodeToString(list.get(i2), 0));
                sb.append("\"");
            }
            sb.append(" ]");
        }
        sb.append("}");
        sb.append("mCertificatesArray: " + this.f1958e);
        return sb.toString();
    }
}
