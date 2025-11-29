package com.airbnb.lottie.model.p055a;

import com.airbnb.lottie.p054e.C2523a;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* renamed from: com.airbnb.lottie.model.a.n */
/* loaded from: classes2.dex */
abstract class AbstractC2573n<V, O> implements AbstractC2572m<V, O> {

    /* renamed from: a */
    final List<C2523a<V>> f4942a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC2573n(V v) {
        this(Collections.singletonList(new C2523a(v)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC2573n(List<C2523a<V>> list) {
        this.f4942a = list;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.f4942a.isEmpty()) {
            sb.append("values=");
            sb.append(Arrays.toString(this.f4942a.toArray()));
        }
        return sb.toString();
    }
}
