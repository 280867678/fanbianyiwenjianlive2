package com.seven.movie.actress.mvp.presenter;

import android.os.Bundle;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.util.ArrayUtils;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.actress.mvp.contract.MostPlayContract$View;
import com.seven.movie.actress.mvp.model.entity.ActressWorkEvent;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.common.model.binding.PosterReceiveEvent;
import com.seven.movie.common.mvp.model.adapter.BaseMovieAdapter;
import com.seven.movie.commonsdk.core.RouterHub.ContentComponent;
import com.seven.movie.commonservice.content.bean.McnInfoDetailInfoq;
import com.seven.movie.commonservice.content.bean.PVideoPage;
import com.seven.movie.commonservice.content.event.CollectEvent;
import com.seven.movie.commonservice.content.service.ContentModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.player.mvp.model.VideoModel;
import com.seven.movie.player.mvp.model.entity.req.QActress;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import org.simple.eventbus.Subscriber;
import timber.log.Timber;
import timber.log.Timber.Tree;

@FragmentScope
public class MostPlayPresenter extends HLWBasePagePresenter<VideoModel, MostPlayContract$View, List<PVideoPage>> {
    public static final String ARGS_ACTRESS_FEMALE_ID = "args_actress_female_id";
    public static final String ARGS_ACTRESS_QUERY_TYPE = "args_actress_query_type";
    public static final String ARGS_ACTRESS_TYPE = "args_actress_type";
    private int femaleId;
    private ContentModelService mContentModelService = ((ContentModelService) ARouterUtils.convertServiceForUri(ContentComponent.CONTENT_SERVICE));
    private int queryType;
    private int type;

    protected List convertPageData(List<PVideoPage> list) {
        return list;
    }

    @Inject
    public MostPlayPresenter(VideoModel videoModel, MostPlayContract$View mostPlayContract$View) {
        super(videoModel, mostPlayContract$View);
        this.mPageEngine.newBuilder().setPageSize(10).builder();
    }

    protected void initParameter(Bundle bundle) {
        super.initParameter(bundle);
        if (bundle != null) {
            this.femaleId = bundle.getInt(ARGS_ACTRESS_FEMALE_ID);
            this.queryType = bundle.getInt(ARGS_ACTRESS_QUERY_TYPE);
            this.type = bundle.getInt(ARGS_ACTRESS_TYPE);
            bundle = Timber.tag("HHH");
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("actressId:");
            stringBuilder.append(this.femaleId);
            bundle.i(stringBuilder.toString(), new Object[0]);
        }
    }

    public void changeFemaleId(int i) {
        Tree tag = Timber.tag("HHH");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("actressId:");
        stringBuilder.append(i);
        tag.i(stringBuilder.toString(), new Object[0]);
        this.femaleId = i;
        init();
    }

    protected BaseQuickAdapter providerAdapter() {
        return new BaseMovieAdapter(9);
    }

    protected Observable exePageRequest() {
        if (this.type == 3) {
            QActress qActress = new QActress();
            qActress.setFemaleId(this.femaleId);
            qActress.setQueryType(this.queryType);
            this.mPageEngine.setParam(qActress);
            return ((VideoModel) this.mModel).queryVodByFemaleId(this.mPageEngine.getmPage());
        }
        McnInfoDetailInfoq mcnInfoDetailInfoq = new McnInfoDetailInfoq();
        mcnInfoDetailInfoq.setType(this.type);
        mcnInfoDetailInfoq.setQueryType(this.queryType);
        mcnInfoDetailInfoq.setObjId(this.femaleId);
        this.mPageEngine.setParam(mcnInfoDetailInfoq);
        return this.mContentModelService.queryModuleVodInfoPage(this.mPageEngine.getmPage());
    }

    protected List convertPageHiddenData(List list) {
        if (ArrayUtils.isEmpty(list)) {
            return list;
        }
        List arrayList = new ArrayList();
        for (PVideoPage pVideoPage : list) {
            if (pVideoPage.getId() != -1) {
                arrayList.add(pVideoPage);
            }
        }
        return arrayList;
    }

    @Subscriber(tag = "collect_action_actress_info")
    public void notifyCollectData(CollectEvent collectEvent) {
        new PosterReceiveEvent(collectEvent, this.mAdapter).notifyItemChanged();
    }

    @Subscriber(tag = "refresh_intro_list")
    public void refreshWorks(ActressWorkEvent actressWorkEvent) {
        if (actressWorkEvent != null && actressWorkEvent.getWorkType() == this.queryType) {
            changeFemaleId(actressWorkEvent.getActressId());
        }
    }
}
