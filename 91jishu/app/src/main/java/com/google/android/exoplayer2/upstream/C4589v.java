package com.google.android.exoplayer2.upstream;

import android.content.Context;
import com.google.android.exoplayer2.upstream.AbstractC4576o;
import com.google.android.exoplayer2.upstream.C4590w;

/* renamed from: com.google.android.exoplayer2.upstream.v */
/* loaded from: classes.dex */
public final class C4589v implements AbstractC4576o.AbstractC4577a {

    /* renamed from: a */
    private final Context f17611a;

    /* renamed from: b */
    private final AbstractC4539l0 f17612b;

    /* renamed from: c */
    private final AbstractC4576o.AbstractC4577a f17613c;

    public C4589v(Context context) {
        this(context, (String) null, (AbstractC4539l0) null);
    }

    public C4589v(Context context, AbstractC4539l0 abstractC4539l0, AbstractC4576o.AbstractC4577a abstractC4577a) {
        this.f17611a = context.getApplicationContext();
        this.f17612b = abstractC4539l0;
        this.f17613c = abstractC4577a;
    }

    public C4589v(Context context, String str, AbstractC4539l0 abstractC4539l0) {
        this(context, abstractC4539l0, new C4590w.C4592b().m10953b(str));
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o.AbstractC4577a
    /* renamed from: a */
    public C4588u mo26626createDataSource() {
        C4588u c4588u = new C4588u(this.f17611a, this.f17613c.mo26626createDataSource());
        AbstractC4539l0 abstractC4539l0 = this.f17612b;
        if (abstractC4539l0 != null) {
            c4588u.mo10947d(abstractC4539l0);
        }
        return c4588u;
    }
}
