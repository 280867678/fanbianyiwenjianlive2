package android.support.p019v4.provider;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0231e;
import android.support.annotation.RestrictTo;
import android.support.p019v4.util.Preconditions;
import android.util.Base64;
import com.alipay.sdk.util.C2794j;
import com.xiaomi.mipush.sdk.C16737c;
import java.util.List;

/* renamed from: android.support.v4.provider.FontRequest */
/* loaded from: classes3.dex */
public final class FontRequest {
    private final List<List<byte[]>> mCertificates;
    private final int mCertificatesArray;
    private final String mIdentifier;
    private final String mProviderAuthority;
    private final String mProviderPackage;
    private final String mQuery;

    public FontRequest(@AbstractC0208af String str, @AbstractC0208af String str2, @AbstractC0208af String str3, @AbstractC0208af List<List<byte[]>> list) {
        this.mProviderAuthority = (String) Preconditions.checkNotNull(str);
        this.mProviderPackage = (String) Preconditions.checkNotNull(str2);
        this.mQuery = (String) Preconditions.checkNotNull(str3);
        this.mCertificates = (List) Preconditions.checkNotNull(list);
        this.mCertificatesArray = 0;
        this.mIdentifier = this.mProviderAuthority + C16737c.f52603s + this.mProviderPackage + C16737c.f52603s + this.mQuery;
    }

    public FontRequest(@AbstractC0208af String str, @AbstractC0208af String str2, @AbstractC0208af String str3, @AbstractC0231e int i) {
        this.mProviderAuthority = (String) Preconditions.checkNotNull(str);
        this.mProviderPackage = (String) Preconditions.checkNotNull(str2);
        this.mQuery = (String) Preconditions.checkNotNull(str3);
        this.mCertificates = null;
        Preconditions.checkArgument(i != 0);
        this.mCertificatesArray = i;
        this.mIdentifier = this.mProviderAuthority + C16737c.f52603s + this.mProviderPackage + C16737c.f52603s + this.mQuery;
    }

    @AbstractC0208af
    public String getProviderAuthority() {
        return this.mProviderAuthority;
    }

    @AbstractC0208af
    public String getProviderPackage() {
        return this.mProviderPackage;
    }

    @AbstractC0208af
    public String getQuery() {
        return this.mQuery;
    }

    @AbstractC0209ag
    public List<List<byte[]>> getCertificates() {
        return this.mCertificates;
    }

    @AbstractC0231e
    public int getCertificatesArrayResId() {
        return this.mCertificatesArray;
    }

    @RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
    public String getIdentifier() {
        return this.mIdentifier;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FontRequest {mProviderAuthority: " + this.mProviderAuthority + ", mProviderPackage: " + this.mProviderPackage + ", mQuery: " + this.mQuery + ", mCertificates:");
        for (int i = 0; i < this.mCertificates.size(); i++) {
            sb.append(" [");
            List<byte[]> list = this.mCertificates.get(i);
            for (int i2 = 0; i2 < list.size(); i2++) {
                sb.append(" \"");
                sb.append(Base64.encodeToString(list.get(i2), 0));
                sb.append("\"");
            }
            sb.append(" ]");
        }
        sb.append(C2794j.f5766d);
        sb.append("mCertificatesArray: " + this.mCertificatesArray);
        return sb.toString();
    }
}
