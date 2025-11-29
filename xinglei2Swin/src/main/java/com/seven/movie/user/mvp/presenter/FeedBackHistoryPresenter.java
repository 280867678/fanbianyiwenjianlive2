package com.seven.movie.user.mvp.presenter;

import android.content.Intent;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.di.scope.ActivityScope;
import com.jess.arms.mvp.IView;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.commonservice.user.bean.FeedBackHistoryPageInfo;
import com.seven.movie.commonservice.user.service.UserModelService;
import com.seven.movie.user.R;
import com.seven.movie.user.mvp.adapter.FeedBackHistoryAdapter;
import com.seven.movie.user.mvp.contract.FeedBackHistoryContract$Model;
import com.seven.movie.user.mvp.contract.FeedBackHistoryContract$View;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.Subscriber;

@ActivityScope
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\b\u0010\u0014\u001a\u00020\u0015H\u0002J \u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00172\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0014J\f\u0010\u001a\u001a\u0006\u0012\u0002\b\u00030\u001bH\u0014J\u0012\u0010\u001c\u001a\u00020\u00152\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\b\u0010\u001f\u001a\u00020 H\u0014J\u0010\u0010!\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\"H\u0014J\u0010\u0010#\u001a\u00020\u00152\u0006\u0010$\u001a\u00020%H\u0007R\u001b\u0010\t\u001a\u00020\n8BX\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u000f\u001a\u00020\u00108BX\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0011\u0010\u0012¨\u0006&"}, d2 = {"Lcom/seven/movie/user/mvp/presenter/FeedBackHistoryPresenter;", "Lcom/seven/movie/common/base/HLWBasePagePresenter;", "Lcom/seven/movie/user/mvp/contract/FeedBackHistoryContract$Model;", "Lcom/seven/movie/user/mvp/contract/FeedBackHistoryContract$View;", "", "Lcom/seven/movie/commonservice/user/bean/FeedBackHistoryPageInfo;", "model", "rootView", "(Lcom/seven/movie/user/mvp/contract/FeedBackHistoryContract$Model;Lcom/seven/movie/user/mvp/contract/FeedBackHistoryContract$View;)V", "feedBackHistoryAdapter", "Lcom/seven/movie/user/mvp/adapter/FeedBackHistoryAdapter;", "getFeedBackHistoryAdapter", "()Lcom/seven/movie/user/mvp/adapter/FeedBackHistoryAdapter;", "feedBackHistoryAdapter$delegate", "Lkotlin/Lazy;", "userModelService", "Lcom/seven/movie/commonservice/user/service/UserModelService;", "getUserModelService", "()Lcom/seven/movie/commonservice/user/service/UserModelService;", "userModelService$delegate", "addFooter", "", "convertPageData", "", "", "l", "exePageRequest", "Lio/reactivex/Observable;", "init", "dataIntent", "Landroid/content/Intent;", "loadPageBefore", "", "providerAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "refreshRedPoint", "workCode", "", "module_user_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class FeedBackHistoryPresenter extends HLWBasePagePresenter<FeedBackHistoryContract$Model, FeedBackHistoryContract$View, List<? extends FeedBackHistoryPageInfo>> {
    private final Lazy feedBackHistoryAdapter$delegate = LazyKt.lazy(FeedBackHistoryPresenter$feedBackHistoryAdapter$2.INSTANCE);
    private final Lazy userModelService$delegate = LazyKt.lazy(FeedBackHistoryPresenter$userModelService$2.INSTANCE);

    private final FeedBackHistoryAdapter getFeedBackHistoryAdapter() {
        return (FeedBackHistoryAdapter) this.feedBackHistoryAdapter$delegate.getValue();
    }

    private final UserModelService getUserModelService() {
        return (UserModelService) this.userModelService$delegate.getValue();
    }

    protected boolean loadPageBefore() {
        return true;
    }

    @Inject
    public FeedBackHistoryPresenter(@NotNull FeedBackHistoryContract$Model feedBackHistoryContract$Model, @NotNull FeedBackHistoryContract$View feedBackHistoryContract$View) {
        Intrinsics.checkNotNullParameter(feedBackHistoryContract$Model, "model");
        Intrinsics.checkNotNullParameter(feedBackHistoryContract$View, "rootView");
        super(feedBackHistoryContract$Model, feedBackHistoryContract$View);
    }

    public void init(@Nullable Intent intent) {
        super.init(intent);
    }

    @NotNull
    protected BaseQuickAdapter<?, ?> providerAdapter() {
        return getFeedBackHistoryAdapter();
    }

    @NotNull
    protected Observable<?> exePageRequest() {
        Observable<?> queryHistoryPage = getUserModelService().queryHistoryPage(this.mPageEngine.getmPage());
        Intrinsics.checkNotNullExpressionValue(queryHistoryPage, "userModelService.queryHi…e(mPageEngine.getmPage())");
        return queryHistoryPage;
    }

    @NotNull
    protected List<Object> convertPageData(@Nullable List<FeedBackHistoryPageInfo> list) {
        if (!(this.requestDataType != 1 || list == null || (list.isEmpty() ^ 1) == 0)) {
            addFooter();
        }
        list = super.convertPageData(list);
        Intrinsics.checkNotNullExpressionValue(list, "super.convertPageData(l)");
        return list;
    }

    private final void addFooter() {
        IView iView = this.mRootView;
        String str = "mRootView";
        Intrinsics.checkNotNullExpressionValue(iView, str);
        View frameLayout = new FrameLayout(((FeedBackHistoryContract$View) iView).getHActivity());
        IView iView2 = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(iView2, str);
        frameLayout.setLayoutParams(new LayoutParams(-1, (int) DeviceUtils.dpToPixel(((FeedBackHistoryContract$View) iView2).getHActivity(), 68.0f)));
        iView2 = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(iView2, str);
        View textView = new TextView(((FeedBackHistoryContract$View) iView2).getHActivity());
        textView.setText("只能查询近30天的历史反馈");
        textView.setTextSize(12.0f);
        iView2 = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(iView2, str);
        textView.setTextColor(ContextCompat.getColor(((FeedBackHistoryContract$View) iView2).getHActivity(), R.color.color_999));
        textView.setGravity(17);
        frameLayout.addView(textView);
        iView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(iView, str);
        frameLayout.setPadding(0, (int) DeviceUtils.dpToPixel(((FeedBackHistoryContract$View) iView).getHActivity(), 8.0f), 0, 0);
        this.mAdapter.addFooterView(frameLayout);
    }

    @Subscriber(tag = "feed_back")
    public final void refreshRedPoint(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "workCode");
        List data = getFeedBackHistoryAdapter().getData();
        Intrinsics.checkNotNullExpressionValue(data, "feedBackHistoryAdapter.data");
        int size = data.size();
        for (int i = 0; i < size; i++) {
            Object workCode = ((FeedBackHistoryPageInfo) data.get(i)).getWorkCode();
            if (workCode == null) {
                workCode = "";
            }
            if (Intrinsics.areEqual(workCode, str)) {
                ((FeedBackHistoryPageInfo) data.get(i)).setNewMes(((FeedBackHistoryPageInfo) data.get(i)).isNewMes() + 1);
                getFeedBackHistoryAdapter().notifyItemChanged(i);
                return;
            }
        }
    }
}
