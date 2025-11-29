package e.j.a.a.r0.j0.k;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import e.j.a.a.w0.i0;

/* compiled from: Descriptor.java */
/* loaded from: classes.dex */
public final class d {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    public final String f10078a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    public final String f10079b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    public final String f10080c;

    public d(@NonNull String str, @Nullable String str2, @Nullable String str3) {
        this.f10078a = str;
        this.f10079b = str2;
        this.f10080c = str3;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        return i0.a((Object) this.f10078a, (Object) dVar.f10078a) && i0.a((Object) this.f10079b, (Object) dVar.f10079b) && i0.a((Object) this.f10080c, (Object) dVar.f10080c);
    }

    public int hashCode() {
        String str = this.f10078a;
        int i2 = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f10079b;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f10080c;
        if (str3 != null) {
            i2 = str3.hashCode();
        }
        return hashCode2 + i2;
    }
}
