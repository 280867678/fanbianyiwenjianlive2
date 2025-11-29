package tencent.p465o7;

import java.util.Iterator;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.k */
/* loaded from: classes.dex */
public final class C3816k implements Iterator {

    /* renamed from: a */
    public final /* synthetic */ Iterator f15742a;

    public C3816k(Iterator it) {
        this.f15742a = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f15742a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return new C3951t((String) this.f15742a.next());
    }
}
