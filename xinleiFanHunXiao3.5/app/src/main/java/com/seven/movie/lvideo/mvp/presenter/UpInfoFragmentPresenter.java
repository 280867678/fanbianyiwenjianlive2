package com.seven.movie.lvideo.mvp.presenter;

import android.content.Intent;
import android.os.Bundle;
import com.common.use.util.GsonUtils;
import com.jess.arms.integration.AppManager;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonsdk.RunEnv;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.api.ResultCode;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.BizCallback;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.community.listener.RewardListener;
import com.seven.movie.commonservice.content.bean.LVideoAddr;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.live.bean.LiveActor;
import com.seven.movie.commonservice.live.service.LiveBizService;
import com.seven.movie.commonservice.lvideo.bean.UpUserStat;
import com.seven.movie.commonservice.lvideo.service.LVideoModelService;
import com.seven.movie.commonservice.pay.listener.PayPwListener;
import com.seven.movie.commonservice.pay.service.PayPwService;
import com.seven.movie.commonservice.player.bean.AddressInfoq;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.lvideo.mvp.contract.UpInfoFragmentContract;
import com.seven.movie.lvideo.mvp.model.api.MultiBrandCtl;
import java.util.ArrayList;
import javax.inject.Inject;
import org.jetbrains.annotations.NotNull;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

@FragmentScope
/* loaded from: classes.dex */
public class UpInfoFragmentPresenter extends HLWBasePresenter<UpInfoFragmentContract.Model, UpInfoFragmentContract.View> {
    ShortAuthorRep author;
    private String location;
    private LVideoModelService mLVideoModelService;
    private LiveActor mLiveActor;
    private LiveBizService mLiveBizService;
    MultiBrandCtl multiBrandCtl;
    private PayPwService payPwService;
    private PopupWindowService popupWindowService;
    UpUserStat userStat;

    @Inject
    public UpInfoFragmentPresenter(UpInfoFragmentContract.Model model, UpInfoFragmentContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Intent intent) {
        super.init(intent);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init() {
        super.init();
        this.multiBrandCtl = (MultiBrandCtl) RunEnv.getInstance().fetchMultiBrandCtl("com.seven.movie.lvideo");
        this.popupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);
        this.mLVideoModelService = (LVideoModelService) ARouterUtils.convertServiceForUri(RouterHub.LittleVideoComponent.LVIDEO_MODEL_SERVICE);
        this.mLiveBizService = (LiveBizService) ARouterUtils.convertServiceForUri(RouterHub.LiveComponent.LIVE_BIZ_SERVICE);
        this.payPwService = (PayPwService) ARouterUtils.convertServiceForUri(RouterHub.MODULE_PAY.PAY_PW_SERVICE);
    }

    public void initData(Intent intent) {
        if (intent != null) {
            this.author = (ShortAuthorRep) intent.getParcelableExtra(ApiConstant.DATA);
            if (this.author == null) {
                this.author = new ShortAuthorRep("", 2011900, "最强Up主");
                this.author.setRelation(0);
            }
            ((UpInfoFragmentContract.View) this.mRootView).updateUpinfo(this.author);
            queryUpUserInfo();
            queryUpUserStat();
        }
    }

    public ShortAuthorRep getAuthor() {
        return this.author;
    }

    @Subscriber(tag = EventBusHub.SVIDEO.ATTENTION_CHANGE)
    public void attentionChange(ShortAuthorRep shortAuthorRep) {
        this.author = shortAuthorRep;
        ((UpInfoFragmentContract.View) this.mRootView).updateUpinfo(this.author);
    }

