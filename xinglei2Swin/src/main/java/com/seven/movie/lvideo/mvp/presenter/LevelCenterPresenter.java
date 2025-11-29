package com.seven.movie.lvideo.mvp.presenter;

import android.app.Dialog;
import android.content.Intent;
import com.jess.arms.di.scope.ActivityScope;
import com.jess.arms.mvp.IView;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonsdk.core.RouterHub.LittleVideoComponent;
import com.seven.movie.commonservice.lvideo.bean.LevelDataBean;
import com.seven.movie.commonservice.lvideo.service.LVideoModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.lvideo.mvp.contract.LevelCenterContract$Model;
import com.seven.movie.lvideo.mvp.contract.LevelCenterContract$View;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.Subscriber;

@ActivityScope
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0013\u001a\u00020\u0012J\u0012\u0010\u0014\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0019H\u0007J\b\u0010\u001a\u001a\u00020\u0012H\u0002R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X.¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/seven/movie/lvideo/mvp/presenter/LevelCenterPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/lvideo/mvp/contract/LevelCenterContract$Model;", "Lcom/seven/movie/lvideo/mvp/contract/LevelCenterContract$View;", "model", "rootView", "(Lcom/seven/movie/lvideo/mvp/contract/LevelCenterContract$Model;Lcom/seven/movie/lvideo/mvp/contract/LevelCenterContract$View;)V", "levelDataBean", "Lcom/seven/movie/commonservice/lvideo/bean/LevelDataBean;", "mJumpDialog", "Lcom/seven/movie/commonres/widget/dialog/JumpDialog;", "getMJumpDialog", "()Lcom/seven/movie/commonres/widget/dialog/JumpDialog;", "setMJumpDialog", "(Lcom/seven/movie/commonres/widget/dialog/JumpDialog;)V", "mLVideoModelService", "Lcom/seven/movie/commonservice/lvideo/service/LVideoModelService;", "creatorApplication", "", "getUploadConfig", "init", "dataIntent", "Landroid/content/Intent;", "refreshUserInfo", "status", "", "upLevelCenter", "module_little_video_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class LevelCenterPresenter extends HLWBasePresenter<LevelCenterContract$Model, LevelCenterContract$View> {
    private LevelDataBean levelDataBean;
    @Nullable
    private JumpDialog mJumpDialog;
    private LVideoModelService mLVideoModelService;

    @Inject
    public LevelCenterPresenter(@NotNull LevelCenterContract$Model levelCenterContract$Model, @NotNull LevelCenterContract$View levelCenterContract$View) {
        Intrinsics.checkNotNullParameter(levelCenterContract$Model, "model");
        Intrinsics.checkNotNullParameter(levelCenterContract$View, "rootView");
        super(levelCenterContract$Model, levelCenterContract$View);
    }

    @Nullable
    public final JumpDialog getMJumpDialog() {
        return this.mJumpDialog;
    }

    public final void setMJumpDialog(@Nullable JumpDialog jumpDialog) {
        this.mJumpDialog = jumpDialog;
    }

    public void init(@Nullable Intent intent) {
        super.init(intent);
        intent = ARouterUtils.convertServiceForUri(LittleVideoComponent.LVIDEO_MODEL_SERVICE);
        Intrinsics.checkNotNullExpressionValue(intent, "ARouterUtils.convertServ…ent.LVIDEO_MODEL_SERVICE)");
        this.mLVideoModelService = (LVideoModelService) intent;
        intent = this.mLVideoModelService;
        if (intent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLVideoModelService");
        }
        intent.initModelService(this.mRepositoryManager);
        upLevelCenter();
    }

    private final void upLevelCenter() {
        LVideoModelService lVideoModelService = this.mLVideoModelService;
        if (lVideoModelService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLVideoModelService");
        }
        lVideoModelService.upLevelCenter(composeHasLoading(this.mRootView), new LevelCenterPresenter$upLevelCenter$1(this));
    }

    public final void creatorApplication() {
        if (StartActivityUtils.isLogin("申请创作者,请先登录")) {
            List worksNum;
            Integer valueOf;
            int intValue;
            LevelDataBean levelDataBean;
            List worksNum2;
            Object obj;
            String str;
            String str2;
            String str3;
            String str4;
            IView iView;
            JumpDialog jumpDialog;
            Dialog dialog;
            Object obj2;
            LevelDataBean levelDataBean2;
            Object obj3;
            LVideoModelService lVideoModelService;
            LevelDataBean levelDataBean3 = this.levelDataBean;
            List list = null;
            if (levelDataBean3 != null) {
                worksNum = levelDataBean3.getWorksNum();
                if (worksNum != null) {
                    valueOf = Integer.valueOf(worksNum.size());
                    Intrinsics.checkNotNull(valueOf);
                    if (valueOf.intValue() >= 2) {
                        levelDataBean3 = this.levelDataBean;
                        if (levelDataBean3 != null) {
                            worksNum = levelDataBean3.getWorksNum();
                            if (worksNum != null) {
                                valueOf = Integer.valueOf(worksNum.size());
                                Intrinsics.checkNotNull(valueOf);
                                if (valueOf.intValue() >= 2) {
                                    levelDataBean3 = this.levelDataBean;
                                    worksNum = levelDataBean3 == null ? levelDataBean3.getWorksNum() : null;
                                    Intrinsics.checkNotNull(worksNum);
                                    intValue = ((Number) worksNum.get(0)).intValue();
                                    levelDataBean = this.levelDataBean;
                                    worksNum2 = levelDataBean == null ? levelDataBean.getWorksNum() : null;
                                    Intrinsics.checkNotNull(worksNum2);
                                    obj = worksNum2.get(1);
                                    Intrinsics.checkNotNullExpressionValue(obj, "levelDataBean?.worksNum!![1]");
                                    str = "立即前往";
                                    str2 = "取消";
                                    str3 = "是否前往上传新作品";
                                    str4 = "mRootView";
                                    if (intValue >= ((Number) obj).intValue()) {
                                        iView = this.mRootView;
                                        Intrinsics.checkNotNullExpressionValue(iView, str4);
                                        this.mJumpDialog = new JumpDialog(((LevelCenterContract$View) iView).getHActivity());
                                        jumpDialog = this.mJumpDialog;
                                        if (jumpDialog != null) {
                                            jumpDialog.setTtitle("作品数量不足");
                                        }
                                        jumpDialog = this.mJumpDialog;
                                        if (jumpDialog != null) {
                                            jumpDialog.setContent(str3);
                                        }
                                        jumpDialog = this.mJumpDialog;
                                        if (jumpDialog != null) {
                                            jumpDialog.setLeftText(str2);
                                        }
                                        jumpDialog = this.mJumpDialog;
                                        if (jumpDialog != null) {
                                            jumpDialog.setRightText(str);
                                        }
                                        jumpDialog = this.mJumpDialog;
                                        if (jumpDialog != null) {
                                            jumpDialog.onConfirmClickListener(new LevelCenterPresenter$creatorApplication$1(this));
                                        }
                                        dialog = this.mJumpDialog;
                                        if (dialog != null) {
                                            dialog.show();
                                        }
                                        return;
                                    }
                                    levelDataBean3 = this.levelDataBean;
                                    worksNum = levelDataBean3 == null ? levelDataBean3.getLikesNum() : null;
                                    Intrinsics.checkNotNull(worksNum);
                                    obj2 = worksNum.get(0);
                                    Intrinsics.checkNotNullExpressionValue(obj2, "levelDataBean?.likesNum!![0]");
                                    intValue = Integer.parseInt((String) obj2);
                                    levelDataBean2 = this.levelDataBean;
                                    if (levelDataBean2 != null) {
                                        list = levelDataBean2.getLikesNum();
                                    }
                                    Intrinsics.checkNotNull(list);
                                    obj3 = list.get(1);
                                    Intrinsics.checkNotNullExpressionValue(obj3, "levelDataBean?.likesNum!![1]");
                                    if (intValue >= Integer.parseInt((String) obj3)) {
                                        iView = this.mRootView;
                                        Intrinsics.checkNotNullExpressionValue(iView, str4);
                                        this.mJumpDialog = new JumpDialog(((LevelCenterContract$View) iView).getHActivity());
                                        jumpDialog = this.mJumpDialog;
                                        if (jumpDialog != null) {
                                            jumpDialog.setTtitle("被赞数不足");
                                        }
                                        jumpDialog = this.mJumpDialog;
                                        if (jumpDialog != null) {
                                            jumpDialog.setContent(str3);
                                        }
                                        jumpDialog = this.mJumpDialog;
                                        if (jumpDialog != null) {
                                            jumpDialog.setLeftText(str2);
                                        }
                                        jumpDialog = this.mJumpDialog;
                                        if (jumpDialog != null) {
                                            jumpDialog.setRightText(str);
                                        }
                                        jumpDialog = this.mJumpDialog;
                                        if (jumpDialog != null) {
                                            jumpDialog.onConfirmClickListener(new LevelCenterPresenter$creatorApplication$2(this));
                                        }
                                        dialog = this.mJumpDialog;
                                        if (dialog != null) {
                                            dialog.show();
                                        }
                                        return;
                                    }
                                    lVideoModelService = this.mLVideoModelService;
                                    if (lVideoModelService == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mLVideoModelService");
                                    }
                                    lVideoModelService.creatorApplication(composeHasLoading(this.mRootView), new LevelCenterPresenter$creatorApplication$3(this));
                                    return;
                                }
                            }
                        }
                        valueOf = null;
                        Intrinsics.checkNotNull(valueOf);
                        if (valueOf.intValue() >= 2) {
                            levelDataBean3 = this.levelDataBean;
                            if (levelDataBean3 == null) {
                            }
                            Intrinsics.checkNotNull(worksNum);
                            intValue = ((Number) worksNum.get(0)).intValue();
                            levelDataBean = this.levelDataBean;
                            if (levelDataBean == null) {
                            }
                            Intrinsics.checkNotNull(worksNum2);
                            obj = worksNum2.get(1);
                            Intrinsics.checkNotNullExpressionValue(obj, "levelDataBean?.worksNum!![1]");
                            str = "立即前往";
                            str2 = "取消";
                            str3 = "是否前往上传新作品";
                            str4 = "mRootView";
                            if (intValue >= ((Number) obj).intValue()) {
                                levelDataBean3 = this.levelDataBean;
                                if (levelDataBean3 == null) {
                                }
                                Intrinsics.checkNotNull(worksNum);
                                obj2 = worksNum.get(0);
                                Intrinsics.checkNotNullExpressionValue(obj2, "levelDataBean?.likesNum!![0]");
                                intValue = Integer.parseInt((String) obj2);
                                levelDataBean2 = this.levelDataBean;
                                if (levelDataBean2 != null) {
                                    list = levelDataBean2.getLikesNum();
                                }
                                Intrinsics.checkNotNull(list);
                                obj3 = list.get(1);
                                Intrinsics.checkNotNullExpressionValue(obj3, "levelDataBean?.likesNum!![1]");
                                if (intValue >= Integer.parseInt((String) obj3)) {
                                    lVideoModelService = this.mLVideoModelService;
                                    if (lVideoModelService == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mLVideoModelService");
                                    }
                                    lVideoModelService.creatorApplication(composeHasLoading(this.mRootView), new LevelCenterPresenter$creatorApplication$3(this));
                                    return;
                                }
                                iView = this.mRootView;
                                Intrinsics.checkNotNullExpressionValue(iView, str4);
                                this.mJumpDialog = new JumpDialog(((LevelCenterContract$View) iView).getHActivity());
                                jumpDialog = this.mJumpDialog;
                                if (jumpDialog != null) {
                                    jumpDialog.setTtitle("被赞数不足");
                                }
                                jumpDialog = this.mJumpDialog;
                                if (jumpDialog != null) {
                                    jumpDialog.setContent(str3);
                                }
                                jumpDialog = this.mJumpDialog;
                                if (jumpDialog != null) {
                                    jumpDialog.setLeftText(str2);
                                }
                                jumpDialog = this.mJumpDialog;
                                if (jumpDialog != null) {
                                    jumpDialog.setRightText(str);
                                }
                                jumpDialog = this.mJumpDialog;
                                if (jumpDialog != null) {
                                    jumpDialog.onConfirmClickListener(new LevelCenterPresenter$creatorApplication$2(this));
                                }
                                dialog = this.mJumpDialog;
                                if (dialog != null) {
                                    dialog.show();
                                }
                                return;
                            }
                            iView = this.mRootView;
                            Intrinsics.checkNotNullExpressionValue(iView, str4);
                            this.mJumpDialog = new JumpDialog(((LevelCenterContract$View) iView).getHActivity());
                            jumpDialog = this.mJumpDialog;
                            if (jumpDialog != null) {
                                jumpDialog.setTtitle("作品数量不足");
                            }
                            jumpDialog = this.mJumpDialog;
                            if (jumpDialog != null) {
                                jumpDialog.setContent(str3);
                            }
                            jumpDialog = this.mJumpDialog;
                            if (jumpDialog != null) {
                                jumpDialog.setLeftText(str2);
                            }
                            jumpDialog = this.mJumpDialog;
                            if (jumpDialog != null) {
                                jumpDialog.setRightText(str);
                            }
                            jumpDialog = this.mJumpDialog;
                            if (jumpDialog != null) {
                                jumpDialog.onConfirmClickListener(new LevelCenterPresenter$creatorApplication$1(this));
                            }
                            dialog = this.mJumpDialog;
                            if (dialog != null) {
                                dialog.show();
                            }
                            return;
                        }
                    }
                    ((LevelCenterContract$View) this.mRootView).showMessage("数据不正确");
                }
            }
            valueOf = null;
            Intrinsics.checkNotNull(valueOf);
            if (valueOf.intValue() >= 2) {
                levelDataBean3 = this.levelDataBean;
                if (levelDataBean3 != null) {
                    worksNum = levelDataBean3.getWorksNum();
                    if (worksNum != null) {
                        valueOf = Integer.valueOf(worksNum.size());
                        Intrinsics.checkNotNull(valueOf);
                        if (valueOf.intValue() >= 2) {
                            levelDataBean3 = this.levelDataBean;
                            if (levelDataBean3 == null) {
                            }
                            Intrinsics.checkNotNull(worksNum);
                            intValue = ((Number) worksNum.get(0)).intValue();
                            levelDataBean = this.levelDataBean;
                            if (levelDataBean == null) {
                            }
                            Intrinsics.checkNotNull(worksNum2);
                            obj = worksNum2.get(1);
                            Intrinsics.checkNotNullExpressionValue(obj, "levelDataBean?.worksNum!![1]");
                            str = "立即前往";
                            str2 = "取消";
                            str3 = "是否前往上传新作品";
                            str4 = "mRootView";
                            if (intValue >= ((Number) obj).intValue()) {
                                iView = this.mRootView;
                                Intrinsics.checkNotNullExpressionValue(iView, str4);
                                this.mJumpDialog = new JumpDialog(((LevelCenterContract$View) iView).getHActivity());
                                jumpDialog = this.mJumpDialog;
                                if (jumpDialog != null) {
                                    jumpDialog.setTtitle("作品数量不足");
                                }
                                jumpDialog = this.mJumpDialog;
                                if (jumpDialog != null) {
                                    jumpDialog.setContent(str3);
                                }
                                jumpDialog = this.mJumpDialog;
                                if (jumpDialog != null) {
                                    jumpDialog.setLeftText(str2);
                                }
                                jumpDialog = this.mJumpDialog;
                                if (jumpDialog != null) {
                                    jumpDialog.setRightText(str);
                                }
                                jumpDialog = this.mJumpDialog;
                                if (jumpDialog != null) {
                                    jumpDialog.onConfirmClickListener(new LevelCenterPresenter$creatorApplication$1(this));
                                }
                                dialog = this.mJumpDialog;
                                if (dialog != null) {
                                    dialog.show();
                                }
                                return;
                            }
                            levelDataBean3 = this.levelDataBean;
                            if (levelDataBean3 == null) {
                            }
                            Intrinsics.checkNotNull(worksNum);
                            obj2 = worksNum.get(0);
                            Intrinsics.checkNotNullExpressionValue(obj2, "levelDataBean?.likesNum!![0]");
                            intValue = Integer.parseInt((String) obj2);
                            levelDataBean2 = this.levelDataBean;
                            if (levelDataBean2 != null) {
                                list = levelDataBean2.getLikesNum();
                            }
                            Intrinsics.checkNotNull(list);
                            obj3 = list.get(1);
                            Intrinsics.checkNotNullExpressionValue(obj3, "levelDataBean?.likesNum!![1]");
                            if (intValue >= Integer.parseInt((String) obj3)) {
                                iView = this.mRootView;
                                Intrinsics.checkNotNullExpressionValue(iView, str4);
                                this.mJumpDialog = new JumpDialog(((LevelCenterContract$View) iView).getHActivity());
                                jumpDialog = this.mJumpDialog;
                                if (jumpDialog != null) {
                                    jumpDialog.setTtitle("被赞数不足");
                                }
                                jumpDialog = this.mJumpDialog;
                                if (jumpDialog != null) {
                                    jumpDialog.setContent(str3);
                                }
                                jumpDialog = this.mJumpDialog;
                                if (jumpDialog != null) {
                                    jumpDialog.setLeftText(str2);
                                }
                                jumpDialog = this.mJumpDialog;
                                if (jumpDialog != null) {
                                    jumpDialog.setRightText(str);
                                }
                                jumpDialog = this.mJumpDialog;
                                if (jumpDialog != null) {
                                    jumpDialog.onConfirmClickListener(new LevelCenterPresenter$creatorApplication$2(this));
                                }
                                dialog = this.mJumpDialog;
                                if (dialog != null) {
                                    dialog.show();
                                }
                                return;
                            }
                            lVideoModelService = this.mLVideoModelService;
                            if (lVideoModelService == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mLVideoModelService");
                            }
                            lVideoModelService.creatorApplication(composeHasLoading(this.mRootView), new LevelCenterPresenter$creatorApplication$3(this));
                            return;
                        }
                    }
                }
                valueOf = null;
                Intrinsics.checkNotNull(valueOf);
                if (valueOf.intValue() >= 2) {
                    levelDataBean3 = this.levelDataBean;
                    if (levelDataBean3 == null) {
                    }
                    Intrinsics.checkNotNull(worksNum);
                    intValue = ((Number) worksNum.get(0)).intValue();
                    levelDataBean = this.levelDataBean;
                    if (levelDataBean == null) {
                    }
                    Intrinsics.checkNotNull(worksNum2);
                    obj = worksNum2.get(1);
                    Intrinsics.checkNotNullExpressionValue(obj, "levelDataBean?.worksNum!![1]");
                    str = "立即前往";
                    str2 = "取消";
                    str3 = "是否前往上传新作品";
                    str4 = "mRootView";
                    if (intValue >= ((Number) obj).intValue()) {
                        levelDataBean3 = this.levelDataBean;
                        if (levelDataBean3 == null) {
                        }
                        Intrinsics.checkNotNull(worksNum);
                        obj2 = worksNum.get(0);
                        Intrinsics.checkNotNullExpressionValue(obj2, "levelDataBean?.likesNum!![0]");
                        intValue = Integer.parseInt((String) obj2);
                        levelDataBean2 = this.levelDataBean;
                        if (levelDataBean2 != null) {
                            list = levelDataBean2.getLikesNum();
                        }
                        Intrinsics.checkNotNull(list);
                        obj3 = list.get(1);
                        Intrinsics.checkNotNullExpressionValue(obj3, "levelDataBean?.likesNum!![1]");
                        if (intValue >= Integer.parseInt((String) obj3)) {
                            lVideoModelService = this.mLVideoModelService;
                            if (lVideoModelService == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mLVideoModelService");
                            }
                            lVideoModelService.creatorApplication(composeHasLoading(this.mRootView), new LevelCenterPresenter$creatorApplication$3(this));
                            return;
                        }
                        iView = this.mRootView;
                        Intrinsics.checkNotNullExpressionValue(iView, str4);
                        this.mJumpDialog = new JumpDialog(((LevelCenterContract$View) iView).getHActivity());
                        jumpDialog = this.mJumpDialog;
                        if (jumpDialog != null) {
                            jumpDialog.setTtitle("被赞数不足");
                        }
                        jumpDialog = this.mJumpDialog;
                        if (jumpDialog != null) {
                            jumpDialog.setContent(str3);
                        }
                        jumpDialog = this.mJumpDialog;
                        if (jumpDialog != null) {
                            jumpDialog.setLeftText(str2);
                        }
                        jumpDialog = this.mJumpDialog;
                        if (jumpDialog != null) {
                            jumpDialog.setRightText(str);
                        }
                        jumpDialog = this.mJumpDialog;
                        if (jumpDialog != null) {
                            jumpDialog.onConfirmClickListener(new LevelCenterPresenter$creatorApplication$2(this));
                        }
                        dialog = this.mJumpDialog;
                        if (dialog != null) {
                            dialog.show();
                        }
                        return;
                    }
                    iView = this.mRootView;
                    Intrinsics.checkNotNullExpressionValue(iView, str4);
                    this.mJumpDialog = new JumpDialog(((LevelCenterContract$View) iView).getHActivity());
                    jumpDialog = this.mJumpDialog;
                    if (jumpDialog != null) {
                        jumpDialog.setTtitle("作品数量不足");
                    }
                    jumpDialog = this.mJumpDialog;
                    if (jumpDialog != null) {
                        jumpDialog.setContent(str3);
                    }
                    jumpDialog = this.mJumpDialog;
                    if (jumpDialog != null) {
                        jumpDialog.setLeftText(str2);
                    }
                    jumpDialog = this.mJumpDialog;
                    if (jumpDialog != null) {
                        jumpDialog.setRightText(str);
                    }
                    jumpDialog = this.mJumpDialog;
                    if (jumpDialog != null) {
                        jumpDialog.onConfirmClickListener(new LevelCenterPresenter$creatorApplication$1(this));
                    }
                    dialog = this.mJumpDialog;
                    if (dialog != null) {
                        dialog.show();
                    }
                    return;
                }
            }
            ((LevelCenterContract$View) this.mRootView).showMessage("数据不正确");
        }
    }

    public final void getUploadConfig() {
        LVideoModelService lVideoModelService = this.mLVideoModelService;
        if (lVideoModelService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLVideoModelService");
        }
        lVideoModelService.getUploadConfig(composeHasLoading(this.mRootView), new LevelCenterPresenter$getUploadConfig$1());
    }

    @Subscriber(tag = "refresh_userInfo")
    public final void refreshUserInfo(int i) {
        upLevelCenter();
    }
}
