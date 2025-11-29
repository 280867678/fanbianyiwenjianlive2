package com.seven.movie.user.mvp.presenter;

import android.content.Intent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.user.bean.Questionp;
import com.seven.movie.user.mvp.contract.QuestionDetailContract;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016¨\u0006\u000b"}, m104d2 = {"Lcom/seven/movie/user/mvp/presenter/QuestionDetailPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/user/mvp/contract/QuestionDetailContract$Model;", "Lcom/seven/movie/user/mvp/contract/QuestionDetailContract$View;", "model", "rootView", "(Lcom/seven/movie/user/mvp/contract/QuestionDetailContract$Model;Lcom/seven/movie/user/mvp/contract/QuestionDetailContract$View;)V", "init", "", "dataIntent", "Landroid/content/Intent;", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
@ActivityScope
/* loaded from: classes6.dex */
public final class QuestionDetailPresenter extends HLWBasePresenter<QuestionDetailContract.Model, QuestionDetailContract.View> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public QuestionDetailPresenter(@NotNull QuestionDetailContract.Model model, @NotNull QuestionDetailContract.View rootView) {
        super(model, rootView);
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(@Nullable Intent intent) {
        super.init(intent);
        String str = null;
        Questionp questionp = intent != null ? (Questionp) intent.getParcelableExtra(ApiConstant.DATA) : null;
        QuestionDetailContract.View view = (QuestionDetailContract.View) this.mRootView;
        String title = questionp != null ? questionp.getTitle() : null;
        if (questionp != null) {
            str = questionp.getAnswer();
        }
        view.setTitleAndText(title, str);
    }
}
