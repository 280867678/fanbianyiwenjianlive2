package com.bumptech.glide.load.p278p.p279y;

import android.content.Context;
import android.net.Uri;
import com.bumptech.glide.load.C3542j;
import com.bumptech.glide.load.data.p273o.C3522b;
import com.bumptech.glide.load.data.p273o.C3523c;
import com.bumptech.glide.load.p278p.AbstractC3707n;
import com.bumptech.glide.load.p278p.AbstractC3709o;
import com.bumptech.glide.load.p278p.C3715r;
import com.bumptech.glide.load.p280q.p281d.C3764c0;
import com.bumptech.glide.p294s.C3941d;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.p.y.c */
/* loaded from: classes.dex */
public class C3743c implements AbstractC3707n<Uri, InputStream> {

    /* renamed from: a */
    private final Context f14507a;

    /* renamed from: com.bumptech.glide.load.p.y.c$a */
    /* loaded from: classes.dex */
    public static class C3744a implements AbstractC3709o<Uri, InputStream> {

        /* renamed from: a */
        private final Context f14508a;

        public C3744a(Context context) {
            this.f14508a = context;
        }

        @Override // com.bumptech.glide.load.p278p.AbstractC3709o
        /* renamed from: b */
        public AbstractC3707n<Uri, InputStream> mo7540b(C3715r c3715r) {
            return new C3743c(this.f14508a);
        }
    }

    public C3743c(Context context) {
        this.f14507a = context.getApplicationContext();
    }

    /* renamed from: e */
    private boolean m13557e(C3542j c3542j) {
        Long l = (Long) c3542j.m13926b(C3764c0.f14551a);
        return l != null && l.longValue() == -1;
    }

    @Override // com.bumptech.glide.load.p278p.AbstractC3707n
    /* renamed from: c */
    public AbstractC3707n.C3708a<InputStream> mo7543b(Uri uri, int i, int i2, C3542j c3542j) {
        if (!C3522b.m13953d(i, i2) || !m13557e(c3542j)) {
            return null;
        }
        return new AbstractC3707n.C3708a<>(new C3941d(uri), C3523c.m13949f(this.f14507a, uri));
    }

    @Override // com.bumptech.glide.load.p278p.AbstractC3707n
    /* renamed from: d */
    public boolean mo7544a(Uri uri) {
        return C3522b.m13954c(uri);
    }
}
