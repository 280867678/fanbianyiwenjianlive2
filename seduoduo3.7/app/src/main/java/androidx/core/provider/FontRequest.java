package androidx.core.provider;

import android.util.Base64;
import androidx.annotation.ArrayRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.Preconditions;
import java.util.List;

/* loaded from: classes.dex */
public final class FontRequest {

    /* renamed from: a */
    public final String f3399a;

    /* renamed from: b */
    public final String f3400b;

    /* renamed from: c */
    public final String f3401c;

    /* renamed from: d */
    public final List<List<byte[]>> f3402d;

    /* renamed from: e */
    public final int f3403e = 0;

    /* renamed from: f */
    public final String f3404f;

    public FontRequest(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull List<List<byte[]>> list) {
        Preconditions.m39784a(str);
        this.f3399a = str;
        Preconditions.m39784a(str2);
        this.f3400b = str2;
        Preconditions.m39784a(str3);
        this.f3401c = str3;
        Preconditions.m39784a(list);
        this.f3402d = list;
        this.f3404f = m39872a(str, str2, str3);
    }

    /* renamed from: a */
    public final String m39872a(@NonNull String str, @NonNull String str2, @NonNull String str3) {
        return str + "-" + str2 + "-" + str3;
    }

    @ArrayRes
    /* renamed from: b */
    public int m39871b() {
        return this.f3403e;
    }

    @NonNull
    /* renamed from: c */
    public String m39870c() {
        return this.f3404f;
    }

    @NonNull
    /* renamed from: d */
    public String m39869d() {
        return this.f3399a;
    }

    @NonNull
    /* renamed from: e */
    public String m39868e() {
        return this.f3400b;
    }

    @NonNull
    /* renamed from: f */
    public String m39867f() {
        return this.f3401c;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FontRequest {mProviderAuthority: " + this.f3399a + ", mProviderPackage: " + this.f3400b + ", mQuery: " + this.f3401c + ", mCertificates:");
        for (int i = 0; i < this.f3402d.size(); i++) {
            sb.append(" [");
            List<byte[]> list = this.f3402d.get(i);
            for (int i2 = 0; i2 < list.size(); i2++) {
                sb.append(" \"");
                sb.append(Base64.encodeToString(list.get(i2), 0));
                sb.append("\"");
            }
            sb.append(" ]");
        }
        sb.append("}");
        sb.append("mCertificatesArray: " + this.f3403e);
        return sb.toString();
    }

    @Nullable
    /* renamed from: a */
    public List<List<byte[]>> m39873a() {
        return this.f3402d;
    }
}
