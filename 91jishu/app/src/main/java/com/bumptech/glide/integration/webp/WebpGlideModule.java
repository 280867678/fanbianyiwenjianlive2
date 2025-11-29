package com.bumptech.glide.integration.webp;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.C3438d;
import com.bumptech.glide.C3484j;
import com.bumptech.glide.ComponentCallbacks2C3436c;
import com.bumptech.glide.integration.webp.p272d.C3458a;
import com.bumptech.glide.integration.webp.p272d.C3459b;
import com.bumptech.glide.integration.webp.p272d.C3460c;
import com.bumptech.glide.integration.webp.p272d.C3461d;
import com.bumptech.glide.integration.webp.p272d.C3462e;
import com.bumptech.glide.integration.webp.p272d.C3463f;
import com.bumptech.glide.integration.webp.p272d.C3464g;
import com.bumptech.glide.integration.webp.p272d.C3468j;
import com.bumptech.glide.integration.webp.p272d.C3470k;
import com.bumptech.glide.integration.webp.p272d.C3472l;
import com.bumptech.glide.load.p274o.p275a0.AbstractC3554b;
import com.bumptech.glide.load.p274o.p275a0.AbstractC3559e;
import com.bumptech.glide.load.p280q.p281d.C3757a;
import com.bumptech.glide.p289p.AbstractC3894b;
import java.io.InputStream;
import java.nio.ByteBuffer;

@Deprecated
/* loaded from: classes.dex */
public class WebpGlideModule implements AbstractC3894b {
    @Override // com.bumptech.glide.p289p.AbstractC3894b
    /* renamed from: a */
    public void mo13154a(Context context, C3438d c3438d) {
    }

    @Override // com.bumptech.glide.p289p.AbstractC3894b
    /* renamed from: b */
    public void mo13153b(Context context, ComponentCallbacks2C3436c componentCallbacks2C3436c, C3484j c3484j) {
        Resources resources = context.getResources();
        AbstractC3559e m14186g = componentCallbacks2C3436c.m14186g();
        AbstractC3554b m14187f = componentCallbacks2C3436c.m14187f();
        C3468j c3468j = new C3468j(c3484j.m14035g(), resources.getDisplayMetrics(), m14186g, m14187f);
        C3458a c3458a = new C3458a(m14187f, m14186g);
        C3460c c3460c = new C3460c(c3468j);
        C3463f c3463f = new C3463f(c3468j, m14187f);
        C3461d c3461d = new C3461d(context, m14187f, m14186g);
        c3484j.m14024r("Bitmap", ByteBuffer.class, Bitmap.class, c3460c).m14024r("Bitmap", InputStream.class, Bitmap.class, c3463f).m14024r("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new C3757a(resources, c3460c)).m14024r("BitmapDrawable", InputStream.class, BitmapDrawable.class, new C3757a(resources, c3463f)).m14024r("Bitmap", ByteBuffer.class, Bitmap.class, new C3459b(c3458a)).m14024r("Bitmap", InputStream.class, Bitmap.class, new C3462e(c3458a)).m14026p(ByteBuffer.class, C3470k.class, c3461d).m14026p(InputStream.class, C3470k.class, new C3464g(c3461d, m14187f)).m14027o(C3470k.class, new C3472l());
    }
}
