package com.seven.movie.user.mvp.presenter;

import android.content.Intent;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.AvatarInfoCache;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.live.service.LiveBizService;
import com.seven.movie.commonservice.user.bean.Avatarp;
import com.seven.movie.commonservice.user.listener.AvatarListener;
import com.seven.movie.commonservice.user.service.AvatarServiceBizService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.user.mvp.adapter.AvatarAdapter;
import com.seven.movie.user.mvp.contract.AvatarContract;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;
import org.jetbrains.annotations.NotNull;
import org.simple.eventbus.EventBus;

@ActivityScope
/* loaded from: classes6.dex */
public class AvatarPresenter extends HLWBasePagePresenter<AvatarContract.Model, AvatarContract.View, List<Avatarp>> {
    private AvatarAdapter mAvatarAdapter;
    private LiveBizService mLiveBizService = (LiveBizService) ARouterUtils.convertServiceForUri(RouterHub.LiveComponent.LIVE_BIZ_SERVICE);
    AvatarServiceBizService mAvatarModelService = (AvatarServiceBizService) ARouterUtils.convertServiceForUri(RouterHub.USER_AVATAR_SERVICE_MODEL_SERVICEIMPL);

    @Inject
    public AvatarPresenter(AvatarContract.Model model, AvatarContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected BaseQuickAdapter providerAdapter() {
        this.mAvatarAdapter = new AvatarAdapter();
        this.mAvatarAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.seven.movie.user.mvp.presenter.-$$Lambda$AvatarPresenter$PN1UqTuH_CqH24RLWeAQw8POUXw
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                AvatarPresenter.this.lambda$providerAdapter$0$AvatarPresenter(baseQuickAdapter, view, i);
            }
        });
        return this.mAvatarAdapter;
    }

    public /* synthetic */ void lambda$providerAdapter$0$AvatarPresenter(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        if (i == 0) {
            this.mAvatarModelService.uploadAvatarIcon(new AvatarListener() { // from class: com.seven.movie.user.mvp.presenter.AvatarPresenter.1
                @Override // com.seven.movie.commonservice.user.listener.AvatarListener
                public void onFail(@NotNull String str) {
                }

                @Override // com.seven.movie.commonservice.user.listener.AvatarListener
                public void getAvatarPath(@NotNull String str) {
                    AvatarPresenter.this.setUserAvatar(str);
                }
            });
        } else if (!this.mAvatarAdapter.getData().get(i).isUsing()) {
            ((AvatarContract.View) this.mRootView).setRightEnable(true);
            handleData(this.mAvatarAdapter.getData(), i);
            this.mAvatarAdapter.notifyDataSetChanged();
        }
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected Observable exePageRequest() {
        return ((AvatarContract.Model) this.mModel).queryUserAvatar();
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Intent intent) {
        super.init(intent);
    }

    public void handleData(List<Avatarp> list, int i) {
        clearSelect(list);
        list.get(i).setSelect(true);
    }

    public List<Avatarp> clearSelect(List<Avatarp> list) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).isSelect()) {
                list.get(i).setSelect(false);
            }
        }
        return list;
    }

    public void initData(List<Avatarp> list, int i) {
        if (i != -1) {
            list.get(i).setUsing(true);
        }
    }

    public void setUserAvatar(final Object obj) {
        if (obj == null) {
            ((AvatarContract.View) this.mRootView).showMessage("请选择头像");
        } else {
            ((AvatarContract.Model) this.mModel).setUserAvatar(obj).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber(this.mApplication) { // from class: com.seven.movie.user.mvp.presenter.AvatarPresenter.2
                @Override // com.seven.movie.common.net.ResultHandleSubscriber
                public void onSuccessHandler(Object obj2) {
                    String str;
                    SessionUser sessionUser = SessionManager.getDefault().getSessionUser();
                    if (!(obj instanceof String)) {
                        str = AvatarPresenter.this.getSelectAvatarUrl();
                        sessionUser.setAvatarPath(str);
                        sessionUser.setAvatarId(AvatarPresenter.this.getSelectAvatarId().longValue());
                    } else if (obj2 != null) {
                        str = HImageConfig.getImgUrlOutside((String) obj2);
                        sessionUser.setAvatarPath(str);
                        sessionUser.setAvatarId(0L);
                    } else {
                        str = "";
                    }
                    SessionManager.getDefault().setSessionUser(sessionUser);
                    EventBus.getDefault().post(sessionUser, EventBusHub.AVATAR_URL);
                    AvatarPresenter.this.mLiveBizService.onUpdateUserAvatar(((AvatarContract.View) ((BasePresenter) AvatarPresenter.this).mRootView).getHActivity(), str);
                    AvatarInfoCache.INSTANCE.setUploadAvatar(true);
                    ((AvatarContract.View) ((BasePresenter) AvatarPresenter.this).mRootView).showMessage("头像修改成功");
                    ((AvatarContract.View) ((BasePresenter) AvatarPresenter.this).mRootView).killMyself();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public List convertPageData(List<Avatarp> list) {
        ((AvatarContract.View) this.mRootView).setRightEnable(false);
        Avatarp avatarp = new Avatarp();
        avatarp.setFirstIcon(true);
        list.add(0, avatarp);
        initData(list, getUsingAvatarId(Long.valueOf(SessionManager.getDefault().getSessionUser().getAvatarId()), list));
        return list;
    }

    public int getUsingAvatarId(Long l, List<Avatarp> list) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getAvatarId() == l.longValue()) {
                return i;
            }
        }
        return -1;
    }

    public int getSelectAvatarPosition() {
        if (this.mAvatarAdapter != null) {
            for (int i = 0; i < this.mAvatarAdapter.getData().size(); i++) {
                if (this.mAvatarAdapter.getData().get(i).isSelect()) {
                    return i;
                }
            }
        }
        return 0;
    }

    public Long getSelectAvatarId() {
        AvatarAdapter avatarAdapter = this.mAvatarAdapter;
        if (avatarAdapter != null) {
            return Long.valueOf(avatarAdapter.getData().get(getSelectAvatarPosition()).getAvatarId());
        }
        return 0L;
    }

    public String getSelectAvatarUrl() {
        AvatarAdapter avatarAdapter = this.mAvatarAdapter;
        return avatarAdapter != null ? HImageConfig.getImgUrlOutside(avatarAdapter.getData().get(getSelectAvatarPosition()).getAvatarPath()) : "";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public void loadPageEnd() {
        super.loadPageEnd();
        this.mStatusViewUse.showNoNextPage(4);
    }
}
