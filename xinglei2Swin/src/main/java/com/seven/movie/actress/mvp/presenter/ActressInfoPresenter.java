package com.seven.movie.actress.mvp.presenter;

import android.os.Bundle;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.actress.mvp.contract.ActressInfoContract$Model;
import com.seven.movie.actress.mvp.contract.ActressInfoContract$View;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub.ContentComponent;
import com.seven.movie.commonservice.actress.bean.PActress;
import com.seven.movie.commonservice.content.bean.DeleteLikeq;
import com.seven.movie.commonservice.content.bean.Likeq;
import com.seven.movie.commonservice.content.event.CollectEvent;
import com.seven.movie.commonservice.content.service.ContentModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import java.util.Arrays;
import javax.inject.Inject;
import org.simple.eventbus.Subscriber;
import timber.log.Timber;

@FragmentScope
public class ActressInfoPresenter extends HLWBasePresenter<ActressInfoContract$Model, ActressInfoContract$View> {
    private ContentModelService mContentModelService = ((ContentModelService) ARouterUtils.convertServiceForUri(ContentComponent.CONTENT_SERVICE));
    private PActress pActress;

    @Inject
    public ActressInfoPresenter(ActressInfoContract$Model actressInfoContract$Model, ActressInfoContract$View actressInfoContract$View) {
        super(actressInfoContract$Model, actressInfoContract$View);
    }

    public void init(Bundle bundle) {
        super.init(bundle);
        if (bundle != null) {
            this.mContentModelService.initModelService(this.mRepositoryManager);
            this.pActress = (PActress) bundle.getParcelable(EventBusHub.ARGS_ACTRESS_INFO);
            bundle = Timber.tag("TTT");
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("name:");
            stringBuilder.append(this.pActress.getName());
            bundle.i(stringBuilder.toString(), new Object[0]);
            ((ActressInfoContract$View) this.mRootView).showAVIntro(this.pActress);
        }
    }

    public void collectActress() {
        PActress pActress = this.pActress;
        if (pActress != null) {
            if (pActress.isIsLike()) {
                DeleteLikeq deleteLikeq = new DeleteLikeq();
                deleteLikeq.setId(Arrays.asList(new Integer[]{Integer.valueOf(this.pActress.getId())}));
                deleteLikeq.setLikesType(3);
                this.mContentModelService.deleteCollect(composeHasLoading(this.mApplication, this.mRootView), new ActressInfoPresenter$1(this, deleteLikeq), deleteLikeq);
            } else {
                Likeq likeq = new Likeq();
                likeq.setId(Integer.valueOf(this.pActress.getId()));
                likeq.setLikesType(3);
                this.mContentModelService.addCollect(composeHasLoading(this.mApplication, this.mRootView), new ActressInfoPresenter$2(this, likeq), likeq);
            }
            pActress = this.pActress;
            pActress.setIsLike(true ^ pActress.isIsLike());
            if (this.pActress.isIsLike()) {
                ((ActressInfoContract$View) this.mRootView).collected();
            } else {
                ((ActressInfoContract$View) this.mRootView).cancelCollect();
            }
        }
    }

    @Subscriber(tag = "COLLECT_ACTION_ACTRESS_DETAIL")
    public void notifyCollectData(CollectEvent collectEvent) {
        collectEvent = this.pActress;
        if (collectEvent != null) {
            collectEvent.setIsLike(collectEvent.isIsLike() ^ 1);
            if (this.pActress.isIsLike() != null) {
                ((ActressInfoContract$View) this.mRootView).collected();
            } else {
                ((ActressInfoContract$View) this.mRootView).cancelCollect();
            }
        }
    }
}
