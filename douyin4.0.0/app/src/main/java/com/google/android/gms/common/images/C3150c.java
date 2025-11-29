package com.google.android.gms.common.images;

import android.net.Uri;
import com.google.android.gms.common.internal.C3262y;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.common.images.c */
/* loaded from: classes.dex */
public final class C3150c {

    /* renamed from: a */
    public final Uri f21411a;

    public C3150c(Uri uri) {
        this.f21411a = uri;
    }

    public final int hashCode() {
        return C3262y.m21260a(this.f21411a);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C3150c)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return C3262y.m21261a(((C3150c) obj).f21411a, this.f21411a);
    }
}
