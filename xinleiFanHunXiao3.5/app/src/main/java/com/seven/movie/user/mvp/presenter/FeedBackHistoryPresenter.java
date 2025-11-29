package com.seven.movie.user.mvp.presenter;

import android.content.Intent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.p047di.scope.ActivityScope;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.user.bean.FeedBackHistoryPageInfo;
import com.seven.movie.commonservice.user.service.UserModelService;
import com.seven.movie.user.C5753R;
import com.seven.movie.user.mvp.adapter.FeedBackHistoryAdapter;
import com.seven.movie.user.mvp.contract.FeedBackHistoryContract;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.Subscriber;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\b\u0010\u0014\u001a\u00020\u0015H\u0002J \u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00172\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0014J\f\u0010\u001a\u001a\u0006\u0012\u0002\b\u00030\u001bH\u0014J\u0012\u0010\u001c\u001a\u00020\u00152\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\b\u0010\u001f\u001a\u00020 H\u0014J\u0010\u0010!\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\"H\u0014J\u0010\u0010#\u001a\u00020\u00152\u0006\u0010$\u001a\u00020%H\u0007R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0011\u0010\u0012¨\u0006&"}, m104d2 = {"Lcom/seven/movie/user/mvp/presenter/FeedBackHistoryPresenter;", "Lcom/seven/movie/common/base/HLWBasePagePresenter;", "Lcom/seven/movie/user/mvp/contract/FeedBackHistoryContract$Model;", "Lcom/seven/movie/user/mvp/contract/FeedBackHistoryContract$View;", "", "Lcom/seven/movie/commonservice/user/bean/FeedBackHistoryPageInfo;", "model", "rootView", "(Lcom/seven/movie/user/mvp/contract/FeedBackHistoryContract$Model;Lcom/seven/movie/user/mvp/contract/FeedBackHistoryContract$View;)V", "feedBackHistoryAdapter", "Lcom/seven/movie/user/mvp/adapter/FeedBackHistoryAdapter;", "getFeedBackHistoryAdapter", "()Lcom/seven/movie/user/mvp/adapter/FeedBackHistoryAdapter;", "feedBackHistoryAdapter$delegate", "Lkotlin/Lazy;", "userModelService", "Lcom/seven/movie/commonservice/user/service/UserModelService;", "getUserModelService", "()Lcom/seven/movie/commonservice/user/service/UserModelService;", "userModelService$delegate", "addFooter", "", "convertPageData", "", "", "l", "exePageRequest", "Lio/reactivex/Observable;", "init", "dataIntent", "Landroid/content/Intent;", "loadPageBefore", "", "providerAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "refreshRedPoint", "workCode", "", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
@ActivityScope
/* loaded from: classes.dex */
public final class FeedBackHistoryPresenter extends HLWBasePagePresenter<FeedBackHistoryContract.Model, FeedBackHistoryContract.View, List<? extends FeedBackHistoryPageInfo>> {
    private final Lazy feedBackHistoryAdapter$delegate;
    private final Lazy userModelService$delegate;

    private final FeedBackHistoryAdapter getFeedBackHistoryAdapter() {
        return (FeedBackHistoryAdapter) this.feedBackHistoryAdapter$delegate.getValue();
    }

    private final UserModelService getUserModelService() {
        return (UserModelService) this.userModelService$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public boolean loadPageBefore() {
        return true;
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public /* bridge */ /* synthetic */ List convertPageData(List<? extends FeedBackHistoryPageInfo> list) {
        return convertPageData2((List<FeedBackHistoryPageInfo>) list);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public FeedBackHistoryPresenter(@NotNull FeedBackHistoryContract.Model model, @NotNull FeedBackHistoryContract.View rootView) {
        super(model, rootView);
        Lazy lazy;
        Lazy lazy2;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        lazy = LazyKt__LazyJVMKt.lazy(FeedBackHistoryPresenter$feedBackHistoryAdapter$2.INSTANCE);
        this.feedBackHistoryAdapter$delegate = lazy;
        lazy2 = LazyKt__LazyJVMKt.lazy(FeedBackHistoryPresenter$userModelService$2.INSTANCE);
        this.userModelService$delegate = lazy2;
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(@Nullable Intent intent) {
        super.init(intent);
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @NotNull
    protected BaseQuickAdapter<?, ?> providerAdapter() {
        return getFeedBackHistoryAdapter();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @NotNull
    protected Observable<?> exePageRequest() {
        Observable<BaseRep<List<FeedBackHistoryPageInfo>>> queryHistoryPage = getUserModelService().queryHistoryPage(this.mPageEngine.getmPage());
        Intrinsics.checkNotNullExpressionValue(queryHistoryPage, "userModelService.queryHi…e(mPageEngine.getmPage())");
        return queryHistoryPage;
    }

    @NotNull
    /* renamed from: convertPageData  reason: avoid collision after fix types in other method */
    protected List<Object> convertPageData2(@Nullable List<FeedBackHistoryPageInfo> list) {
        if (this.requestDataType == 1 && list != null && (!list.isEmpty())) {
            addFooter();
        }
        List<Object> convertPageData = super.convertPageData((FeedBackHistoryPresenter) list);
        Intrinsics.checkNotNullExpressionValue(convertPageData, "super.convertPageData(l)");
        return convertPageData;
    }

    private final void addFooter() {
        V mRootView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
        FrameLayout frameLayout = new FrameLayout(((FeedBackHistoryContract.View) mRootView).getHActivity());
        V mRootView2 = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(mRootView2, "mRootView");
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, (int) DeviceUtils.dpToPixel(((FeedBackHistoryContract.View) mRootView2).getHActivity(), 68.0f)));
        V mRootView3 = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(mRootView3, "mRootView");
        TextView textView = new TextView(((FeedBackHistoryContract.View) mRootView3).getHActivity());
        textView.setText("只能查询近30天的历史反馈");
        textView.setTextSize(12.0f);
        V mRootView4 = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(mRootView4, "mRootView");
        textView.setTextColor(ContextCompat.getColor(((FeedBackHistoryContract.View) mRootView4).getHActivity(), C5753R.C5756color.color_999));
        textView.setGravity(17);
        frameLayout.addView(textView);
        V mRootView5 = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(mRootView5, "mRootView");
        frameLayout.setPadding(0, (int) DeviceUtils.dpToPixel(((FeedBackHistoryContract.View) mRootView5).getHActivity(), 8.0f), 0, 0);
        this.mAdapter.addFooterView(frameLayout);
    }

    @Subscriber(tag = EventBusHub.RED.FEED_BACK)
    public final void refreshRedPoint(@NotNull String workCode) {
        Intrinsics.checkNotNullParameter(workCode, "workCode");
        List<FeedBackHistoryPageInfo> data = getFeedBackHistoryAdapter().getData();
        Intrinsics.checkNotNullExpressionValue(data, "feedBackHistoryAdapter.data");
        int size = data.size();
        for (int i = 0; i < size; i++) {
            String workCode2 = data.get(i).getWorkCode();
            if (workCode2 == null) {
                workCode2 = "";
            }
            if (Intrinsics.areEqual(workCode2, workCode)) {
                data.get(i).setNewMes(data.get(i).isNewMes() + 1);
                getFeedBackHistoryAdapter().notifyItemChanged(i);
                return;
            }
        }
    }
}
