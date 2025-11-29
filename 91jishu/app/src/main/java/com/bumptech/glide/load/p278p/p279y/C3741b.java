package com.bumptech.glide.load.p278p.p279y;

import android.content.Context;
import android.net.Uri;
import com.bumptech.glide.load.C3542j;
import com.bumptech.glide.load.data.p273o.C3522b;
import com.bumptech.glide.load.data.p273o.C3523c;
import com.bumptech.glide.load.p278p.AbstractC3707n;
import com.bumptech.glide.load.p278p.AbstractC3709o;
import com.bumptech.glide.load.p278p.C3715r;
import com.bumptech.glide.p294s.C3941d;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.p.y.b */
/* loaded from: classes.dex */
public class C3741b implements AbstractC3707n<Uri, InputStream> {

    /* renamed from: a */
    private final Context f14505a;

    /* renamed from: com.bumptech.glide.load.p.y.b$a */
    /* loaded from: classes.dex */
    public static class C3742a implements AbstractC3709o<Uri, InputStream> {

        /* renamed from: a */
        private final Context f14506a;

        public C3742a(Context context) {
            this.f14506a = context;
        }

        @Override // com.bumptech.glide.load.p278p.AbstractC3709o
        /* renamed from: b */
        public AbstractC3707n<Uri, InputStream> mo7540b(C3715r c3715r) {
            return new C3741b(this.f14506a);
        }
    }

    public C3741b(Context context) {
        this.f14505a = context.getApplicationContext();
    }

    @Override // com.bumptech.glide.load.p278p.AbstractC3707n
    /* renamed from: c */
    public AbstractC3707n.C3708a<InputStream> mo7543b(Uri uri, int i, int i2, C3542j c3542j) {
        if (C3522b.m13953d(i, i2)) {
            return new AbstractC3707n.C3708a<>(new C3941d(uri), C3523c.m13950d(this.f14505a, uri));
        }
        return null;
    }

    @Override // com.bumptech.glide.load.p278p.AbstractC3707n
    /* renamed from: d */
    public boolean mo7544a(Uri uri) {
        return C3522b.m13956a(uri);
    }
}
