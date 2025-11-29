package com.seven.movie.lvideo.mvp.p093ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import butterknife.BindView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.commonres.loading.Gloading;
import com.seven.movie.commonres.loading.LVLoadingAdapter;
import com.seven.movie.commonsdk.RunEnv;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.lvideo.LVideoManager;
import com.seven.movie.lvideo.C4717R;
import com.seven.movie.lvideo.mvp.contract.LVHotContract;
import com.seven.movie.lvideo.mvp.model.api.MultiBrandCtl;
import com.seven.movie.lvideo.mvp.p093ui.adapter.FoundTagAdapter;
import com.seven.movie.lvideo.mvp.presenter.LVHotPresenter;
import com.seven.movie.lvideo.p092di.component.DaggerLVHotComponent;
import org.simple.eventbus.EventBus;

@Route(path = RouterHub.LVideoComponent.LVIDEO_HOT_FRAGMENT)
/* renamed from: com.seven.movie.lvideo.mvp.ui.fragment.LVHotFragment */
/* loaded from: classes14.dex */
public class LVHotFragment extends HLWBasePageFragment<LVHotPresenter> implements LVHotContract.View {
    private MultiBrandCtl pMultiBrandCtl;
    @BindView(2131428720)
    View viewBottom;
    @BindView(2131428693)
    View viewHotPadding;

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.mvp.IView
    public void showEmptyView() {
    }

    public static LVHotFragment newInstance() {
        LVHotFragment lVHotFragment = new LVHotFragment();
        lVHotFragment.setArguments(new Bundle());
        return lVHotFragment;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerLVHotComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C4717R.C4724layout.fragment_lvhot, viewGroup, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePageFragment
    public void initRecyclerView() {
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 2);
        gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.seven.movie.lvideo.mvp.ui.fragment.LVHotFragment.1
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public int getSpanSize(int i) {
                return i == 0 ? 2 : 1;
            }
        });
        this.ptrRecyclerView.configRecyclerView(gridLayoutManager);
        this.ptrRecyclerView.addItemDecoration(new FoundTagAdapter.VideoGridInset(this.mContext));
    }

    @Override // com.seven.movie.common.base.HLWBasePageFragment, com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
        this.pMultiBrandCtl = (MultiBrandCtl) RunEnv.getInstance().fetchMultiBrandCtl("com.seven.movie.lvideo");
        if (!LVideoManager.getInstance().isFullScreenPlay()) {
            this.viewBottom.setVisibility(0);
        } else {
            this.viewBottom.setVisibility(8);
        }
        if (!this.pMultiBrandCtl.hasHotHeader()) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.viewHotPadding.getLayoutParams();
            layoutParams.height = ArmsUtils.dip2px(getContext(), 36.0f);
            this.viewHotPadding.setLayoutParams(layoutParams);
        }
    }

    public void doRefresh() {
        this.ptrRecyclerView.setVisibility(0);
        this.ptrRecyclerView.scrollToPosition(0);
        ((LVHotPresenter) this.mPresenter).onRefresh();
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.mvp.IView
    public void showErrorView() {
        super.showErrorView();
        this.ptrRecyclerView.setVisibility(8);
        EventBus.getDefault().post("", EventBusHub.SVIDEO.REFRESH_END);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePageFragment, com.seven.movie.common.base.HLWBaseFragment
    public void onLoadRetry() {
        super.onLoadRetry();
        this.ptrRecyclerView.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void initLoadingStatusViewIfNeed() {
        if (this.mGloadingHolder == null) {
            this.mGloadingHolder = Gloading.from(new LVLoadingAdapter()).wrap(this.rootView).withRetry(new Runnable() { // from class: com.seven.movie.lvideo.mvp.ui.fragment.LVHotFragment.2
                @Override // java.lang.Runnable
                public void run() {
                    LVHotFragment.this.onLoadRetry();
                }
            });
        }
    }
}
