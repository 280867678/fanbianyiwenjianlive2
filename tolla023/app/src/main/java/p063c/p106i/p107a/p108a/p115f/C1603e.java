package p063c.p106i.p107a.p108a.p115f;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.C3557j;
import com.bumptech.glide.ComponentCallbacks2C3509c;
import com.bumptech.glide.p294p.AbstractC3968c;
import java.io.InputStream;
import java.nio.ByteBuffer;
import p063c.p106i.p107a.p108a.p112c.AbstractC1579b;

/* renamed from: c.i.a.a.f.e */
/* loaded from: classes.dex */
public class C1603e extends AbstractC3968c {
    @Override // com.bumptech.glide.p294p.AbstractC3968c
    /* renamed from: a */
    public void mo8466a(Context context, ComponentCallbacks2C3509c componentCallbacks2C3509c, C3557j c3557j) {
        super.mo8466a(context, componentCallbacks2C3509c, c3557j);
        C1595b c1595b = new C1595b();
        c3557j.m14937p(InputStream.class, AbstractC1579b.class, new C1604f(c1595b));
        c3557j.m14937p(ByteBuffer.class, AbstractC1579b.class, c1595b);
        c3557j.m14932u(AbstractC1579b.class, Drawable.class, new C1599d());
        c3557j.m14932u(AbstractC1579b.class, Bitmap.class, new C1598c(componentCallbacks2C3509c.m15097g()));
    }
}
