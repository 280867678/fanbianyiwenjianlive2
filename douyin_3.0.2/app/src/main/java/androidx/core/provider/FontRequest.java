package androidx.core.provider;

import android.util.Base64;
import androidx.annotation.ArrayRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.p029h.Preconditions;
import com.alipay.sdk.util.C1493g;
import java.util.List;

/* renamed from: androidx.core.provider.a */
/* loaded from: classes.dex */
public final class FontRequest {

    /* renamed from: a */
    private final String f3619a;

    /* renamed from: b */
    private final String f3620b;

    /* renamed from: c */
    private final String f3621c;

    /* renamed from: d */
    private final List<List<byte[]>> f3622d;

    /* renamed from: e */
    private final int f3623e;

    /* renamed from: f */
    private final String f3624f;

    public FontRequest(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull List<List<byte[]>> list) {
        this.f3619a = (String) Preconditions.m35564a(str);
        this.f3620b = (String) Preconditions.m35564a(str2);
        this.f3621c = (String) Preconditions.m35564a(str3);
        this.f3622d = (List) Preconditions.m35564a(list);
        this.f3623e = 0;
        this.f3624f = this.f3619a + "-" + this.f3620b + "-" + this.f3621c;
    }

    public FontRequest(@NonNull String str, @NonNull String str2, @NonNull String str3, @ArrayRes int i) {
        this.f3619a = (String) Preconditions.m35564a(str);
        this.f3620b = (String) Preconditions.m35564a(str2);
        this.f3621c = (String) Preconditions.m35564a(str3);
        this.f3622d = null;
        Preconditions.m35562a(i != 0);
        this.f3623e = i;
        this.f3624f = this.f3619a + "-" + this.f3620b + "-" + this.f3621c;
    }

    @NonNull
    /* renamed from: a */
    public String m35457a() {
        return this.f3619a;
    }

    @NonNull
    /* renamed from: b */
    public String m35456b() {
        return this.f3620b;
    }

    @NonNull
    /* renamed from: c */
    public String m35455c() {
        return this.f3621c;
    }

    @Nullable
    /* renamed from: d */
    public List<List<byte[]>> m35454d() {
        return this.f3622d;
    }

    @ArrayRes
    /* renamed from: e */
    public int m35453e() {
        return this.f3623e;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: f */
    public String m35452f() {
        return this.f3624f;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FontRequest {mProviderAuthority: " + this.f3619a + ", mProviderPackage: " + this.f3620b + ", mQuery: " + this.f3621c + ", mCertificates:");
        for (int i = 0; i < this.f3622d.size(); i++) {
            sb.append(" [");
            List<byte[]> list = this.f3622d.get(i);
            for (int i2 = 0; i2 < list.size(); i2++) {
                sb.append(" \"");
                sb.append(Base64.encodeToString(list.get(i2), 0));
                sb.append("\"");
            }
            sb.append(" ]");
        }
        sb.append(C1493g.f10008d);
        sb.append("mCertificatesArray: " + this.f3623e);
        return sb.toString();
    }
}
