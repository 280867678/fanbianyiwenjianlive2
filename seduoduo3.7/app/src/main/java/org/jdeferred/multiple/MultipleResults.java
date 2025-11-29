package org.jdeferred.multiple;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public class MultipleResults implements Iterable<OneResult> {

    /* renamed from: a */
    public final List<OneResult> f44403a;

    /* renamed from: a */
    public void m308a(int i, OneResult oneResult) {
        this.f44403a.set(i, oneResult);
    }

    @Override // java.lang.Iterable
    public Iterator<OneResult> iterator() {
        return this.f44403a.iterator();
    }

    public String toString() {
        return "MultipleResults [results=" + this.f44403a + "]";
    }
}
