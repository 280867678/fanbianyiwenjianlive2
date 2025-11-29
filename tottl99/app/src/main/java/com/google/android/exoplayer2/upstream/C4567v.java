package com.google.android.exoplayer2.upstream;

import android.content.Context;
import com.google.android.exoplayer2.upstream.AbstractC4554o;
import com.google.android.exoplayer2.upstream.C4568w;

/* renamed from: com.google.android.exoplayer2.upstream.v */
/* loaded from: classes.dex */
public final class C4567v implements AbstractC4554o.AbstractC4555a {

    /* renamed from: a */
    private final Context f17598a;

    /* renamed from: b */
    private final AbstractC4517l0 f17599b;

    /* renamed from: c */
    private final AbstractC4554o.AbstractC4555a f17600c;

    public C4567v(Context context) {
        this(context, (String) null, (AbstractC4517l0) null);
    }

    public C4567v(Context context, AbstractC4517l0 abstractC4517l0, AbstractC4554o.AbstractC4555a abstractC4555a) {
        this.f17598a = context.getApplicationContext();
        this.f17599b = abstractC4517l0;
        this.f17600c = abstractC4555a;
    }

    public C4567v(Context context, String str, AbstractC4517l0 abstractC4517l0) {
        this(context, abstractC4517l0, new C4568w.C4570b().mo15888b(str));
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o.AbstractC4555a
    /* renamed from: a */
    public C4566u mo33091createDataSource() {
        C4566u c4566u = new C4566u(this.f17598a, this.f17600c.mo33091createDataSource());
        AbstractC4517l0 abstractC4517l0 = this.f17599b;
        if (abstractC4517l0 != null) {
            c4566u.mo8484d(abstractC4517l0);
        }
        return c4566u;
    }
}
