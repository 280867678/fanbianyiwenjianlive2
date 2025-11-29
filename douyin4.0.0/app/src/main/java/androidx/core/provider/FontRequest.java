package androidx.core.provider;

import android.util.Base64;
import androidx.annotation.ArrayRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.p032h.Preconditions;
import com.alipay.sdk.util.C1705g;
import java.util.List;

/* renamed from: androidx.core.provider.a */
/* loaded from: classes.dex */
public final class FontRequest {

    /* renamed from: a */
    private final String f4999a;

    /* renamed from: b */
    private final String f5000b;

    /* renamed from: c */
    private final String f5001c;

    /* renamed from: d */
    private final List<List<byte[]>> f5002d;

    /* renamed from: e */
    private final int f5003e;

    /* renamed from: f */
    private final String f5004f;

    public FontRequest(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull List<List<byte[]>> list) {
        this.f4999a = (String) Preconditions.m39339a(str);
        this.f5000b = (String) Preconditions.m39339a(str2);
        this.f5001c = (String) Preconditions.m39339a(str3);
        this.f5002d = (List) Preconditions.m39339a(list);
        this.f5003e = 0;
        this.f5004f = this.f4999a + "-" + this.f5000b + "-" + this.f5001c;
    }

    public FontRequest(@NonNull String str, @NonNull String str2, @NonNull String str3, @ArrayRes int i) {
        this.f4999a = (String) Preconditions.m39339a(str);
        this.f5000b = (String) Preconditions.m39339a(str2);
        this.f5001c = (String) Preconditions.m39339a(str3);
        this.f5002d = null;
        Preconditions.m39337a(i != 0);
        this.f5003e = i;
        this.f5004f = this.f4999a + "-" + this.f5000b + "-" + this.f5001c;
    }

    @NonNull
    /* renamed from: a */
    public String m39225a() {
        return this.f4999a;
    }

    @NonNull
    /* renamed from: b */
    public String m39224b() {
        return this.f5000b;
    }

    @NonNull
    /* renamed from: c */
    public String m39223c() {
        return this.f5001c;
    }

    @Nullable
    /* renamed from: d */
    public List<List<byte[]>> m39222d() {
        return this.f5002d;
    }

    @ArrayRes
    /* renamed from: e */
    public int m39221e() {
        return this.f5003e;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: f */
    public String m39220f() {
        return this.f5004f;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FontRequest {mProviderAuthority: " + this.f4999a + ", mProviderPackage: " + this.f5000b + ", mQuery: " + this.f5001c + ", mCertificates:");
        for (int i = 0; i < this.f5002d.size(); i++) {
            sb.append(" [");
            List<byte[]> list = this.f5002d.get(i);
            for (int i2 = 0; i2 < list.size(); i2++) {
                sb.append(" \"");
                sb.append(Base64.encodeToString(list.get(i2), 0));
                sb.append("\"");
            }
            sb.append(" ]");
        }
        sb.append(C1705g.f11538d);
        sb.append("mCertificatesArray: " + this.f5003e);
        return sb.toString();
    }
}
