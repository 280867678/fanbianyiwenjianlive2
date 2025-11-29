package io.reactivex.disposables;

import io.reactivex.annotations.NonNull;
import io.reactivex.functions.Action;
import io.reactivex.internal.util.ExceptionHelper;

/* loaded from: classes2.dex */
public final class ActionDisposable extends ReferenceDisposable<Action> {
    public ActionDisposable(Action action) {
        super(action);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo5637a(@NonNull Action action) {
        try {
            action.run();
        } catch (Throwable th) {
            throw ExceptionHelper.m4673b(th);
        }
    }
}
