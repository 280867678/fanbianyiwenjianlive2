package com.bumptech.glide.load.p285q.p286d;

import android.graphics.Bitmap;
import com.bumptech.glide.load.AbstractC3617l;
import com.bumptech.glide.load.C3615j;
import com.bumptech.glide.load.p279o.AbstractC3731v;
import com.bumptech.glide.load.p279o.p280a0.AbstractC3627b;
import com.bumptech.glide.load.p279o.p280a0.AbstractC3632e;
import com.bumptech.glide.load.p285q.p286d.C3869n;
import com.bumptech.glide.p300t.C4020d;
import com.bumptech.glide.p300t.C4027h;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.q.d.z */
/* loaded from: classes.dex */
public class C3887z implements AbstractC3617l<InputStream, Bitmap> {

    /* renamed from: a */
    private final C3869n f14803a;

    /* renamed from: b */
    private final AbstractC3627b f14804b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.q.d.z$a */
    /* loaded from: classes.dex */
    public static class C3888a implements C3869n.AbstractC3871b {

        /* renamed from: a */
        private final C3884x f14805a;

        /* renamed from: b */
        private final C4020d f14806b;

        C3888a(C3884x c3884x, C4020d c4020d) {
            this.f14805a = c3884x;
            this.f14806b = c4020d;
        }

        @Override // com.bumptech.glide.load.p285q.p286d.C3869n.AbstractC3871b
        /* renamed from: a */
        public void mo14335a(AbstractC3632e abstractC3632e, Bitmap bitmap) {
            IOException m13894b = this.f14806b.m13894b();
            if (m13894b != null) {
                if (bitmap != null) {
                    abstractC3632e.mo14369c(bitmap);
                }
                throw m13894b;
            }
        }

        @Override // com.bumptech.glide.load.p285q.p286d.C3869n.AbstractC3871b
        /* renamed from: b */
        public void mo14334b() {
            this.f14805a.m14341d();
        }
    }

    public C3887z(C3869n c3869n, AbstractC3627b abstractC3627b) {
        this.f14803a = c3869n;
        this.f14804b = abstractC3627b;
    }

    @Override // com.bumptech.glide.load.AbstractC3617l
    /* renamed from: c */
    public AbstractC3731v<Bitmap> mo14253b(InputStream inputStream, int i, int i2, C3615j c3615j) {
        C3884x c3884x;
        boolean z;
        if (inputStream instanceof C3884x) {
            c3884x = (C3884x) inputStream;
            z = false;
        } else {
            c3884x = new C3884x(inputStream, this.f14804b);
            z = true;
        }
        C4020d m13893d = C4020d.m13893d(c3884x);
        try {
            return this.f14803a.m14391g(new C4027h(m13893d), i, i2, c3615j, new C3888a(c3884x, m13893d));
        } finally {
            m13893d.m13892n();
            if (z) {
                c3884x.m14340n();
            }
        }
    }

    @Override // com.bumptech.glide.load.AbstractC3617l
    /* renamed from: d */
    public boolean mo14254a(InputStream inputStream, C3615j c3615j) {
        return this.f14803a.m14382p(inputStream);
    }
}
