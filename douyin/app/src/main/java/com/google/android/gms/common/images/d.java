package com.google.android.gms.common.images;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import androidx.recyclerview.widget.m;
import com.google.android.gms.common.internal.y;
import com.google.android.gms.internal.base.e;
import com.google.android.gms.internal.base.zaj;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class d extends b {
    private WeakReference<ImageView> h;

    public d(ImageView imageView, Uri uri) {
        super(uri, 0);
        com.google.android.gms.common.internal.d.a(imageView);
        this.h = new WeakReference<>(imageView);
    }

    @Override // com.google.android.gms.common.images.b
    protected final void a(Drawable drawable, boolean z, boolean z2, boolean z3) {
        ImageView imageView = this.h.get();
        if (imageView != null) {
            int i = 0;
            boolean z4 = !z2 && !z3;
            if (z4 && (imageView instanceof zaj)) {
                int a2 = zaj.a();
                int i2 = this.f5964c;
                if (i2 != 0 && a2 == i2) {
                    return;
                }
            }
            boolean a3 = a(z, z2);
            Uri uri = null;
            if (a3) {
                Drawable drawable2 = imageView.getDrawable();
                if (drawable2 == null) {
                    drawable2 = null;
                } else if (drawable2 instanceof e) {
                    drawable2 = ((e) drawable2).a();
                }
                drawable = new e(drawable2, drawable);
            }
            imageView.setImageDrawable(drawable);
            if (imageView instanceof zaj) {
                if (z3) {
                    uri = this.f5962a.f5966a;
                }
                zaj.a(uri);
                if (z4) {
                    i = this.f5964c;
                }
                zaj.a(i);
            }
            if (a3) {
                ((e) drawable).a(m.f.f1745c);
            }
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        ImageView imageView = this.h.get();
        ImageView imageView2 = ((d) obj).h.get();
        return (imageView2 == null || imageView == null || !y.a(imageView2, imageView)) ? false : true;
    }

    public final int hashCode() {
        return 0;
    }

    public d(ImageView imageView, int i) {
        super(null, i);
        com.google.android.gms.common.internal.d.a(imageView);
        this.h = new WeakReference<>(imageView);
    }
}
