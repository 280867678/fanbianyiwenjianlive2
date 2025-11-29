package com.bumptech.glide.integration.webp;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.C3420d;
import com.bumptech.glide.C3466j;
import com.bumptech.glide.ComponentCallbacks2C3418c;
import com.bumptech.glide.integration.webp.p273d.C3440a;
import com.bumptech.glide.integration.webp.p273d.C3441b;
import com.bumptech.glide.integration.webp.p273d.C3442c;
import com.bumptech.glide.integration.webp.p273d.C3443d;
import com.bumptech.glide.integration.webp.p273d.C3444e;
import com.bumptech.glide.integration.webp.p273d.C3445f;
import com.bumptech.glide.integration.webp.p273d.C3446g;
import com.bumptech.glide.integration.webp.p273d.C3450j;
import com.bumptech.glide.integration.webp.p273d.C3452k;
import com.bumptech.glide.integration.webp.p273d.C3454l;
import com.bumptech.glide.load.p275o.p276a0.AbstractC3536b;
import com.bumptech.glide.load.p275o.p276a0.AbstractC3541e;
import com.bumptech.glide.load.p281q.p282d.C3739a;
import com.bumptech.glide.p290p.AbstractC3876b;
import java.io.InputStream;
import java.nio.ByteBuffer;

@Deprecated
/* loaded from: classes.dex */
public class WebpGlideModule implements AbstractC3876b {
    @Override // com.bumptech.glide.p290p.AbstractC3876b
    /* renamed from: a */
    public void mo12758a(Context context, C3420d c3420d) {
    }

    @Override // com.bumptech.glide.p290p.AbstractC3876b
    /* renamed from: b */
    public void mo12759b(Context context, ComponentCallbacks2C3418c componentCallbacks2C3418c, C3466j c3466j) {
        Resources resources = context.getResources();
        AbstractC3541e mo12715g = componentCallbacks2C3418c.mo12715g();
        AbstractC3536b mo12714f = componentCallbacks2C3418c.mo12714f();
        C3450j c3450j = new C3450j(c3466j.mo12875g(), resources.getDisplayMetrics(), mo12715g, mo12714f);
        C3440a c3440a = new C3440a(mo12714f, mo12715g);
        C3442c c3442c = new C3442c(c3450j);
        C3445f c3445f = new C3445f(c3450j, mo12714f);
        C3443d c3443d = new C3443d(context, mo12714f, mo12715g);
        c3466j.mo12886r("Bitmap", ByteBuffer.class, Bitmap.class, c3442c).mo12886r("Bitmap", InputStream.class, Bitmap.class, c3445f).mo12886r("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new C3739a(resources, c3442c)).mo12886r("BitmapDrawable", InputStream.class, BitmapDrawable.class, new C3739a(resources, c3445f)).mo12886r("Bitmap", ByteBuffer.class, Bitmap.class, new C3441b(c3440a)).mo12886r("Bitmap", InputStream.class, Bitmap.class, new C3444e(c3440a)).mo12884p(ByteBuffer.class, C3452k.class, c3443d).mo12884p(InputStream.class, C3452k.class, new C3446g(c3443d, mo12714f)).mo12883o(C3452k.class, new C3454l());
    }
}
