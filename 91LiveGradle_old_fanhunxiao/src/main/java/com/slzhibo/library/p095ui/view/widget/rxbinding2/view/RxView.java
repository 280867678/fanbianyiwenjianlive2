package com.slzhibo.library.p095ui.view.widget.rxbinding2.view;

import android.support.annotation.CheckResult;
import android.support.annotation.NonNull;
import android.view.View;
import com.slzhibo.library.p095ui.view.widget.rxbinding2.internal.Preconditions;
import p114io.reactivex.Observable;

/* renamed from: com.slzhibo.library.ui.view.widget.rxbinding2.view.RxView */
public final class RxView {
    @CheckResult
    @NonNull
    public static Observable<Object> clicks(@NonNull View view) {
        Preconditions.checkNotNull(view, "view == null");
        return new ViewClickObservable(view);
    }
}
