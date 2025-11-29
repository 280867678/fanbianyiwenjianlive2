package com.seven.movie.lvideo.mvp.presenter;

import android.content.Intent;
import android.view.View;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.lvideo.bean.LevelDataBean;
import com.seven.movie.commonservice.lvideo.bean.UploadInfoConfig;
import com.seven.movie.commonservice.lvideo.service.LVideoModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.lvideo.mvp.contract.LevelCenterContract;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.Subscriber;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0013\u001a\u00020\u0012J\u0012\u0010\u0014\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0019H\u0007J\b\u0010\u001a\u001a\u00020\u0012H\u0002R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001b"}, m104d2 = {"Lcom/seven/movie/lvideo/mvp/presenter/LevelCenterPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/lvideo/mvp/contract/LevelCenterContract$Model;", "Lcom/seven/movie/lvideo/mvp/contract/LevelCenterContract$View;", "model", "rootView", "(Lcom/seven/movie/lvideo/mvp/contract/LevelCenterContract$Model;Lcom/seven/movie/lvideo/mvp/contract/LevelCenterContract$View;)V", "levelDataBean", "Lcom/seven/movie/commonservice/lvideo/bean/LevelDataBean;", "mJumpDialog", "Lcom/seven/movie/commonres/widget/dialog/JumpDialog;", "getMJumpDialog", "()Lcom/seven/movie/commonres/widget/dialog/JumpDialog;", "setMJumpDialog", "(Lcom/seven/movie/commonres/widget/dialog/JumpDialog;)V", "mLVideoModelService", "Lcom/seven/movie/commonservice/lvideo/service/LVideoModelService;", "creatorApplication", "", "getUploadConfig", "init", "dataIntent", "Landroid/content/Intent;", "refreshUserInfo", "status", "", "upLevelCenter", "module_little_video_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
@ActivityScope
/* loaded from: classes.dex */
public final class LevelCenterPresenter extends HLWBasePresenter<LevelCenterContract.Model, LevelCenterContract.View> {
    private LevelDataBean levelDataBean;
    @Nullable
    private JumpDialog mJumpDialog;
    private LVideoModelService mLVideoModelService;

