package com.seven.movie.user.mvp.presenter;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.text.TextUtils;
import android.widget.FrameLayout;
import com.jess.arms.di.scope.ActivityScope;
import com.jess.arms.mvp.IView;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonres.entity.PostFile;
import com.seven.movie.commonres.utils.data.UploadFeedBackInfoUtils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.community.bean.PostContent;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.lvideo.service.ConversionRenameService;
import com.seven.movie.commonservice.lvideo.service.UploadService;
import com.seven.movie.commonservice.lvideo.service.UploadTask;
import com.seven.movie.commonservice.uploadfile.bean.PhoneMedia;
import com.seven.movie.commonservice.user.bean.FeedBackNewq;
import com.seven.movie.commonservice.user.bean.UploadTokenFeedBackResponse;
import com.seven.movie.commonservice.user.service.UserModelService;
import com.seven.movie.user.mvp.contract.FeedBackDetail2Contract$Model;
import com.seven.movie.user.mvp.contract.FeedBackDetail2Contract$View;
import com.seven.movie.user.mvp.model.entity.data.FeedBackTypeManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.Subscriber;

@ActivityScope
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0010\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020EH\u0002J\u0010\u0010F\u001a\u00020C2\u0006\u0010G\u001a\u00020\bH\u0007J\u0012\u0010H\u001a\u00020C2\b\u0010I\u001a\u0004\u0018\u00010JH\u0016J\u000e\u0010K\u001a\u00020C2\u0006\u0010-\u001a\u00020,J\b\u0010L\u001a\u00020CH\u0002J\b\u0010M\u001a\u00020CH\u0002J\b\u0010N\u001a\u00020CH\u0016J\b\u0010O\u001a\u00020CH\u0002J\u0006\u0010P\u001a\u00020CJ\u000e\u0010Q\u001a\u00020C2\u0006\u0010D\u001a\u00020EJ\u0010\u0010R\u001a\u00020C2\u0006\u0010-\u001a\u00020,H\u0002J\u0010\u0010S\u001a\u00020C2\u0006\u0010-\u001a\u00020,H\u0002J\u0006\u0010T\u001a\u00020CJ\b\u0010U\u001a\u00020CH\u0002J\u0010\u0010V\u001a\u00020C2\u0006\u0010D\u001a\u00020EH\u0002J\u000e\u0010W\u001a\u00020C2\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u0010X\u001a\u00020C2\u0006\u0010Y\u001a\u00020ZJ\b\u0010[\u001a\u00020CH\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8BX\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0016\u001a\u00020\u0017X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u000e\u0010\u001b\u001a\u00020\u0017X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u000e¢\u0006\u0002\n\u0000R\u001b\u0010 \u001a\u00020!8BX\u0002¢\u0006\f\n\u0004\b$\u0010\u000e\u001a\u0004\b\"\u0010#R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u0016\u0010(\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010)X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u000e¢\u0006\u0002\n\u0000R\u001a\u0010-\u001a\u00020,X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001a\u00102\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001b\u00107\u001a\u0002088BX\u0002¢\u0006\f\n\u0004\b;\u0010\u000e\u001a\u0004\b9\u0010:R\u001b\u0010<\u001a\u00020=8BX\u0002¢\u0006\f\n\u0004\b@\u0010\u000e\u001a\u0004\b>\u0010?R\u000e\u0010A\u001a\u00020,X\u000e¢\u0006\u0002\n\u0000¨\u0006\\"}, d2 = {"Lcom/seven/movie/user/mvp/presenter/FeedBackDetail2Presenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/user/mvp/contract/FeedBackDetail2Contract$Model;", "Lcom/seven/movie/user/mvp/contract/FeedBackDetail2Contract$View;", "model", "rootView", "(Lcom/seven/movie/user/mvp/contract/FeedBackDetail2Contract$Model;Lcom/seven/movie/user/mvp/contract/FeedBackDetail2Contract$View;)V", "clientFailReason", "", "conversionRenameService", "Lcom/seven/movie/commonservice/lvideo/service/ConversionRenameService;", "getConversionRenameService", "()Lcom/seven/movie/commonservice/lvideo/service/ConversionRenameService;", "conversionRenameService$delegate", "Lkotlin/Lazy;", "feedBackTypeManager", "Lcom/seven/movie/user/mvp/model/entity/data/FeedBackTypeManager;", "getFeedBackTypeManager", "()Lcom/seven/movie/user/mvp/model/entity/data/FeedBackTypeManager;", "setFeedBackTypeManager", "(Lcom/seven/movie/user/mvp/model/entity/data/FeedBackTypeManager;)V", "filmName", "isInputText", "", "()Z", "setInputText", "(Z)V", "isOtherInto", "mHandler", "Landroid/os/Handler;", "mPhoneMedia", "Lcom/seven/movie/commonservice/uploadfile/bean/PhoneMedia;", "mPopupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "getMPopupWindowService", "()Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "mPopupWindowService$delegate", "mRunnable", "Ljava/lang/Runnable;", "orderId", "postFiles", "", "Lcom/seven/movie/commonres/entity/PostFile;", "rechargeId", "", "status", "getStatus", "()I", "setStatus", "(I)V", "title", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "uploadService", "Lcom/seven/movie/commonservice/lvideo/service/UploadService;", "getUploadService", "()Lcom/seven/movie/commonservice/lvideo/service/UploadService;", "uploadService$delegate", "userModelService", "Lcom/seven/movie/commonservice/user/service/UserModelService;", "getUserModelService", "()Lcom/seven/movie/commonservice/user/service/UserModelService;", "userModelService$delegate", "videoId", "compressPic", "", "postContent", "Lcom/seven/movie/commonservice/community/bean/PostContent;", "getOrderId", "id", "init", "dataIntent", "Landroid/content/Intent;", "initData", "initPhoneMedia", "initRunabale", "onDestroy", "queryQa", "queryQaTypePage", "sendPost", "setFeedBackInfo", "setOtherIntoData", "setSubmitEvent", "setSubmitFeedBack", "setVideoInfo", "setmInputText", "submitFeedback", "feedbackq", "Lcom/seven/movie/commonservice/user/bean/FeedBackNewq;", "uploadVideo", "module_user_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class FeedBackDetail2Presenter extends HLWBasePresenter<FeedBackDetail2Contract$Model, FeedBackDetail2Contract$View> {
    private String clientFailReason;
    private final Lazy conversionRenameService$delegate;
    @Nullable
    private FeedBackTypeManager feedBackTypeManager;
    private String filmName;
    private boolean isInputText;
    private boolean isOtherInto;
    private final Handler mHandler;
    private PhoneMedia mPhoneMedia;
    private final Lazy mPopupWindowService$delegate;
    private Runnable mRunnable;
    private String orderId;
    private List<PostFile> postFiles;
    private int rechargeId;
    private int status = 4;
    @NotNull
    private String title;
    private final Lazy uploadService$delegate;
    private final Lazy userModelService$delegate;
    private int videoId;

    private final ConversionRenameService getConversionRenameService() {
        return (ConversionRenameService) this.conversionRenameService$delegate.getValue();
    }

    private final PopupWindowService getMPopupWindowService() {
        return (PopupWindowService) this.mPopupWindowService$delegate.getValue();
    }

    private final UploadService getUploadService() {
        return (UploadService) this.uploadService$delegate.getValue();
    }

    private final UserModelService getUserModelService() {
        return (UserModelService) this.userModelService$delegate.getValue();
    }

    @Inject
    public FeedBackDetail2Presenter(@NotNull FeedBackDetail2Contract$Model feedBackDetail2Contract$Model, @NotNull FeedBackDetail2Contract$View feedBackDetail2Contract$View) {
        Intrinsics.checkNotNullParameter(feedBackDetail2Contract$Model, "model");
        Intrinsics.checkNotNullParameter(feedBackDetail2Contract$View, "rootView");
        super(feedBackDetail2Contract$Model, feedBackDetail2Contract$View);
        feedBackDetail2Contract$Model = "";
        this.title = feedBackDetail2Contract$Model;
        this.mPhoneMedia = new PhoneMedia();
        this.uploadService$delegate = LazyKt.lazy(FeedBackDetail2Presenter$uploadService$2.INSTANCE);
        this.mPopupWindowService$delegate = LazyKt.lazy(FeedBackDetail2Presenter$mPopupWindowService$2.INSTANCE);
        this.userModelService$delegate = LazyKt.lazy(FeedBackDetail2Presenter$userModelService$2.INSTANCE);
        this.conversionRenameService$delegate = LazyKt.lazy(FeedBackDetail2Presenter$conversionRenameService$2.INSTANCE);
        this.mHandler = new Handler();
        this.orderId = feedBackDetail2Contract$Model;
        this.filmName = feedBackDetail2Contract$Model;
        this.clientFailReason = feedBackDetail2Contract$Model;
    }

    public final int getStatus() {
        return this.status;
    }

    public final void setStatus(int i) {
        this.status = i;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final void setTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }

    @Nullable
    public final FeedBackTypeManager getFeedBackTypeManager() {
        return this.feedBackTypeManager;
    }

    public final void setFeedBackTypeManager(@Nullable FeedBackTypeManager feedBackTypeManager) {
        this.feedBackTypeManager = feedBackTypeManager;
    }

    public final boolean isInputText() {
        return this.isInputText;
    }

    public final void setInputText(boolean z) {
        this.isInputText = z;
    }

    public void init(@Nullable Intent intent) {
        String stringExtra;
        int i;
        String stringExtra2;
        super.init(intent);
        int i2 = 4;
        if (intent != null) {
            i2 = intent.getIntExtra("type", 4);
        }
        this.status = i2;
        String str = "";
        if (intent != null) {
            stringExtra = intent.getStringExtra("title");
            if (stringExtra != null) {
                this.title = stringExtra;
                i = 0;
                this.isOtherInto = intent == null ? intent.getBooleanExtra(ApiConstant.IS_OTHER_INTO, false) : false;
                this.videoId = intent == null ? intent.getIntExtra(ApiConstant.VIDEO_ID, 0) : 0;
                if (intent != null) {
                    stringExtra2 = intent.getStringExtra(ApiConstant.GOODS_ID);
                    if (stringExtra2 != null) {
                        this.orderId = stringExtra2;
                        if (intent != null) {
                            i = intent.getIntExtra(ApiConstant.RECHARGE_ID, 0);
                        }
                        this.rechargeId = i;
                        if (intent != null) {
                            stringExtra = intent.getStringExtra(ApiConstant.FILM_NAME);
                            if (stringExtra != null) {
                                this.filmName = stringExtra;
                                if (intent != null) {
                                    intent = intent.getStringExtra(ApiConstant.CLIENT_FAIL_REASON);
                                    if (intent != null) {
                                        this.clientFailReason = intent;
                                        ((FeedBackDetail2Contract$View) this.mRootView).setTitle(this.title);
                                        initData(this.status);
                                        initPhoneMedia();
                                    }
                                }
                                intent = str;
                                this.clientFailReason = intent;
                                ((FeedBackDetail2Contract$View) this.mRootView).setTitle(this.title);
                                initData(this.status);
                                initPhoneMedia();
                            }
                        }
                        stringExtra = str;
                        this.filmName = stringExtra;
                        if (intent != null) {
                            intent = intent.getStringExtra(ApiConstant.CLIENT_FAIL_REASON);
                            if (intent != null) {
                                this.clientFailReason = intent;
                                ((FeedBackDetail2Contract$View) this.mRootView).setTitle(this.title);
                                initData(this.status);
                                initPhoneMedia();
                            }
                        }
                        intent = str;
                        this.clientFailReason = intent;
                        ((FeedBackDetail2Contract$View) this.mRootView).setTitle(this.title);
                        initData(this.status);
                        initPhoneMedia();
                    }
                }
                stringExtra2 = str;
                this.orderId = stringExtra2;
                if (intent != null) {
                    i = intent.getIntExtra(ApiConstant.RECHARGE_ID, 0);
                }
                this.rechargeId = i;
                if (intent != null) {
                    stringExtra = intent.getStringExtra(ApiConstant.FILM_NAME);
                    if (stringExtra != null) {
                        this.filmName = stringExtra;
                        if (intent != null) {
                            intent = intent.getStringExtra(ApiConstant.CLIENT_FAIL_REASON);
                            if (intent != null) {
                                this.clientFailReason = intent;
                                ((FeedBackDetail2Contract$View) this.mRootView).setTitle(this.title);
                                initData(this.status);
                                initPhoneMedia();
                            }
                        }
                        intent = str;
                        this.clientFailReason = intent;
                        ((FeedBackDetail2Contract$View) this.mRootView).setTitle(this.title);
                        initData(this.status);
                        initPhoneMedia();
                    }
                }
                stringExtra = str;
                this.filmName = stringExtra;
                if (intent != null) {
                    intent = intent.getStringExtra(ApiConstant.CLIENT_FAIL_REASON);
                    if (intent != null) {
                        this.clientFailReason = intent;
                        ((FeedBackDetail2Contract$View) this.mRootView).setTitle(this.title);
                        initData(this.status);
                        initPhoneMedia();
                    }
                }
                intent = str;
                this.clientFailReason = intent;
                ((FeedBackDetail2Contract$View) this.mRootView).setTitle(this.title);
                initData(this.status);
                initPhoneMedia();
            }
        }
        stringExtra = str;
        this.title = stringExtra;
        i = 0;
        if (intent == null) {
        }
        this.isOtherInto = intent == null ? intent.getBooleanExtra(ApiConstant.IS_OTHER_INTO, false) : false;
        if (intent == null) {
        }
        this.videoId = intent == null ? intent.getIntExtra(ApiConstant.VIDEO_ID, 0) : 0;
        if (intent != null) {
            stringExtra2 = intent.getStringExtra(ApiConstant.GOODS_ID);
            if (stringExtra2 != null) {
                this.orderId = stringExtra2;
                if (intent != null) {
                    i = intent.getIntExtra(ApiConstant.RECHARGE_ID, 0);
                }
                this.rechargeId = i;
                if (intent != null) {
                    stringExtra = intent.getStringExtra(ApiConstant.FILM_NAME);
                    if (stringExtra != null) {
                        this.filmName = stringExtra;
                        if (intent != null) {
                            intent = intent.getStringExtra(ApiConstant.CLIENT_FAIL_REASON);
                            if (intent != null) {
                                this.clientFailReason = intent;
                                ((FeedBackDetail2Contract$View) this.mRootView).setTitle(this.title);
                                initData(this.status);
                                initPhoneMedia();
                            }
                        }
                        intent = str;
                        this.clientFailReason = intent;
                        ((FeedBackDetail2Contract$View) this.mRootView).setTitle(this.title);
                        initData(this.status);
                        initPhoneMedia();
                    }
                }
                stringExtra = str;
                this.filmName = stringExtra;
                if (intent != null) {
                    intent = intent.getStringExtra(ApiConstant.CLIENT_FAIL_REASON);
                    if (intent != null) {
                        this.clientFailReason = intent;
                        ((FeedBackDetail2Contract$View) this.mRootView).setTitle(this.title);
                        initData(this.status);
                        initPhoneMedia();
                    }
                }
                intent = str;
                this.clientFailReason = intent;
                ((FeedBackDetail2Contract$View) this.mRootView).setTitle(this.title);
                initData(this.status);
                initPhoneMedia();
            }
        }
        stringExtra2 = str;
        this.orderId = stringExtra2;
        if (intent != null) {
            i = intent.getIntExtra(ApiConstant.RECHARGE_ID, 0);
        }
        this.rechargeId = i;
        if (intent != null) {
            stringExtra = intent.getStringExtra(ApiConstant.FILM_NAME);
            if (stringExtra != null) {
                this.filmName = stringExtra;
                if (intent != null) {
                    intent = intent.getStringExtra(ApiConstant.CLIENT_FAIL_REASON);
                    if (intent != null) {
                        this.clientFailReason = intent;
                        ((FeedBackDetail2Contract$View) this.mRootView).setTitle(this.title);
                        initData(this.status);
                        initPhoneMedia();
                    }
                }
                intent = str;
                this.clientFailReason = intent;
                ((FeedBackDetail2Contract$View) this.mRootView).setTitle(this.title);
                initData(this.status);
                initPhoneMedia();
            }
        }
        stringExtra = str;
        this.filmName = stringExtra;
        if (intent != null) {
            intent = intent.getStringExtra(ApiConstant.CLIENT_FAIL_REASON);
            if (intent != null) {
                this.clientFailReason = intent;
                ((FeedBackDetail2Contract$View) this.mRootView).setTitle(this.title);
                initData(this.status);
                initPhoneMedia();
            }
        }
        intent = str;
        this.clientFailReason = intent;
        ((FeedBackDetail2Contract$View) this.mRootView).setTitle(this.title);
        initData(this.status);
        initPhoneMedia();
    }

    public final void initData(int i) {
        if (i == 4) {
            ((FeedBackDetail2Contract$View) this.mRootView).setExampleHeaderView();
        }
        if (this.isOtherInto) {
            setOtherIntoData(i);
        } else {
            setFeedBackInfo(i);
        }
    }

    private final void setOtherIntoData(int i) {
        if (i == 4 || i == 5 || i == 9) {
            ((FeedBackDetail2Contract$View) this.mRootView).showNewLoading();
            queryQaTypePage();
        } else if (i != 10) {
            queryQa();
        } else {
            ((FeedBackDetail2Contract$View) this.mRootView).showNewLoading();
            setFeedBackInfo(i);
        }
    }

    private final void setFeedBackInfo(int i) {
        FrameLayout frameLayout = ((FeedBackDetail2Contract$View) this.mRootView).getFrameLayout();
        IView iView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(iView, "mRootView");
        Context hActivity = ((FeedBackDetail2Contract$View) iView).getHActivity();
        Intrinsics.checkNotNullExpressionValue(hActivity, "mRootView.hActivity");
        this.feedBackTypeManager = new FeedBackTypeManager(frameLayout, i, hActivity, this.orderId, this.rechargeId);
        i = this.feedBackTypeManager;
        if (i != 0) {
            i.refreshSubmit(new FeedBackDetail2Presenter$setFeedBackInfo$1(this));
        }
    }

    private final void queryQa() {
        ((FeedBackDetail2Contract$View) this.mRootView).showNewLoading();
        BasePageReq basePageReq = new BasePageReq();
        basePageReq.setCurrentPage(1);
        basePageReq.setPageSize(40);
        getUserModelService().queryQa(composeNoLoading(), new FeedBackDetail2Presenter$queryQa$1(this), basePageReq);
    }

    public final void queryQaTypePage() {
        getUserModelService().queryQaTypePage(composeNoLoading(), new FeedBackDetail2Presenter$queryQaTypePage$1(this));
    }

    public final void setmInputText(boolean z) {
        this.isInputText = z;
        FeedBackDetail2Contract$View feedBackDetail2Contract$View = (FeedBackDetail2Contract$View) this.mRootView;
        boolean z2 = false;
        if (z) {
            z = this.feedBackTypeManager;
            if (z ? z.isSubmit() : false) {
                z2 = true;
            }
        }
        feedBackDetail2Contract$View.refreshBtn(z2);
    }

    @Subscriber(tag = "feedback_order_id")
    public final void getOrderId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "id");
        FeedBackTypeManager feedBackTypeManager = this.feedBackTypeManager;
        if (feedBackTypeManager != null) {
            feedBackTypeManager.setOrderId(str);
        }
        FeedBackDetail2Contract$View feedBackDetail2Contract$View = (FeedBackDetail2Contract$View) this.mRootView;
        boolean z = false;
        if (this.isInputText) {
            feedBackTypeManager = this.feedBackTypeManager;
            if (feedBackTypeManager != null ? feedBackTypeManager.isSubmit() : false) {
                z = true;
            }
        }
        feedBackDetail2Contract$View.refreshBtn(z);
    }

    private final void initPhoneMedia() {
        UploadTokenFeedBackResponse uploadConfig = UploadFeedBackInfoUtils.INSTANCE.getUploadConfig();
        PhoneMedia phoneMedia = this.mPhoneMedia;
        Intrinsics.checkNotNull(uploadConfig);
        phoneMedia.setMaxDuration(uploadConfig.getUploadMaxDuration());
        this.mPhoneMedia.setMinDuration(uploadConfig.getUploadMinDuration());
        this.mPhoneMedia.setFileMaxSize(uploadConfig.getUploadMaxSize());
        ((FeedBackDetail2Contract$View) this.mRootView).setPhoneMedia(this.mPhoneMedia);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void setSubmitEvent() {
        /*
        r3 = this;
        r0 = r3.mRootView;
        r0 = (com.seven.movie.user.mvp.contract.FeedBackDetail2Contract$View) r0;
        r0 = r0.getPostfile();
        r3.postFiles = r0;
        r0 = r3.postFiles;
        kotlin.jvm.internal.Intrinsics.checkNotNull(r0);
        r0 = r0.size();
        r1 = 1;
        if (r0 != r1) goto L_0x0028;
    L_0x0016:
        r0 = r3.postFiles;
        kotlin.jvm.internal.Intrinsics.checkNotNull(r0);
        r2 = 0;
        r0 = r0.get(r2);
        r0 = (com.seven.movie.commonres.entity.PostFile) r0;
        r0 = r0.getViewType();
        if (r0 != 0) goto L_0x0033;
    L_0x0028:
        r0 = r3.postFiles;
        kotlin.jvm.internal.Intrinsics.checkNotNull(r0);
        r0 = r0.size();
        if (r0 <= r1) goto L_0x0037;
    L_0x0033:
        r3.uploadVideo();
        goto L_0x003a;
    L_0x0037:
        r3.setSubmitFeedBack();
    L_0x003a:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.user.mvp.presenter.FeedBackDetail2Presenter.setSubmitEvent():void");
    }

    private final void setSubmitFeedBack() {
        FeedBackNewq feedBackNewq = new FeedBackNewq();
        feedBackNewq.setQuestionDesc(((FeedBackDetail2Contract$View) this.mRootView).getEtUserFeedBackText());
        int i = 0;
        if (this.status == 10) {
            feedBackNewq.setQaCfId(100001);
        } else {
            FeedBackTypeManager feedBackTypeManager = this.feedBackTypeManager;
            feedBackNewq.setQaCfId(feedBackTypeManager != null ? feedBackTypeManager.getQaCfId() : 0);
        }
        feedBackNewq.setQaId(this.status);
        int i2 = this.videoId;
        if (i2 != 0) {
            feedBackNewq.setObjId(String.valueOf(i2));
            if (!TextUtils.isEmpty(this.clientFailReason)) {
                feedBackNewq.setClientFailReason(this.clientFailReason);
            }
        } else {
            feedBackTypeManager = this.feedBackTypeManager;
            feedBackNewq.setObjId(feedBackTypeManager != null ? feedBackTypeManager.getOrderId() : null);
        }
        if (this.videoId != 0) {
            i = 1;
        }
        feedBackNewq.setPlayFlag(i);
        feedBackNewq.setVodName(this.videoId != 0 ? this.filmName : "");
        submitFeedback(feedBackNewq);
    }

    private final void uploadVideo() {
        PostContent postContent = new PostContent();
        List arrayList = new ArrayList();
        Collection collection = this.postFiles;
        Intrinsics.checkNotNull(collection);
        int size = collection.size();
        for (int i = 0; i < size; i++) {
            List list = this.postFiles;
            Intrinsics.checkNotNull(list);
            PostFile postFile = (PostFile) list.get(i);
            int viewType = postFile.getViewType();
            if (viewType == 1) {
                arrayList.add(postFile.getFilePath());
            } else if (viewType == 2) {
                postContent.setVodPath(postFile.getFilePath());
                postContent.setCoverImg(postFile.getCoverVideoPath());
            }
        }
        postContent.setImgs(arrayList);
        if (TextUtils.isEmpty(postContent.getVodPath())) {
            compressPic(postContent);
        } else {
            setVideoInfo(postContent);
        }
    }

    private final void compressPic(PostContent postContent) {
        Collection imgs = postContent.getImgs();
        if (imgs == null || (imgs.isEmpty() ^ 1) != 1) {
            sendPost(postContent);
            return;
        }
        ConversionRenameService conversionRenameService = getConversionRenameService();
        IView iView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(iView, "mRootView");
        Context hActivity = ((FeedBackDetail2Contract$View) iView).getHActivity();
        Intrinsics.checkNotNullExpressionValue(hActivity, "mRootView.hActivity");
        List imgs2 = postContent.getImgs();
        Intrinsics.checkNotNull(imgs2);
        conversionRenameService.getCompressPic(hActivity, imgs2, new FeedBackDetail2Presenter$compressPic$1(this, postContent));
    }

    public final void submitFeedback(@NotNull FeedBackNewq feedBackNewq) {
        Intrinsics.checkNotNullParameter(feedBackNewq, "feedbackq");
        getUserModelService().save(composeNoLoading(), new FeedBackDetail2Presenter$submitFeedback$1(this), feedBackNewq);
    }

    private final void setVideoInfo(PostContent postContent) {
        getConversionRenameService().getVideoInfo(postContent, new FeedBackDetail2Presenter$setVideoInfo$1(this));
    }

    public final void sendPost(@NotNull PostContent postContent) {
        FeedBackTypeManager feedBackTypeManager;
        Intrinsics.checkNotNullParameter(postContent, "postContent");
        UploadTask uploadTask = new UploadTask();
        uploadTask.setDimension(postContent.getDimension());
        uploadTask.setDuration(postContent.getDuration());
        uploadTask.setRotate(postContent.getRotate());
        uploadTask.setTotalSize(postContent.getSize());
        uploadTask.setLocalImages(postContent.getImgs());
        uploadTask.setVideoLocalUrl(postContent.getVodPath());
        uploadTask.setFromType(104);
        uploadTask.setType(5);
        uploadTask.setFeedbackContent(((FeedBackDetail2Contract$View) this.mRootView).getEtUserFeedBackText());
        int i = this.videoId;
        int i2 = 0;
        if (i != 0) {
            uploadTask.setObjId(String.valueOf(i));
            uploadTask.setPlayFlag(1);
            uploadTask.setFilmName(this.filmName);
            uploadTask.setClientFailReason(this.clientFailReason);
        } else {
            String orderId;
            feedBackTypeManager = this.feedBackTypeManager;
            if (feedBackTypeManager != null) {
                orderId = feedBackTypeManager.getOrderId();
                if (orderId != null) {
                    uploadTask.setObjId(orderId);
                    uploadTask.setPlayFlag(0);
                }
            }
            orderId = "";
            uploadTask.setObjId(orderId);
            uploadTask.setPlayFlag(0);
        }
        if (this.status == 10) {
            uploadTask.setQaCfId(100001);
        } else {
            feedBackTypeManager = this.feedBackTypeManager;
            if (feedBackTypeManager != null) {
                i2 = feedBackTypeManager.getQaCfId();
            }
            uploadTask.setQaCfId(i2);
        }
        uploadTask.setQaId(this.status);
        uploadTask.setImgLocalUrl(postContent.getCoverImg());
        getUploadService().setUploadTask(uploadTask);
        getUploadService().startUploadVideo(uploadTask);
        postContent = getMPopupWindowService();
        IView iView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(iView, "mRootView");
        postContent.uploadProgressBar(((FeedBackDetail2Contract$View) iView).getHActivity(), new FeedBackDetail2Presenter$sendPost$1(this));
        initRunabale();
        this.mHandler.postDelayed(this.mRunnable, 300);
    }

    private final void initRunabale() {
        this.mRunnable = new FeedBackDetail2Presenter$initRunabale$1(this);
    }

    public void onDestroy() {
        super.onDestroy();
        if (getUploadService() != null) {
            getUploadService().removeCallBack();
        }
        Handler handler = this.mHandler;
        if (handler != null) {
            Runnable runnable = this.mRunnable;
            if (runnable != null) {
                handler.removeCallbacks(runnable);
            }
        }
    }
}
