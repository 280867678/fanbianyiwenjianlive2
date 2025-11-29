package com.google.android.exoplayer2.source.dash.p190a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.C2855ab;

/* renamed from: com.google.android.exoplayer2.source.dash.a.d */
/* loaded from: classes.dex */
public final class Descriptor {
    @NonNull

    /* renamed from: a */
    public final String f18046a;
    @Nullable

    /* renamed from: b */
    public final String f18047b;
    @Nullable

    /* renamed from: c */
    public final String f18048c;

    public Descriptor(@NonNull String str, @Nullable String str2, @Nullable String str3) {
        this.f18046a = str;
        this.f18047b = str2;
        this.f18048c = str3;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Descriptor dVar = (Descriptor) obj;
        return C2855ab.m22955a((Object) this.f18046a, (Object) dVar.f18046a) && C2855ab.m22955a((Object) this.f18047b, (Object) dVar.f18047b) && C2855ab.m22955a((Object) this.f18048c, (Object) dVar.f18048c);
    }

    public int hashCode() {
        String str = this.f18046a;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f18047b;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f18048c;
        if (str3 != null) {
            i = str3.hashCode();
        }
        return hashCode2 + i;
    }
}
