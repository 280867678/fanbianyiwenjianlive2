package com.google.android.exoplayer2.source.dash.manifest;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.UriUtil;

/* loaded from: classes.dex */
public final class RangedUri {

    /* renamed from: a */
    public final long f17196a;

    /* renamed from: b */
    public final long f17197b;

    /* renamed from: c */
    public final String f17198c;

    /* renamed from: d */
    public int f17199d;

    public RangedUri(@Nullable String str, long j, long j2) {
        this.f17198c = str == null ? "" : str;
        this.f17196a = j;
        this.f17197b = j2;
    }

    /* renamed from: a */
    public Uri m27654a(String str) {
        return UriUtil.m25366b(str, this.f17198c);
    }

    /* renamed from: b */
    public String m27653b(String str) {
        return UriUtil.m25368a(str, this.f17198c);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || RangedUri.class != obj.getClass()) {
            return false;
        }
        RangedUri rangedUri = (RangedUri) obj;
        return this.f17196a == rangedUri.f17196a && this.f17197b == rangedUri.f17197b && this.f17198c.equals(rangedUri.f17198c);
    }

    public int hashCode() {
        if (this.f17199d == 0) {
            this.f17199d = ((((527 + ((int) this.f17196a)) * 31) + ((int) this.f17197b)) * 31) + this.f17198c.hashCode();
        }
        return this.f17199d;
    }

    public String toString() {
        String str = this.f17198c;
        long j = this.f17196a;
        long j2 = this.f17197b;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 81);
        sb.append("RangedUri(referenceUri=");
        sb.append(str);
        sb.append(", start=");
        sb.append(j);
        sb.append(", length=");
        sb.append(j2);
        sb.append(")");
        return sb.toString();
    }

    @Nullable
    /* renamed from: a */
    public RangedUri m27655a(@Nullable RangedUri rangedUri, String str) {
        String b = m27653b(str);
        if (rangedUri != null && b.equals(rangedUri.m27653b(str))) {
            long j = this.f17197b;
            long j2 = -1;
            if (j != -1) {
                long j3 = this.f17196a;
                if (j3 + j == rangedUri.f17196a) {
                    long j4 = rangedUri.f17197b;
                    if (j4 != -1) {
                        j2 = j + j4;
                    }
                    return new RangedUri(b, j3, j2);
                }
            }
            long j5 = rangedUri.f17197b;
            if (j5 != -1) {
                long j6 = rangedUri.f17196a;
                if (j6 + j5 == this.f17196a) {
                    long j7 = this.f17197b;
                    if (j7 != -1) {
                        j2 = j5 + j7;
                    }
                    return new RangedUri(b, j6, j2);
                }
            }
        }
        return null;
    }
}
