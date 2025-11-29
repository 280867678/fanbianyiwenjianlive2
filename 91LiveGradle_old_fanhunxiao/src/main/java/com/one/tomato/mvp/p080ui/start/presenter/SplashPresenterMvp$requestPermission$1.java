package com.one.tomato.mvp.p080ui.start.presenter;

import com.one.tomato.mvp.p080ui.start.impl.ISplashContact$ISplashView;
import com.one.tomato.mvp.p080ui.start.view.SplashActivity;
import kotlin.TypeCastException;
import p114io.reactivex.functions.Consumer;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.start.presenter.SplashPresenterMvp$requestPermission$1 */
/* compiled from: SplashPresenterMvp.kt */
public final class SplashPresenterMvp$requestPermission$1<T> implements Consumer<Boolean> {
    final /* synthetic */ SplashPresenterMvp this$0;

    SplashPresenterMvp$requestPermission$1(SplashPresenterMvp splashPresenterMvp) {
        this.this$0 = splashPresenterMvp;
    }

    public final void accept(Boolean bool) {
        if (!(bool instanceof Boolean)) {
            return;
        }
        if (bool.booleanValue()) {
            ISplashContact$ISplashView access$getMView$p = SplashPresenterMvp.access$getMView$p(this.this$0);
            if (access$getMView$p != null) {
                access$getMView$p.handlerPermission();
                return;
            }
            return;
        }
        ISplashContact$ISplashView access$getMView$p2 = SplashPresenterMvp.access$getMView$p(this.this$0);
        if (access$getMView$p2 != null) {
            SplashActivity splashActivity = (SplashActivity) access$getMView$p2;
            if (splashActivity != null) {
                splashActivity.showMissingPermissionDialog(null, true);
                return;
            }
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.one.tomato.mvp.ui.start.view.SplashActivity");
    }
}
