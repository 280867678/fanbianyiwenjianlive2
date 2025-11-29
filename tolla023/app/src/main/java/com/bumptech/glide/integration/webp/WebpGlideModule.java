package com.bumptech.glide.integration.webp;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.C3511d;
import com.bumptech.glide.C3557j;
import com.bumptech.glide.ComponentCallbacks2C3509c;
import com.bumptech.glide.integration.webp.p277d.C3531a;
import com.bumptech.glide.integration.webp.p277d.C3532b;
import com.bumptech.glide.integration.webp.p277d.C3533c;
import com.bumptech.glide.integration.webp.p277d.C3534d;
import com.bumptech.glide.integration.webp.p277d.C3535e;
import com.bumptech.glide.integration.webp.p277d.C3536f;
import com.bumptech.glide.integration.webp.p277d.C3537g;
import com.bumptech.glide.integration.webp.p277d.C3541j;
import com.bumptech.glide.integration.webp.p277d.C3543k;
import com.bumptech.glide.integration.webp.p277d.C3545l;
import com.bumptech.glide.load.p279o.p280a0.AbstractC3627b;
import com.bumptech.glide.load.p279o.p280a0.AbstractC3632e;
import com.bumptech.glide.load.p285q.p286d.C3830a;
import com.bumptech.glide.p294p.AbstractC3967b;
import java.io.InputStream;
import java.nio.ByteBuffer;

@Deprecated
/* loaded from: classes.dex */
public class WebpGlideModule implements AbstractC3967b {
    @Override // com.bumptech.glide.p294p.AbstractC3967b
    /* renamed from: a */
    public void mo14065a(Context context, C3511d c3511d) {
    }

    @Override // com.bumptech.glide.p294p.AbstractC3967b
    /* renamed from: b */
    public void mo14064b(Context context, ComponentCallbacks2C3509c componentCallbacks2C3509c, C3557j c3557j) {
        Resources resources = context.getResources();
        AbstractC3632e m15097g = componentCallbacks2C3509c.m15097g();
        AbstractC3627b m15098f = componentCallbacks2C3509c.m15098f();
        C3541j c3541j = new C3541j(c3557j.m14946g(), resources.getDisplayMetrics(), m15097g, m15098f);
        C3531a c3531a = new C3531a(m15098f, m15097g);
        C3533c c3533c = new C3533c(c3541j);
        C3536f c3536f = new C3536f(c3541j, m15098f);
        C3534d c3534d = new C3534d(context, m15098f, m15097g);
        c3557j.m14935r("Bitmap", ByteBuffer.class, Bitmap.class, c3533c).m14935r("Bitmap", InputStream.class, Bitmap.class, c3536f).m14935r("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new C3830a(resources, c3533c)).m14935r("BitmapDrawable", InputStream.class, BitmapDrawable.class, new C3830a(resources, c3536f)).m14935r("Bitmap", ByteBuffer.class, Bitmap.class, new C3532b(c3531a)).m14935r("Bitmap", InputStream.class, Bitmap.class, new C3535e(c3531a)).m14937p(ByteBuffer.class, C3543k.class, c3534d).m14937p(InputStream.class, C3543k.class, new C3537g(c3534d, m15098f)).m14938o(C3543k.class, new C3545l());
    }
}
