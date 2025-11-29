package com.seven.movie.user.mvp.presenter;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.jess.arms.p047di.scope.ActivityScope;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.game.service.GameModelService;
import com.seven.movie.commonservice.pay.bean.req.FeedBackOrderInfo;
import com.seven.movie.commonservice.pay.service.PayModelService;
import com.seven.movie.user.C5753R;
import com.seven.movie.user.mvp.adapter.FeedBackOrder2Adapter;
import com.seven.movie.user.mvp.contract.FeedBackOrder2Contract;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.cli.HelpFormatter;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\u0006\u0010\u001f\u001a\u00020 J\u0006\u0010!\u001a\u00020 J \u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0#2\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0014J\u000e\u0010&\u001a\b\u0012\u0002\b\u0003\u0018\u00010'H\u0014J\u0012\u0010(\u001a\u00020 2\b\u0010)\u001a\u0004\u0018\u00010*H\u0016J\u0012\u0010+\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010,H\u0014R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u000e\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0019\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006-"}, m104d2 = {"Lcom/seven/movie/user/mvp/presenter/FeedBackOrder2Presenter;", "Lcom/seven/movie/common/base/HLWBasePagePresenter;", "Lcom/seven/movie/user/mvp/contract/FeedBackOrder2Contract$Model;", "Lcom/seven/movie/user/mvp/contract/FeedBackOrder2Contract$View;", "", "Lcom/seven/movie/commonservice/pay/bean/req/FeedBackOrderInfo;", "model", "rootView", "(Lcom/seven/movie/user/mvp/contract/FeedBackOrder2Contract$Model;Lcom/seven/movie/user/mvp/contract/FeedBackOrder2Contract$View;)V", "feedBackOrder2Adapter", "Lcom/seven/movie/user/mvp/adapter/FeedBackOrder2Adapter;", "getFeedBackOrder2Adapter", "()Lcom/seven/movie/user/mvp/adapter/FeedBackOrder2Adapter;", "feedBackOrder2Adapter$delegate", "Lkotlin/Lazy;", "gameModelService", "Lcom/seven/movie/commonservice/game/service/GameModelService;", "getGameModelService", "()Lcom/seven/movie/commonservice/game/service/GameModelService;", "gameModelService$delegate", "mPayModelService", "Lcom/seven/movie/commonservice/pay/service/PayModelService;", "getMPayModelService", "()Lcom/seven/movie/commonservice/pay/service/PayModelService;", "mPayModelService$delegate", "type", "", "getType", "()I", "setType", "(I)V", "addFooter", "", "addHeader", "convertPageData", "", "", "l", "exePageRequest", "Lio/reactivex/Observable;", "init", "dataIntent", "Landroid/content/Intent;", "providerAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
@ActivityScope
/* loaded from: classes6.dex */
public final class FeedBackOrder2Presenter extends HLWBasePagePresenter<FeedBackOrder2Contract.Model, FeedBackOrder2Contract.View, List<? extends FeedBackOrderInfo>> {
    private final Lazy feedBackOrder2Adapter$delegate;
    private final Lazy gameModelService$delegate;
    private final Lazy mPayModelService$delegate;
    private int type = 40001;

    /* JADX INFO: Access modifiers changed from: private */
    public final FeedBackOrder2Adapter getFeedBackOrder2Adapter() {
        return (FeedBackOrder2Adapter) this.feedBackOrder2Adapter$delegate.getValue();
    }

    private final GameModelService getGameModelService() {
        return (GameModelService) this.gameModelService$delegate.getValue();
    }

    private final PayModelService getMPayModelService() {
        return (PayModelService) this.mPayModelService$delegate.getValue();
    }

