package p063c.p106i.p107a.p108a.p115f;

import android.graphics.Bitmap;
import com.bumptech.glide.load.C3615j;
import com.bumptech.glide.load.p279o.AbstractC3731v;
import com.bumptech.glide.load.p279o.p280a0.AbstractC3632e;
import com.bumptech.glide.load.p285q.p286d.C3848e;
import com.bumptech.glide.load.p285q.p291i.AbstractC3921e;
import java.io.IOException;
import p063c.p106i.p107a.p108a.p112c.AbstractC1579b;

/* renamed from: c.i.a.a.f.c */
/* loaded from: classes.dex */
class C1598c implements AbstractC3921e<AbstractC1579b, Bitmap> {

    /* renamed from: a */
    private final AbstractC3632e f7117a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1598c(AbstractC3632e abstractC3632e) {
        this.f7117a = abstractC3632e;
    }

    @Override // com.bumptech.glide.load.p285q.p291i.AbstractC3921e
    /* renamed from: a */
    public AbstractC3731v<Bitmap> mo14244a(AbstractC3731v<AbstractC1579b> abstractC3731v, C3615j c3615j) {
        try {
            return C3848e.m14419d(abstractC3731v.get().m21403s(0), this.f7117a);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
