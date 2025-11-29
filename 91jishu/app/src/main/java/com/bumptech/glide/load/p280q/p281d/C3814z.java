package com.bumptech.glide.load.p280q.p281d;

import android.graphics.Bitmap;
import com.bumptech.glide.load.AbstractC3544l;
import com.bumptech.glide.load.C3542j;
import com.bumptech.glide.load.p274o.AbstractC3658v;
import com.bumptech.glide.load.p274o.p275a0.AbstractC3554b;
import com.bumptech.glide.load.p274o.p275a0.AbstractC3559e;
import com.bumptech.glide.load.p280q.p281d.C3796n;
import com.bumptech.glide.p295t.C3947d;
import com.bumptech.glide.p295t.C3954h;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.q.d.z */
/* loaded from: classes.dex */
public class C3814z implements AbstractC3544l<InputStream, Bitmap> {

    /* renamed from: a */
    private final C3796n f14630a;

    /* renamed from: b */
    private final AbstractC3554b f14631b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.q.d.z$a */
    /* loaded from: classes.dex */
    public static class C3815a implements C3796n.AbstractC3798b {

        /* renamed from: a */
        private final C3811x f14632a;

        /* renamed from: b */
        private final C3947d f14633b;

        C3815a(C3811x c3811x, C3947d c3947d) {
            this.f14632a = c3811x;
            this.f14633b = c3947d;
        }

        @Override // com.bumptech.glide.load.p280q.p281d.C3796n.AbstractC3798b
        /* renamed from: a */
        public void mo13424a(AbstractC3559e abstractC3559e, Bitmap bitmap) {
            IOException m12983b = this.f14633b.m12983b();
            if (m12983b != null) {
                if (bitmap != null) {
                    abstractC3559e.mo13458c(bitmap);
                }
                throw m12983b;
            }
        }

        @Override // com.bumptech.glide.load.p280q.p281d.C3796n.AbstractC3798b
        /* renamed from: b */
        public void mo13423b() {
            this.f14632a.m13430d();
        }
    }

    public C3814z(C3796n c3796n, AbstractC3554b abstractC3554b) {
        this.f14630a = c3796n;
        this.f14631b = abstractC3554b;
    }

    @Override // com.bumptech.glide.load.AbstractC3544l
    /* renamed from: c */
    public AbstractC3658v<Bitmap> mo13342b(InputStream inputStream, int i, int i2, C3542j c3542j) {
        C3811x c3811x;
        boolean z;
        if (inputStream instanceof C3811x) {
            c3811x = (C3811x) inputStream;
            z = false;
        } else {
            c3811x = new C3811x(inputStream, this.f14631b);
            z = true;
        }
        C3947d m12982d = C3947d.m12982d(c3811x);
        try {
            return this.f14630a.m13480g(new C3954h(m12982d), i, i2, c3542j, new C3815a(c3811x, m12982d));
        } finally {
            m12982d.m12981l();
            if (z) {
                c3811x.m13429l();
            }
        }
    }

    @Override // com.bumptech.glide.load.AbstractC3544l
    /* renamed from: d */
    public boolean mo13343a(InputStream inputStream, C3542j c3542j) {
        return this.f14630a.m13471p(inputStream);
    }
}