    public static final /* synthetic */ FeedBackOrder2Contract.View access$getMRootView$p(FeedBackOrder2Presenter feedBackOrder2Presenter) {
        return (FeedBackOrder2Contract.View) feedBackOrder2Presenter.mRootView;
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public /* bridge */ /* synthetic */ List convertPageData(List<? extends FeedBackOrderInfo> list) {
        return convertPageData2((List<FeedBackOrderInfo>) list);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public FeedBackOrder2Presenter(@NotNull FeedBackOrder2Contract.Model model, @NotNull FeedBackOrder2Contract.View rootView) {
        super(model, rootView);
        Lazy lazy;
        Lazy lazy2;
        Lazy lazy3;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        lazy = LazyKt__LazyJVMKt.lazy(FeedBackOrder2Presenter$mPayModelService$2.INSTANCE);
        this.mPayModelService$delegate = lazy;
        lazy2 = LazyKt__LazyJVMKt.lazy(FeedBackOrder2Presenter$gameModelService$2.INSTANCE);
        this.gameModelService$delegate = lazy2;
        lazy3 = LazyKt__LazyJVMKt.lazy(FeedBackOrder2Presenter$feedBackOrder2Adapter$2.INSTANCE);
        this.feedBackOrder2Adapter$delegate = lazy3;
    }

    public final int getType() {
        return this.type;
    }

    public final void setType(int i) {
        this.type = i;
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(@Nullable Intent intent) {
        int i = 40001;
        if (intent != null) {
            i = intent.getIntExtra("type", 40001);
        }
        this.type = i;
        super.init(intent);
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @Nullable
    protected BaseQuickAdapter<?, ?> providerAdapter() {
        getFeedBackOrder2Adapter().setType(this.type);
        getFeedBackOrder2Adapter().setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.seven.movie.user.mvp.presenter.FeedBackOrder2Presenter$providerAdapter$1
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
                FeedBackOrder2Adapter feedBackOrder2Adapter;
                feedBackOrder2Adapter = FeedBackOrder2Presenter.this.getFeedBackOrder2Adapter();
                FeedBackOrderInfo feedBackOrderInfo = feedBackOrder2Adapter.getData().get(i);
                if (FeedBackOrder2Presenter.this.getType() == 90001 || FeedBackOrder2Presenter.this.getType() == 90002) {
                    EventBus.getDefault().post(feedBackOrderInfo.getName() + HelpFormatter.DEFAULT_OPT_PREFIX + feedBackOrderInfo.getOrderAmount() + "元:" + feedBackOrderInfo.getOrderId(), EventBusHub.FEEDBACK_ORDER_ID);
                } else {
                    EventBus.getDefault().post(feedBackOrderInfo.getOrderId(), EventBusHub.FEEDBACK_ORDER_ID);
                }
                FeedBackOrder2Presenter.access$getMRootView$p(FeedBackOrder2Presenter.this).killMyself();
            }
        });
        return getFeedBackOrder2Adapter();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @Nullable
    protected Observable<?> exePageRequest() {
        int i = this.type;
        int i2 = 1;
        if (i == 40001 || i == 40003) {
            if (this.type != 40001) {
                i2 = 2;
            }
            this.mPageEngine.setParam(Integer.valueOf(i2));
            PayModelService mPayModelService = getMPayModelService();
            BasePageReq<Integer> basePageReq = this.mPageEngine.getmPage();
            if (basePageReq != null) {
                return mPayModelService.feedbackFindOrders(basePageReq);
            }
            throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.commonservice.api.BasePageReq<kotlin.Int>");
        } else if (i != 90001 && i != 90002) {
            return null;
        } else {
            if (this.type != 90001) {
                i2 = 2;
            }
            this.mPageEngine.setParam(Integer.valueOf(i2));
            GameModelService gameModelService = getGameModelService();
            BasePageReq<Integer> basePageReq2 = this.mPageEngine.getmPage();
            if (basePageReq2 != null) {
                return gameModelService.queryExchangeOrderPage(basePageReq2);
            }
            throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.commonservice.api.BasePageReq<kotlin.Int>");
        }
    }

    @NotNull
    /* renamed from: convertPageData  reason: avoid collision after fix types in other method */
    protected List<Object> convertPageData2(@Nullable List<FeedBackOrderInfo> list) {
        if (this.requestDataType == 1 && list != null && (!list.isEmpty())) {
            addHeader();
            addFooter();
        }
        List<Object> convertPageData = super.convertPageData((FeedBackOrder2Presenter) list);
        Intrinsics.checkNotNullExpressionValue(convertPageData, "super.convertPageData(l)");
        return convertPageData;
    }

    public final void addHeader() {
        V mRootView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
        View view = LayoutInflater.from(((FeedBackOrder2Contract.View) mRootView).getHActivity()).inflate(C5753R.C5760layout.header_feedback_order, (ViewGroup) null, false);
        V mRootView2 = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(mRootView2, "mRootView");
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, (int) DeviceUtils.dpToPixel(((FeedBackOrder2Contract.View) mRootView2).getHActivity(), 76.0f));
        Intrinsics.checkNotNullExpressionValue(view, "view");
        view.setLayoutParams(layoutParams);
        this.mAdapter.addHeaderView(view);
    }

    public final void addFooter() {
        V mRootView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
        FrameLayout frameLayout = new FrameLayout(((FeedBackOrder2Contract.View) mRootView).getHActivity());
        V mRootView2 = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(mRootView2, "mRootView");
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, (int) DeviceUtils.dpToPixel(((FeedBackOrder2Contract.View) mRootView2).getHActivity(), 60.0f)));
        V mRootView3 = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(mRootView3, "mRootView");
        TextView textView = new TextView(((FeedBackOrder2Contract.View) mRootView3).getHActivity());
        textView.setText("提供选择最近30天的纪录");
        textView.setTextSize(12.0f);
        V mRootView4 = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(mRootView4, "mRootView");
        textView.setTextColor(ContextCompat.getColor(((FeedBackOrder2Contract.View) mRootView4).getHActivity(), C5753R.C5756color.color_999));
        textView.setGravity(17);
        frameLayout.addView(textView);
        this.mAdapter.addFooterView(frameLayout);
    }
}
