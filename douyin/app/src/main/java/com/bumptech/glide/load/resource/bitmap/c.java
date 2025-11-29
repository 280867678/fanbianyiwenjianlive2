package com.bumptech.glide.load.resource.bitmap;

import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.q;
import com.bumptech.glide.load.engine.z.e;
import com.bumptech.glide.load.l.e.b;
import com.bumptech.glide.util.l;

/* compiled from: BitmapDrawableResource.java */
/* loaded from: classes.dex */
public class c extends b<BitmapDrawable> implements q {
    private final e p0;

    public c(BitmapDrawable bitmapDrawable, e eVar) {
        super(bitmapDrawable);
        this.p0 = eVar;
    }

    @Override // com.bumptech.glide.load.engine.u
    public int a() {
        return l.a(((BitmapDrawable) this.o0).getBitmap());
    }

    @Override // com.bumptech.glide.load.engine.u
    @NonNull
    public Class<BitmapDrawable> b() {
        return BitmapDrawable.class;
    }

    @Override // com.bumptech.glide.load.l.e.b, com.bumptech.glide.load.engine.q
    public void c() {
        ((BitmapDrawable) this.o0).getBitmap().prepareToDraw();
    }

    @Override // com.bumptech.glide.load.engine.u
    public void recycle() {
        this.p0.a(((BitmapDrawable) this.o0).getBitmap());
    }
}
