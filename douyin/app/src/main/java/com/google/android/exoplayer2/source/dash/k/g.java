package com.google.android.exoplayer2.source.dash.k;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.a0;

/* compiled from: RangedUri.java */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: a  reason: collision with root package name */
    public final long f5173a;

    /* renamed from: b  reason: collision with root package name */
    public final long f5174b;

    /* renamed from: c  reason: collision with root package name */
    private final String f5175c;

    /* renamed from: d  reason: collision with root package name */
    private int f5176d;

    public g(@Nullable String str, long j, long j2) {
        this.f5175c = str == null ? "" : str;
        this.f5173a = j;
        this.f5174b = j2;
    }

    public Uri a(String str) {
        return a0.b(str, this.f5175c);
    }

    public String b(String str) {
        return a0.a(str, this.f5175c);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || g.class != obj.getClass()) {
            return false;
        }
        g gVar = (g) obj;
        return this.f5173a == gVar.f5173a && this.f5174b == gVar.f5174b && this.f5175c.equals(gVar.f5175c);
    }

    public int hashCode() {
        if (this.f5176d == 0) {
            this.f5176d = ((((527 + ((int) this.f5173a)) * 31) + ((int) this.f5174b)) * 31) + this.f5175c.hashCode();
        }
        return this.f5176d;
    }

    public String toString() {
        return "RangedUri(referenceUri=" + this.f5175c + ", start=" + this.f5173a + ", length=" + this.f5174b + ")";
    }

    @Nullable
    public g a(@Nullable g gVar, String str) {
        String b2 = b(str);
        if (gVar != null && b2.equals(gVar.b(str))) {
            long j = this.f5174b;
            long j2 = -1;
            if (j != -1) {
                long j3 = this.f5173a;
                if (j3 + j == gVar.f5173a) {
                    long j4 = gVar.f5174b;
                    if (j4 != -1) {
                        j2 = j + j4;
                    }
                    return new g(b2, j3, j2);
                }
            }
            long j5 = gVar.f5174b;
            if (j5 != -1) {
                long j6 = gVar.f5173a;
                if (j6 + j5 == this.f5173a) {
                    long j7 = this.f5174b;
                    if (j7 != -1) {
                        j2 = j5 + j7;
                    }
                    return new g(b2, j6, j2);
                }
            }
        }
        return null;
    }
}
