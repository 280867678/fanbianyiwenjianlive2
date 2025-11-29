package com.google.android.exoplayer2.source.dash.k;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.b0;

/* compiled from: Descriptor.java */
/* loaded from: classes.dex */
public final class d {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    public final String f5162a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    public final String f5163b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    public final String f5164c;

    public d(@NonNull String str, @Nullable String str2, @Nullable String str3) {
        this.f5162a = str;
        this.f5163b = str2;
        this.f5164c = str3;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        return b0.a((Object) this.f5162a, (Object) dVar.f5162a) && b0.a((Object) this.f5163b, (Object) dVar.f5163b) && b0.a((Object) this.f5164c, (Object) dVar.f5164c);
    }

    public int hashCode() {
        String str = this.f5162a;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f5163b;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f5164c;
        if (str3 != null) {
            i = str3.hashCode();
        }
        return hashCode2 + i;
    }
}
