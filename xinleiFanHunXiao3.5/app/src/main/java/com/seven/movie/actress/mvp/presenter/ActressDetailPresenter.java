package com.seven.movie.actress.mvp.presenter;

import android.content.Intent;
import android.os.Bundle;
import androidx.core.content.ContextCompat;
import com.common.use.util.StringUtils;
import com.google.android.material.appbar.AppBarLayout;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.actress.C3623R;
import com.seven.movie.actress.mvp.contract.ActressDetailContract;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.value.Values;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.actress.bean.PActress;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.NetModelCallback;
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
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;
import timber.log.Timber;

@FragmentScope
/* loaded from: classes.dex */
public class ActressDetailPresenter extends HLWBasePresenter<ActressDetailContract.Model, ActressDetailContract.View> {
    public static final int ACTRESS = 3;
    public static final int MCN = 1;
    private static final int SCROLL_CHANGE_HEIGHT = 300;
    private static final int SCROLL_SEARCh_HEIGHT = 50;

    /* renamed from: UP */
    public static final int f1573UP = 2;
    private McnInfoDetailInfop data;
    private PActress pActress;
    private ContentModelService mContentModelService = (ContentModelService) ARouterUtils.convertServiceForUri(RouterHub.ContentComponent.CONTENT_SERVICE);
    private LVideoModelService lVideoModelService = (LVideoModelService) ARouterUtils.convertServiceForUri(RouterHub.LittleVideoComponent.LVIDEO_MODEL_SERVICE);

    @Inject
    public ActressDetailPresenter(ActressDetailContract.Model model, ActressDetailContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Intent intent) {
        super.init(intent);
        if (intent != null) {
            this.pActress = (PActress) intent.getParcelableExtra(EventBusHub.ARGS_ACTRESS_INFO);
            this.mContentModelService.initModelService(this.mRepositoryManager);
            Timber.Tree tag = Timber.tag("TTT");
            tag.mo18i("name:" + this.pActress.getName(), new Object[0]);
            showAvIntro(this.pActress);
        }
    }

    public void showAvIntro(PActress pActress) {
        int moduleType = pActress.getModuleType();
        if (moduleType == 8) {
            ((ActressDetailContract.View) this.mRootView).showMCNIntro(pActress.toMcnInfo());
            ((ActressDetailContract.View) this.mRootView).setSearchHit("输入标题查找该机构发布的影片");
            queryModuleUpInfo(pActress.getId(), 1);
        } else if (moduleType != 9) {
            ((ActressDetailContract.View) this.mRootView).showAVIntro(pActress);
            ((ActressDetailContract.View) this.mRootView).setSearchHit("输入标题查找该女优出演的影片");
            queryFemaleById(pActress.getId());
        } else {
            ((ActressDetailContract.View) this.mRootView).showUpIntro(pActress.toMcnInfo());
            ((ActressDetailContract.View) this.mRootView).setSearchHit("输入标题查找该UP主发布的影片");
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
        List<Integer> asList = Arrays.asList(Integer.valueOf(this.pActress.getId()));
        DeleteLikeq deleteLikeq = new DeleteLikeq();
        deleteLikeq.setId(asList);
        deleteLikeq.setLikesType(3);
        this.mContentModelService.deleteCollect(compose(this.mApplication, this.mRootView), new NetModelCallback<Boolean>() { // from class: com.seven.movie.actress.mvp.presenter.ActressDetailPresenter.1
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
                ActressDetailPresenter.this.pActress.setIsLike(false);
                ActressDetailPresenter.this.showCollectStatus(false);
                EventBus.getDefault().post(1, EventBusHub.COLLECT.COLLECT_ACTION_ACTRESS_PAGE);
            }
        }, deleteLikeq);
    }

