package tencent.p365l0;

import android.util.Base64;
import java.util.List;
import java.util.Objects;
import tencent.p583s1.outline;

/* renamed from: tencent.l0.e */
/* loaded from: classes.dex */
public final class FontRequest {

    /* renamed from: a */
    public final String f12994a;

    /* renamed from: b */
    public final String f12995b;

    /* renamed from: c */
    public final String f12996c;

    /* renamed from: d */
    public final List<List<byte[]>> f12997d;

    /* renamed from: e */
    public final String f12998e;

    public FontRequest(String str, String str2, String str3, List<List<byte[]>> list) {
        this.f12994a = str;
        this.f12995b = str2;
        this.f12996c = str3;
        Objects.requireNonNull(list);
        this.f12997d = list;
        this.f12998e = str + "-" + str2 + "-" + str3;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        StringBuilder T = outline.m3646T("FontRequest {mProviderAuthority: ");
        T.append(this.f12994a);
        T.append(", mProviderPackage: ");
        T.append(this.f12995b);
        T.append(", mQuery: ");
        T.append(this.f12996c);
        T.append(", mCertificates:");
        sb.append(T.toString());
        for (int i = 0; i < this.f12997d.size(); i++) {
            sb.append(" [");
            List<byte[]> list = this.f12997d.get(i);
            for (int i2 = 0; i2 < list.size(); i2++) {
                sb.append(" \"");
                sb.append(Base64.encodeToString(list.get(i2), 0));
                sb.append("\"");
            }
            sb.append(" ]");
        }
        return outline.m3653M(sb, "}", "mCertificatesArray: 0");
    }
}
