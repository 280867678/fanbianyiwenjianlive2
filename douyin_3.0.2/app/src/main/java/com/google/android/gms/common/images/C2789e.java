package com.google.android.gms.common.images;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.google.android.gms.common.images.ImageManager;
import com.google.android.gms.common.internal.C2851d;
import com.google.android.gms.common.internal.C2899y;
import java.lang.ref.WeakReference;

/* renamed from: com.google.android.gms.common.images.e */
/* loaded from: classes.dex */
public final class C2789e extends AbstractC2786b {

    /* renamed from: c */
    private WeakReference<ImageManager.AbstractC2780a> f19387c;

    public C2789e(ImageManager.AbstractC2780a aVar, Uri uri) {
        super(uri, 0);
        C2851d.m18993b(aVar);
        this.f19387c = new WeakReference<>(aVar);
    }

    public final int hashCode() {
        return C2899y.m18675a(this.f19378a);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2789e)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C2789e eVar = (C2789e) obj;
        ImageManager.AbstractC2780a aVar = this.f19387c.get();
        ImageManager.AbstractC2780a aVar2 = eVar.f19387c.get();
        return aVar2 != null && aVar != null && C2899y.m18676a(aVar2, aVar) && C2899y.m18676a(eVar.f19378a, this.f19378a);
    }

    @Override // com.google.android.gms.common.images.AbstractC2786b
    /* renamed from: a */
    protected final void mo19088a(Drawable drawable, boolean z, boolean z2, boolean z3) {
        ImageManager.AbstractC2780a aVar;
        if (!z2 && (aVar = this.f19387c.get()) != null) {
            aVar.m19104a(this.f19378a.f19385a, drawable, z3);
        }
    }
}
