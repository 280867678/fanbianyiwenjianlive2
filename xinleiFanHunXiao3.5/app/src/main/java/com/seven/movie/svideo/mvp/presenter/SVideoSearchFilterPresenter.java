package com.seven.movie.svideo.mvp.presenter;

import android.content.Context;
import android.os.Bundle;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.util.StringUtils;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.C3954R;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.model.binding.PosterReceiveEvent;
import com.seven.movie.common.mvp.model.adapter.BaseMovieAdapter;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.content.bean.PVideoPage;
import com.seven.movie.commonservice.content.event.CollectEvent;
import com.seven.movie.commonservice.lvideo.bean.SearchTypep;
import com.seven.movie.svideo.mvp.contract.SVideoSearchFilterContract;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.inject.Inject;
import org.simple.eventbus.Subscriber;

@FragmentScope
/* loaded from: classes.dex */
public class SVideoSearchFilterPresenter extends HLWBasePagePresenter<SVideoSearchFilterContract.Model, SVideoSearchFilterContract.View, List<PVideoPage>> {
    private List<SearchTypep> mSearchTypepList;
    private BaseMovieAdapter mSvCardAdapter;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public boolean loadPageBefore() {
        return true;
    }

    @Inject
    public SVideoSearchFilterPresenter(SVideoSearchFilterContract.Model model, SVideoSearchFilterContract.View view) {
        super(model, view);
        this.mPageEngine.newBuilder().setPageSize(12).setDefaultPage(1).builder();
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Bundle bundle) {
        super.init(bundle);
        getTypes();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected BaseQuickAdapter providerAdapter() {
        this.mSvCardAdapter = new BaseMovieAdapter();
        this.mSvCardAdapter.addHeaderView(((SVideoSearchFilterContract.View) this.mRootView).getHeaderView());
        this.mSvCardAdapter.addHeaderView(((SVideoSearchFilterContract.View) this.mRootView).getPlaceHolderView());
        return this.mSvCardAdapter;
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected Observable exePageRequest() {
        this.mPageEngine.setParam(((SVideoSearchFilterContract.View) this.mRootView).getSearchInfoq());
        return ((SVideoSearchFilterContract.Model) this.mModel).getSearchInfo(this.mPageEngine.getmPage());
    }

    public void refreshSVedioData(Context context, List<String> list) {
        List asList = Arrays.asList(context.getResources().getStringArray(C3954R.array.filter_area));
        List asList2 = Arrays.asList(context.getResources().getStringArray(C3954R.array.filter_publish_filter));
        ArrayList arrayList = new ArrayList();
        arrayList.add(asList2);
        arrayList.add(list);
        arrayList.add(asList);
        ((SVideoSearchFilterContract.View) this.mRootView).refreshTabDataSuccess(arrayList);
    }

    public void getTypes() {
        ((SVideoSearchFilterContract.Model) this.mModel).getSearchTypes(2).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<List<SearchTypep>>() { // from class: com.seven.movie.svideo.mvp.presenter.SVideoSearchFilterPresenter.1
            public void onSuccessHandler(List<SearchTypep> list) throws Exception {
                if (list != null && list.size() > 0) {
                    SVideoSearchFilterPresenter sVideoSearchFilterPresenter = SVideoSearchFilterPresenter.this;
                    sVideoSearchFilterPresenter.refreshSVedioData(((HLWBasePresenter) sVideoSearchFilterPresenter).mApplication, SVideoSearchFilterPresenter.this.changeData(list));
                    list.add(0, new SearchTypep());
                    SVideoSearchFilterPresenter.this.mSearchTypepList = list;
                    SVideoSearchFilterPresenter.this.loadFirstData();
                    ((SVideoSearchFilterContract.View) ((BasePresenter) SVideoSearchFilterPresenter.this).mRootView).showTypeError(false);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                ((SVideoSearchFilterContract.View) ((BasePresenter) SVideoSearchFilterPresenter.this).mRootView).showTypeError(true);
            }
        });
    }

    public List<SearchTypep> getSearchType() {
        if (this.mSearchTypepList == null) {
            this.mSearchTypepList = new ArrayList();
        }
        return this.mSearchTypepList;
    }

    public List<String> changeData(List<SearchTypep> list) {
        ArrayList arrayList = new ArrayList();
        arrayList.add("所有分类");
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(StringUtils.emptyString(list.get(i).getName()));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public void loadPageEnd() {
        super.loadPageEnd();
        this.mStatusViewUse.showNoNextPage(5);
    }

    @Subscriber(tag = EventBusHub.COLLECT.COLLECT_ACTION_FILTER_SVEDIO)
    public void notifyCollectPage(CollectEvent collectEvent) {
        new PosterReceiveEvent(collectEvent, this.mAdapter).notifyItemChanged();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter, com.seven.movie.common.mvp.IPagePresenter
    public void loadFirstData() {
        this.mAdapter.setNewData(new ArrayList());
        super.loadFirstData();
    }
}
