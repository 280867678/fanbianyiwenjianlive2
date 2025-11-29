package com.bumptech.glide.load.l.g;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.q;
import com.bumptech.glide.load.l.e.b;

/* compiled from: GifDrawableResource.java */
/* loaded from: classes.dex */
public class e extends b<c> implements q {
    public e(c cVar) {
        super(cVar);
    }

    @Override // com.bumptech.glide.load.engine.u
    public int a() {
        return ((c) this.o0).h();
    }

    @Override // com.bumptech.glide.load.engine.u
    @NonNull
    public Class<c> b() {
        return c.class;
    }

    @Override // com.bumptech.glide.load.l.e.b, com.bumptech.glide.load.engine.q
    public void c() {
        ((c) this.o0).d().prepareToDraw();
    }

    @Override // com.bumptech.glide.load.engine.u
    public void recycle() {
        ((c) this.o0).stop();
        ((c) this.o0).j();
    }
}
