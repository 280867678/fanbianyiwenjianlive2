package com.seven.movie.user.mvp.presenter;

import android.content.Intent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.user.mvp.contract.CreatorMostListContract;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u0006\u0010\u0011\u001a\u00020\u000eR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0012"}, m104d2 = {"Lcom/seven/movie/user/mvp/presenter/CreatorMostListPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/user/mvp/contract/CreatorMostListContract$Model;", "Lcom/seven/movie/user/mvp/contract/CreatorMostListContract$View;", "model", "rootView", "(Lcom/seven/movie/user/mvp/contract/CreatorMostListContract$Model;Lcom/seven/movie/user/mvp/contract/CreatorMostListContract$View;)V", "type", "", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "init", "", "dataIntent", "Landroid/content/Intent;", "setStatus", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
@ActivityScope
/* loaded from: classes6.dex */
public final class CreatorMostListPresenter extends HLWBasePresenter<CreatorMostListContract.Model, CreatorMostListContract.View> {
    @NotNull
    private String type = ApiConstant.CREATOR_RANK_TYPE.MAKE_MONEY;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public CreatorMostListPresenter(@NotNull CreatorMostListContract.Model model, @NotNull CreatorMostListContract.View rootView) {
        super(model, rootView);
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public final void setType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.type = str;
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(@Nullable Intent intent) {
        super.init(intent);
        String stringExtra = intent != null ? intent.getStringExtra(RouterHub.UserComponent.ARGS_RANK_TYPE) : null;
        Intrinsics.checkNotNull(stringExtra);
        this.type = stringExtra;
        setStatus();
        ((CreatorMostListContract.View) this.mRootView).initTab();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void setStatus() {
        String str;
        String str2 = this.type;
        switch (str2.hashCode()) {
            case -1538525387:
                if (str2.equals(ApiConstant.CREATOR_RANK_TYPE.POPULARITY)) {
                    str = "人气榜";
                    break;
                }
                str = "";
                break;
            case 2150336:
                if (str2.equals(ApiConstant.CREATOR_RANK_TYPE.FANS)) {
                    str = "粉丝榜";
                    break;
                }
                str = "";
                break;
            case 214856694:
                if (str2.equals(ApiConstant.CREATOR_RANK_TYPE.CONSUMER)) {
                    str = "土豪消费榜";
                    break;
                }
                str = "";
                break;
            case 1996218127:
                if (str2.equals(ApiConstant.CREATOR_RANK_TYPE.MAKE_MONEY)) {
                    str = "最赚钱";
                    break;
                }
                str = "";
                break;
            default:
                str = "";
                break;
        }
        ((CreatorMostListContract.View) this.mRootView).setSbTitle(str);
    }
}
