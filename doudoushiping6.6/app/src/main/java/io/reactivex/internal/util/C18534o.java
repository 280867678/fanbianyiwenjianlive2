package io.reactivex.internal.util;

import io.reactivex.p468c.AbstractC17774h;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* renamed from: io.reactivex.internal.util.o */
/* loaded from: classes.dex */
public final class C18534o<T> implements AbstractC17774h<List<T>, List<T>> {

    /* renamed from: a */
    final Comparator<? super T> f59011a;

    public C18534o(Comparator<? super T> comparator) {
        this.f59011a = comparator;
    }

    /* renamed from: a */
    public List<T> apply(List<T> list) throws Exception {
        Collections.sort(list, this.f59011a);
        return list;
    }
}
