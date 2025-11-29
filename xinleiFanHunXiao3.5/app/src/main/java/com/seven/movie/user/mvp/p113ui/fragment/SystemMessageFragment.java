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
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.util.StringUtils;
import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.commonres.recyclerview.MyRecyclerView;
import com.seven.movie.commonres.utils.WebViewUtils;
import com.seven.movie.commonservice.user.bean.MessageListp;
import com.seven.movie.user.C5753R;
import com.seven.movie.user.mvp.adapter.SystemMessageAdapter;
import com.seven.movie.user.mvp.contract.SystemMessageContract;
import com.seven.movie.user.mvp.presenter.SystemMessagePresenter;
import com.seven.movie.user.p112di.component.DaggerSystemMessageComponent;
import com.seven.movie.user.p112di.module.SystemMessageModule;
import java.util.List;

/* renamed from: com.seven.movie.user.mvp.ui.fragment.SystemMessageFragment */
/* loaded from: classes6.dex */
public class SystemMessageFragment extends HLWBaseFragment<SystemMessagePresenter> implements SystemMessageContract.View, MyRecyclerView.OnRefreshListener {
    private boolean isFirstRequest = true;
    private RecyclerView.LayoutManager mLayoutManager;
    private SystemMessageAdapter mSystemMessageAdapter;
    @BindView(2131428347)
    MyRecyclerView rvUserMessage;

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.mvp.IView
    public void hiddenLoading() {
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerSystemMessageComponent.builder().appComponent(appComponent).systemMessageModule(new SystemMessageModule(this)).build().inject(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle(ArmsUtils.getString(getActivity(), C5753R.string.user_system_message));
        this.mTitleBarView.chooseWhiteTheme();
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C5753R.C5760layout.activity_system_message, viewGroup, false);
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
        ((SystemMessagePresenter) this.mPresenter).initService();
        initRecyerView();
        initEmpty();
    }

    public void firstRequest() {
        if (this.isFirstRequest) {
            this.isFirstRequest = false;
            initRequest(true, true);
        }
    }

    public void initRequest(boolean z, boolean z2) {
        ((SystemMessagePresenter) this.mPresenter).getMessageInfo(z, z2);
    }

    public void initRecyerView() {
        this.mSystemMessageAdapter = new SystemMessageAdapter(C5753R.C5760layout.item_system_message);
        this.mLayoutManager = new LinearLayoutManager(getActivity());
        this.rvUserMessage.setLayoutManager(this.mLayoutManager);
        this.rvUserMessage.setAdapter(this.mSystemMessageAdapter);
        this.rvUserMessage.setPageNum(10);
        this.rvUserMessage.setListener(this);
        this.mSystemMessageAdapter.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.seven.movie.user.mvp.ui.fragment.-$$Lambda$SystemMessageFragment$pv79zpBjFh5ua1aepUtidOlxlmU
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                SystemMessageFragment.this.lambda$initRecyerView$0$SystemMessageFragment(baseQuickAdapter, view, i);
            }
        });
    }

    public /* synthetic */ void lambda$initRecyerView$0$SystemMessageFragment(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        if (view.getId() == C5753R.C5758id.ll_user_layout) {
            WebViewUtils.startWebViewActivity(getActivity(), StringUtils.emptyString(this.mSystemMessageAdapter.getData().get(i).getNoticeUrl()), "消息地址错误");
        }
    }

    public void initEmpty() {
        this.rvUserMessage.showBtnEmpty(false);
    }

    @Override // com.seven.movie.user.mvp.contract.SystemMessageContract.View
    public void setData(List<MessageListp> list) {
        this.rvUserMessage.setData(list);
    }

    @Override // com.seven.movie.user.mvp.contract.SystemMessageContract.View
    public void setMoreData(List<MessageListp> list) {
        this.rvUserMessage.setMoreData(list);
    }

    @Override // com.seven.movie.user.mvp.contract.SystemMessageContract.View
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
