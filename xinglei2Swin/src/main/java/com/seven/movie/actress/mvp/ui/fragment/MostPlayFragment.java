package com.seven.movie.actress.mvp.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.actress.R;
import com.seven.movie.actress.di.component.DaggerMostPlayComponent;
import com.seven.movie.actress.mvp.contract.MostPlayContract$View;
import com.seven.movie.actress.mvp.presenter.MostPlayPresenter;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.common.hview.PosterRecyclerViewScrollListener;
import com.seven.movie.commonservice.player.PlayerManager;

@Route(path = "/actress/MostPlayFragment")
public class MostPlayFragment extends HLWBasePageFragment<MostPlayPresenter> implements MostPlayContract$View {
    public void setData(@Nullable Object obj) {
    }

    protected boolean useEnterNewPage() {
        return true;
    }

    public static MostPlayFragment newInstance() {
        return new MostPlayFragment();
    }

    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerMostPlayComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_most_play, viewGroup, false);
    }

    protected void initRecyclerView() {
        this.ptrRecyclerView.configRecyclerView(new GridLayoutManager(this.mContext, 2) {
            public boolean canScrollVertically() {
                return true;
            }
        });
        this.ptrRecyclerView.addOnScrollListener(PosterRecyclerViewScrollListener.getInstance());
    }

    public void initWidget() {
        super.initWidget();
    }

    public void onPagePause() {
        super.onPagePause();
    }

    public void onPageResume() {
        super.onPageResume();
    }

    public void onDestroy() {
        super.onDestroy();
        PlayerManager.getInstance().onRelease();
        PosterRecyclerViewScrollListener.getInstance().release();
    }
}
