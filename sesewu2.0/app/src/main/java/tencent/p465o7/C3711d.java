package tencent.p465o7;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.d */
/* loaded from: classes.dex */
public final class C3711d implements Iterator {

    /* renamed from: a */
    public final /* synthetic */ Iterator f15591a;

    /* renamed from: b */
    public final /* synthetic */ Iterator f15592b;

    public C3711d(Iterator it, Iterator it2) {
        this.f15591a = it;
        this.f15592b = it2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f15591a.hasNext()) {
            return true;
        }
        return this.f15592b.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        if (this.f15591a.hasNext()) {
            return new C3951t(((Integer) this.f15591a.next()).toString());
        }
        if (this.f15592b.hasNext()) {
            return new C3951t((String) this.f15592b.next());
        }
        throw new NoSuchElementException();
    }
}
