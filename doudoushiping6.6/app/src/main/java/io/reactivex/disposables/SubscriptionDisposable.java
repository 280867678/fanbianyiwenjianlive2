package io.reactivex.disposables;

import io.reactivex.annotations.AbstractC17758e;
import org.p551b.AbstractC20361d;

/* loaded from: classes3.dex */
final class SubscriptionDisposable extends ReferenceDisposable<AbstractC20361d> {
    private static final long serialVersionUID = -707001650852963139L;

    /* JADX INFO: Access modifiers changed from: package-private */
    public SubscriptionDisposable(AbstractC20361d dVar) {
        super(dVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onDisposed(@AbstractC17758e AbstractC20361d dVar) {
        dVar.cancel();
    }
}
