package com.google.android.exoplayer2.upstream;

import android.content.Context;
import com.google.android.exoplayer2.upstream.AbstractC4649o;
import com.google.android.exoplayer2.upstream.C4663w;

/* renamed from: com.google.android.exoplayer2.upstream.v */
/* loaded from: classes.dex */
public final class C4662v implements AbstractC4649o.AbstractC4650a {

    /* renamed from: a */
    private final Context f17784a;

    /* renamed from: b */
    private final AbstractC4612l0 f17785b;

    /* renamed from: c */
    private final AbstractC4649o.AbstractC4650a f17786c;

    public C4662v(Context context) {
        this(context, (String) null, (AbstractC4612l0) null);
    }

    public C4662v(Context context, AbstractC4612l0 abstractC4612l0, AbstractC4649o.AbstractC4650a abstractC4650a) {
        this.f17784a = context.getApplicationContext();
        this.f17785b = abstractC4612l0;
        this.f17786c = abstractC4650a;
    }

    public C4662v(Context context, String str, AbstractC4612l0 abstractC4612l0) {
        this(context, abstractC4612l0, new C4663w.C4665b().m11863b(str));
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o.AbstractC4650a
    /* renamed from: a */
    public C4661u mo27661createDataSource() {
        C4661u c4661u = new C4661u(this.f17784a, this.f17786c.mo27661createDataSource());
        AbstractC4612l0 abstractC4612l0 = this.f17785b;
        if (abstractC4612l0 != null) {
            c4661u.mo11857d(abstractC4612l0);
        }
        return c4661u;
    }
}
