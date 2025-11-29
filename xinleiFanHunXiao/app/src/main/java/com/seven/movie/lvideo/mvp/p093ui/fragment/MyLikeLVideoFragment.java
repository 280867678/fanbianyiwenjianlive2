package com.seven.movie.lvideo.mvp.p093ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.commonres.loading.Gloading;
import com.seven.movie.commonres.loading.LoadEntity;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.lvideo.C4721R;
import com.seven.movie.lvideo.mvp.contract.MyLikeLVideoContract;
import com.seven.movie.lvideo.mvp.p093ui.widget.VideoGridInset;
import com.seven.movie.lvideo.mvp.presenter.MyLikeLVideoPresenter;
import com.seven.movie.lvideo.p092di.component.DaggerMyLikeLVideoComponent;

@Route(path = RouterHub.LVideo.MY_LIKE_LVIDEO)
/* renamed from: com.seven.movie.lvideo.mvp.ui.fragment.MyLikeLVideoFragment */
/* loaded from: classes14.dex */
public class MyLikeLVideoFragment extends HLWBasePageFragment<MyLikeLVideoPresenter> implements MyLikeLVideoContract.View {
    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerMyLikeLVideoComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle("我的喜欢");
        this.mTitleBarView.chooseWhiteTheme();
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C4721R.C4728layout.activity_my_like_l_video, viewGroup, false);
    }

    @Override // com.seven.movie.common.base.HLWBasePageFragment, com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePageFragment
    public void initRecyclerView() {
        this.ptrRecyclerView.configRecyclerView(new GridLayoutManager(getActivity(), 3));
        this.ptrRecyclerView.addItemDecoration(new VideoGridInset((int) DeviceUtils.dpToPixel(getActivity(), 2.0f), getActivity()));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void initLoadingStatusViewIfNeed() {
        super.initLoadingStatusViewIfNeed();
        Gloading.C4089Holder holder = this.mGloadingHolder;
        if (holder != null) {
            holder.withData(new LoadEntity("暂无内容"));
        }
    }
}
