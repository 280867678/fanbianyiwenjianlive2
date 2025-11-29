package p006b.p028g.p035i;

import android.util.Base64;
import java.util.List;
import p006b.p028g.p037k.C1089h;

/* renamed from: b.g.i.a */
/* loaded from: classes.dex */
public final class C1051a {

    /* renamed from: a */
    private final String f5530a;

    /* renamed from: b */
    private final String f5531b;

    /* renamed from: c */
    private final String f5532c;

    /* renamed from: d */
    private final List<List<byte[]>> f5533d;

    /* renamed from: e */
    private final int f5534e = 0;

    /* renamed from: f */
    private final String f5535f;

    public C1051a(String str, String str2, String str3, List<List<byte[]>> list) {
        String str4 = (String) C1089h.m22896c(str);
        this.f5530a = str4;
        String str5 = (String) C1089h.m22896c(str2);
        this.f5531b = str5;
        String str6 = (String) C1089h.m22896c(str3);
        this.f5532c = str6;
        this.f5533d = (List) C1089h.m22896c(list);
        this.f5535f = str4 + "-" + str5 + "-" + str6;
    }

    /* renamed from: a */
    public List<List<byte[]>> m22980a() {
        return this.f5533d;
    }

    /* renamed from: b */
    public int m22979b() {
        return this.f5534e;
    }

    /* renamed from: c */
    public String m22978c() {
        return this.f5535f;
    }

    /* renamed from: d */
    public String m22977d() {
        return this.f5530a;
    }

    /* renamed from: e */
    public String m22976e() {
        return this.f5531b;
    }

    /* renamed from: f */
    public String m22975f() {
        return this.f5532c;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FontRequest {mProviderAuthority: " + this.f5530a + ", mProviderPackage: " + this.f5531b + ", mQuery: " + this.f5532c + ", mCertificates:");
        for (int i = 0; i < this.f5533d.size(); i++) {
            sb.append(" [");
            List<byte[]> list = this.f5533d.get(i);
            for (int i2 = 0; i2 < list.size(); i2++) {
                sb.append(" \"");
                sb.append(Base64.encodeToString(list.get(i2), 0));
                sb.append("\"");
            }
            sb.append(" ]");
        }
        sb.append("}");
        sb.append("mCertificatesArray: " + this.f5534e);
        return sb.toString();
    }
}
