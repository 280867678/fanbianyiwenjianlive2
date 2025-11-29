package com.seven.movie.actress.mvp.presenter;

import android.os.Bundle;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.actress.mvp.contract.ActressCollectContract$View;
import com.seven.movie.actress.mvp.ui.adapter.MovieAvatarCollectionAdapter;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.common.helper.HEditHelper;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub.ContentComponent;
import com.seven.movie.commonservice.actress.bean.PActress;
import com.seven.movie.commonservice.content.bean.DeleteLikeq;
import com.seven.movie.commonservice.content.service.ContentModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.player.mvp.model.VideoModel;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

@FragmentScope
public class ActressCollectPresenter extends HLWBasePagePresenter<VideoModel, ActressCollectContract$View, List<PActress>> {
    private HEditHelper<PActress> hEditHelper;
    private ContentModelService mContentModelService = ((ContentModelService) ARouterUtils.convertServiceForUri(ContentComponent.CONTENT_SERVICE));

    @Inject
    public ActressCollectPresenter(VideoModel videoModel, ActressCollectContract$View actressCollectContract$View) {
        super(videoModel, actressCollectContract$View);
        this.mPageEngine.newBuilder().setPageSize(50).builder();
    }

    public void init(Bundle bundle) {
        super.init(bundle);
        this.mContentModelService.initModelService(this.mRepositoryManager);
    }

    protected boolean loadPageBefore() {
        initEditHelper();
        return super.loadPageBefore();
    }

    protected BaseQuickAdapter providerAdapter() {
        return new MovieAvatarCollectionAdapter();
    }

    protected Observable exePageRequest() {
        return this.mContentModelService.queryGirlList(this.mPageEngine.getmPage());
    }

    protected List convertPageData(List<PActress> list) {
        int i = this.requestDataType;
        if (i != 1) {
            if (i != 2) {
                return this.hEditHelper.addConvertData(list);
            }
        }
        return this.hEditHelper.convertData(list);
    }

    protected void loadPageEnd() {
        super.loadPageEnd();
        ((ActressCollectContract$View) this.mRootView).showItemSelectState();
    }

    @Subscriber(tag = "collect_action_actress_page")
    public void notifyCollectPage(int i) {
        onRefresh();
    }

    public void removeLikes(List<Integer> list) {
        DeleteLikeq deleteLikeq = new DeleteLikeq();
        deleteLikeq.setId(list);
        deleteLikeq.setLikesType(3);
        this.mContentModelService.deleteCollect(composeNoLoading(), new ActressCollectPresenter$1(this), deleteLikeq);
    }

    private void initEditHelper() {
        this.hEditHelper = new HEditHelper();
        ((ActressCollectContract$View) this.mRootView).setEditOperation(this.hEditHelper);
        this.hEditHelper.setEditListener(new ActressCollectPresenter$2(this));
        this.hEditHelper.setOnItemClick(new ActressCollectPresenter$3(this));
        ((MovieAvatarCollectionAdapter) this.mAdapter).sethEditHelper(this.hEditHelper);
    }

    public void onRefresh() {
        super.onRefresh();
    }

    public List<Integer> getRemoveId(List<PActress> list) {
        List<Integer> arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(Integer.valueOf(((PActress) list.get(i)).getId()));
        }
        return arrayList;
    }

    public void setStatus() {
        EventBus.getDefault().post(Integer.valueOf(0), EventBusHub.COLLECT_REFRESH);
    }
}
