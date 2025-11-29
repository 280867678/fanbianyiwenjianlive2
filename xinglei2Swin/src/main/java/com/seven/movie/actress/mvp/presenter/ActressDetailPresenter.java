package com.seven.movie.actress.mvp.presenter;

import android.content.Intent;
import android.os.Bundle;
import androidx.core.content.ContextCompat;
import com.common.use.util.StringUtils;
import com.google.android.material.appbar.AppBarLayout;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.actress.R;
import com.seven.movie.actress.mvp.contract.ActressDetailContract$Model;
import com.seven.movie.actress.mvp.contract.ActressDetailContract$View;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.value.Values;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub.ContentComponent;
import com.seven.movie.commonsdk.core.RouterHub.LittleVideoComponent;
import com.seven.movie.commonservice.actress.bean.PActress;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.content.bean.DeleteLikeq;
import com.seven.movie.commonservice.content.bean.Likeq;
import com.seven.movie.commonservice.content.bean.McnInfoDetailInfop;
import com.seven.movie.commonservice.content.bean.McnInfoDetailInfoq;
import com.seven.movie.commonservice.content.service.ContentModelService;
import com.seven.movie.commonservice.lvideo.service.LVideoModelService;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.commonservice.utils.ARouterUtils;
import java.util.Arrays;
import java.util.List;
import javax.inject.Inject;
import org.simple.eventbus.Subscriber;
import timber.log.Timber;

@FragmentScope
public class ActressDetailPresenter extends HLWBasePresenter<ActressDetailContract$Model, ActressDetailContract$View> {
    public static final int ACTRESS = 3;
    public static final int MCN = 1;
    private static final int SCROLL_CHANGE_HEIGHT = 300;
    private static final int SCROLL_SEARCh_HEIGHT = 50;
    public static final int UP = 2;
    private McnInfoDetailInfop data;
    private LVideoModelService lVideoModelService = ((LVideoModelService) ARouterUtils.convertServiceForUri(LittleVideoComponent.LVIDEO_MODEL_SERVICE));
    private ContentModelService mContentModelService = ((ContentModelService) ARouterUtils.convertServiceForUri(ContentComponent.CONTENT_SERVICE));
    private PActress pActress;

    @Inject
    public ActressDetailPresenter(ActressDetailContract$Model actressDetailContract$Model, ActressDetailContract$View actressDetailContract$View) {
        super(actressDetailContract$Model, actressDetailContract$View);
    }

    public void init(Intent intent) {
        super.init(intent);
        if (intent != null) {
            this.pActress = (PActress) intent.getParcelableExtra(EventBusHub.ARGS_ACTRESS_INFO);
            this.mContentModelService.initModelService(this.mRepositoryManager);
            intent = Timber.tag("TTT");
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("name:");
            stringBuilder.append(this.pActress.getName());
            intent.i(stringBuilder.toString(), new Object[0]);
            showAvIntro(this.pActress);
        }
    }

    public void showAvIntro(PActress pActress) {
        int moduleType = pActress.getModuleType();
        if (moduleType == 8) {
            ((ActressDetailContract$View) this.mRootView).showMCNIntro(pActress.toMcnInfo());
            ((ActressDetailContract$View) this.mRootView).setSearchHit("输入标题查找该机构发布的影片");
            queryModuleUpInfo(pActress.getId(), 1);
        } else if (moduleType != 9) {
            ((ActressDetailContract$View) this.mRootView).showAVIntro(pActress);
            ((ActressDetailContract$View) this.mRootView).setSearchHit("输入标题查找该女优出演的影片");
            queryFemaleById(pActress.getId());
        } else {
            ((ActressDetailContract$View) this.mRootView).showUpIntro(pActress.toMcnInfo());
            ((ActressDetailContract$View) this.mRootView).setSearchHit("输入标题查找该UP主发布的影片");
            queryModuleUpInfo(pActress.getId(), 2);
        }
    }

    public void collectActress() {
        PActress pActress = this.pActress;
        if (pActress == null) {
            return;
        }
        if (pActress.getModuleType() != 2) {
            doFellow(this.data);
        } else if (!SessionManager.getDefault().isLogin()) {
            StartActivityUtils.login();
        } else if (this.pActress.isIsLike()) {
            removeLike();
        } else {
            addLike();
        }
    }

    public void removeLike() {
        List asList = Arrays.asList(new Integer[]{Integer.valueOf(this.pActress.getId())});
        DeleteLikeq deleteLikeq = new DeleteLikeq();
        deleteLikeq.setId(asList);
        deleteLikeq.setLikesType(3);
        this.mContentModelService.deleteCollect(compose(this.mApplication, this.mRootView), new ActressDetailPresenter$1(this), deleteLikeq);
    }

    public void addLike() {
        Likeq likeq = new Likeq();
        PActress pActress = this.pActress;
        if (pActress != null) {
            likeq.setId(Integer.valueOf(pActress.getId()));
        }
        likeq.setLikesType(3);
        this.mContentModelService.addCollect(compose(this.mApplication, this.mRootView), new ActressDetailPresenter$2(this), likeq);
    }

    public void queryFemaleById(int i) {
        ((ActressDetailContract$Model) this.mModel).queryFemaleById(i).compose(compose(this.mApplication, this.mRootView)).subscribe(new ActressDetailPresenter$3(this, this.mApplication));
    }

