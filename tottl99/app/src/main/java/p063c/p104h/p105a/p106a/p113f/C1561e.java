package p063c.p104h.p105a.p106a.p113f;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.C3466j;
import com.bumptech.glide.ComponentCallbacks2C3418c;
import com.bumptech.glide.p290p.AbstractC3877c;
import java.io.InputStream;
import java.nio.ByteBuffer;
import p063c.p104h.p105a.p106a.p110c.AbstractC1537b;

/* renamed from: c.h.a.a.f.e */
/* loaded from: classes.dex */
public class C1561e extends AbstractC3877c {
    @Override // com.bumptech.glide.p290p.AbstractC3877c
    /* renamed from: a */
    public void mo6936a(Context context, ComponentCallbacks2C3418c componentCallbacks2C3418c, C3466j c3466j) {
        super.mo6936a(context, componentCallbacks2C3418c, c3466j);
        C1553b c1553b = new C1553b();
        c3466j.mo12884p(InputStream.class, AbstractC1537b.class, new C1562f(c1553b));
        c3466j.mo12884p(ByteBuffer.class, AbstractC1537b.class, c1553b);
        c3466j.mo12889u(AbstractC1537b.class, Drawable.class, new C1557d());
        c3466j.mo12889u(AbstractC1537b.class, Bitmap.class, new C1556c(componentCallbacks2C3418c.mo12715g()));
    }
}
