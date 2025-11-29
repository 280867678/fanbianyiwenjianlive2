package com.seven.movie.actress.mvp.presenter;

import android.os.Bundle;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.actress.mvp.contract.MovieListContract;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.commondata.entity.rep.SearchAvp;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;

@FragmentScope
/* loaded from: classes8.dex */
public class MovieListPresenter extends HLWBasePagePresenter<MovieListContract.Model, MovieListContract.View, List<SearchAvp>> {
    private String title;

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected Observable exePageRequest() {
        return null;
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected BaseQuickAdapter providerAdapter() {
        return null;
    }

    @Inject
    public MovieListPresenter(MovieListContract.Model model, MovieListContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Bundle bundle) {
        super.init(bundle);
        this.title = bundle.getString("title");
        ((MovieListContract.View) this.mRootView).setTitle(this.title);
    }
}
