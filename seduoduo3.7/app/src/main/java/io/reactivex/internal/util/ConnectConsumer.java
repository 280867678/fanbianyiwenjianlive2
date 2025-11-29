package io.reactivex.internal.util;

import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;

/* loaded from: classes2.dex */
public final class ConnectConsumer implements Consumer<Disposable> {

    /* renamed from: a */
    public Disposable f39811a;

    /* renamed from: a */
    public void accept(Disposable disposable) throws Exception {
        this.f39811a = disposable;
    }
}
