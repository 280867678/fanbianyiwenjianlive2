package p063c.p104h.p105a.p106a.p113f;

import android.graphics.Bitmap;
import com.bumptech.glide.load.C3542j;
import com.bumptech.glide.load.p274o.AbstractC3658v;
import com.bumptech.glide.load.p274o.p275a0.AbstractC3559e;
import com.bumptech.glide.load.p280q.p281d.C3775e;
import com.bumptech.glide.load.p280q.p286i.AbstractC3848e;
import java.io.IOException;
import p063c.p104h.p105a.p106a.p110c.AbstractC1555b;

/* renamed from: c.h.a.a.f.c */
/* loaded from: classes.dex */
class C1574c implements AbstractC3848e<AbstractC1555b, Bitmap> {

    /* renamed from: a */
    private final AbstractC3559e f7089a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1574c(AbstractC3559e abstractC3559e) {
        this.f7089a = abstractC3559e;
    }

    @Override // com.bumptech.glide.load.p280q.p286i.AbstractC3848e
    /* renamed from: a */
    public AbstractC3658v<Bitmap> mo13333a(AbstractC3658v<AbstractC1555b> abstractC3658v, C3542j c3542j) {
        try {
            return C3775e.m13508d(abstractC3658v.get().m20396s(0), this.f7089a);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
