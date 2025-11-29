package com.seven.movie.lvideo.mvp.p093ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.commonres.loading.Gloading;
import com.seven.movie.commonres.loading.LoadEntity;
import com.seven.movie.lvideo.C4717R;
import com.seven.movie.lvideo.mvp.contract.LongVideoContract;
import com.seven.movie.lvideo.mvp.presenter.LongVideoPresenter;
import com.seven.movie.lvideo.p092di.component.DaggerLongVideoComponent;

/* renamed from: com.seven.movie.lvideo.mvp.ui.fragment.LongVideoFragment */
/* loaded from: classes14.dex */
public class LongVideoFragment extends HLWBasePageFragment<LongVideoPresenter> implements LongVideoContract.View {
    @Override // com.seven.movie.common.base.HLWBaseFragment
    protected boolean providerTabPage() {
        return true;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    public static LongVideoFragment newInstance() {
        LongVideoFragment longVideoFragment = new LongVideoFragment();
        longVideoFragment.setArguments(new Bundle());
        return longVideoFragment;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerLongVideoComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C4717R.C4724layout.fragment_long_video, viewGroup, false);
    }

    @Override // com.seven.movie.common.base.HLWBasePageFragment, com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void initLoadingStatusViewIfNeed() {
        super.initLoadingStatusViewIfNeed();
        Gloading.C4088Holder holder = this.mGloadingHolder;
        if (holder != null) {
            holder.withData(new LoadEntity("您还没有购买视频"));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePageFragment
    public void initRecyclerView() {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.ptrRecyclerView.getLayoutParams();
        if (((LongVideoPresenter) this.mPresenter).isLongVideo()) {
            layoutParams.setMargins(0, (int) DeviceUtils.dpToPixel(getActivity(), 12.0f), 0, 0);
        }
        this.ptrRecyclerView.configRecyclerView(new GridLayoutManager(this.mContext, ((LongVideoPresenter) this.mPresenter).getShowNum()) { // from class: com.seven.movie.lvideo.mvp.ui.fragment.LongVideoFragment.1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return true;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public int providerPageId() {
        return ((LongVideoPresenter) this.mPresenter).isLongVideo() ? 18 : 19;
    }
}
