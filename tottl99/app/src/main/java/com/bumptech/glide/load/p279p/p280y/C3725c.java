package com.bumptech.glide.load.p279p.p280y;

import android.content.Context;
import android.net.Uri;
import com.bumptech.glide.load.C3524j;
import com.bumptech.glide.load.data.p274o.C3504b;
import com.bumptech.glide.load.data.p274o.C3505c;
import com.bumptech.glide.load.p279p.AbstractC3689n;
import com.bumptech.glide.load.p279p.AbstractC3691o;
import com.bumptech.glide.load.p279p.C3697r;
import com.bumptech.glide.load.p281q.p282d.C3746c0;
import com.bumptech.glide.p295s.C3923d;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.p.y.c */
/* loaded from: classes.dex */
public class C3725c implements AbstractC3689n<Uri, InputStream> {

    /* renamed from: a */
    private final Context f14501a;

    /* renamed from: com.bumptech.glide.load.p.y.c$a */
    /* loaded from: classes.dex */
    public static class C3726a implements AbstractC3691o<Uri, InputStream> {

        /* renamed from: a */
        private final Context f14502a;

        public C3726a(Context context) {
            this.f14502a = context;
        }

        @Override // com.bumptech.glide.load.p279p.AbstractC3691o
        /* renamed from: b */
        public AbstractC3689n<Uri, InputStream> mo13260b(C3697r c3697r) {
            return new C3725c(this.f14502a);
        }
    }

    public C3725c(Context context) {
        this.f14501a = context.getApplicationContext();
    }

    /* renamed from: e */
    private boolean m16611e(C3524j c3524j) {
        Long l = (Long) c3524j.mo13002b(C3746c0.f14545a);
        return l != null && l.longValue() == -1;
    }

    @Override // com.bumptech.glide.load.p279p.AbstractC3689n
    /* renamed from: c */
    public AbstractC3689n.C3690a<InputStream> mo13256b(Uri uri, int i, int i2, C3524j c3524j) {
        if (!C3504b.m15991d(i, i2) || !m16611e(c3524j)) {
            return null;
        }
        return new AbstractC3689n.C3690a<>(new C3923d(uri), C3505c.m15995f(this.f14501a, uri));
    }

    @Override // com.bumptech.glide.load.p279p.AbstractC3689n
    /* renamed from: d */
    public boolean mo13255a(Uri uri) {
        return C3504b.m15990c(uri);
    }
}
