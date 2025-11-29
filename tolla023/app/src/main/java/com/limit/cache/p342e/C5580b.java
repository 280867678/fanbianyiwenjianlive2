package com.limit.cache.p342e;

import com.google.android.exoplayer2.upstream.AbstractC4571c0;
import com.google.android.exoplayer2.upstream.AbstractC4612l0;

/* renamed from: com.limit.cache.e.b */
/* loaded from: classes.dex */
public final class C5580b extends AbstractC4571c0.AbstractC4572a {

    /* renamed from: b */
    private final String f23397b;

    /* renamed from: c */
    private final AbstractC4612l0 f23398c;

    /* renamed from: d */
    private final int f23399d;

    /* renamed from: e */
    private final int f23400e;

    /* renamed from: f */
    private final boolean f23401f;

    public C5580b(String str, AbstractC4612l0 abstractC4612l0, int i, int i2, boolean z) {
        this.f23397b = str;
        this.f23398c = abstractC4612l0;
        this.f23399d = i;
        this.f23400e = i2;
        this.f23401f = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.upstream.AbstractC4571c0.AbstractC4572a
    /* renamed from: c */
    public C5576a mo7976a(AbstractC4571c0.C4578g c4578g) {
        C5576a c5576a = new C5576a(this.f23397b, this.f23399d, this.f23400e, this.f23401f, c4578g);
        AbstractC4612l0 abstractC4612l0 = this.f23398c;
        if (abstractC4612l0 != null) {
            c5576a.mo11857d(abstractC4612l0);
        }
        return c5576a;
    }
}
