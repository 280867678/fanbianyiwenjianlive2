package com.bumptech.glide.load.p281q.p282d;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.load.AbstractC3527m;
import com.bumptech.glide.load.C3524j;
import com.bumptech.glide.load.EnumC3479c;
import com.bumptech.glide.load.p275o.AbstractC3640v;
import com.bumptech.glide.load.p275o.p276a0.AbstractC3541e;
import java.io.File;

/* renamed from: com.bumptech.glide.load.q.d.b */
/* loaded from: classes.dex */
public class C3742b implements AbstractC3527m<BitmapDrawable> {

    /* renamed from: a */
    private final AbstractC3541e f14539a;

    /* renamed from: b */
    private final AbstractC3527m<Bitmap> f14540b;

    public C3742b(AbstractC3541e abstractC3541e, AbstractC3527m<Bitmap> abstractC3527m) {
        this.f14539a = abstractC3541e;
        this.f14540b = abstractC3527m;
    }

    @Override // com.bumptech.glide.load.AbstractC3527m
    /* renamed from: b */
    public EnumC3479c mo12839b(C3524j c3524j) {
        return this.f14540b.mo12839b(c3524j);
    }

    @Override // com.bumptech.glide.load.AbstractC3480d
    /* renamed from: c */
    public boolean mo12838a(AbstractC3640v<BitmapDrawable> abstractC3640v, File file, C3524j c3524j) {
        return this.f14540b.mo12838a(new C3757e(abstractC3640v.get().getBitmap(), this.f14539a), file, c3524j);
    }
}
