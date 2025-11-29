package com.seven.movie.lvideo.mvp.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.lvideo.R;
import com.seven.movie.lvideo.di.component.DaggerHotTopListComponent;
import com.seven.movie.lvideo.mvp.contract.HotTopListContract;
import com.seven.movie.lvideo.mvp.presenter.HotTopListPresenter;

/* loaded from: classes14.dex */
public class HotTopListFragment extends HLWBasePageFragment<HotTopListPresenter> implements HotTopListContract.View {
    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    public static HotTopListFragment newInstance() {
        HotTopListFragment hotTopListFragment = new HotTopListFragment();
        hotTopListFragment.setArguments(new Bundle());
        return hotTopListFragment;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerHotTopListComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_hot_top_list, viewGroup, false);
    }

    @Override // com.seven.movie.common.base.HLWBasePageFragment, com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
    }
}
