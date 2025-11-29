package com.google.android.gms.common.images;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.google.android.gms.common.internal.C2851d;
import com.google.android.gms.common.internal.C2899y;
import com.google.android.gms.internal.base.C3041e;
import com.google.android.gms.internal.base.zaj;
import java.lang.ref.WeakReference;

/* renamed from: com.google.android.gms.common.images.d */
/* loaded from: classes.dex */
public final class C2788d extends AbstractC2786b {

    /* renamed from: c */
    private WeakReference<ImageView> f19386c;

    public C2788d(ImageView imageView, Uri uri) {
        super(uri, 0);
        C2851d.m18993b(imageView);
        this.f19386c = new WeakReference<>(imageView);
    }

    public final int hashCode() {
        return 0;
    }

    public C2788d(ImageView imageView, int i) {
        super(null, i);
        C2851d.m18993b(imageView);
        this.f19386c = new WeakReference<>(imageView);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2788d)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        ImageView imageView = this.f19386c.get();
        ImageView imageView2 = ((C2788d) obj).f19386c.get();
        return (imageView2 == null || imageView == null || !C2899y.m18676a(imageView2, imageView)) ? false : true;
    }

    @Override // com.google.android.gms.common.images.AbstractC2786b
    /* renamed from: a */
    protected final void mo19088a(Drawable drawable, boolean z, boolean z2, boolean z3) {
        ImageView imageView = this.f19386c.get();
        if (imageView != null) {
            int i = 0;
            boolean z4 = !z2 && !z3;
            if (z4 && (imageView instanceof zaj)) {
                int a = zaj.m18239a();
                if (this.f19379b != 0 && a == this.f19379b) {
                    return;
                }
            }
            boolean a2 = m19089a(z, z2);
            Uri uri = null;
            if (a2) {
                Drawable drawable2 = imageView.getDrawable();
                if (drawable2 == null) {
                    drawable2 = null;
                } else if (drawable2 instanceof C3041e) {
                    drawable2 = ((C3041e) drawable2).m18245a();
                }
                drawable = new C3041e(drawable2, drawable);
            }
            imageView.setImageDrawable(drawable);
            if (imageView instanceof zaj) {
                if (z3) {
                    uri = this.f19378a.f19385a;
                }
                zaj.m18237a(uri);
                if (z4) {
                    i = this.f19379b;
                }
                zaj.m18238a(i);
            }
            if (a2) {
                ((C3041e) drawable).m18244a(ItemTouchHelper.AbstractC0891a.f6705b);
            }
        }
    }
}
