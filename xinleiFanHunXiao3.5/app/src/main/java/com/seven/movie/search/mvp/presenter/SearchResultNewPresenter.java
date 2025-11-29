package com.seven.movie.search.mvp.presenter;

import android.os.Bundle;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonsdk.RunEnv;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.search.mvp.contract.SearchResultNewContract;
import com.seven.movie.search.mvp.model.api.MultiBrandCtl;
import java.util.List;
import javax.inject.Inject;

@FragmentScope
/* loaded from: classes3.dex */
public class SearchResultNewPresenter extends HLWBasePresenter<SearchResultNewContract.Model, SearchResultNewContract.View> {
    private boolean isActivity;
    private MultiBrandCtl pMultiBrandCtl;
    private String result;
    private int searchType = 0;
    private int type;

    @Inject
    public SearchResultNewPresenter(SearchResultNewContract.Model model, SearchResultNewContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Bundle bundle) {
        super.init(bundle);
        this.pMultiBrandCtl = (MultiBrandCtl) RunEnv.getInstance().fetchMultiBrandCtl("com.seven.movie.search");
        this.isActivity = bundle.getBoolean(EventBusHub.SEARCH_AS_ACTIVITY);
        this.type = bundle.getInt("type", 0);
        this.searchType = bundle.getInt(EventBusHub.SEARCH_TYPE, 0);
        if (this.isActivity) {
            ((SearchResultNewContract.View) this.mRootView).showTitle(bundle);
        }
        ((SearchResultNewContract.View) this.mRootView).bindViewPager();
    }

    public String[] getTitles() {
        return this.pMultiBrandCtl.provideSearchTitles();
    }

    public List<String> getFragmentRouter() {
        return this.pMultiBrandCtl.provideSearchFragmentRouters();
    }

    public boolean isShortVideo() {
        return this.type == 6 && this.searchType == 0 && this.pMultiBrandCtl.hasLongVideo();
    }

    public boolean isActivity() {
        return this.isActivity;
    }
}
