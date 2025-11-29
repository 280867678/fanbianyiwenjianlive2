package p481f.p482a;

import p481f.p482a.p484b0.p486b.ObjectHelper;
import p481f.p482a.p484b0.p489e.p492c.MaybeTakeUntilMaybe;
import p481f.p482a.p500e0.RxJavaPlugins;

/* renamed from: f.a.i */
/* loaded from: classes2.dex */
public abstract class Maybe<T> implements MaybeSource<T> {
    /* renamed from: a */
    public final <U> Maybe<T> m535a(MaybeSource<U> kVar) {
        ObjectHelper.m694a(kVar, "other is null");
        return RxJavaPlugins.m596a(new MaybeTakeUntilMaybe(this, kVar));
    }
}
