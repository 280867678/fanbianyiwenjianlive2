package io.reactivex.disposables;

import io.reactivex.annotations.AbstractC17758e;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.p468c.AbstractC17767a;

/* loaded from: classes3.dex */
final class ActionDisposable extends ReferenceDisposable<AbstractC17767a> {
    private static final long serialVersionUID = -8219729196779211169L;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ActionDisposable(AbstractC17767a aVar) {
        super(aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onDisposed(@AbstractC17758e AbstractC17767a aVar) {
        try {
            aVar.run();
        } catch (Throwable th) {
            throw ExceptionHelper.m16589a(th);
        }
    }
}
