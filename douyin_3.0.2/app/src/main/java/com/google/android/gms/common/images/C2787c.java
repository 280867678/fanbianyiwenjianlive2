package com.google.android.gms.common.images;

import android.net.Uri;
import com.google.android.gms.common.internal.C2899y;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.common.images.c */
/* loaded from: classes.dex */
public final class C2787c {

    /* renamed from: a */
    public final Uri f19385a;

    public C2787c(Uri uri) {
        this.f19385a = uri;
    }

    public final int hashCode() {
        return C2899y.m18675a(this.f19385a);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2787c)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return C2899y.m18676a(((C2787c) obj).f19385a, this.f19385a);
    }
}
