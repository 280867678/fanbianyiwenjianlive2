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
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.commonres.loading.Gloading.Holder;
import com.seven.movie.commonres.loading.LoadEntity;
import com.seven.movie.lvideo.R;
import com.seven.movie.lvideo.di.component.DaggerLongVideoComponent;
import com.seven.movie.lvideo.mvp.contract.LongVideoContract$View;
import com.seven.movie.lvideo.mvp.presenter.LongVideoPresenter;

public class LongVideoFragment extends HLWBasePageFragment<LongVideoPresenter> implements LongVideoContract$View {
    protected boolean providerTabPage() {
        return true;
    }

    public void setData(@Nullable Object obj) {
    }

    public static LongVideoFragment newInstance() {
        Fragment longVideoFragment = new LongVideoFragment();
        longVideoFragment.setArguments(new Bundle());
        return longVideoFragment;
    }

    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerLongVideoComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_long_video, viewGroup, false);
    }

    public void initWidget() {
        super.initWidget();
    }

    protected void initLoadingStatusViewIfNeed() {
        super.initLoadingStatusViewIfNeed();
        Holder holder = this.mGloadingHolder;
        if (holder != null) {
            holder.withData(new LoadEntity("您还没有购买视频"));
        }
    }

    protected void initRecyclerView() {
        LayoutParams layoutParams = (LayoutParams) this.ptrRecyclerView.getLayoutParams();
        if (((LongVideoPresenter) this.mPresenter).isLongVideo()) {
            layoutParams.setMargins(0, (int) DeviceUtils.dpToPixel(getActivity(), 12.0f), 0, 0);
        }
        this.ptrRecyclerView.configRecyclerView(new GridLayoutManager(this.mContext, ((LongVideoPresenter) this.mPresenter).getShowNum()) {
            public boolean canScrollVertically() {
                return true;
            }
        });
    }

    protected int providerPageId() {
        return ((LongVideoPresenter) this.mPresenter).isLongVideo() ? 18 : 19;
    }
}
