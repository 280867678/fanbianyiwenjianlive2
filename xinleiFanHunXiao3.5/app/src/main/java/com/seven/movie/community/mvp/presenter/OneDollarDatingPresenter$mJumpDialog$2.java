package com.seven.movie.community.mvp.presenter;

import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.community.mvp.contract.OneDollarDatingContract;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m104d2 = {"<anonymous>", "Lcom/seven/movie/commonres/widget/dialog/JumpDialog;", "invoke"}, m103k = 3, m102mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class OneDollarDatingPresenter$mJumpDialog$2 extends Lambda implements Function0<JumpDialog> {
    final /* synthetic */ OneDollarDatingPresenter this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OneDollarDatingPresenter$mJumpDialog$2(OneDollarDatingPresenter oneDollarDatingPresenter) {
        super(0);
        this.this$0 = oneDollarDatingPresenter;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final JumpDialog invoke() {
        OneDollarDatingContract.View mRootView = OneDollarDatingPresenter.access$getMRootView$p(this.this$0);
        Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
        return new JumpDialog(mRootView.getHActivity(), true, false);
    }
}
