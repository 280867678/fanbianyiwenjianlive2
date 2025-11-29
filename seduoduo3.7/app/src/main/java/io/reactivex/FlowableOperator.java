package io.reactivex;

import io.reactivex.annotations.NonNull;
import org.reactivestreams.Subscriber;

/* loaded from: classes2.dex */
public interface FlowableOperator<Downstream, Upstream> {
    @NonNull
    /* renamed from: a */
    Subscriber<? super Upstream> m5726a(@NonNull Subscriber<? super Downstream> subscriber) throws Exception;
}
