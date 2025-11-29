package com.seven.movie.svideo.mvp.presenter;

import android.os.Bundle;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.util.ArrayUtils;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.common.model.binding.PosterReceiveEvent;
import com.seven.movie.common.mvp.model.adapter.BaseMovieAdapter;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.content.bean.PVideoPage;
import com.seven.movie.commonservice.content.event.CollectEvent;
import com.seven.movie.svideo.mvp.contract.SVideoSearchResultContract;
import com.seven.movie.svideo.mvp.model.entity.req.SearchAvp;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import org.simple.eventbus.Subscriber;

@FragmentScope
/* loaded from: classes.dex */
public class SVideoSearchResultPresenter extends HLWBasePagePresenter<SVideoSearchResultContract.Model, SVideoSearchResultContract.View, List<PVideoPage>> {
    private String content;
    private int queryType;
    protected int type;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public boolean loadPageBefore() {
        return true;
    }

    @Inject
    public SVideoSearchResultPresenter(SVideoSearchResultContract.Model model, SVideoSearchResultContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected BaseQuickAdapter providerAdapter() {
        return new BaseMovieAdapter();
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Bundle bundle) {
        this.type = bundle.getInt("type");
        this.content = bundle.getString(EventBusHub.SEARCH_TAG);
        this.queryType = bundle.getInt(EventBusHub.SEARCH_TYPE);
        super.init(bundle);
        loadFirstData();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected Observable exePageRequest() {
        SearchAvp searchAvp = new SearchAvp();
        searchAvp.setContent(this.content);
        searchAvp.setQueryType(this.queryType);
        searchAvp.setType(this.type);
        this.mPageEngine.setParam(searchAvp);
        return ((SVideoSearchResultContract.Model) this.mModel).getSearchInfo(this.mPageEngine.getmPage());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public List convertPageHiddenData(List list) {
        if (ArrayUtils.isEmpty(list)) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            PVideoPage pVideoPage = (PVideoPage) it2.next();
            if (pVideoPage.getId() != -1) {
                arrayList.add(pVideoPage);
            }
        }
        return arrayList;
    }

    @Subscriber(tag = EventBusHub.COLLECT.COLLECT_ACTION_SEARCH_SVEDIO)
    public void notifyCollectPage(CollectEvent collectEvent) {
        new PosterReceiveEvent(collectEvent, this.mAdapter).notifyItemChanged();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter, com.seven.movie.common.mvp.IPagePresenter
    public void loadFirstData() {
        this.mAdapter.setNewData(new ArrayList());
        super.loadFirstData();
    }

    public int getType() {
        return this.type;
    }
}
