package com.seven.movie.community.mvp.presenter;

import com.jess.arms.mvp.IView;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.community.mvp.contract.OneDollarDatingContract$View;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/seven/movie/commonres/widget/dialog/JumpDialog;", "invoke"}, k = 3, mv = {1, 4, 0})
final class OneDollarDatingPresenter$mJumpDialog$2 extends Lambda implements Function0<JumpDialog> {
    final /* synthetic */ OneDollarDatingPresenter this$0;

    OneDollarDatingPresenter$mJumpDialog$2(OneDollarDatingPresenter oneDollarDatingPresenter) {
        this.this$0 = oneDollarDatingPresenter;
        super(0);
    }

    @NotNull
    public final JumpDialog invoke() {
        IView access$getMRootView$p = ((OneDollarDatingContract$View) this.this$0.mRootView);
        Intrinsics.checkNotNullExpressionValue(access$getMRootView$p, "mRootView");
        return new JumpDialog(access$getMRootView$p.getHActivity(), true, false);
    }
}
