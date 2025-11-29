package com.seven.movie.user.mvp.presenter;

import android.content.Intent;
import android.text.TextUtils;
import com.common.use.util.KeyboardUtils;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.pay.bean.rep.Promotionp;
import com.seven.movie.commonservice.user.service.UserModelService;
import com.seven.movie.user.mvp.contract.MySearchPromotionContract;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@FragmentScope
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016J\u0010\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0016H\u0002R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n¨\u0006\u0019"}, m104d2 = {"Lcom/seven/movie/user/mvp/presenter/MySearchPromotionPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/user/mvp/contract/MySearchPromotionContract$Model;", "Lcom/seven/movie/user/mvp/contract/MySearchPromotionContract$View;", "model", "rootView", "(Lcom/seven/movie/user/mvp/contract/MySearchPromotionContract$Model;Lcom/seven/movie/user/mvp/contract/MySearchPromotionContract$View;)V", "userModelService", "Lcom/seven/movie/commonservice/user/service/UserModelService;", "getUserModelService", "()Lcom/seven/movie/commonservice/user/service/UserModelService;", "userModelService$delegate", "Lkotlin/Lazy;", "init", "", "dataIntent", "Landroid/content/Intent;", "isActionSearch", "", "actionId", "", "searchText", "", "queryUserVipInviteLogForCode", "code", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class MySearchPromotionPresenter extends HLWBasePresenter<MySearchPromotionContract.Model, MySearchPromotionContract.View> {
    private final Lazy userModelService$delegate;

    private final UserModelService getUserModelService() {
        return (UserModelService) this.userModelService$delegate.getValue();
    }

    public static final /* synthetic */ MySearchPromotionContract.View access$getMRootView$p(MySearchPromotionPresenter mySearchPromotionPresenter) {
        return (MySearchPromotionContract.View) mySearchPromotionPresenter.mRootView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public MySearchPromotionPresenter(@NotNull MySearchPromotionContract.Model model, @NotNull MySearchPromotionContract.View rootView) {
        super(model, rootView);
        Lazy lazy;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        lazy = LazyKt__LazyJVMKt.lazy(MySearchPromotionPresenter$userModelService$2.INSTANCE);
        this.userModelService$delegate = lazy;
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(@Nullable Intent intent) {
        super.init(intent);
    }

    public final boolean isActionSearch(int i, @NotNull String searchText) {
        Intrinsics.checkNotNullParameter(searchText, "searchText");
        if (i != 3) {
            return false;
        }
        if (!TextUtils.isEmpty(searchText)) {
            V mRootView = this.mRootView;
            Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
            KeyboardUtils.hideSoftInput(((MySearchPromotionContract.View) mRootView).getHActivity());
            queryUserVipInviteLogForCode(searchText);
        }
        return true;
    }

    private final void queryUserVipInviteLogForCode(String str) {
        getUserModelService().queryUserVipInviteLogForCode(composeHasLoading(this.mRootView), new NetModelCallback<Promotionp>() { // from class: com.seven.movie.user.mvp.presenter.MySearchPromotionPresenter$queryUserVipInviteLogForCode$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@Nullable String str2) {
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str2, String str3) {
                NetModelCallback.CC.$default$onFail(this, str2, str3);
            }

            public void onSuccess(@Nullable Promotionp promotionp) {
                if (promotionp == null) {
                    return;
                }
                if (!TextUtils.isEmpty(promotionp.getInvitationCode())) {
                    MySearchPromotionPresenter.access$getMRootView$p(MySearchPromotionPresenter.this).showData(promotionp);
                } else {
                    MySearchPromotionPresenter.access$getMRootView$p(MySearchPromotionPresenter.this).showEmpty();
                }
            }
        }, str);
    }
}
