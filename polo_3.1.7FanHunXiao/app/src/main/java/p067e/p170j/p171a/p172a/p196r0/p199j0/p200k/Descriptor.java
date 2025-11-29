package p067e.p170j.p171a.p172a.p196r0.p199j0.p200k;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

/* renamed from: e.j.a.a.r0.j0.k.d */
/* loaded from: classes.dex */
public final class Descriptor {
    @NonNull

    /* renamed from: a */
    public final String f15219a;
    @Nullable

    /* renamed from: b */
    public final String f15220b;
    @Nullable

    /* renamed from: c */
    public final String f15221c;

    public Descriptor(@NonNull String str, @Nullable String str2, @Nullable String str3) {
        this.f15219a = str;
        this.f15220b = str2;
        this.f15221c = str3;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Descriptor.class != obj.getClass()) {
            return false;
        }
        Descriptor dVar = (Descriptor) obj;
        return C4643i0.m6264a((Object) this.f15219a, (Object) dVar.f15219a) && C4643i0.m6264a((Object) this.f15220b, (Object) dVar.f15220b) && C4643i0.m6264a((Object) this.f15221c, (Object) dVar.f15221c);
    }

    public int hashCode() {
        String str = this.f15219a;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f15220b;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f15221c;
        if (str3 != null) {
            i = str3.hashCode();
        }
        return hashCode2 + i;
    }
}
