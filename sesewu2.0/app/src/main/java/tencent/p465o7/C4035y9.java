package tencent.p465o7;

import java.util.Iterator;

/* compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* renamed from: tencent.o7.y9 */
/* loaded from: classes.dex */
public final class C4035y9 implements Iterator {

    /* renamed from: a */
    public final Iterator f16165a;

    /* renamed from: b */
    public final /* synthetic */ C4049z9 f16166b;

    public C4035y9(C4049z9 z9Var) {
        this.f16166b = z9Var;
        this.f16165a = z9Var.f16180a.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f16165a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return (String) this.f16165a.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
