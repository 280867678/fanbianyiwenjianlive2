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
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.commonres.recyclerview.MyRecyclerView;
import com.seven.movie.commonservice.user.bean.MessageListp;
import com.seven.movie.user.C5749R;
import com.seven.movie.user.mvp.adapter.UserMessageAdapter;
import com.seven.movie.user.mvp.contract.UserMessageContract;
import com.seven.movie.user.mvp.presenter.UserMessagePresenter;
import com.seven.movie.user.p112di.component.DaggerUserMessageComponent;
import java.util.List;

/* renamed from: com.seven.movie.user.mvp.ui.fragment.UserMessageFrament */
/* loaded from: classes6.dex */
public class UserMessageFrament extends HLWBaseFragment<UserMessagePresenter> implements UserMessageContract.View, MyRecyclerView.OnRefreshListener {
    private RecyclerView.LayoutManager mLayoutManager;
    private UserMessageAdapter mUserMessageAdapter;
    @BindView(2131428342)
    MyRecyclerView rvUserMessage;

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.mvp.IView
    public void hiddenLoading() {
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerUserMessageComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle("用户消息");
        this.mTitleBarView.chooseWhiteTheme();
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C5749R.C5756layout.activity_user_message, viewGroup, false);
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
        ((UserMessagePresenter) this.mPresenter).initService();
        initRequest(true, true);
        initRecyerView();
    }

    public void initRequest(boolean z, boolean z2) {
        ((UserMessagePresenter) this.mPresenter).getMessageInfo(z, z2);
    }

    public void initRecyerView() {
        initEmpty();
        this.mUserMessageAdapter = new UserMessageAdapter(C5749R.C5756layout.item_user_message);
        this.mLayoutManager = new LinearLayoutManager(getActivity());
        this.rvUserMessage.setLayoutManager(this.mLayoutManager);
        this.rvUserMessage.setAdapter(this.mUserMessageAdapter);
        this.rvUserMessage.setPageNum(10);
        this.rvUserMessage.setListener(this);
    }

    public void initEmpty() {
        this.rvUserMessage.showBtnEmpty(false);
    }

    @Override // com.seven.movie.user.mvp.contract.UserMessageContract.View
    public void setData(List<MessageListp> list) {
        this.rvUserMessage.setData(list);
    }

    @Override // com.seven.movie.user.mvp.contract.UserMessageContract.View
    public void setMoreData(List<MessageListp> list) {
        this.rvUserMessage.setMoreData(list);
    }

    @Override // com.seven.movie.user.mvp.contract.UserMessageContract.View
    public void showError() {
        this.rvUserMessage.showEmptyView(3);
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
        this.rvUserMessage.showEmptyView(1);
    }
}
