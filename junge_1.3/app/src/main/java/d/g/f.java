package d.g;

import d.l.c;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class f implements c<T> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Iterable f2895a;

    public f(Iterable iterable) {
        this.f2895a = iterable;
    }

    @Override // d.l.c
    public Iterator<T> iterator() {
        return this.f2895a.iterator();
    }
}
