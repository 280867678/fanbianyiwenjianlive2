package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import com.common.use.util.StringUtils;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.user.bean.UserInfop;
import com.seven.movie.commonservice.wallet.bean.Sharep;
import com.seven.movie.user.mvp.contract.PromotionShareContract;
import com.seven.movie.user.mvp.model.entity.rep.EveryDayTaskp;
import com.seven.movie.user.mvp.model.entity.rep.FunctionInfoTaskp;
import com.seven.movie.user.mvp.model.entity.rep.FunctionInfop;
import com.seven.movie.user.mvp.p113ui.activity.PromotionShareActivity;
import java.util.List;
import javax.inject.Inject;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;
import org.simple.eventbus.EventBus;

@ActivityScope
/* loaded from: classes6.dex */
public class PromotionSharePresenter extends HLWBasePresenter<PromotionShareContract.Model, PromotionShareContract.View> {
    @Inject
    AppManager mAppManager;
    @Inject
    Application mApplication;
    @Inject
    RxErrorHandler mErrorHandler;
    @Inject
    ImageLoader mImageLoader;

    public int getIamgeResId(int i) {
        return 0;
    }

    @Inject
    public PromotionSharePresenter(PromotionShareContract.Model model, PromotionShareContract.View view) {
        super(model, view);
    }

    public static void startActivity(Context context) {
        context.startActivity(new Intent(context, PromotionShareActivity.class));
    }

    public void getFunctionInfo() {
        ((PromotionShareContract.Model) this.mModel).getFunctionInfo().compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<FunctionInfoTaskp>(this.mApplication) { // from class: com.seven.movie.user.mvp.presenter.PromotionSharePresenter.1
            public void onSuccessHandler(FunctionInfoTaskp functionInfoTaskp) throws Exception {
                List<FunctionInfop> functionPromotionConfigDTO = functionInfoTaskp.getFunctionPromotionConfigDTO();
                if (functionPromotionConfigDTO != null && functionPromotionConfigDTO.size() > 0) {
                    ((PromotionShareContract.View) ((BasePresenter) PromotionSharePresenter.this).mRootView).setData(functionPromotionConfigDTO);
                    PromotionSharePresenter.this.invitationLevel(functionPromotionConfigDTO);
                }
            }
        });
    }

    public void getEveryDayTaskInfo() {
        ((PromotionShareContract.Model) this.mModel).getEveryDayTaskInfo().compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<List<EveryDayTaskp>>(this.mApplication) { // from class: com.seven.movie.user.mvp.presenter.PromotionSharePresenter.2
            public void onSuccessHandler(List<EveryDayTaskp> list) throws Exception {
                ((PromotionShareContract.View) ((BasePresenter) PromotionSharePresenter.this).mRootView).setTaskData(list);
            }
        });
    }

    public void queryShareAddr(String str) {
        ((PromotionShareContract.Model) this.mModel).queryShareAddr(str).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<Sharep>(this.mApplication) { // from class: com.seven.movie.user.mvp.presenter.PromotionSharePresenter.3
            public void onSuccessHandler(Sharep sharep) throws Exception {
                if (sharep != null) {
                    ((PromotionShareContract.View) ((BasePresenter) PromotionSharePresenter.this).mRootView).shareUrl(StringUtils.emptyString(sharep.getShortAddr()));
                } else {
                    ((PromotionShareContract.View) ((BasePresenter) PromotionSharePresenter.this).mRootView).showMessage("分享失败");
                }
            }
        });
    }

    public void getUserInfo() {
        ((PromotionShareContract.Model) this.mModel).getUserInfo().compose(compose(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<UserInfop>(this.mApplication) { // from class: com.seven.movie.user.mvp.presenter.PromotionSharePresenter.4
            public void onSuccessHandler(UserInfop userInfop) throws Exception {
                if (userInfop.getUserDetail() != null) {
                    SessionManager.getDefault().setSessionUser(userInfop.getUserDetail());
                    EventBus.getDefault().post("", EventBusHub.REFRESH_USERINFO_UI);
                    ((PromotionShareContract.View) ((BasePresenter) PromotionSharePresenter.this).mRootView).refreshData();
                    PromotionSharePresenter.this.getFunctionInfo();
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                ((PromotionShareContract.View) ((BasePresenter) PromotionSharePresenter.this).mRootView).showMessage("数据请求失败");
            }
        });
    }

    public void invitationLevel(List<FunctionInfop> list) {
        float f;
        SessionUser sessionUser = SessionManager.getDefault().getSessionUser();
        float size = 100 / (list.size() - 1);
        int invitationLevel = sessionUser.getInvitationLevel();
        if (invitationLevel < 0 || sessionUser.isTopLevel()) {
            f = 0.0f;
        } else {
            f = ((sessionUser.getInvitationCount() - list.get(invitationLevel).getInviteNumber()) * size) / list.get(invitationLevel + 1).getInviteNumber();
        }
        ((PromotionShareContract.View) this.mRootView).setPercent(invitationLevel, (int) ((invitationLevel * size) + f));
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void onDestroy() {
        super.onDestroy();
        this.mErrorHandler = null;
        this.mAppManager = null;
        this.mImageLoader = null;
        this.mApplication = null;
    }
}
