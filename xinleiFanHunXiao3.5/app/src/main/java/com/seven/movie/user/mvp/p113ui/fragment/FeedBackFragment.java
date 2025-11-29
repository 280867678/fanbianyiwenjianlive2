package com.seven.movie.user.mvp.p113ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.recyclerview.MyRecyclerView;
import com.seven.movie.commonservice.user.bean.FeedBackMessageInfo;
import com.seven.movie.user.C5753R;
import com.seven.movie.user.mvp.adapter.FeedBackAdapter;
import com.seven.movie.user.mvp.contract.FeedBackContract;
import com.seven.movie.user.mvp.presenter.FeedBackPresenter;
import com.seven.movie.user.p112di.component.DaggerFeedBackComponent;
import com.seven.movie.user.p112di.module.FeedBackModule;
import java.util.List;

/* renamed from: com.seven.movie.user.mvp.ui.fragment.FeedBackFragment */
/* loaded from: classes6.dex */
public class FeedBackFragment extends HLWBaseFragment<FeedBackPresenter> implements FeedBackContract.View, MyRecyclerView.OnRefreshListener {
    private boolean isFirst = true;
    private FeedBackAdapter mFeedBackAdapter;
    private RecyclerView.LayoutManager mLayoutManager;
    @BindView(2131428345)
    MyRecyclerView rvUserFeedback;

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.mvp.IView
    public void hiddenLoading() {
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerFeedBackComponent.builder().appComponent(appComponent).feedBackModule(new FeedBackModule(this)).build().inject(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitleAndRTxt(ArmsUtils.getString(getActivity(), C5753R.string.user_feedback), ArmsUtils.getString(getActivity(), C5753R.string.user_my_feedback));
        this.mTitleBarView.chooseWhiteTheme();
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C5753R.C5760layout.activity_feed_back, viewGroup, false);
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
        ((FeedBackPresenter) this.mPresenter).initService();
        initEmpty();
        initRecyclerView();
    }

    public void firstRequest() {
        if (this.isFirst) {
            this.isFirst = false;
            initRequest(true, true);
        }
    }

    public void initRequest(boolean z, boolean z2) {
        ((FeedBackPresenter) this.mPresenter).getMessageInfo(z, z2);
    }

    public void initRecyclerView() {
        this.mFeedBackAdapter = new FeedBackAdapter(C5753R.C5760layout.item_feedback, getActivity());
        this.mLayoutManager = new LinearLayoutManager(getActivity());
        this.rvUserFeedback.setLayoutManager(this.mLayoutManager);
        this.rvUserFeedback.setAdapter(this.mFeedBackAdapter);
        this.rvUserFeedback.setListener(this);
    }

    public void initEmpty() {
        this.rvUserFeedback.showBtnEmpty(false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void onRightTitleClick() {
        super.onRightTitleClick();
        StartActivityUtils.feedbackDetail();
    }

    @Override // com.seven.movie.user.mvp.contract.FeedBackContract.View
    public void setData(List<FeedBackMessageInfo> list) {
        this.rvUserFeedback.setData(list);
    }

    @Override // com.seven.movie.user.mvp.contract.FeedBackContract.View
    public void setMoreData(List<FeedBackMessageInfo> list) {
        this.rvUserFeedback.setMoreData(list);
    }

    @Override // com.seven.movie.user.mvp.contract.FeedBackContract.View
    public void showError() {
        this.rvUserFeedback.showEmptyView(3);
    }

    @Override // com.seven.movie.user.mvp.contract.FeedBackContract.View
    public void refreshData() {
        initRequest(true, true);
    }

    @Override // com.seven.movie.commonres.recyclerview.MyRecyclerView.OnRefreshListener
    public void onRefreshData() {
        initRequest(false, true);
    }

    @Override // com.seven.movie.commonres.recyclerview.MyRecyclerView.OnRefreshListener
    public void onLoadMoreData() {
        initRequest(false, false);
    }

    @Override // com.seven.movie.commonres.recyclerview.MyRecyclerView.OnRefreshListener
    public void onRefreshNoData() {
        initRequest(true, true);
    }

    @Override // com.seven.movie.commonres.recyclerview.MyRecyclerView.OnRefreshListener
    public void onRefreshErrorData() {
        initRequest(true, true);
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.mvp.IView
    public void showLoadingView() {
        this.rvUserFeedback.showEmptyView(1);
    }
}
