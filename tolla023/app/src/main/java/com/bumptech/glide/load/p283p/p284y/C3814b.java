package com.bumptech.glide.load.p283p.p284y;

import android.content.Context;
import android.net.Uri;
import com.bumptech.glide.load.C3615j;
import com.bumptech.glide.load.data.p278o.C3595b;
import com.bumptech.glide.load.data.p278o.C3596c;
import com.bumptech.glide.load.p283p.AbstractC3780n;
import com.bumptech.glide.load.p283p.AbstractC3782o;
import com.bumptech.glide.load.p283p.C3788r;
import com.bumptech.glide.p299s.C4014d;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.p.y.b */
/* loaded from: classes.dex */
public class C3814b implements AbstractC3780n<Uri, InputStream> {

    /* renamed from: a */
    private final Context f14678a;

    /* renamed from: com.bumptech.glide.load.p.y.b$a */
    /* loaded from: classes.dex */
    public static class C3815a implements AbstractC3782o<Uri, InputStream> {

        /* renamed from: a */
        private final Context f14679a;

        public C3815a(Context context) {
            this.f14679a = context;
        }

        @Override // com.bumptech.glide.load.p283p.AbstractC3782o
        /* renamed from: b */
        public AbstractC3780n<Uri, InputStream> mo8349b(C3788r c3788r) {
            return new C3814b(this.f14679a);
        }
    }

    public C3814b(Context context) {
        this.f14678a = context.getApplicationContext();
    }

    @Override // com.bumptech.glide.load.p283p.AbstractC3780n
    /* renamed from: c */
    public AbstractC3780n.C3781a<InputStream> mo8352b(Uri uri, int i, int i2, C3615j c3615j) {
        if (C3595b.m14864d(i, i2)) {
            return new AbstractC3780n.C3781a<>(new C4014d(uri), C3596c.m14861d(this.f14678a, uri));
        }
        return null;
    }

    @Override // com.bumptech.glide.load.p283p.AbstractC3780n
    /* renamed from: d */
    public boolean mo8353a(Uri uri) {
        return C3595b.m14867a(uri);
    }
}
