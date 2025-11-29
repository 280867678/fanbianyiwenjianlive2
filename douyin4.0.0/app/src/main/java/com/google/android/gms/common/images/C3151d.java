package com.google.android.gms.common.images;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.google.android.gms.common.internal.C3214d;
import com.google.android.gms.common.internal.C3262y;
import com.google.android.gms.internal.base.C3404e;
import com.google.android.gms.internal.base.zaj;
import java.lang.ref.WeakReference;

/* renamed from: com.google.android.gms.common.images.d */
/* loaded from: classes.dex */
public final class C3151d extends AbstractC3149b {

    /* renamed from: c */
    private WeakReference<ImageView> f21412c;

    public C3151d(ImageView imageView, Uri uri) {
        super(uri, 0);
        C3214d.m21578b(imageView);
        this.f21412c = new WeakReference<>(imageView);
    }

    public final int hashCode() {
        return 0;
    }

    public C3151d(ImageView imageView, int i) {
        super(null, i);
        C3214d.m21578b(imageView);
        this.f21412c = new WeakReference<>(imageView);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C3151d)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        ImageView imageView = this.f21412c.get();
        ImageView imageView2 = ((C3151d) obj).f21412c.get();
        return (imageView2 == null || imageView == null || !C3262y.m21261a(imageView2, imageView)) ? false : true;
    }

    @Override // com.google.android.gms.common.images.AbstractC3149b
    /* renamed from: a */
    protected final void mo21673a(Drawable drawable, boolean z, boolean z2, boolean z3) {
        ImageView imageView = this.f21412c.get();
        if (imageView != null) {
            int i = 0;
            boolean z4 = !z2 && !z3;
            if (z4 && (imageView instanceof zaj)) {
                int a = zaj.m20824a();
                if (this.f21405b != 0 && a == this.f21405b) {
                    return;
                }
            }
            boolean a2 = m21674a(z, z2);
            Uri uri = null;
            if (a2) {
                Drawable drawable2 = imageView.getDrawable();
                if (drawable2 == null) {
                    drawable2 = null;
                } else if (drawable2 instanceof C3404e) {
                    drawable2 = ((C3404e) drawable2).m20830a();
                }
                drawable = new C3404e(drawable2, drawable);
            }
            imageView.setImageDrawable(drawable);
            if (imageView instanceof zaj) {
                if (z3) {
                    uri = this.f21404a.f21411a;
                }
                zaj.m20822a(uri);
                if (z4) {
                    i = this.f21405b;
                }
                zaj.m20823a(i);
            }
            if (a2) {
                ((C3404e) drawable).m20829a(ItemTouchHelper.AbstractC1034a.f7994b);
            }
        }
    }
}
