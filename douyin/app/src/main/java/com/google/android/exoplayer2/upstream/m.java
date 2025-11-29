package com.google.android.exoplayer2.upstream;

import android.content.Context;
import com.google.android.exoplayer2.upstream.h;

/* compiled from: DefaultDataSourceFactory.java */
/* loaded from: classes.dex */
public final class m implements h.a {

    /* renamed from: a  reason: collision with root package name */
    private final Context f5584a;

    /* renamed from: b  reason: collision with root package name */
    private final w<? super h> f5585b;

    /* renamed from: c  reason: collision with root package name */
    private final h.a f5586c;

    public m(Context context, String str) {
        this(context, str, (w<? super h>) null);
    }

    public m(Context context, String str, w<? super h> wVar) {
        this(context, wVar, new o(str, wVar));
    }

    @Override // com.google.android.exoplayer2.upstream.h.a
    public l b() {
        return new l(this.f5584a, this.f5585b, this.f5586c.b());
    }

    public m(Context context, w<? super h> wVar, h.a aVar) {
        this.f5584a = context.getApplicationContext();
        this.f5585b = wVar;
        this.f5586c = aVar;
    }
}
