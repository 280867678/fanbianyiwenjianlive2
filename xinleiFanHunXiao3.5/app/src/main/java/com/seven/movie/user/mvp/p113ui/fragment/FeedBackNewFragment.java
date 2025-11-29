package com.seven.movie.user.mvp.p113ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.entity.MyListBean;
import com.seven.movie.commonres.widget.FeedbackOrderView;
import com.seven.movie.commonres.widget.PersonalNewView;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.user.bean.FeedBackHistoryPageInfo;
import com.seven.movie.commonservice.user.bean.QuestionQAp;
import com.seven.movie.user.C5753R;
import com.seven.movie.user.mvp.adapter.QuestionAdapter;
import com.seven.movie.user.mvp.contract.FeedBackNewContract;
import com.seven.movie.user.mvp.presenter.FeedBackNewPresenter;
import com.seven.movie.user.p112di.component.DaggerFeedBackNewComponent;
import com.seven.movie.user.p112di.module.FeedBackNewModule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = RouterHub.USER_FEEDBACK_DETAIL_FRAGMENT)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\b\u0010\u0017\u001a\u00020\u0007H\u0014J\b\u0010\u0018\u001a\u00020\u0007H\u0014J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\u0006\u0010\u001b\u001a\u00020\u001aJ\b\u0010\u001c\u001a\u00020\u001aH\u0014J$\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"2\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J\b\u0010%\u001a\u00020\u001aH\u0016J\u0010\u0010&\u001a\u00020\u001a2\u0006\u0010'\u001a\u00020\u0007H\u0016J\b\u0010(\u001a\u00020\u001aH\u0016J\u0010\u0010)\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020+H\u0016J\u0010\u0010,\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020+H\u0016J\u0010\u0010-\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020+H\u0016J\u0010\u0010.\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020+H\u0016J\u0010\u0010/\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020+H\u0016J\u0010\u00100\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020+H\u0016J\u0010\u00101\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020+H\u0016J\u0010\u00102\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020+H\u0016J\b\u00103\u001a\u00020\u001aH\u0014J\b\u00104\u001a\u00020\u001aH\u0016J\b\u00105\u001a\u00020\u001aH\u0016J\b\u00106\u001a\u00020\u001aH\u0014J\b\u00107\u001a\u000208H\u0014J\u0012\u00109\u001a\u00020\u001a2\b\u0010:\u001a\u0004\u0018\u00010;H\u0016J\u0018\u00109\u001a\u00020\u001a2\u000e\u0010<\u001a\n\u0012\u0004\u0012\u00020>\u0018\u00010=H\u0016J\u0010\u0010?\u001a\u00020\u001a2\u0006\u0010@\u001a\u000208H\u0016J\u0016\u0010A\u001a\u00020\u001a2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020B0=H\u0016J\u0018\u0010C\u001a\u00020\u001a2\u000e\u0010<\u001a\n\u0012\u0004\u0012\u00020D\u0018\u00010=H\u0016J\u0010\u0010E\u001a\u00020\u001a2\u0006\u0010F\u001a\u00020GH\u0016J\b\u0010H\u001a\u00020\u001aH\u0016R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014¨\u0006I"}, m104d2 = {"Lcom/seven/movie/user/mvp/ui/fragment/FeedBackNewFragment;", "Lcom/seven/movie/common/base/HLWBaseFragment;", "Lcom/seven/movie/user/mvp/presenter/FeedBackNewPresenter;", "Lcom/seven/movie/user/mvp/contract/FeedBackNewContract$View;", "Lcom/seven/movie/commonres/widget/PersonalNewView$OnFeedBackListener;", "()V", "isActivity", "", "()Z", "setActivity", "(Z)V", "layoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "getLayoutManager", "()Landroidx/recyclerview/widget/LinearLayoutManager;", "setLayoutManager", "(Landroidx/recyclerview/widget/LinearLayoutManager;)V", "questionAdapter", "Lcom/seven/movie/user/mvp/adapter/QuestionAdapter;", "getQuestionAdapter", "()Lcom/seven/movie/user/mvp/adapter/QuestionAdapter;", "questionAdapter$delegate", "Lkotlin/Lazy;", "asActivity", "hasCreateAnim", "hiddenLoading", "", "initRecyclerView", "initTitleBarView", "initView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "initWidget", "isShowQuestion", "show", "killMyself", "onFeedBackGame", "title", "", "onFeedBackLive", "onFeedBackMovie", "onFeedBackOther", "onFeedBackPromotion", "onFeedBackRecharge", "onFeedBackUpload", "onFeedBackWithDraw", "onLeftTitleClick", "onPageResume", "onResume", "onRightTitleClick", "providerPageId", "", "setData", "data", "", "datas", "", "Lcom/seven/movie/commonres/entity/MyListBean;", "setFeedBackHistoryRedPoint", "num", "setFeedBackOrder", "Lcom/seven/movie/commonservice/user/bean/FeedBackHistoryPageInfo;", "setQuestionData", "Lcom/seven/movie/commonservice/user/bean/QuestionQAp;", "setupFragmentComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showLoadingView", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.user.mvp.ui.fragment.FeedBackNewFragment */
/* loaded from: classes6.dex */
public final class FeedBackNewFragment extends HLWBaseFragment<FeedBackNewPresenter> implements FeedBackNewContract.View, PersonalNewView.OnFeedBackListener {
    private HashMap _$_findViewCache;
    private boolean isActivity = true;
    @Nullable
    private LinearLayoutManager layoutManager;
    private final Lazy questionAdapter$delegate;

    private final QuestionAdapter getQuestionAdapter() {
        return (QuestionAdapter) this.questionAdapter$delegate.getValue();
    }

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment
    protected boolean asActivity() {
        return true;
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment
    protected boolean hasCreateAnim() {
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public int providerPageId() {
        return 21;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    public FeedBackNewFragment() {
        Lazy lazy;
        lazy = LazyKt__LazyJVMKt.lazy(FeedBackNewFragment$questionAdapter$2.INSTANCE);
        this.questionAdapter$delegate = lazy;
    }

    @Nullable
    public final LinearLayoutManager getLayoutManager() {
        return this.layoutManager;
    }

    public final void setLayoutManager(@Nullable LinearLayoutManager linearLayoutManager) {
        this.layoutManager = linearLayoutManager;
    }

    public final boolean isActivity() {
        return this.isActivity;
    }

    public final void setActivity(boolean z) {
        this.isActivity = z;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerFeedBackNewComponent.builder().appComponent(appComponent).feedBackNewModule(new FeedBackNewModule(this)).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    @NotNull
    public View initView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View inflate = inflater.inflate(C5753R.C5760layout.activity_feedbacknew, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflater.inflate(R.layou…acknew, container, false)");
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void initTitleBarView() {
        Bundle arguments = getArguments();
        boolean z = false;
        if (arguments != null) {
            z = arguments.getBoolean(ApiConstant.IS_ACTIVITY, false);
        }
        this.isActivity = z;
        if (this.isActivity) {
            this.mTitleBarView.hasBackAndTitleAndRTxt("联系客服", "历史工单");
        } else {
            this.mTitleBarView.hasTitleAndRTxt("联系客服", "历史工单");
        }
        this.mTitleBarView.chooseWhiteTheme();
        this.mTitleBarView.isLine(true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void onLeftTitleClick() {
        killMyself();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void onRightTitleClick() {
        StartActivityUtils.startFeedBackHistory();
    }

    @Override // com.seven.movie.user.mvp.contract.FeedBackNewContract.View
    public void setFeedBackHistoryRedPoint(int i) {
        this.mTitleBarView.setRightRedPoint(i);
    }

    @Override // com.seven.movie.user.mvp.contract.FeedBackNewContract.View
    public void setFeedBackOrder(@NotNull List<FeedBackHistoryPageInfo> datas) {
        Intrinsics.checkNotNullParameter(datas, "datas");
        if (datas.isEmpty()) {
            FeedbackOrderView fov_order = (FeedbackOrderView) _$_findCachedViewById(C5753R.C5758id.fov_order);
            Intrinsics.checkNotNullExpressionValue(fov_order, "fov_order");
            fov_order.setVisibility(8);
            return;
        }
        FeedbackOrderView fov_order2 = (FeedbackOrderView) _$_findCachedViewById(C5753R.C5758id.fov_order);
        Intrinsics.checkNotNullExpressionValue(fov_order2, "fov_order");
        fov_order2.setVisibility(0);
        ((FeedbackOrderView) _$_findCachedViewById(C5753R.C5758id.fov_order)).setData(datas);
        ((FeedbackOrderView) _$_findCachedViewById(C5753R.C5758id.fov_order)).setOnFeedBackOrderItemOnClick(new FeedbackOrderView.OnFeedBackOrderItemOnClick() { // from class: com.seven.movie.user.mvp.ui.fragment.FeedBackNewFragment$setFeedBackOrder$1
            @Override // com.seven.movie.commonres.widget.FeedbackOrderView.OnFeedBackOrderItemOnClick
            public void startChatOrder(@NotNull String workCode, int i) {
                Intrinsics.checkNotNullParameter(workCode, "workCode");
                StartActivityUtils.startChatOrder(workCode);
                ((FeedbackOrderView) FeedBackNewFragment.this._$_findCachedViewById(C5753R.C5758id.fov_order)).removeRedPointData(i);
            }

            @Override // com.seven.movie.commonres.widget.FeedbackOrderView.OnFeedBackOrderItemOnClick
            public void startHistoryOrder() {
                StartActivityUtils.startFeedBackHistory();
            }
        });
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
        initLoadingView();
        ((PersonalNewView) _$_findCachedViewById(C5753R.C5758id.pnv_feedback)).showTitle(false);
        ((PersonalNewView) _$_findCachedViewById(C5753R.C5758id.pnv_feedback)).showLine(false);
        ((PersonalNewView) _$_findCachedViewById(C5753R.C5758id.pnv_feedback)).setBackgroundResource(C5753R.C5756color.public_white);
        initRecyclerView();
    }

    @Override // com.seven.movie.user.mvp.contract.FeedBackNewContract.View
    public void setData(@Nullable List<? extends MyListBean> list) {
        ((PersonalNewView) _$_findCachedViewById(C5753R.C5758id.pnv_feedback)).setData(list);
        ((PersonalNewView) _$_findCachedViewById(C5753R.C5758id.pnv_feedback)).setOnFeedBackListener(this);
    }

    @Override // com.seven.movie.user.mvp.contract.FeedBackNewContract.View
    public void setQuestionData(@Nullable List<? extends QuestionQAp> list) {
        if ((list != null ? list.size() : 0) >= 1) {
            QuestionQAp questionQAp = list != null ? (QuestionQAp) list.get(0) : null;
            ArrayList arrayList = new ArrayList();
            Intrinsics.checkNotNull(questionQAp);
            arrayList.add(questionQAp);
            getQuestionAdapter().setNewData(arrayList);
        }
    }

    @Override // com.seven.movie.user.mvp.contract.FeedBackNewContract.View
    public void isShowQuestion(boolean z) {
        RecyclerView rv_question = (RecyclerView) _$_findCachedViewById(C5753R.C5758id.rv_question);
        Intrinsics.checkNotNullExpressionValue(rv_question, "rv_question");
        rv_question.setVisibility(z ? 0 : 8);
    }

    public final void initRecyclerView() {
        this.layoutManager = new LinearLayoutManager(getActivity());
        RecyclerView rv_question = (RecyclerView) _$_findCachedViewById(C5753R.C5758id.rv_question);
        Intrinsics.checkNotNullExpressionValue(rv_question, "rv_question");
        rv_question.setLayoutManager(this.layoutManager);
        RecyclerView rv_question2 = (RecyclerView) _$_findCachedViewById(C5753R.C5758id.rv_question);
        Intrinsics.checkNotNullExpressionValue(rv_question2, "rv_question");
        rv_question2.setAdapter(getQuestionAdapter());
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.mvp.IView
    public void killMyself() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // com.seven.movie.commonres.widget.PersonalNewView.OnFeedBackListener
    public void onFeedBackUpload(@NotNull String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        FeedBackNewPresenter feedBackNewPresenter = (FeedBackNewPresenter) this.mPresenter;
        if (feedBackNewPresenter != null) {
            feedBackNewPresenter.showFeedBackDialog(2, title);
        }
    }

    @Override // com.seven.movie.commonres.widget.PersonalNewView.OnFeedBackListener
    public void onFeedBackRecharge(@NotNull String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        FeedBackNewPresenter feedBackNewPresenter = (FeedBackNewPresenter) this.mPresenter;
        if (feedBackNewPresenter != null) {
            feedBackNewPresenter.showFeedBackDialog(4, title);
        }
    }

    @Override // com.seven.movie.commonres.widget.PersonalNewView.OnFeedBackListener
    public void onFeedBackMovie(@NotNull String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        FeedBackNewPresenter feedBackNewPresenter = (FeedBackNewPresenter) this.mPresenter;
        if (feedBackNewPresenter != null) {
            feedBackNewPresenter.showFeedBackDialog(7, title);
        }
    }

    @Override // com.seven.movie.commonres.widget.PersonalNewView.OnFeedBackListener
    public void onFeedBackWithDraw(@NotNull String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        FeedBackNewPresenter feedBackNewPresenter = (FeedBackNewPresenter) this.mPresenter;
        if (feedBackNewPresenter != null) {
            feedBackNewPresenter.showFeedBackDialog(5, title);
        }
    }

    @Override // com.seven.movie.commonres.widget.PersonalNewView.OnFeedBackListener
    public void onFeedBackGame(@NotNull String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        FeedBackNewPresenter feedBackNewPresenter = (FeedBackNewPresenter) this.mPresenter;
        if (feedBackNewPresenter != null) {
            feedBackNewPresenter.showFeedBackDialog(9, title);
        }
    }

    @Override // com.seven.movie.commonres.widget.PersonalNewView.OnFeedBackListener
    public void onFeedBackLive(@NotNull String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        FeedBackNewPresenter feedBackNewPresenter = (FeedBackNewPresenter) this.mPresenter;
        if (feedBackNewPresenter != null) {
            feedBackNewPresenter.showFeedBackDialog(8, title);
        }
    }

    @Override // com.seven.movie.commonres.widget.PersonalNewView.OnFeedBackListener
    public void onFeedBackPromotion(@NotNull String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        FeedBackNewPresenter feedBackNewPresenter = (FeedBackNewPresenter) this.mPresenter;
        if (feedBackNewPresenter != null) {
            feedBackNewPresenter.showFeedBackDialog(3, title);
        }
    }

    @Override // com.seven.movie.commonres.widget.PersonalNewView.OnFeedBackListener
    public void onFeedBackOther(@NotNull String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        FeedBackNewPresenter feedBackNewPresenter = (FeedBackNewPresenter) this.mPresenter;
        if (feedBackNewPresenter != null) {
            feedBackNewPresenter.showFeedBackDialog(10, title);
        }
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.seven.movie.common.base.ImmersionOwner
    public void onPageResume() {
        super.onPageResume();
        FeedBackNewPresenter feedBackNewPresenter = (FeedBackNewPresenter) this.mPresenter;
        if (feedBackNewPresenter != null) {
            feedBackNewPresenter.refreshFeedbackRedPoint();
        }
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.mvp.IView
    public void showLoadingView() {
        this.loadingDialog.showDialog();
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.mvp.IView
    public void hiddenLoading() {
        this.loadingDialog.hiddenDialog();
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        FeedBackNewPresenter feedBackNewPresenter;
        super.onResume();
        FeedBackNewPresenter feedBackNewPresenter2 = (FeedBackNewPresenter) this.mPresenter;
        if (feedBackNewPresenter2 != null && feedBackNewPresenter2.isRefreshFeedbackOrder() && (feedBackNewPresenter = (FeedBackNewPresenter) this.mPresenter) != null) {
            feedBackNewPresenter.queryIndexWork();
        }
    }
}
