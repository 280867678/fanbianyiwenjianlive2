package com.seven.movie.actress.mvp.presenter;

import android.os.Bundle;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.actress.mvp.contract.MovieListContract$Model;
import com.seven.movie.actress.mvp.contract.MovieListContract$View;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.commondata.entity.rep.SearchAvp;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;

@FragmentScope
public class MovieListPresenter extends HLWBasePagePresenter<MovieListContract$Model, MovieListContract$View, List<SearchAvp>> {
    private String title;

    protected Observable exePageRequest() {
        return null;
    }

    protected BaseQuickAdapter providerAdapter() {
        return null;
    }

    @Inject
    public MovieListPresenter(MovieListContract$Model movieListContract$Model, MovieListContract$View movieListContract$View) {
        super(movieListContract$Model, movieListContract$View);
    }

    public void init(Bundle bundle) {
        super.init(bundle);
        this.title = bundle.getString("title");
        ((MovieListContract$View) this.mRootView).setTitle(this.title);
    }
}
