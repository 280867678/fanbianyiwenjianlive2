package com.google.android.exoplayer2.source.dash.p170a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.C2493ab;

/* renamed from: com.google.android.exoplayer2.source.dash.a.d */
/* loaded from: classes.dex */
public final class Descriptor {
    @NonNull

    /* renamed from: a */
    public final String f16020a;
    @Nullable

    /* renamed from: b */
    public final String f16021b;
    @Nullable

    /* renamed from: c */
    public final String f16022c;

    public Descriptor(@NonNull String str, @Nullable String str2, @Nullable String str3) {
        this.f16020a = str;
        this.f16021b = str2;
        this.f16022c = str3;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Descriptor dVar = (Descriptor) obj;
        return C2493ab.m20370a((Object) this.f16020a, (Object) dVar.f16020a) && C2493ab.m20370a((Object) this.f16021b, (Object) dVar.f16021b) && C2493ab.m20370a((Object) this.f16022c, (Object) dVar.f16022c);
    }

    public int hashCode() {
        String str = this.f16020a;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f16021b;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f16022c;
        if (str3 != null) {
            i = str3.hashCode();
        }
        return hashCode2 + i;
    }
}
