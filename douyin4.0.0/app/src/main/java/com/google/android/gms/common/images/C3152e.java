package com.google.android.gms.common.images;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.google.android.gms.common.images.ImageManager;
import com.google.android.gms.common.internal.C3214d;
import com.google.android.gms.common.internal.C3262y;
import java.lang.ref.WeakReference;

/* renamed from: com.google.android.gms.common.images.e */
/* loaded from: classes.dex */
public final class C3152e extends AbstractC3149b {

    /* renamed from: c */
    private WeakReference<ImageManager.AbstractC3143a> f21413c;

    public C3152e(ImageManager.AbstractC3143a aVar, Uri uri) {
        super(uri, 0);
        C3214d.m21578b(aVar);
        this.f21413c = new WeakReference<>(aVar);
    }

    public final int hashCode() {
        return C3262y.m21260a(this.f21404a);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C3152e)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C3152e eVar = (C3152e) obj;
        ImageManager.AbstractC3143a aVar = this.f21413c.get();
        ImageManager.AbstractC3143a aVar2 = eVar.f21413c.get();
        return aVar2 != null && aVar != null && C3262y.m21261a(aVar2, aVar) && C3262y.m21261a(eVar.f21404a, this.f21404a);
    }

    @Override // com.google.android.gms.common.images.AbstractC3149b
    /* renamed from: a */
    protected final void mo21673a(Drawable drawable, boolean z, boolean z2, boolean z3) {
        ImageManager.AbstractC3143a aVar;
        if (!z2 && (aVar = this.f21413c.get()) != null) {
            aVar.m21689a(this.f21404a.f21411a, drawable, z3);
        }
    }
}
