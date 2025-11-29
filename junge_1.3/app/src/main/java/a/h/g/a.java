package a.h.g;

import android.util.Base64;
import java.util.List;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final String f820a;

    /* renamed from: b  reason: collision with root package name */
    public final String f821b;

    /* renamed from: c  reason: collision with root package name */
    public final String f822c;

    /* renamed from: d  reason: collision with root package name */
    public final List<List<byte[]>> f823d;

    /* renamed from: e  reason: collision with root package name */
    public final String f824e;

    public a(String str, String str2, String str3, List<List<byte[]>> list) {
        this.f820a = str;
        this.f821b = str2;
        this.f822c = str3;
        list.getClass();
        this.f823d = list;
        this.f824e = str + "-" + str2 + "-" + str3;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        StringBuilder i = b.a.a.a.a.i("FontRequest {mProviderAuthority: ");
        i.append(this.f820a);
        i.append(", mProviderPackage: ");
        i.append(this.f821b);
        i.append(", mQuery: ");
        i.append(this.f822c);
        i.append(", mCertificates:");
        sb.append(i.toString());
        for (int i2 = 0; i2 < this.f823d.size(); i2++) {
            sb.append(" [");
            List<byte[]> list = this.f823d.get(i2);
            for (int i3 = 0; i3 < list.size(); i3++) {
                sb.append(" \"");
                sb.append(Base64.encodeToString(list.get(i3), 0));
                sb.append("\"");
            }
            sb.append(" ]");
        }
        return b.a.a.a.a.g(sb, "}", "mCertificatesArray: 0");
    }
}
