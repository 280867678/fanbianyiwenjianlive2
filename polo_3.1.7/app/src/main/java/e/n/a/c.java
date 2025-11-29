package e.n.a;

import android.content.Context;
import android.widget.ImageView;
import java.lang.ref.WeakReference;

/* compiled from: GlideImageLoader.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public WeakReference<ImageView> f11463a;

    public c(ImageView imageView) {
        this.f11463a = new WeakReference<>(imageView);
        b.a(a()).asDrawable();
    }

    public static c a(ImageView imageView) {
        return new c(imageView);
    }

    public ImageView b() {
        WeakReference<ImageView> weakReference = this.f11463a;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public Context a() {
        if (b() != null) {
            return b().getContext();
        }
        return null;
    }
}