    public static final /* synthetic */ LevelCenterContract.View access$getMRootView$p(LevelCenterPresenter levelCenterPresenter) {
        return (LevelCenterContract.View) levelCenterPresenter.mRootView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public LevelCenterPresenter(@NotNull LevelCenterContract.Model model, @NotNull LevelCenterContract.View rootView) {
        super(model, rootView);
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }

    @Nullable
    public final JumpDialog getMJumpDialog() {
        return this.mJumpDialog;
    }

    public final void setMJumpDialog(@Nullable JumpDialog jumpDialog) {
        this.mJumpDialog = jumpDialog;
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(@Nullable Intent intent) {
        super.init(intent);
        Object convertServiceForUri = ARouterUtils.convertServiceForUri(RouterHub.LittleVideoComponent.LVIDEO_MODEL_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri, "ARouterUtils.convertServ…ent.LVIDEO_MODEL_SERVICE)");
        this.mLVideoModelService = (LVideoModelService) convertServiceForUri;
        LVideoModelService lVideoModelService = this.mLVideoModelService;
        if (lVideoModelService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLVideoModelService");
        }
        lVideoModelService.initModelService(this.mRepositoryManager);
        upLevelCenter();
    }

    private final void upLevelCenter() {
        LVideoModelService lVideoModelService = this.mLVideoModelService;
        if (lVideoModelService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLVideoModelService");
        }
        lVideoModelService.upLevelCenter(composeHasLoading(this.mRootView), new NetModelCallback<LevelDataBean>() { // from class: com.seven.movie.lvideo.mvp.presenter.LevelCenterPresenter$upLevelCenter$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@Nullable String str) {
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(@Nullable LevelDataBean levelDataBean) {
                LevelCenterPresenter.this.levelDataBean = levelDataBean;
                LevelCenterPresenter.access$getMRootView$p(LevelCenterPresenter.this).setData(levelDataBean);
            }
        });
    }

    public final void creatorApplication() {
        List<Integer> worksNum;
        List<Integer> worksNum2;
        if (StartActivityUtils.isLogin("申请创作者,请先登录")) {
            LevelDataBean levelDataBean = this.levelDataBean;
            List<String> list = null;
            Integer valueOf = (levelDataBean == null || (worksNum2 = levelDataBean.getWorksNum()) == null) ? null : Integer.valueOf(worksNum2.size());
            Intrinsics.checkNotNull(valueOf);
            if (valueOf.intValue() >= 2) {
                LevelDataBean levelDataBean2 = this.levelDataBean;
                Integer valueOf2 = (levelDataBean2 == null || (worksNum = levelDataBean2.getWorksNum()) == null) ? null : Integer.valueOf(worksNum.size());
                Intrinsics.checkNotNull(valueOf2);
                if (valueOf2.intValue() >= 2) {
                    LevelDataBean levelDataBean3 = this.levelDataBean;
                    List<Integer> worksNum3 = levelDataBean3 != null ? levelDataBean3.getWorksNum() : null;
                    Intrinsics.checkNotNull(worksNum3);
                    int intValue = worksNum3.get(0).intValue();
                    LevelDataBean levelDataBean4 = this.levelDataBean;
                    List<Integer> worksNum4 = levelDataBean4 != null ? levelDataBean4.getWorksNum() : null;
                    Intrinsics.checkNotNull(worksNum4);
                    Integer num = worksNum4.get(1);
                    Intrinsics.checkNotNullExpressionValue(num, "levelDataBean?.worksNum!![1]");
                    if (intValue < num.intValue()) {
                        V mRootView = this.mRootView;
                        Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
                        this.mJumpDialog = new JumpDialog(((LevelCenterContract.View) mRootView).getHActivity());
                        JumpDialog jumpDialog = this.mJumpDialog;
                        if (jumpDialog != null) {
                            jumpDialog.setTtitle("作品数量不足");
                        }
                        JumpDialog jumpDialog2 = this.mJumpDialog;
                        if (jumpDialog2 != null) {
                            jumpDialog2.setContent("是否前往上传新作品");
                        }
                        JumpDialog jumpDialog3 = this.mJumpDialog;
                        if (jumpDialog3 != null) {
                            jumpDialog3.setLeftText("取消");
                        }
                        JumpDialog jumpDialog4 = this.mJumpDialog;
                        if (jumpDialog4 != null) {
                            jumpDialog4.setRightText("立即前往");
                        }
                        JumpDialog jumpDialog5 = this.mJumpDialog;
                        if (jumpDialog5 != null) {
                            jumpDialog5.onConfirmClickListener(new View.OnClickListener() { // from class: com.seven.movie.lvideo.mvp.presenter.LevelCenterPresenter$creatorApplication$1
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    LevelCenterPresenter.this.getUploadConfig();
                                }
                            });
                        }
                        JumpDialog jumpDialog6 = this.mJumpDialog;
                        if (jumpDialog6 != null) {
                            jumpDialog6.show();
                            return;
                        }
                        return;
                    }
                    LevelDataBean levelDataBean5 = this.levelDataBean;
                    List<String> likesNum = levelDataBean5 != null ? levelDataBean5.getLikesNum() : null;
                    Intrinsics.checkNotNull(likesNum);
                    String str = likesNum.get(0);
                    Intrinsics.checkNotNullExpressionValue(str, "levelDataBean?.likesNum!![0]");
                    int parseInt = Integer.parseInt(str);
                    LevelDataBean levelDataBean6 = this.levelDataBean;
                    if (levelDataBean6 != null) {
                        list = levelDataBean6.getLikesNum();
                    }
                    Intrinsics.checkNotNull(list);
                    String str2 = list.get(1);
                    Intrinsics.checkNotNullExpressionValue(str2, "levelDataBean?.likesNum!![1]");
                    if (parseInt < Integer.parseInt(str2)) {
                        V mRootView2 = this.mRootView;
                        Intrinsics.checkNotNullExpressionValue(mRootView2, "mRootView");
                        this.mJumpDialog = new JumpDialog(((LevelCenterContract.View) mRootView2).getHActivity());
                        JumpDialog jumpDialog7 = this.mJumpDialog;
                        if (jumpDialog7 != null) {
                            jumpDialog7.setTtitle("被赞数不足");
                        }
                        JumpDialog jumpDialog8 = this.mJumpDialog;
                        if (jumpDialog8 != null) {
                            jumpDialog8.setContent("是否前往上传新作品");
                        }
                        JumpDialog jumpDialog9 = this.mJumpDialog;
                        if (jumpDialog9 != null) {
                            jumpDialog9.setLeftText("取消");
                        }
                        JumpDialog jumpDialog10 = this.mJumpDialog;
                        if (jumpDialog10 != null) {
                            jumpDialog10.setRightText("立即前往");
                        }
                        JumpDialog jumpDialog11 = this.mJumpDialog;
                        if (jumpDialog11 != null) {
                            jumpDialog11.onConfirmClickListener(new View.OnClickListener() { // from class: com.seven.movie.lvideo.mvp.presenter.LevelCenterPresenter$creatorApplication$2
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    LevelCenterPresenter.this.getUploadConfig();
                                }
                            });
                        }
                        JumpDialog jumpDialog12 = this.mJumpDialog;
                        if (jumpDialog12 != null) {
                            jumpDialog12.show();
                            return;
                        }
                        return;
                    }
                    LVideoModelService lVideoModelService = this.mLVideoModelService;
                    if (lVideoModelService == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mLVideoModelService");
                    }
                    lVideoModelService.creatorApplication(composeHasLoading(this.mRootView), new NetModelCallback<LevelDataBean>() { // from class: com.seven.movie.lvideo.mvp.presenter.LevelCenterPresenter$creatorApplication$3
                        @Override // com.seven.movie.commonservice.common.NetModelCallback
                        public /* synthetic */ void onError(Throwable th) {
                            NetModelCallback.CC.$default$onError(this, th);
                        }

                        @Override // com.seven.movie.commonservice.common.NetModelCallback
                        public /* synthetic */ void onFail(String str3, String str4) {
                            NetModelCallback.CC.$default$onFail(this, str3, str4);
                        }

                        public void onSuccess(@Nullable LevelDataBean levelDataBean7) {
                            LevelDataBean levelDataBean8;
                            LevelDataBean levelDataBean9;
                            LevelCenterPresenter.access$getMRootView$p(LevelCenterPresenter.this).showMessage("申请成功，正在等待审核");
                            levelDataBean8 = LevelCenterPresenter.this.levelDataBean;
                            if (levelDataBean8 != null) {
                                levelDataBean8.setApplicationState(1);
                            }
                            LevelCenterContract.View access$getMRootView$p = LevelCenterPresenter.access$getMRootView$p(LevelCenterPresenter.this);
                            levelDataBean9 = LevelCenterPresenter.this.levelDataBean;
                            access$getMRootView$p.setData(levelDataBean9);
                            LevelCenterPresenter.access$getMRootView$p(LevelCenterPresenter.this).setBtnEnable(true);
                        }

                        @Override // com.seven.movie.commonservice.common.NetModelCallback
                        public void onFail(@Nullable String str3) {
                            LevelCenterPresenter.access$getMRootView$p(LevelCenterPresenter.this).setBtnEnable(true);
                        }
                    });
                    return;
                }
            }
            ((LevelCenterContract.View) this.mRootView).showMessage("数据不正确");
        }
    }

    public final void getUploadConfig() {
        LVideoModelService lVideoModelService = this.mLVideoModelService;
        if (lVideoModelService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLVideoModelService");
        }
        lVideoModelService.getUploadConfig(composeHasLoading(this.mRootView), new NetModelCallback<UploadInfoConfig>() { // from class: com.seven.movie.lvideo.mvp.presenter.LevelCenterPresenter$getUploadConfig$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@NotNull String code) {
                Intrinsics.checkNotNullParameter(code, "code");
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(@NotNull UploadInfoConfig data) {
                Intrinsics.checkNotNullParameter(data, "data");
                StartActivityUtils.upload();
            }
        });
    }

    @Subscriber(tag = EventBusHub.REFRESH_USERINFO)
    public final void refreshUserInfo(int i) {
        upLevelCenter();
    }
}
