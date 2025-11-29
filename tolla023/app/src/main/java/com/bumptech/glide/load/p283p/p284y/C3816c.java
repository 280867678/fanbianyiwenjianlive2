package com.bumptech.glide.load.p283p.p284y;

import android.content.Context;
import android.net.Uri;
import com.bumptech.glide.load.C3615j;
import com.bumptech.glide.load.data.p278o.C3595b;
import com.bumptech.glide.load.data.p278o.C3596c;
import com.bumptech.glide.load.p283p.AbstractC3780n;
import com.bumptech.glide.load.p283p.AbstractC3782o;
import com.bumptech.glide.load.p283p.C3788r;
import com.bumptech.glide.load.p285q.p286d.C3837c0;
import com.bumptech.glide.p299s.C4014d;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.p.y.c */
/* loaded from: classes.dex */
public class C3816c implements AbstractC3780n<Uri, InputStream> {

    /* renamed from: a */
    private final Context f14680a;

    /* renamed from: com.bumptech.glide.load.p.y.c$a */
    /* loaded from: classes.dex */
    public static class C3817a implements AbstractC3782o<Uri, InputStream> {

        /* renamed from: a */
        private final Context f14681a;

        public C3817a(Context context) {
            this.f14681a = context;
        }

        @Override // com.bumptech.glide.load.p283p.AbstractC3782o
        /* renamed from: b */
        public AbstractC3780n<Uri, InputStream> mo8349b(C3788r c3788r) {
            return new C3816c(this.f14681a);
        }
    }

    public C3816c(Context context) {
        this.f14680a = context.getApplicationContext();
    }

    /* renamed from: e */
    private boolean m14468e(C3615j c3615j) {
        Long l = (Long) c3615j.m14837b(C3837c0.f14724a);
        return l != null && l.longValue() == -1;
    }

    @Override // com.bumptech.glide.load.p283p.AbstractC3780n
    /* renamed from: c */
    public AbstractC3780n.C3781a<InputStream> mo8352b(Uri uri, int i, int i2, C3615j c3615j) {
        if (!C3595b.m14864d(i, i2) || !m14468e(c3615j)) {
            return null;
        }
        return new AbstractC3780n.C3781a<>(new C4014d(uri), C3596c.m14860f(this.f14680a, uri));
    }

    @Override // com.bumptech.glide.load.p283p.AbstractC3780n
    /* renamed from: d */
    public boolean mo8353a(Uri uri) {
        return C3595b.m14865c(uri);
    }
}