    public void queryModuleUpInfo(int i, int i2) {
        McnInfoDetailInfoq mcnInfoDetailInfoq = new McnInfoDetailInfoq();
        mcnInfoDetailInfoq.setObjId(i);
        mcnInfoDetailInfoq.setQueryType(1);
        mcnInfoDetailInfoq.setType(i2);
        this.mContentModelService.queryModuleUpInfo(composeNoLoading(), new ActressDetailPresenter$4(this, i2), mcnInfoDetailInfoq);
    }

    public void setScrollChange(AppBarLayout appBarLayout, int i, int i2) {
        if (appBarLayout.getTotalScrollRange() - Math.abs(i) < 300 && appBarLayout.getTotalScrollRange() - Math.abs(i) != 0) {
            appBarLayout = ((float) (appBarLayout.getTotalScrollRange() - Math.abs(i))) / 1133903872;
            ((ActressDetailContract$View) this.mRootView).showSearchBtn(false);
            ((ActressDetailContract$View) this.mRootView).setTitleBackgroundResource(i2);
            ((ActressDetailContract$View) this.mRootView).setTitleAlpha(appBarLayout);
            ((ActressDetailContract$View) this.mRootView).setTitleText(getTitle());
            ((ActressDetailContract$View) this.mRootView).showLine(false);
            appBarLayout = this.mRootView;
            ((ActressDetailContract$View) appBarLayout).setActressBackgroundColor(ContextCompat.getColor(((ActressDetailContract$View) appBarLayout).getActivity(), R.color.bg_color));
            ((ActressDetailContract$View) this.mRootView).setTitleWhiteColor();
            ((ActressDetailContract$View) this.mRootView).setBackWhiteIcon();
        } else if (appBarLayout.getTotalScrollRange() - Math.abs(i) == null) {
            ((ActressDetailContract$View) this.mRootView).showSearchBtn(true);
            appBarLayout = this.mRootView;
            ((ActressDetailContract$View) appBarLayout).setTitleBackgroundColor(((ActressDetailContract$View) appBarLayout).getActivity().getResources().getColor(R.color.public_white));
            ((ActressDetailContract$View) this.mRootView).setTitleAlpha(1.0f);
            ((ActressDetailContract$View) this.mRootView).showLine(true);
            appBarLayout = this.mRootView;
            ((ActressDetailContract$View) appBarLayout).setActressBackgroundColor(ContextCompat.getColor(((ActressDetailContract$View) appBarLayout).getActivity(), R.color.public_white));
            ((ActressDetailContract$View) this.mRootView).setTitleText(StringUtils.valueOrEmpty(this.pActress.getName()));
            ((ActressDetailContract$View) this.mRootView).setTitleBlackColor();
            ((ActressDetailContract$View) this.mRootView).setBackBlackIcon();
        } else {
            ((ActressDetailContract$View) this.mRootView).setTitleAlpha(1.0f);
        }
    }

    public void doFellow(McnInfoDetailInfop mcnInfoDetailInfop) {
        if (mcnInfoDetailInfop != null) {
            ShortAuthorRep shortAuthorRep = new ShortAuthorRep(StringUtils.emptyString(mcnInfoDetailInfop.getHeadImgPath()), mcnInfoDetailInfop.getObjId(), StringUtils.emptyString(mcnInfoDetailInfop.getObjName()));
            shortAuthorRep.setRelation(mcnInfoDetailInfop.isLike());
            this.lVideoModelService.subscribeUpUser(composeNoLoading(), shortAuthorRep, new ActressDetailPresenter$5(this, mcnInfoDetailInfop));
        }
    }

    public void setCollectionOnClick() {
        collectActress();
    }

    public void startUpInfo() {
        Bundle bundle = new Bundle();
        bundle.putParcelable(ApiConstant.DATA, new ShortAuthorRep(StringUtils.emptyString(this.pActress.getHeadImg()), this.pActress.getId(), StringUtils.emptyString(this.pActress.getName())));
        bundle.putInt("type", 1);
        StartActivityUtils.upInfo(bundle);
    }

    public void showCollectStatus(boolean z) {
        if (z) {
            ((ActressDetailContract$View) this.mRootView).collected(getCollectText(true));
        } else {
            ((ActressDetailContract$View) this.mRootView).cancelCollect(getCollectText(false));
        }
    }

    public String getTitle() {
        int moduleType = this.pActress.getModuleType();
        if (moduleType == 2) {
            return Values.getInstance().getActressInfo();
        }
        if (moduleType != 8) {
            return moduleType != 9 ? "" : "UP主介绍";
        } else {
            return "机构介绍";
        }
    }

    public String getCollectText(boolean z) {
        return this.pActress.getModuleType() != 2 ? z ? "已关注" : "关注" : z ? "已收藏" : "收藏";
    }

    public void startMcn() {
        int id;
        int moduleType = this.pActress.getModuleType();
        if (moduleType == 8) {
            moduleType = 0;
            id = this.pActress.getId();
        } else if (moduleType != 9) {
            moduleType = 2;
            id = this.pActress.getId();
        } else {
            moduleType = 1;
            id = this.pActress.getId();
        }
        StartActivityUtils.startSearchMcn(moduleType, id);
    }

    @Subscriber(tag = "attention_change")
    public void attentionChange(ShortAuthorRep shortAuthorRep) {
        if (this.data != null && shortAuthorRep.getUpUid() == this.data.getObjId()) {
            showCollectStatus(shortAuthorRep.isNotice());
        }
    }
}
