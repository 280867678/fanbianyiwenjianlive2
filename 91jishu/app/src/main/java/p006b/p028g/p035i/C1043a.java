package p006b.p028g.p035i;

import android.util.Base64;
import java.util.List;
import p006b.p028g.p037k.C1081h;

/* renamed from: b.g.i.a */
/* loaded from: classes.dex */
public final class C1043a {

    /* renamed from: a */
    private final String f5545a;

    /* renamed from: b */
    private final String f5546b;

    /* renamed from: c */
    private final String f5547c;

    /* renamed from: d */
    private final List<List<byte[]>> f5548d;

    /* renamed from: e */
    private final int f5549e = 0;

    /* renamed from: f */
    private final String f5550f;

    public C1043a(String str, String str2, String str3, List<List<byte[]>> list) {
        String str4 = (String) C1081h.m21851c(str);
        this.f5545a = str4;
        String str5 = (String) C1081h.m21851c(str2);
        this.f5546b = str5;
        String str6 = (String) C1081h.m21851c(str3);
        this.f5547c = str6;
        this.f5548d = (List) C1081h.m21851c(list);
        this.f5550f = str4 + "-" + str5 + "-" + str6;
    }

    /* renamed from: a */
    public List<List<byte[]>> m21935a() {
        return this.f5548d;
    }

    /* renamed from: b */
    public int m21934b() {
        return this.f5549e;
    }

    /* renamed from: c */
    public String m21933c() {
        return this.f5550f;
    }

    /* renamed from: d */
    public String m21932d() {
        return this.f5545a;
    }

    /* renamed from: e */
    public String m21931e() {
        return this.f5546b;
    }

    /* renamed from: f */
    public String m21930f() {
        return this.f5547c;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FontRequest {mProviderAuthority: " + this.f5545a + ", mProviderPackage: " + this.f5546b + ", mQuery: " + this.f5547c + ", mCertificates:");
        for (int i = 0; i < this.f5548d.size(); i++) {
            sb.append(" [");
            List<byte[]> list = this.f5548d.get(i);
            for (int i2 = 0; i2 < list.size(); i2++) {
                sb.append(" \"");
                sb.append(Base64.encodeToString(list.get(i2), 0));
                sb.append("\"");
            }
            sb.append(" ]");
        }
        sb.append("}");
        sb.append("mCertificatesArray: " + this.f5549e);
        return sb.toString();
    }
}
