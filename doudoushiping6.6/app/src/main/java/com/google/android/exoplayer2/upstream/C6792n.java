package com.google.android.exoplayer2.upstream;

import android.content.Context;
import com.google.android.exoplayer2.upstream.AbstractC6782h;

/* renamed from: com.google.android.exoplayer2.upstream.n */
/* loaded from: classes4.dex */
public final class C6792n implements AbstractC6782h.AbstractC6783a {

    /* renamed from: a */
    private final Context f22405a;

    /* renamed from: b */
    private final AbstractC6805x<? super AbstractC6782h> f22406b;

    /* renamed from: c */
    private final AbstractC6782h.AbstractC6783a f22407c;

    public C6792n(Context context, String str) {
        this(context, str, (AbstractC6805x<? super AbstractC6782h>) null);
    }

    public C6792n(Context context, String str, AbstractC6805x<? super AbstractC6782h> xVar) {
        this(context, xVar, new C6794p(str, xVar));
    }

    public C6792n(Context context, AbstractC6805x<? super AbstractC6782h> xVar, AbstractC6782h.AbstractC6783a aVar) {
        this.f22405a = context.getApplicationContext();
        this.f22406b = xVar;
        this.f22407c = aVar;
    }

    /* renamed from: b */
    public C6791m mo47852a() {
        return new C6791m(this.f22405a, this.f22406b, this.f22407c.mo47852a());
    }
}
