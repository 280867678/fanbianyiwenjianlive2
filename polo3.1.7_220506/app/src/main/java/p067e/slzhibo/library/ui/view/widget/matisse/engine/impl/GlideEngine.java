package p067e.slzhibo.library.ui.view.widget.matisse.engine.impl;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import com.slzhibo.library.utils.GlideUtils;
import p067e.slzhibo.library.ui.view.widget.matisse.engine.ImageEngine;

/* renamed from: e.t.a.h.f.k.w.c.b.a */
/* loaded from: classes2.dex */
public class GlideEngine implements ImageEngine {
    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p402w.p403c.ImageEngine
    /* renamed from: a */
    public void mo2035a(Context context, int i, Drawable drawable, ImageView imageView, Uri uri) {
        GlideUtils.loadImage(context, imageView, uri, drawable, i, i);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p402w.p403c.ImageEngine
    /* renamed from: b */
    public void mo2033b(Context context, int i, Drawable drawable, ImageView imageView, Uri uri) {
        GlideUtils.loadImage(context, imageView, uri, drawable, i, i);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p402w.p403c.ImageEngine
    /* renamed from: a */
    public void mo2036a(Context context, int i, int i2, ImageView imageView, Uri uri) {
        GlideUtils.loadMatisseImage(context, imageView, uri, i, i2);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p402w.p403c.ImageEngine
    /* renamed from: b */
    public void mo2034b(Context context, int i, int i2, ImageView imageView, Uri uri) {
        GlideUtils.loadMatisseGifImage(context, imageView, uri, i, i2);
    }
}
