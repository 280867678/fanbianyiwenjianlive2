package com.seven.movie.svideo.mvp.presenter;

import android.content.Context;
import android.os.Bundle;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.util.StringUtils;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.common.R;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.common.model.binding.PosterReceiveEvent;
import com.seven.movie.common.mvp.model.adapter.BaseMovieAdapter;
import com.seven.movie.commonservice.content.bean.PVideoPage;
import com.seven.movie.commonservice.content.event.CollectEvent;
import com.seven.movie.commonservice.lvideo.bean.SearchTypep;
import com.seven.movie.svideo.mvp.contract.SVideoSearchFilterContract$Model;
import com.seven.movie.svideo.mvp.contract.SVideoSearchFilterContract$View;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.inject.Inject;
import org.simple.eventbus.Subscriber;

@FragmentScope
public class SVideoSearchFilterPresenter extends HLWBasePagePresenter<SVideoSearchFilterContract$Model, SVideoSearchFilterContract$View, List<PVideoPage>> {
    private List<SearchTypep> mSearchTypepList;
    private BaseMovieAdapter mSvCardAdapter;

    protected boolean loadPageBefore() {
        return true;
    }

    @Inject
    public SVideoSearchFilterPresenter(SVideoSearchFilterContract$Model sVideoSearchFilterContract$Model, SVideoSearchFilterContract$View sVideoSearchFilterContract$View) {
        super(sVideoSearchFilterContract$Model, sVideoSearchFilterContract$View);
        this.mPageEngine.newBuilder().setPageSize(12).setDefaultPage(1).builder();
    }

    public void init(Bundle bundle) {
        super.init(bundle);
        getTypes();
    }

    protected BaseQuickAdapter providerAdapter() {
        this.mSvCardAdapter = new BaseMovieAdapter();
        this.mSvCardAdapter.addHeaderView(((SVideoSearchFilterContract$View) this.mRootView).getHeaderView());
        this.mSvCardAdapter.addHeaderView(((SVideoSearchFilterContract$View) this.mRootView).getPlaceHolderView());
        return this.mSvCardAdapter;
    }

    protected Observable exePageRequest() {
        this.mPageEngine.setParam(((SVideoSearchFilterContract$View) this.mRootView).getSearchInfoq());
        return ((SVideoSearchFilterContract$Model) this.mModel).getSearchInfo(this.mPageEngine.getmPage());
    }

    public void refreshSVedioData(Context context, List<String> list) {
        List asList = Arrays.asList(context.getResources().getStringArray(R.array.filter_area));
        context = Arrays.asList(context.getResources().getStringArray(R.array.filter_publish_filter));
        List arrayList = new ArrayList();
        arrayList.add(context);
        arrayList.add(list);
        arrayList.add(asList);
        ((SVideoSearchFilterContract$View) this.mRootView).refreshTabDataSuccess(arrayList);
    }

    public void getTypes() {
        ((SVideoSearchFilterContract$Model) this.mModel).getSearchTypes(2).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new SVideoSearchFilterPresenter$1(this));
    }

    public List<SearchTypep> getSearchType() {
        if (this.mSearchTypepList == null) {
            this.mSearchTypepList = new ArrayList();
        }
        return this.mSearchTypepList;
    }

    public List<String> changeData(List<SearchTypep> list) {
        List<String> arrayList = new ArrayList();
        arrayList.add("所有分类");
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(StringUtils.emptyString(((SearchTypep) list.get(i)).getName()));
        }
        return arrayList;
    }

    protected void loadPageEnd() {
        super.loadPageEnd();
        this.mStatusViewUse.showNoNextPage(5);
    }

    @Subscriber(tag = "collect_action_filter_svedio")
    public void notifyCollectPage(CollectEvent collectEvent) {
        new PosterReceiveEvent(collectEvent, this.mAdapter).notifyItemChanged();
    }

    public void loadFirstData() {
        this.mAdapter.setNewData(new ArrayList());
        super.loadFirstData();
    }
}
