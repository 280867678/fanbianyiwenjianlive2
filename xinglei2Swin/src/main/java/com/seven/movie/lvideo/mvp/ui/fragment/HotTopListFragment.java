package com.seven.movie.lvideo.mvp.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.lvideo.R;
import com.seven.movie.lvideo.di.component.DaggerHotTopListComponent;
import com.seven.movie.lvideo.mvp.contract.HotTopListContract$View;
import com.seven.movie.lvideo.mvp.presenter.HotTopListPresenter;

public class HotTopListFragment extends HLWBasePageFragment<HotTopListPresenter> implements HotTopListContract$View {
    public void setData(@Nullable Object obj) {
    }

    public static HotTopListFragment newInstance() {
        Fragment hotTopListFragment = new HotTopListFragment();
        hotTopListFragment.setArguments(new Bundle());
        return hotTopListFragment;
    }

    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerHotTopListComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_hot_top_list, viewGroup, false);
    }

    public void initWidget() {
        super.initWidget();
    }
}
