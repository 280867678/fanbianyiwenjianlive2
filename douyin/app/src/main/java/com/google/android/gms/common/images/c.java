package com.google.android.gms.common.images;

import android.net.Uri;
import com.google.android.gms.common.internal.y;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public final Uri f5966a;

    public c(Uri uri) {
        this.f5966a = uri;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return y.a(((c) obj).f5966a, this.f5966a);
    }

    public final int hashCode() {
        return y.a(this.f5966a);
    }
}
