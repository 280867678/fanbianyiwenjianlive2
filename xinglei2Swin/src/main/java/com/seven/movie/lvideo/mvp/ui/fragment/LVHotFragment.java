package com.seven.movie.lvideo.mvp.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout.LayoutParams;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import butterknife.BindView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.commonres.loading.Gloading;
import com.seven.movie.commonres.loading.LVLoadingAdapter;
import com.seven.movie.commonsdk.RunEnv;
import com.seven.movie.commonsdk.core.EventBusHub.SVIDEO;
import com.seven.movie.commonservice.lvideo.LVideoManager;
import com.seven.movie.lvideo.R;
import com.seven.movie.lvideo.di.component.DaggerLVHotComponent;
import com.seven.movie.lvideo.mvp.contract.LVHotContract$View;
import com.seven.movie.lvideo.mvp.model.api.MultiBrandCtl;
import com.seven.movie.lvideo.mvp.presenter.LVHotPresenter;
import com.seven.movie.lvideo.mvp.ui.adapter.FoundTagAdapter.VideoGridInset;
import org.simple.eventbus.EventBus;

@Route(path = "/little_video/LVHotFragment")
public class LVHotFragment extends HLWBasePageFragment<LVHotPresenter> implements LVHotContract$View {
    private MultiBrandCtl pMultiBrandCtl;
    @BindView(2131428713)
    View viewBottom;
    @BindView(2131428686)
    View viewHotPadding;

    public void setData(@Nullable Object obj) {
    }

    public void showEmptyView() {
    }

    public static LVHotFragment newInstance() {
        Fragment lVHotFragment = new LVHotFragment();
        lVHotFragment.setArguments(new Bundle());
        return lVHotFragment;
    }

    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerLVHotComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_lvhot, viewGroup, false);
    }

    protected void initRecyclerView() {
        LayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 2);
        gridLayoutManager.setSpanSizeLookup(new SpanSizeLookup() {
            public int getSpanSize(int i) {
                return i == 0 ? 2 : 1;
            }
        });
        this.ptrRecyclerView.configRecyclerView(gridLayoutManager);
        this.ptrRecyclerView.addItemDecoration(new VideoGridInset(this.mContext));
    }

    public void initWidget() {
        super.initWidget();
        this.pMultiBrandCtl = (MultiBrandCtl) RunEnv.getInstance().fetchMultiBrandCtl("com.seven.movie.lvideo");
        if (LVideoManager.getInstance().isFullScreenPlay()) {
            this.viewBottom.setVisibility(8);
        } else {
            this.viewBottom.setVisibility(0);
        }
        if (!this.pMultiBrandCtl.hasHotHeader()) {
            LayoutParams layoutParams = (LayoutParams) this.viewHotPadding.getLayoutParams();
            layoutParams.height = ArmsUtils.dip2px(getContext(), 36.0f);
            this.viewHotPadding.setLayoutParams(layoutParams);
        }
    }

    public void doRefresh() {
        this.ptrRecyclerView.setVisibility(0);
        this.ptrRecyclerView.scrollToPosition(0);
        ((LVHotPresenter) this.mPresenter).onRefresh();
    }

    public void showErrorView() {
        super.showErrorView();
        this.ptrRecyclerView.setVisibility(8);
        EventBus.getDefault().post("", SVIDEO.REFRESH_END);
    }

    protected void onLoadRetry() {
        super.onLoadRetry();
        this.ptrRecyclerView.setVisibility(0);
    }

    protected void initLoadingStatusViewIfNeed() {
        if (this.mGloadingHolder == null) {
            this.mGloadingHolder = Gloading.from(new LVLoadingAdapter()).wrap(this.rootView).withRetry(new LVHotFragment$2(this));
        }
    }
}
