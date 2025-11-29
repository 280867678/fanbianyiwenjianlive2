package com.seven.movie.actress.mvp.presenter;

import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.actress.mvp.contract.ActressListContract;
import com.seven.movie.actress.mvp.p059ui.adapter.MovieAvatarNewAdapter;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.actress.bean.PActress;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.content.event.CollectEvent;
import com.seven.movie.player.mvp.model.VideoModel;
import com.seven.movie.player.mvp.model.entity.req.AvQueryBean;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;
import org.simple.eventbus.Subscriber;

@FragmentScope
/* loaded from: classes.dex */
public class ActressListPresenter extends HLWBasePagePresenter<VideoModel, ActressListContract.View, List<PActress>> {
    private AvQueryBean mQuery;

    @Subscriber(tag = EventBusHub.COLLECT.COLLECT_ACTION_ACTRESS)
    public void notifyCollectData(CollectEvent collectEvent) {
    }

    @Inject
    public ActressListPresenter(VideoModel videoModel, ActressListContract.View view) {
        super(videoModel, view);
        this.mPageEngine.newBuilder().setPageSize(24).setDefaultPage(0).builder();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public HLWBaseAdapter providerAdapter() {
        return new MovieAvatarNewAdapter();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected Observable<BaseRep<List<PActress>>> exePageRequest() {
        this.mPageEngine.setParam(this.mQuery);
        this.mPageEngine.setCurrentPage(this.mCurrentPage);
        return ((VideoModel) this.mModel).queryFemaleByParams(this.mPageEngine.getmPage());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public List convertPageData(List<PActress> list) {
        return super.convertPageData((ActressListPresenter) list);
    }

    public void setQuery(AvQueryBean avQueryBean) {
        this.mQuery = avQueryBean;
        loadFirstData();
    }

    public void setQueryType(Integer num) {
        this.mQuery.setQueryType(num);
        loadFirstData();
    }

    public void setAgeRange(Integer num) {
        this.mQuery.setAgeRange(num);
        loadFirstData();
    }

    public void setCup(String str) {
        this.mQuery.setCup(str);
        loadFirstData();
    }
}
