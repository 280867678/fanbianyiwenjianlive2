package com.google.android.exoplayer2.source.dash.manifest;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Util;

/* loaded from: classes.dex */
public final class Descriptor {

    /* renamed from: a */
    public final String f17178a;
    @Nullable

    /* renamed from: b */
    public final String f17179b;
    @Nullable

    /* renamed from: c */
    public final String f17180c;

    public Descriptor(String str, @Nullable String str2, @Nullable String str3) {
        this.f17178a = str;
        this.f17179b = str2;
        this.f17180c = str3;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Descriptor.class != obj.getClass()) {
            return false;
        }
        Descriptor descriptor = (Descriptor) obj;
        return Util.m25334a((Object) this.f17178a, (Object) descriptor.f17178a) && Util.m25334a((Object) this.f17179b, (Object) descriptor.f17179b) && Util.m25334a((Object) this.f17180c, (Object) descriptor.f17180c);
    }

    public int hashCode() {
        int hashCode = this.f17178a.hashCode() * 31;
        String str = this.f17179b;
        int i = 0;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f17180c;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode2 + i;
    }
}
