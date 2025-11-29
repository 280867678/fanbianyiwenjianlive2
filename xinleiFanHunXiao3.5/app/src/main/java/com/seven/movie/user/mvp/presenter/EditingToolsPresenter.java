package com.seven.movie.user.mvp.presenter;

import android.content.Intent;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.user.bean.EditToolsInfo;
import com.seven.movie.commonservice.user.service.UserModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.user.mvp.adapter.EditingToolsAdapter;
import com.seven.movie.user.mvp.contract.EditingToolsContract;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\"\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f2\u0010\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\fH\u0014J\u000e\u0010\u000f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0010H\u0014J\u0012\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u0010\u0010\u0015\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0016H\u0014R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0017"}, m104d2 = {"Lcom/seven/movie/user/mvp/presenter/EditingToolsPresenter;", "Lcom/seven/movie/common/base/HLWBasePagePresenter;", "Lcom/seven/movie/user/mvp/contract/EditingToolsContract$Model;", "Lcom/seven/movie/user/mvp/contract/EditingToolsContract$View;", "", "Lcom/seven/movie/commonservice/user/bean/EditToolsInfo;", "model", "rootView", "(Lcom/seven/movie/user/mvp/contract/EditingToolsContract$Model;Lcom/seven/movie/user/mvp/contract/EditingToolsContract$View;)V", "userModelService", "Lcom/seven/movie/commonservice/user/service/UserModelService;", "convertPageHiddenData", "", "", "l", "exePageRequest", "Lio/reactivex/Observable;", "init", "", "dataIntent", "Landroid/content/Intent;", "providerAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
@ActivityScope
/* loaded from: classes6.dex */
public final class EditingToolsPresenter extends HLWBasePagePresenter<EditingToolsContract.Model, EditingToolsContract.View, List<? extends EditToolsInfo>> {
    private UserModelService userModelService;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public EditingToolsPresenter(@NotNull EditingToolsContract.Model model, @NotNull EditingToolsContract.View rootView) {
        super(model, rootView);
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(@Nullable Intent intent) {
        Object convertServiceForUri = ARouterUtils.convertServiceForUri(RouterHub.USER_MODEL_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri, "ARouterUtils.convertServ…erHub.USER_MODEL_SERVICE)");
        this.userModelService = (UserModelService) convertServiceForUri;
        super.init(intent);
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @NotNull
    protected BaseQuickAdapter<?, ?> providerAdapter() {
        return new EditingToolsAdapter();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @Nullable
    protected Observable<?> exePageRequest() {
        UserModelService userModelService = this.userModelService;
        if (userModelService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("userModelService");
        }
        return userModelService.queryEditToolsList(this.mPageEngine.getmPage());
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @NotNull
    protected List<Object> convertPageHiddenData(@Nullable List<Object> list) {
        if (list == null || list.isEmpty()) {
            List<Object> convertPageHiddenData = super.convertPageHiddenData(list);
            Intrinsics.checkNotNullExpressionValue(convertPageHiddenData, "super.convertPageHiddenData(l)");
            return convertPageHiddenData;
        }
        Intrinsics.checkNotNull(list);
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Object obj = list.get(i);
            if (obj != null) {
                if (((EditToolsInfo) obj).getState() == 2) {
                    list.remove(i);
                }
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.commonservice.user.bean.EditToolsInfo");
            }
        }
        return list;
    }
}
