package androidx.core.provider;

import android.util.Base64;
import androidx.annotation.ArrayRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.i.i;
import com.alipay.sdk.util.g;
import java.util.List;

/* compiled from: FontRequest.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private final String f1038a;

    /* renamed from: b  reason: collision with root package name */
    private final String f1039b;

    /* renamed from: c  reason: collision with root package name */
    private final String f1040c;

    /* renamed from: d  reason: collision with root package name */
    private final List<List<byte[]>> f1041d;
    private final int e;
    private final String f;

    public a(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull List<List<byte[]>> list) {
        this.f1038a = (String) i.a(str);
        this.f1039b = (String) i.a(str2);
        this.f1040c = (String) i.a(str3);
        this.f1041d = (List) i.a(list);
        this.e = 0;
        this.f = this.f1038a + "-" + this.f1039b + "-" + this.f1040c;
    }

    @Nullable
    public List<List<byte[]>> a() {
        return this.f1041d;
    }

    @ArrayRes
    public int b() {
        return this.e;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public String c() {
        return this.f;
    }

    @NonNull
    public String d() {
        return this.f1038a;
    }

    @NonNull
    public String e() {
        return this.f1039b;
    }

    @NonNull
    public String f() {
        return this.f1040c;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FontRequest {mProviderAuthority: " + this.f1038a + ", mProviderPackage: " + this.f1039b + ", mQuery: " + this.f1040c + ", mCertificates:");
        for (int i = 0; i < this.f1041d.size(); i++) {
            sb.append(" [");
            List<byte[]> list = this.f1041d.get(i);
            for (int i2 = 0; i2 < list.size(); i2++) {
                sb.append(" \"");
                sb.append(Base64.encodeToString(list.get(i2), 0));
                sb.append("\"");
            }
            sb.append(" ]");
        }
        sb.append(g.f3195d);
        sb.append("mCertificatesArray: " + this.e);
        return sb.toString();
    }

    public a(@NonNull String str, @NonNull String str2, @NonNull String str3, @ArrayRes int i) {
        this.f1038a = (String) i.a(str);
        this.f1039b = (String) i.a(str2);
        this.f1040c = (String) i.a(str3);
        this.f1041d = null;
        i.a(i != 0);
        this.e = i;
        this.f = this.f1038a + "-" + this.f1039b + "-" + this.f1040c;
    }
}
