package com.seven.movie.actress.mvp.p059ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.actress.C3635R;
import com.seven.movie.actress.mvp.contract.MovieListContract;
import com.seven.movie.actress.mvp.presenter.MovieListPresenter;
import com.seven.movie.actress.p058di.component.DaggerMovieListComponent;
import com.seven.movie.common.base.HLWBasePageFragment;

/* renamed from: com.seven.movie.actress.mvp.ui.fragment.MovieListFragment */
/* loaded from: classes8.dex */
public class MovieListFragment extends HLWBasePageFragment<MovieListPresenter> implements MovieListContract.View {
    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    public static MovieListFragment newInstance() {
        MovieListFragment movieListFragment = new MovieListFragment();
        movieListFragment.setArguments(new Bundle());
        return movieListFragment;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerMovieListComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C3635R.C3642layout.fragment_movie_list, viewGroup, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle("更多");
        this.mTitleBarView.chooseWhiteTheme();
    }

    @Override // com.seven.movie.common.base.HLWBasePageFragment, com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
    }

    @Override // com.seven.movie.actress.mvp.contract.MovieListContract.View
    public void setTitle(String str) {
        this.mTitleBarView.updateTitle(str);
    }
}
