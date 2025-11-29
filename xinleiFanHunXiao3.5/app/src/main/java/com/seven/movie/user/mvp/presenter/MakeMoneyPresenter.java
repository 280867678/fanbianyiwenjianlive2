package com.seven.movie.user.mvp.presenter;

import android.content.Intent;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.user.mvp.adapter.MakeMoneyAdapter;
import com.seven.movie.user.mvp.contract.MakeMoneyContract;
import com.seven.movie.user.mvp.model.entity.rep.MakeMoneyp;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\nH\u0014J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u0012\u0010\u000f\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0010H\u0014¨\u0006\u0011"}, m104d2 = {"Lcom/seven/movie/user/mvp/presenter/MakeMoneyPresenter;", "Lcom/seven/movie/common/base/HLWBasePagePresenter;", "Lcom/seven/movie/user/mvp/contract/MakeMoneyContract$Model;", "Lcom/seven/movie/user/mvp/contract/MakeMoneyContract$View;", "", "Lcom/seven/movie/user/mvp/model/entity/rep/MakeMoneyp;", "model", "rootView", "(Lcom/seven/movie/user/mvp/contract/MakeMoneyContract$Model;Lcom/seven/movie/user/mvp/contract/MakeMoneyContract$View;)V", "exePageRequest", "Lio/reactivex/Observable;", "init", "", "dataIntent", "Landroid/content/Intent;", "providerAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
@ActivityScope
/* loaded from: classes6.dex */
public final class MakeMoneyPresenter extends HLWBasePagePresenter<MakeMoneyContract.Model, MakeMoneyContract.View, List<? extends MakeMoneyp>> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public MakeMoneyPresenter(@NotNull MakeMoneyContract.Model model, @NotNull MakeMoneyContract.View rootView) {
        super(model, rootView);
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(@Nullable Intent intent) {
        super.init(intent);
        this.mPageEngine.newBuilder().setPageSize(20).builder();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @Nullable
    protected BaseQuickAdapter<?, ?> providerAdapter() {
        return new MakeMoneyAdapter();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @Nullable
    protected Observable<?> exePageRequest() {
        BasePageReq<?> basePageReq = this.mPageEngine.getmPage();
        Intrinsics.checkNotNullExpressionValue(basePageReq, "mPageEngine.getmPage()");
        return ((MakeMoneyContract.Model) this.mModel).queryHowMakeMoney(basePageReq);
    }
}
