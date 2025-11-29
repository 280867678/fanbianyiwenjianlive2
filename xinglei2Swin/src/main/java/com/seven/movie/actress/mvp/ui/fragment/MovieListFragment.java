package com.seven.movie.actress.mvp.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.actress.R;
import com.seven.movie.actress.di.component.DaggerMovieListComponent;
import com.seven.movie.actress.mvp.contract.MovieListContract$View;
import com.seven.movie.actress.mvp.presenter.MovieListPresenter;
import com.seven.movie.common.base.HLWBasePageFragment;

public class MovieListFragment extends HLWBasePageFragment<MovieListPresenter> implements MovieListContract$View {
    public void setData(@Nullable Object obj) {
    }

    public static MovieListFragment newInstance() {
        Fragment movieListFragment = new MovieListFragment();
        movieListFragment.setArguments(new Bundle());
        return movieListFragment;
    }

    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerMovieListComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_movie_list, viewGroup, false);
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle("更多");
        this.mTitleBarView.chooseWhiteTheme();
    }

    public void initWidget() {
        super.initWidget();
    }

    public void setTitle(String str) {
        this.mTitleBarView.updateTitle(str);
    }
}
