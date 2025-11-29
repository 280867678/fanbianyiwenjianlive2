package p063c.p104h.p105a.p106a.p113f;

import android.graphics.Bitmap;
import com.bumptech.glide.load.C3524j;
import com.bumptech.glide.load.p275o.AbstractC3640v;
import com.bumptech.glide.load.p275o.p276a0.AbstractC3541e;
import com.bumptech.glide.load.p281q.p282d.C3757e;
import com.bumptech.glide.load.p281q.p287i.AbstractC3830e;
import java.io.IOException;
import p063c.p104h.p105a.p106a.p110c.AbstractC1537b;

/* renamed from: c.h.a.a.f.c */
/* loaded from: classes.dex */
class C1556c implements AbstractC3830e<AbstractC1537b, Bitmap> {

    /* renamed from: a */
    private final AbstractC3541e f7083a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1556c(AbstractC3541e abstractC3541e) {
        this.f7083a = abstractC3541e;
    }

    @Override // com.bumptech.glide.load.p281q.p287i.AbstractC3830e
    /* renamed from: a */
    public AbstractC3640v<Bitmap> mo6934a(AbstractC3640v<AbstractC1537b> abstractC3640v, C3524j c3524j) {
        try {
            return C3757e.m16693d(abstractC3640v.get().mo6912s(0), this.f7083a);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
