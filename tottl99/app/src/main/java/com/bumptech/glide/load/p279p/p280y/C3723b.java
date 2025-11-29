package com.bumptech.glide.load.p279p.p280y;

import android.content.Context;
import android.net.Uri;
import com.bumptech.glide.load.C3524j;
import com.bumptech.glide.load.data.p274o.C3504b;
import com.bumptech.glide.load.data.p274o.C3505c;
import com.bumptech.glide.load.p279p.AbstractC3689n;
import com.bumptech.glide.load.p279p.AbstractC3691o;
import com.bumptech.glide.load.p279p.C3697r;
import com.bumptech.glide.p295s.C3923d;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.p.y.b */
/* loaded from: classes.dex */
public class C3723b implements AbstractC3689n<Uri, InputStream> {

    /* renamed from: a */
    private final Context f14499a;

    /* renamed from: com.bumptech.glide.load.p.y.b$a */
    /* loaded from: classes.dex */
    public static class C3724a implements AbstractC3691o<Uri, InputStream> {

        /* renamed from: a */
        private final Context f14500a;

        public C3724a(Context context) {
            this.f14500a = context;
        }

        @Override // com.bumptech.glide.load.p279p.AbstractC3691o
        /* renamed from: b */
        public AbstractC3689n<Uri, InputStream> mo13260b(C3697r c3697r) {
            return new C3723b(this.f14500a);
        }
    }

    public C3723b(Context context) {
        this.f14499a = context.getApplicationContext();
    }

    @Override // com.bumptech.glide.load.p279p.AbstractC3689n
    /* renamed from: c */
    public AbstractC3689n.C3690a<InputStream> mo13256b(Uri uri, int i, int i2, C3524j c3524j) {
        if (C3504b.m15991d(i, i2)) {
            return new AbstractC3689n.C3690a<>(new C3923d(uri), C3505c.m15994d(this.f14499a, uri));
        }
        return null;
    }

    @Override // com.bumptech.glide.load.p279p.AbstractC3689n
    /* renamed from: d */
    public boolean mo13255a(Uri uri) {
        return C3504b.m15988a(uri);
    }
}
