package com.seven.movie.lvideo.mvp.presenter;

import android.content.Intent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonsdk.RunEnv;
import com.seven.movie.commonsdk.core.RouterHub.DialogComponent;
import com.seven.movie.commonsdk.core.RouterHub.LittleVideoComponent;
import com.seven.movie.commonsdk.core.RouterHub.LiveComponent;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.content.bean.LVideoAddr;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.live.bean.LiveActor;
import com.seven.movie.commonservice.live.service.LiveBizService;
import com.seven.movie.commonservice.lvideo.bean.UpUserStat;
import com.seven.movie.commonservice.lvideo.service.LVideoModelService;
import com.seven.movie.commonservice.player.bean.AddressInfoq;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.lvideo.mvp.contract.UpInfoFragmentContract$Model;
import com.seven.movie.lvideo.mvp.contract.UpInfoFragmentContract$View;
import com.seven.movie.lvideo.mvp.model.api.MultiBrandCtl;
import javax.inject.Inject;
import org.simple.eventbus.Subscriber;

@FragmentScope
public class UpInfoFragmentPresenter extends HLWBasePresenter<UpInfoFragmentContract$Model, UpInfoFragmentContract$View> {
    ShortAuthorRep author;
    private String location;
    private LVideoModelService mLVideoModelService;
    private LiveActor mLiveActor;
    private LiveBizService mLiveBizService;
    MultiBrandCtl multiBrandCtl;
    private PopupWindowService popupWindowService;
    UpUserStat userStat;

    @Inject
    public UpInfoFragmentPresenter(UpInfoFragmentContract$Model upInfoFragmentContract$Model, UpInfoFragmentContract$View upInfoFragmentContract$View) {
        super(upInfoFragmentContract$Model, upInfoFragmentContract$View);
    }

    public void init(Intent intent) {
        super.init(intent);
    }

    public void init() {
        super.init();
        this.multiBrandCtl = (MultiBrandCtl) RunEnv.getInstance().fetchMultiBrandCtl("com.seven.movie.lvideo");
        this.popupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(DialogComponent.POPUP_WINDOW_SERVICE);
        this.mLVideoModelService = (LVideoModelService) ARouterUtils.convertServiceForUri(LittleVideoComponent.LVIDEO_MODEL_SERVICE);
        this.mLiveBizService = (LiveBizService) ARouterUtils.convertServiceForUri(LiveComponent.LIVE_BIZ_SERVICE);
    }

    public void initData(Intent intent) {
        if (intent != null) {
            this.author = (ShortAuthorRep) intent.getParcelableExtra(ApiConstant.DATA);
            if (this.author == null) {
                this.author = new ShortAuthorRep("", 2011900, "最强Up主");
                this.author.setRelation(0);
            }
            ((UpInfoFragmentContract$View) this.mRootView).updateUpinfo(this.author);
            queryUpUserInfo();
            queryUpUserStat();
        }
    }

    public ShortAuthorRep getAuthor() {
        return this.author;
    }

    @Subscriber(tag = "attention_change")
    public void attentionChange(ShortAuthorRep shortAuthorRep) {
        this.author = shortAuthorRep;
        ((UpInfoFragmentContract$View) this.mRootView).updateUpinfo(this.author);
    }

    public void queryUpUserInfo() {
        ((UpInfoFragmentContract$Model) this.mModel).queryUpUserInfo(this.author.getUpUid()).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new UpInfoFragmentPresenter$1(this, this.mApplication));
    }

    public void queryUpUserStat() {
        ((UpInfoFragmentContract$Model) this.mModel).queryUpUserStat(this.author.getUpUid()).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new UpInfoFragmentPresenter$2(this, this.mApplication));
    }

    public void subscribeUser() {
        if (this.author.getRelation() != 1) {
            if (this.author.getRelation() != 3) {
                if (this.author.getRelation() == 0 || this.author.getRelation() == 2) {
                    ((UpInfoFragmentContract$Model) this.mModel).subscribeUpUser(this.author.getUpUid()).compose(compose(this.mApplication, this.mRootView)).subscribe(new UpInfoFragmentPresenter$4(this, this.mApplication));
                    return;
                }
                return;
            }
        }
        ((UpInfoFragmentContract$Model) this.mModel).unsubscribeUpUser(this.author.getUpUid()).compose(compose(this.mApplication, this.mRootView)).subscribe(new UpInfoFragmentPresenter$3(this, this.mApplication));
    }

    public void getLiveInfo(String str) {
        this.mLiveBizService.checkActorStatus(((UpInfoFragmentContract$View) this.mRootView).getHActivity(), str, new UpInfoFragmentPresenter$5(this));
    }

    public void openLiveHouse() {
        this.mLiveBizService.openLiveHouse(((UpInfoFragmentContract$View) this.mRootView).getHActivity(), this.mLiveActor.liveId);
    }

    public void showInfo() {
        String[] titles = this.multiBrandCtl.getTitles();
        ((UpInfoFragmentContract$View) this.mRootView).initInfoData(this.multiBrandCtl.getFragments(getAuthor().getUpUid()), titles);
    }

    public void rewardUp() {
        this.popupWindowService.rewardView(((UpInfoFragmentContract$View) this.mRootView).getHActivity(), this.author.getUpUid(), 0, new UpInfoFragmentPresenter$6(this));
    }

    public void playerVerify(int i) {
        ((UpInfoFragmentContract$View) this.mRootView).showDialog();
        AddressInfoq addressInfoq = new AddressInfoq();
        addressInfoq.setVodId(i);
        addressInfoq.setPlayType(2);
        this.mLVideoModelService.getPlayAddr(composeHasLoading(this.mRootView), addressInfoq, new UpInfoFragmentPresenter$7(this, i));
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
