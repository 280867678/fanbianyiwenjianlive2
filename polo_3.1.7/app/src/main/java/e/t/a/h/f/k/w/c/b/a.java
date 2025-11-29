package e.t.a.h.f.k.w.c.b;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import com.slzhibo.library.utils.GlideUtils;

/* compiled from: GlideEngine.java */
/* loaded from: classes2.dex */
public class a implements e.t.a.h.f.k.w.c.a {
    @Override // e.t.a.h.f.k.w.c.a
    public void a(Context context, int i2, Drawable drawable, ImageView imageView, Uri uri) {
        GlideUtils.loadImage(context, imageView, uri, drawable, i2, i2);
    }

    @Override // e.t.a.h.f.k.w.c.a
    public void b(Context context, int i2, Drawable drawable, ImageView imageView, Uri uri) {
        GlideUtils.loadImage(context, imageView, uri, drawable, i2, i2);
    }

    @Override // e.t.a.h.f.k.w.c.a
    public void a(Context context, int i2, int i3, ImageView imageView, Uri uri) {
        GlideUtils.loadMatisseImage(context, imageView, uri, i2, i3);
    }

    @Override // e.t.a.h.f.k.w.c.a
    public void b(Context context, int i2, int i3, ImageView imageView, Uri uri) {
        GlideUtils.loadMatisseGifImage(context, imageView, uri, i2, i3);
    }
}
