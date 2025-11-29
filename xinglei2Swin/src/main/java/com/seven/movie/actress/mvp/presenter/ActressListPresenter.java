package com.seven.movie.actress.mvp.presenter;

import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.actress.mvp.contract.ActressListContract$View;
import com.seven.movie.actress.mvp.ui.adapter.MovieAvatarNewAdapter;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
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
public class ActressListPresenter extends HLWBasePagePresenter<VideoModel, ActressListContract$View, List<PActress>> {
    private AvQueryBean mQuery;

    @Subscriber(tag = "collect_action_actress")
    public void notifyCollectData(CollectEvent collectEvent) {
    }

    @Inject
    public ActressListPresenter(VideoModel videoModel, ActressListContract$View actressListContract$View) {
        super(videoModel, actressListContract$View);
        this.mPageEngine.newBuilder().setPageSize(24).setDefaultPage(null).builder();
    }

    protected HLWBaseAdapter providerAdapter() {
        return new MovieAvatarNewAdapter();
    }

    protected Observable<BaseRep<List<PActress>>> exePageRequest() {
        this.mPageEngine.setParam(this.mQuery);
        this.mPageEngine.setCurrentPage(this.mCurrentPage);
        return ((VideoModel) this.mModel).queryFemaleByParams(this.mPageEngine.getmPage());
    }

    protected List convertPageData(List<PActress> list) {
        return super.convertPageData(list);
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
