package com.bumptech.glide.load.p281q.p282d;

import android.graphics.Bitmap;
import com.bumptech.glide.load.AbstractC3526l;
import com.bumptech.glide.load.C3524j;
import com.bumptech.glide.load.p275o.AbstractC3640v;
import com.bumptech.glide.load.p275o.p276a0.AbstractC3536b;
import com.bumptech.glide.load.p275o.p276a0.AbstractC3541e;
import com.bumptech.glide.load.p281q.p282d.C3778n;
import com.bumptech.glide.p296t.C3929d;
import com.bumptech.glide.p296t.C3936h;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.q.d.z */
/* loaded from: classes.dex */
public class C3796z implements AbstractC3526l<InputStream, Bitmap> {

    /* renamed from: a */
    private final C3778n f14624a;

    /* renamed from: b */
    private final AbstractC3536b f14625b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.q.d.z$a */
    /* loaded from: classes.dex */
    public static class C3797a implements C3778n.AbstractC3780b {

        /* renamed from: a */
        private final C3793x f14626a;

        /* renamed from: b */
        private final C3929d f14627b;

        C3797a(C3793x c3793x, C3929d c3929d) {
            this.f14626a = c3793x;
            this.f14627b = c3929d;
        }

        @Override // com.bumptech.glide.load.p281q.p282d.C3778n.AbstractC3780b
        /* renamed from: a */
        public void mo12813a(AbstractC3541e abstractC3541e, Bitmap bitmap) {
            IOException mo13714b = this.f14627b.mo13714b();
            if (mo13714b != null) {
                if (bitmap != null) {
                    abstractC3541e.mo13046c(bitmap);
                }
                throw mo13714b;
            }
        }

        @Override // com.bumptech.glide.load.p281q.p282d.C3778n.AbstractC3780b
        /* renamed from: b */
        public void mo12814b() {
            this.f14626a.mo13405d();
        }
    }

    public C3796z(C3778n c3778n, AbstractC3536b abstractC3536b) {
        this.f14624a = c3778n;
        this.f14625b = abstractC3536b;
    }

    @Override // com.bumptech.glide.load.AbstractC3526l
    /* renamed from: c */
    public AbstractC3640v<Bitmap> mo6925b(InputStream inputStream, int i, int i2, C3524j c3524j) {
        C3793x c3793x;
        boolean z;
        if (inputStream instanceof C3793x) {
            c3793x = (C3793x) inputStream;
            z = false;
        } else {
            c3793x = new C3793x(inputStream, this.f14625b);
            z = true;
        }
        C3929d m17416d = C3929d.m17416d(c3793x);
        try {
            return this.f14624a.mo13387g(new C3936h(m17416d), i, i2, c3524j, new C3797a(c3793x, m17416d));
        } finally {
            m17416d.mo13716l();
            if (z) {
                c3793x.mo13406l();
            }
        }
    }

    @Override // com.bumptech.glide.load.AbstractC3526l
    /* renamed from: d */
    public boolean mo6924a(InputStream inputStream, C3524j c3524j) {
        return this.f14624a.mo13389p(inputStream);
    }
}
