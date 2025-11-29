package com.one.tomato.mvp.p080ui.game.view;

import android.widget.LinearLayout;
import com.one.tomato.R$id;
import com.one.tomato.entity.GameTaskItem;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.game.view.GameTaskTabFragment$requestList$1 */
/* compiled from: GameTaskTabFragment.kt */
public final class GameTaskTabFragment$requestList$1 extends ApiDisposableObserver<GameTaskItem> {
    final /* synthetic */ GameTaskTabFragment this$0;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    GameTaskTabFragment$requestList$1(GameTaskTabFragment gameTaskTabFragment) {
        this.this$0 = gameTaskTabFragment;
    }

    public void onResult(GameTaskItem gameTaskItem) {
        this.this$0.hideWaitingDialog();
        LinearLayout linearLayout = (LinearLayout) this.this$0._$_findCachedViewById(R$id.ll_content);
        Intrinsics.checkExpressionValueIsNotNull(linearLayout, "ll_content");
        linearLayout.setVisibility(0);
        LinearLayout linearLayout2 = (LinearLayout) this.this$0._$_findCachedViewById(R$id.ll_empty);
        Intrinsics.checkExpressionValueIsNotNull(linearLayout2, "ll_empty");
        linearLayout2.setVisibility(8);
        this.this$0.initTab(gameTaskItem);
    }

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResultError(ResponseThrowable responseThrowable) {
        this.this$0.hideWaitingDialog();
        LinearLayout linearLayout = (LinearLayout) this.this$0._$_findCachedViewById(R$id.ll_content);
        Intrinsics.checkExpressionValueIsNotNull(linearLayout, "ll_content");
        linearLayout.setVisibility(8);
        LinearLayout linearLayout2 = (LinearLayout) this.this$0._$_findCachedViewById(R$id.ll_empty);
        Intrinsics.checkExpressionValueIsNotNull(linearLayout2, "ll_empty");
        linearLayout2.setVisibility(0);
    }
}
