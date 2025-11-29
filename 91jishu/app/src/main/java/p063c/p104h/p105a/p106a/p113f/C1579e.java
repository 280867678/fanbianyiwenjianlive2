package p063c.p104h.p105a.p106a.p113f;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.C3484j;
import com.bumptech.glide.ComponentCallbacks2C3436c;
import com.bumptech.glide.p289p.AbstractC3895c;
import java.io.InputStream;
import java.nio.ByteBuffer;
import p063c.p104h.p105a.p106a.p110c.AbstractC1555b;

/* renamed from: c.h.a.a.f.e */
/* loaded from: classes.dex */
public class C1579e extends AbstractC3895c {
    @Override // com.bumptech.glide.p289p.AbstractC3895c
    /* renamed from: a */
    public void mo7650a(Context context, ComponentCallbacks2C3436c componentCallbacks2C3436c, C3484j c3484j) {
        super.mo7650a(context, componentCallbacks2C3436c, c3484j);
        C1571b c1571b = new C1571b();
        c3484j.m14026p(InputStream.class, AbstractC1555b.class, new C1580f(c1571b));
        c3484j.m14026p(ByteBuffer.class, AbstractC1555b.class, c1571b);
        c3484j.m14021u(AbstractC1555b.class, Drawable.class, new C1575d());
        c3484j.m14021u(AbstractC1555b.class, Bitmap.class, new C1574c(componentCallbacks2C3436c.m14186g()));
    }
}
