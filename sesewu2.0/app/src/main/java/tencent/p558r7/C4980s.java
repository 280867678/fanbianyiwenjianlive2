package tencent.p558r7;

import java.util.Iterator;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.s */
/* loaded from: classes.dex */
public final class C4980s implements Iterator {

    /* renamed from: a */
    public final Iterator f19376a;

    /* renamed from: b */
    public final /* synthetic */ C4992t f19377b;

    public C4980s(C4992t tVar) {
        this.f19377b = tVar;
        this.f19376a = tVar.f19427a.keySet().iterator();
    }

    /* renamed from: a */
    public final String next() {
        return (String) this.f19376a.next();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f19376a.hasNext();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Remove not supported");
    }
}
