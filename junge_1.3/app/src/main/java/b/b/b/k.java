package b.b.b;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class k extends l implements Iterable<l> {

    /* renamed from: b  reason: collision with root package name */
    public final List<l> f2426b = new ArrayList();

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof k) && ((k) obj).f2426b.equals(this.f2426b));
    }

    public int hashCode() {
        return this.f2426b.hashCode();
    }

    @Override // java.lang.Iterable
    public Iterator<l> iterator() {
        return this.f2426b.iterator();
    }
}
