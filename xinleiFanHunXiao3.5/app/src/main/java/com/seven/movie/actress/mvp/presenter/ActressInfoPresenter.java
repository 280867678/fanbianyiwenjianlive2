package com.seven.movie.actress.mvp.presenter;

import android.os.Bundle;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.actress.mvp.contract.ActressInfoContract;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.actress.bean.PActress;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.content.bean.DeleteLikeq;
import com.seven.movie.commonservice.content.bean.Likeq;
import com.seven.movie.commonservice.content.event.CollectEvent;
import com.seven.movie.commonservice.content.service.ContentModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import java.util.Arrays;
import javax.inject.Inject;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;
import timber.log.Timber;

@FragmentScope
/* loaded from: classes.dex */
public class ActressInfoPresenter extends HLWBasePresenter<ActressInfoContract.Model, ActressInfoContract.View> {
    private ContentModelService mContentModelService = (ContentModelService) ARouterUtils.convertServiceForUri(RouterHub.ContentComponent.CONTENT_SERVICE);
    private PActress pActress;

    @Inject
    public ActressInfoPresenter(ActressInfoContract.Model model, ActressInfoContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Bundle bundle) {
        super.init(bundle);
        if (bundle != null) {
            this.mContentModelService.initModelService(this.mRepositoryManager);
            this.pActress = (PActress) bundle.getParcelable(EventBusHub.ARGS_ACTRESS_INFO);
            Timber.Tree tag = Timber.tag("TTT");
            tag.mo18i("name:" + this.pActress.getName(), new Object[0]);
            ((ActressInfoContract.View) this.mRootView).showAVIntro(this.pActress);
        }
    }

    public void collectActress() {
        PActress pActress = this.pActress;
        if (pActress != null) {
            if (pActress.isIsLike()) {
                final DeleteLikeq deleteLikeq = new DeleteLikeq();
                deleteLikeq.setId(Arrays.asList(Integer.valueOf(this.pActress.getId())));
                deleteLikeq.setLikesType(3);
                this.mContentModelService.deleteCollect(composeHasLoading(this.mApplication, this.mRootView), new NetModelCallback<Boolean>() { // from class: com.seven.movie.actress.mvp.presenter.ActressInfoPresenter.1
                    @Override // com.seven.movie.commonservice.common.NetModelCallback
                    public /* synthetic */ void onError(Throwable th) {
                        NetModelCallback.CC.$default$onError(this, th);
                    }

                    @Override // com.seven.movie.commonservice.common.NetModelCallback
                    public void onFail(String str) {
                    }

                    @Override // com.seven.movie.commonservice.common.NetModelCallback
                    public /* synthetic */ void onFail(String str, String str2) {
                        NetModelCallback.CC.$default$onFail(this, str, str2);
                    }

                    public void onSuccess(Boolean bool) {
                        EventBus.getDefault().post(Integer.valueOf(deleteLikeq.getLikesType()), EventBusHub.COLLECT.COLLECT_ACTION_ACTRESS_DETAIL);
                    }
                }, deleteLikeq);
            } else {
                final Likeq likeq = new Likeq();
                likeq.setId(Integer.valueOf(this.pActress.getId()));
                likeq.setLikesType(3);
                this.mContentModelService.addCollect(composeHasLoading(this.mApplication, this.mRootView), new NetModelCallback<Boolean>() { // from class: com.seven.movie.actress.mvp.presenter.ActressInfoPresenter.2
                    @Override // com.seven.movie.commonservice.common.NetModelCallback
                    public /* synthetic */ void onError(Throwable th) {
                        NetModelCallback.CC.$default$onError(this, th);
                    }

                    @Override // com.seven.movie.commonservice.common.NetModelCallback
                    public void onFail(String str) {
                    }

                    @Override // com.seven.movie.commonservice.common.NetModelCallback
                    public /* synthetic */ void onFail(String str, String str2) {
                        NetModelCallback.CC.$default$onFail(this, str, str2);
                    }

                    public void onSuccess(Boolean bool) {
                        EventBus.getDefault().post(Integer.valueOf(likeq.getLikesType()), EventBusHub.COLLECT.COLLECT_ACTION_ACTRESS_DETAIL);
                    }
                }, likeq);
            }
            PActress pActress2 = this.pActress;
            pActress2.setIsLike(true ^ pActress2.isIsLike());
            if (this.pActress.isIsLike()) {
                ((ActressInfoContract.View) this.mRootView).collected();
            } else {
                ((ActressInfoContract.View) this.mRootView).cancelCollect();
            }
        }
    }

    @Subscriber(tag = EventBusHub.COLLECT.COLLECT_ACTION_ACTRESS_DETAIL)
    public void notifyCollectData(CollectEvent collectEvent) {
        PActress pActress = this.pActress;
        if (pActress != null) {
            pActress.setIsLike(!pActress.isIsLike());
            if (this.pActress.isIsLike()) {
                ((ActressInfoContract.View) this.mRootView).collected();
            } else {
                ((ActressInfoContract.View) this.mRootView).cancelCollect();
            }
        }
    }
}
