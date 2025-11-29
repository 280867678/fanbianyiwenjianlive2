package com.limit.cache.p338e;

import com.google.android.exoplayer2.upstream.AbstractC4476c0;
import com.google.android.exoplayer2.upstream.AbstractC4517l0;

/* renamed from: com.limit.cache.e.b */
/* loaded from: classes.dex */
public final class C5442b extends AbstractC4476c0.AbstractC4477a {

    /* renamed from: b */
    private final String f20941b;

    /* renamed from: c */
    private final AbstractC4517l0 f20942c;

    /* renamed from: d */
    private final int f20943d;

    /* renamed from: e */
    private final int f20944e;

    /* renamed from: f */
    private final boolean f20945f;

    public C5442b(String str, AbstractC4517l0 abstractC4517l0, int i, int i2, boolean z) {
        this.f20941b = str;
        this.f20942c = abstractC4517l0;
        this.f20943d = i;
        this.f20944e = i2;
        this.f20945f = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.upstream.AbstractC4476c0.AbstractC4477a
    /* renamed from: c */
    public C5438a mo15713a(AbstractC4476c0.C4483g c4483g) {
        C5438a c5438a = new C5438a(this.f20941b, this.f20943d, this.f20944e, this.f20945f, c4483g);
        AbstractC4517l0 abstractC4517l0 = this.f20942c;
        if (abstractC4517l0 != null) {
            c5438a.mo8484d(abstractC4517l0);
        }
        return c5438a;
    }
}
