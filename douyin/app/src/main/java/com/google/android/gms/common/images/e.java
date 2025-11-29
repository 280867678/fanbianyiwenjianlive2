package com.google.android.gms.common.images;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.google.android.gms.common.images.ImageManager;
import com.google.android.gms.common.internal.d;
import com.google.android.gms.common.internal.y;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class e extends b {
    private WeakReference<ImageManager.a> h;

    public e(ImageManager.a aVar, Uri uri) {
        super(uri, 0);
        d.a(aVar);
        this.h = new WeakReference<>(aVar);
    }

    @Override // com.google.android.gms.common.images.b
    protected final void a(Drawable drawable, boolean z, boolean z2, boolean z3) {
        ImageManager.a aVar;
        if (!z2 && (aVar = this.h.get()) != null) {
            aVar.a(this.f5962a.f5966a, drawable, z3);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        e eVar = (e) obj;
        ImageManager.a aVar = this.h.get();
        ImageManager.a aVar2 = eVar.h.get();
        return aVar2 != null && aVar != null && y.a(aVar2, aVar) && y.a(eVar.f5962a, this.f5962a);
    }

    public final int hashCode() {
        return y.a(this.f5962a);
    }
}
