package d.l;

import d.j.b.k.a;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class d implements Iterable<T>, a {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ c f2923b;

    public d(c cVar) {
        this.f2923b = cVar;
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        return this.f2923b.iterator();
    }
}
