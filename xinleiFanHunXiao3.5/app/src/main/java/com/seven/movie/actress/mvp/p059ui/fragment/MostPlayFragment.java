package com.seven.movie.actress.mvp.p059ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.actress.C3623R;
import com.seven.movie.actress.mvp.contract.MostPlayContract;
import com.seven.movie.actress.mvp.presenter.MostPlayPresenter;
import com.seven.movie.actress.p058di.component.DaggerMostPlayComponent;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.common.hview.PosterRecyclerViewScrollListener;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.player.PlayerManager;

@Route(path = RouterHub.ACTRESS_MOST_PLAY)
/* renamed from: com.seven.movie.actress.mvp.ui.fragment.MostPlayFragment */
/* loaded from: classes8.dex */
public class MostPlayFragment extends HLWBasePageFragment<MostPlayPresenter> implements MostPlayContract.View {
    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment
    protected boolean useEnterNewPage() {
        return true;
    }

    public static MostPlayFragment newInstance() {
        return new MostPlayFragment();
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerMostPlayComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C3623R.C3630layout.fragment_most_play, viewGroup, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePageFragment
    public void initRecyclerView() {
        this.ptrRecyclerView.configRecyclerView(new GridLayoutManager(this.mContext, 2) { // from class: com.seven.movie.actress.mvp.ui.fragment.MostPlayFragment.1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return true;
            }
        });
        this.ptrRecyclerView.addOnScrollListener(PosterRecyclerViewScrollListener.getInstance());
    }

    @Override // com.seven.movie.common.base.HLWBasePageFragment, com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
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