    public void queryUpUserInfo() {
        ((UpInfoFragmentContract.Model) this.mModel).queryUpUserInfo(this.author.getUpUid()).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<ShortAuthorRep>(this.mApplication) { // from class: com.seven.movie.lvideo.mvp.presenter.UpInfoFragmentPresenter.1
            public void onSuccessHandler(ShortAuthorRep shortAuthorRep) throws Exception {
                UpInfoFragmentPresenter upInfoFragmentPresenter = UpInfoFragmentPresenter.this;
                upInfoFragmentPresenter.author = shortAuthorRep;
                ((UpInfoFragmentContract.View) ((BasePresenter) upInfoFragmentPresenter).mRootView).updateUpinfo(UpInfoFragmentPresenter.this.author);
                UpInfoFragmentPresenter upInfoFragmentPresenter2 = UpInfoFragmentPresenter.this;
                upInfoFragmentPresenter2.getLiveInfo(UpInfoFragmentPresenter.this.author.getUpUid() + "");
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                if (ResultCode.VOD_UP_NOT_EXIST.equals(str)) {
                    ((UpInfoFragmentContract.View) ((BasePresenter) UpInfoFragmentPresenter.this).mRootView).killMyself();
                    ((UpInfoFragmentContract.View) ((BasePresenter) UpInfoFragmentPresenter.this).mRootView).showMessage("UP主不存在 错误码:3141");
                    return;
                }
                super.onErrorHandlerCode(str);
            }
        });
    }

    public void queryUpUserStat() {
        ((UpInfoFragmentContract.Model) this.mModel).queryUpUserStat(this.author.getUpUid()).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<UpUserStat>(this.mApplication) { // from class: com.seven.movie.lvideo.mvp.presenter.UpInfoFragmentPresenter.2
            public void onSuccessHandler(UpUserStat upUserStat) throws Exception {
                UpInfoFragmentPresenter upInfoFragmentPresenter = UpInfoFragmentPresenter.this;
                upInfoFragmentPresenter.userStat = upUserStat;
                ((UpInfoFragmentContract.View) ((BasePresenter) upInfoFragmentPresenter).mRootView).UpdateUpUserStat(upUserStat, false);
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
            }
        });
    }

    public void subscribeUser() {
        if (this.author.getRelation() == 1 || this.author.getRelation() == 3) {
            ((UpInfoFragmentContract.Model) this.mModel).unsubscribeUpUser(this.author.getUpUid()).compose(compose(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<String>(this.mApplication) { // from class: com.seven.movie.lvideo.mvp.presenter.UpInfoFragmentPresenter.3
                public void onSuccessHandler(String str) throws Exception {
                    if (UpInfoFragmentPresenter.this.author.getRelation() == 3) {
                        UpInfoFragmentPresenter.this.author.setRelation(2);
                    } else {
                        UpInfoFragmentPresenter.this.author.setRelation(0);
                    }
                    UpUserStat upUserStat = UpInfoFragmentPresenter.this.userStat;
                    upUserStat.setFansCount(upUserStat.getFansCount() - 1);
                    ((UpInfoFragmentContract.View) ((BasePresenter) UpInfoFragmentPresenter.this).mRootView).UpdateUpUserStat(UpInfoFragmentPresenter.this.userStat, true);
                    ((UpInfoFragmentContract.View) ((BasePresenter) UpInfoFragmentPresenter.this).mRootView).checkSubscribe();
                    EventBus.getDefault().post(UpInfoFragmentPresenter.this.author, EventBusHub.SVIDEO.ATTENTION_CHANGE);
                }

                @Override // com.seven.movie.common.net.ResultHandleSubscriber
                public void onErrorHandlerCode(String str) {
                    super.onErrorHandlerCode(str);
                }
            });
        } else if (this.author.getRelation() == 0 || this.author.getRelation() == 2) {
            ((UpInfoFragmentContract.Model) this.mModel).subscribeUpUser(this.author.getUpUid()).compose(compose(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<String>(this.mApplication) { // from class: com.seven.movie.lvideo.mvp.presenter.UpInfoFragmentPresenter.4
                public void onSuccessHandler(String str) throws Exception {
                    if (UpInfoFragmentPresenter.this.author.getRelation() == 2) {
                        UpInfoFragmentPresenter.this.author.setRelation(3);
                    } else {
                        UpInfoFragmentPresenter.this.author.setRelation(1);
                    }
                    UpUserStat upUserStat = UpInfoFragmentPresenter.this.userStat;
                    upUserStat.setFansCount(upUserStat.getFansCount() + 1);
                    ((UpInfoFragmentContract.View) ((BasePresenter) UpInfoFragmentPresenter.this).mRootView).UpdateUpUserStat(UpInfoFragmentPresenter.this.userStat, true);
                    ((UpInfoFragmentContract.View) ((BasePresenter) UpInfoFragmentPresenter.this).mRootView).checkSubscribe();
                    EventBus.getDefault().post(UpInfoFragmentPresenter.this.author, EventBusHub.SVIDEO.ATTENTION_CHANGE);
                }

                @Override // com.seven.movie.common.net.ResultHandleSubscriber
                public void onErrorHandlerCode(String str) {
                    super.onErrorHandlerCode(str);
                }
            });
        }
    }

    public void getLiveInfo(String str) {
        this.mLiveBizService.checkActorStatus(((UpInfoFragmentContract.View) this.mRootView).getHActivity(), str, new BizCallback<LiveActor>() { // from class: com.seven.movie.lvideo.mvp.presenter.UpInfoFragmentPresenter.5
            @Override // com.seven.movie.commonservice.common.BizCallback
            public /* synthetic */ void onError() {
                BizCallback.CC.$default$onError(this);
            }

            @Override // com.seven.movie.commonservice.common.BizCallback
            public void onError(int i) {
            }

            @Override // com.seven.movie.commonservice.common.BizCallback
            public /* synthetic */ void onError(String str2) {
                BizCallback.CC.$default$onError(this, str2);
            }

            @Override // com.seven.movie.commonservice.common.BizCallback
            public /* synthetic */ void onProgress() {
                BizCallback.CC.$default$onProgress(this);
            }

            @Override // com.seven.movie.commonservice.common.BizCallback
            public /* synthetic */ void onSuccess() {
                BizCallback.CC.$default$onSuccess(this);
            }

            public void onSuccess(LiveActor liveActor) {
                UpInfoFragmentPresenter.this.mLiveActor = liveActor;
                ((UpInfoFragmentContract.View) ((BasePresenter) UpInfoFragmentPresenter.this).mRootView).setLiveActor(liveActor);
            }
        });
    }

    public void openLiveHouse() {
        this.mLiveBizService.openLiveHouse(((UpInfoFragmentContract.View) this.mRootView).getHActivity(), this.mLiveActor.liveId);
    }

    public void showInfo() {
        String[] titles = this.multiBrandCtl.getTitles();
        ((UpInfoFragmentContract.View) this.mRootView).initInfoData(this.multiBrandCtl.getFragments(getAuthor().getUpUid()), titles);
    }

    public void pay() {
        this.payPwService.onPwOnClick(new PayPwListener() { // from class: com.seven.movie.lvideo.mvp.presenter.UpInfoFragmentPresenter.6
            @Override // com.seven.movie.commonservice.pay.listener.PayPwListener
            public void pay() {
                UpInfoFragmentPresenter.this.rewardUp();
            }
        });
    }

    public void rewardUp() {
        this.popupWindowService.rewardView(((UpInfoFragmentContract.View) this.mRootView).getHActivity(), this.author.getUpUid(), 0, new RewardListener() { // from class: com.seven.movie.lvideo.mvp.presenter.UpInfoFragmentPresenter.7
            @Override // com.seven.movie.commonservice.community.listener.RewardListener
            public void rewardFailed(@NotNull String str) {
            }

            @Override // com.seven.movie.commonservice.community.listener.RewardListener
            public void rewardSuccess(int i) {
            }
        });
    }

    public void playerVerify(final int i) {
        ((UpInfoFragmentContract.View) this.mRootView).showDialog();
        AddressInfoq addressInfoq = new AddressInfoq();
        addressInfoq.setVodId(i);
        addressInfoq.setPlayType(2);
        this.mLVideoModelService.getPlayAddr(composeHasLoading(this.mRootView), addressInfoq, new NetModelCallback<LVideoAddr>() { // from class: com.seven.movie.lvideo.mvp.presenter.UpInfoFragmentPresenter.8
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(LVideoAddr lVideoAddr) {
                ((UpInfoFragmentContract.View) ((BasePresenter) UpInfoFragmentPresenter.this).mRootView).hiddenDialog();
                UpInfoFragmentPresenter upInfoFragmentPresenter = UpInfoFragmentPresenter.this;
                if (upInfoFragmentPresenter.author == null || upInfoFragmentPresenter.userStat == null) {
                    ((UpInfoFragmentContract.View) ((BasePresenter) UpInfoFragmentPresenter.this).mRootView).showMessage("数据加载中...");
                    return;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(UpInfoFragmentPresenter.this.getLVideoPage(lVideoAddr));
                Bundle bundle = new Bundle();
                bundle.putInt(ApiConstant.VIDEO_ID, i);
                bundle.putString("type", "upInfoVerify");
                bundle.putInt(ApiConstant.DATA, SessionManager.getDefault().getSessionUser().getUserId());
                bundle.putBoolean(ApiConstant.SEARCH_RESULT_DATA, true);
                SessionManager.getDefault().putCommonCache(ApiConstant.TAG_LIST, GsonUtils.toJson(arrayList));
                Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.LVideo.LVIDEO_INFO_ACTIVITY, bundle);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                ((UpInfoFragmentContract.View) ((BasePresenter) UpInfoFragmentPresenter.this).mRootView).hiddenDialog();
            }
        });
    }

    public LVideoPage getLVideoPage(LVideoAddr lVideoAddr) {
        LVideoPage lVideoPage = new LVideoPage();
        lVideoPage.setCommentCount(lVideoAddr.getCommentCount());
        lVideoPage.setCanDownload(0);
        lVideoPage.setCoverAddr(this.userStat.getCoverAddr());
        lVideoPage.setFeeType("free");
        lVideoPage.setFullDuration(lVideoAddr.getFullDuration());
        lVideoPage.setId(this.userStat.getAttestVid());
        lVideoPage.setLikeCount(lVideoAddr.getLikeCount());
        lVideoPage.setShowState(3);
        lVideoPage.setTitle(lVideoAddr.getTitle());
        ShortAuthorRep shortAuthorRep = new ShortAuthorRep();
        shortAuthorRep.setUpUid(this.author.getUpUid());
        shortAuthorRep.setCreateFlag(this.author.isCreateFlag());
        shortAuthorRep.setUpAvatar(this.author.getUpAvatar());
        shortAuthorRep.setUpName(this.author.getUpName());
        shortAuthorRep.setRelation(this.author.getRelation());
        lVideoPage.setUpUser(shortAuthorRep);
        lVideoPage.setVodTagMaps(lVideoAddr.getTagDTOS());
        return lVideoPage;
    }
}
