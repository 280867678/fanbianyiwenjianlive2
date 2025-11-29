package com.seven.movie.svideo.mvp.p109ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.utils.ArmsUtils;
import com.jess.arms.utils.Preconditions;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.common.hview.PosterRecyclerViewScrollListener;
import com.seven.movie.commonres.loading.Gloading;
import com.seven.movie.commonres.loading.LoadEntity;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.player.PlayerManager;
import com.seven.movie.svideo.C5614R;
import com.seven.movie.svideo.mvp.contract.SVideoSearchResultContract;
import com.seven.movie.svideo.mvp.presenter.SVideoSearchResultNewPresenter;
import com.seven.movie.svideo.p108di.component.DaggerSVideoSearchResultComponent;
import com.seven.movie.svideo.p108di.module.SVideoSearchResultModule;

@Route(path = RouterHub.SVIDEO_SEARCH_RESULT_FRAGMENT)
@Deprecated
/* renamed from: com.seven.movie.svideo.mvp.ui.fragment.SVideoSearchResultFragment */
/* loaded from: classes4.dex */
public class SVideoSearchResultFragment extends HLWBasePageFragment<SVideoSearchResultNewPresenter> implements SVideoSearchResultContract.View {
    public static final String FRAGMENT_INDEX = "fragment_index";

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.mvp.IView
    public void killMyself() {
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment
    protected boolean useEnterNewPage() {
        return false;
    }

    public static SVideoSearchResultFragment newInstance() {
        return new SVideoSearchResultFragment();
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerSVideoSearchResultComponent.builder().appComponent(appComponent).sVideoSearchResultModule(new SVideoSearchResultModule(this)).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C5614R.C5621layout.fragment_svideo_search_result, viewGroup, false);
    }

    @Override // com.seven.movie.common.base.HLWBasePageFragment
    public void initRecyclerView() {
        this.ptrRecyclerView.configRecyclerView(new GridLayoutManager(getContext(), 2));
        this.ptrRecyclerView.addOnScrollListener(PosterRecyclerViewScrollListener.getInstance());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void initLoadingStatusViewIfNeed() {
        super.initLoadingStatusViewIfNeed();
        Gloading.C4088Holder holder = this.mGloadingHolder;
        if (holder != null) {
            holder.withData(new LoadEntity().providerEmptySearchResult());
        }
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.mvp.IView
    public void showMessage(@NonNull String str) {
        Preconditions.checkNotNull(str);
        ArmsUtils.snackbarText(str);
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.seven.movie.common.base.ImmersionOwner
    public void onPagePause() {
        super.onPagePause();
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.seven.movie.common.base.ImmersionOwner
    public void onPageResume() {
        super.onPageResume();
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        PlayerManager.getInstance().onRelease();
        PosterRecyclerViewScrollListener.getInstance().release();
    }
}
