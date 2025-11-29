package d.b.a.u.k;

import a.b.a.h0;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.ImageView;

/* compiled from: ThumbnailImageViewTarget.java */
/* loaded from: classes.dex */
public abstract class o<T> extends h<T> {
    public o(ImageView imageView) {
        super(imageView);
    }

    @Override // d.b.a.u.k.h
    protected void a(@h0 T t) {
        int i2;
        int i3;
        ViewGroup.LayoutParams layoutParams = ((ImageView) this.f7215b).getLayoutParams();
        Drawable b2 = b((o<T>) t);
        if (layoutParams != null && (i2 = layoutParams.width) > 0 && (i3 = layoutParams.height) > 0) {
            b2 = new g(b2, i2, i3);
        }
        ((ImageView) this.f7215b).setImageDrawable(b2);
    }

    protected abstract Drawable b(T t);

    @Deprecated
    public o(ImageView imageView, boolean z) {
        super(imageView, z);
    }
}