    public void addLike() {
        Likeq likeq = new Likeq();
        PActress pActress = this.pActress;
        if (pActress != null) {
            likeq.setId(Integer.valueOf(pActress.getId()));
        }
        likeq.setLikesType(3);
        this.mContentModelService.addCollect(compose(this.mApplication, this.mRootView), new NetModelCallback<Boolean>() { // from class: com.seven.movie.actress.mvp.presenter.ActressDetailPresenter.2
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
                ActressDetailPresenter.this.pActress.setIsLike(true);
                ActressDetailPresenter.this.showCollectStatus(true);
                EventBus.getDefault().post(1, EventBusHub.COLLECT.COLLECT_ACTION_ACTRESS_PAGE);
            }
        }, likeq);
    }

    public void queryFemaleById(int i) {
        ((ActressDetailContract.Model) this.mModel).queryFemaleById(i).compose(compose(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<PActress>(this.mApplication) { // from class: com.seven.movie.actress.mvp.presenter.ActressDetailPresenter.3
            public void onSuccessHandler(PActress pActress) throws Exception {
                pActress.setModuleType(ActressDetailPresenter.this.pActress.getModuleType());
                ActressDetailPresenter.this.pActress = pActress;
                ((ActressDetailContract.View) ((BasePresenter) ActressDetailPresenter.this).mRootView).showAVIntro(pActress);
            }
        });
    }

    public void queryModuleUpInfo(int i, final int i2) {
        McnInfoDetailInfoq mcnInfoDetailInfoq = new McnInfoDetailInfoq();
        mcnInfoDetailInfoq.setObjId(i);
        mcnInfoDetailInfoq.setQueryType(1);
        mcnInfoDetailInfoq.setType(i2);
        this.mContentModelService.queryModuleUpInfo(composeNoLoading(), new NetModelCallback<McnInfoDetailInfop>() { // from class: com.seven.movie.actress.mvp.presenter.ActressDetailPresenter.4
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

            public void onSuccess(McnInfoDetailInfop mcnInfoDetailInfop) {
                ActressDetailPresenter.this.data = mcnInfoDetailInfop;
                int i3 = i2;
                if (i3 == 1) {
                    ((ActressDetailContract.View) ((BasePresenter) ActressDetailPresenter.this).mRootView).showMCNIntro(mcnInfoDetailInfop);
                } else if (i3 == 2) {
                    ((ActressDetailContract.View) ((BasePresenter) ActressDetailPresenter.this).mRootView).showUpIntro(mcnInfoDetailInfop);
                }
            }
        }, mcnInfoDetailInfoq);
    }

    public void setScrollChange(AppBarLayout appBarLayout, int i, int i2) {
        if (appBarLayout.getTotalScrollRange() - Math.abs(i) < 300 && appBarLayout.getTotalScrollRange() - Math.abs(i) != 0) {
            ((ActressDetailContract.View) this.mRootView).showSearchBtn(false);
            ((ActressDetailContract.View) this.mRootView).setTitleBackgroundResource(i2);
            ((ActressDetailContract.View) this.mRootView).setTitleAlpha((appBarLayout.getTotalScrollRange() - Math.abs(i)) / 300.0f);
            ((ActressDetailContract.View) this.mRootView).setTitleText(getTitle());
            ((ActressDetailContract.View) this.mRootView).showLine(false);
            V v = this.mRootView;
            ((ActressDetailContract.View) v).setActressBackgroundColor(ContextCompat.getColor(((ActressDetailContract.View) v).getActivity(), C3623R.C3626color.bg_color));
            ((ActressDetailContract.View) this.mRootView).setTitleWhiteColor();
            ((ActressDetailContract.View) this.mRootView).setBackWhiteIcon();
        } else if (appBarLayout.getTotalScrollRange() - Math.abs(i) == 0) {
            ((ActressDetailContract.View) this.mRootView).showSearchBtn(true);
            V v2 = this.mRootView;
            ((ActressDetailContract.View) v2).setTitleBackgroundColor(((ActressDetailContract.View) v2).getActivity().getResources().getColor(C3623R.C3626color.public_white));
            ((ActressDetailContract.View) this.mRootView).setTitleAlpha(1.0f);
            ((ActressDetailContract.View) this.mRootView).showLine(true);
            V v3 = this.mRootView;
            ((ActressDetailContract.View) v3).setActressBackgroundColor(ContextCompat.getColor(((ActressDetailContract.View) v3).getActivity(), C3623R.C3626color.public_white));
            ((ActressDetailContract.View) this.mRootView).setTitleText(StringUtils.valueOrEmpty(this.pActress.getName()));
            ((ActressDetailContract.View) this.mRootView).setTitleBlackColor();
            ((ActressDetailContract.View) this.mRootView).setBackBlackIcon();
        } else {
            ((ActressDetailContract.View) this.mRootView).setTitleAlpha(1.0f);
        }
    }

    public void doFellow(final McnInfoDetailInfop mcnInfoDetailInfop) {
        if (mcnInfoDetailInfop != null) {
            ShortAuthorRep shortAuthorRep = new ShortAuthorRep(StringUtils.emptyString(mcnInfoDetailInfop.getHeadImgPath()), mcnInfoDetailInfop.getObjId(), StringUtils.emptyString(mcnInfoDetailInfop.getObjName()));
            shortAuthorRep.setRelation(mcnInfoDetailInfop.isLike() ? 1 : 0);
            this.lVideoModelService.subscribeUpUser(composeNoLoading(), shortAuthorRep, new NetModelCallback<ShortAuthorRep>() { // from class: com.seven.movie.actress.mvp.presenter.ActressDetailPresenter.5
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

                public void onSuccess(ShortAuthorRep shortAuthorRep2) {
                    McnInfoDetailInfop mcnInfoDetailInfop2 = mcnInfoDetailInfop;
                    mcnInfoDetailInfop2.setLike(!mcnInfoDetailInfop2.isLike());
                    ActressDetailPresenter.this.showCollectStatus(mcnInfoDetailInfop.isLike());
                }
            });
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
            ((ActressDetailContract.View) this.mRootView).collected(getCollectText(true));
        } else {
            ((ActressDetailContract.View) this.mRootView).cancelCollect(getCollectText(false));
        }
    }

    public String getTitle() {
        int moduleType = this.pActress.getModuleType();
        if (moduleType != 2) {
            return moduleType != 8 ? moduleType != 9 ? "" : "UP主介绍" : "机构介绍";
        }
        return Values.getInstance().getActressInfo();
    }

    public String getCollectText(boolean z) {
        return this.pActress.getModuleType() != 2 ? z ? "已关注" : "关注" : z ? "已收藏" : "收藏";
    }

    public void startMcn() {
        int i;
        int i2;
        int moduleType = this.pActress.getModuleType();
        if (moduleType == 8) {
            i2 = 0;
            i = this.pActress.getId();
        } else if (moduleType != 9) {
            i2 = 2;
            i = this.pActress.getId();
        } else {
            i2 = 1;
            i = this.pActress.getId();
        }
        StartActivityUtils.startSearchMcn(i2, i);
    }

    @Subscriber(tag = EventBusHub.SVIDEO.ATTENTION_CHANGE)
    public void attentionChange(ShortAuthorRep shortAuthorRep) {
        if (this.data != null && shortAuthorRep.getUpUid() == this.data.getObjId()) {
            showCollectStatus(shortAuthorRep.isNotice());
        }
    }
}
