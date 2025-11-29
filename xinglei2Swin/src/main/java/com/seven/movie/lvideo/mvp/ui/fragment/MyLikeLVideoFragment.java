package com.seven.movie.lvideo.mvp.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.commonres.loading.Gloading.Holder;
import com.seven.movie.commonres.loading.LoadEntity;
import com.seven.movie.lvideo.R;
import com.seven.movie.lvideo.di.component.DaggerMyLikeLVideoComponent;
import com.seven.movie.lvideo.mvp.contract.MyLikeLVideoContract$View;
import com.seven.movie.lvideo.mvp.presenter.MyLikeLVideoPresenter;
import com.seven.movie.lvideo.mvp.ui.widget.VideoGridInset;

@Route(path = "/little_video/MyLikeLVideoFragment")
public class MyLikeLVideoFragment extends HLWBasePageFragment<MyLikeLVideoPresenter> implements MyLikeLVideoContract$View {
    public void setData(@Nullable Object obj) {
    }

    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerMyLikeLVideoComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle("我的喜欢");
        this.mTitleBarView.chooseWhiteTheme();
    }

    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.activity_my_like_l_video, viewGroup, false);
    }

    public void initWidget() {
        super.initWidget();
    }

    protected void initRecyclerView() {
        this.ptrRecyclerView.configRecyclerView(new GridLayoutManager(getActivity(), 3));
        this.ptrRecyclerView.addItemDecoration(new VideoGridInset((int) DeviceUtils.dpToPixel(getActivity(), 2.0f), getActivity()));
    }

    protected void initLoadingStatusViewIfNeed() {
        super.initLoadingStatusViewIfNeed();
        Holder holder = this.mGloadingHolder;
        if (holder != null) {
            holder.withData(new LoadEntity("暂无内容"));
        }
    }
}
