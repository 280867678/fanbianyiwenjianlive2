package io.reactivex.internal.operators.flowable;

import android.support.p004v7.widget.RecyclerView;
import io1.reactivex.functions.Consumer;
import org1.p534b.AbstractC6273c;

/* loaded from: classes2.dex */
public enum FlowableInternalHelper$RequestMax implements Consumer<AbstractC6273c> {
    INSTANCE;

    public void accept(AbstractC6273c cVar) throws Exception {
        cVar.request(RecyclerView.FOREVER_NS);
    }
}
