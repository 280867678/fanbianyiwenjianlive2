package com.kwad.sdk.e.kwai;

import android.text.TextUtils;
import com.kwad.sdk.utils.at;

/* loaded from: classes6.dex */
public class b extends com.kwad.sdk.core.response.kwai.a {

    /* renamed from: a  reason: collision with root package name */
    public String f3610a;

    /* renamed from: b  reason: collision with root package name */
    public String f3611b;
    public String c;
    public long d;
    public String e;
    public String f;
    public String g;
    public int h;
    public int i;
    public boolean j;

    public final long a() {
        return this.d;
    }

    public final void a(long j) {
        this.d = j;
    }

    public final boolean b() {
        return !TextUtils.isEmpty(this.f3610a) && !TextUtils.isEmpty(this.e) && !TextUtils.isEmpty(this.f) && !TextUtils.isEmpty(this.f3611b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            b bVar = (b) obj;
            if (at.a(this.f3610a, bVar.f3610a) && at.a(this.g, bVar.g) && at.a(this.f, bVar.f)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f3610a);
        sb.append("_");
        sb.append(this.g);
        sb.append("_");
        sb.append(this.f);
        return TextUtils.isEmpty(sb.toString()) ? super.hashCode() : sb.toString().hashCode();
    }

    @Override // com.kwad.sdk.core.response.kwai.a
    public String toString() {
        return "PackageInfoBean{packageId='" + this.f3610a + "', zipFileName='" + this.f3611b + "', zipPath='" + this.c + "', startDownloadTime=" + this.d + ", packageUrl='" + this.e + "', version='" + this.f + "', checksum='" + this.g + "', loadType=" + this.h + ", packageType=" + this.i + ", isPublic=" + this.j + '}';
    }
}
