package io.reactivex.internal.operators.flowable;

import android.support.v7.widget.RecyclerView;
import f.a.a0.e;
import h.b.c;

/* loaded from: classes2.dex */
public enum FlowableInternalHelper$RequestMax implements e<c> {
    INSTANCE;

    public void accept(c cVar) throws Exception {
        cVar.request(RecyclerView.FOREVER_NS);
    }
}
