package tencent.p465o7;

import java.util.Iterator;
import java.util.NoSuchElementException;
import tencent.p583s1.outline;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.e */
/* loaded from: classes.dex */
public final class C3726e implements Iterator {

    /* renamed from: a */
    public int f15620a = 0;

    /* renamed from: b */
    public final /* synthetic */ C3741f f15621b;

    public C3726e(C3741f fVar) {
        this.f15621b = fVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f15620a < this.f15621b.m6247p();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        if (this.f15620a < this.f15621b.m6247p()) {
            C3741f fVar = this.f15621b;
            int i = this.f15620a;
            this.f15620a = i + 1;
            return fVar.m6246q(i);
        }
        throw new NoSuchElementException(outline.m3595w("Out of bounds index: ", this.f15620a));
    }
}
