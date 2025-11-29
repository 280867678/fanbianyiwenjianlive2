package com.seven.movie.user.mvp.presenter;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonres.utils.CharacterUtils;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.live.service.LiveBizService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.user.mvp.contract.ModifyNickNameContract;
import com.seven.movie.user.mvp.p113ui.activity.ModifyNickNameActivity;
import javax.inject.Inject;
import org.simple.eventbus.EventBus;

@ActivityScope
/* loaded from: classes6.dex */
public class ModifyNickNamePresenter extends HLWBasePresenter<ModifyNickNameContract.Model, ModifyNickNameContract.View> {
    private long currentTime = 0;
    private LiveBizService mLiveBizService = (LiveBizService) ARouterUtils.convertServiceForUri(RouterHub.LiveComponent.LIVE_BIZ_SERVICE);

    @Inject
    public ModifyNickNamePresenter(ModifyNickNameContract.Model model, ModifyNickNameContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Intent intent) {
        super.init(intent);
        this.mLiveBizService = (LiveBizService) ARouterUtils.convertServiceForUri(RouterHub.LiveComponent.LIVE_BIZ_SERVICE);
    }

    public static void startActivity(Context context) {
        context.startActivity(new Intent(context, ModifyNickNameActivity.class));
    }

    public void setUserNickname(final String str) {
        if (!CharacterUtils.isMaxNicknameNum(str)) {
            ((ModifyNickNameContract.View) this.mRootView).showMessage("最多输入8个汉字或16个字母数字");
        } else {
            ((ModifyNickNameContract.Model) this.mModel).setUserNickname(str).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber(this.mApplication) { // from class: com.seven.movie.user.mvp.presenter.ModifyNickNamePresenter.1
                @Override // com.seven.movie.common.net.ResultHandleSubscriber
                public void onSuccessHandler(Object obj) throws Exception {
                    ((ModifyNickNameContract.View) ((BasePresenter) ModifyNickNamePresenter.this).mRootView).modifyNicknameSuccess(str);
                    EventBus.getDefault().post(6, EventBusHub.REFRESH_USERINFO);
                    ModifyNickNamePresenter.this.mLiveBizService.onUpdateUserNickName(((ModifyNickNameContract.View) ((BasePresenter) ModifyNickNamePresenter.this).mRootView).getHActivity(), str);
                }
            });
        }
    }

    public void setRightTitleClick(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (System.currentTimeMillis() - this.currentTime > DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS) {
            this.currentTime = System.currentTimeMillis();
            setUserNickname(str);
            return;
        }
        ((ModifyNickNameContract.View) this.mRootView).showMessage("操作过快，请稍候再试");
    }
}
