package com.seven.movie.user.mvp.presenter;

import android.app.Activity;
import android.content.Intent;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.alipay.sdk.widget.j;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonres.entity.PostFile;
import com.seven.movie.commonres.utils.data.UploadFeedBackInfoUtils;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.community.bean.PostContent;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.lvideo.service.ConversionRenameService;
import com.seven.movie.commonservice.lvideo.service.DownloadCallBack;
import com.seven.movie.commonservice.lvideo.service.OnConfirm;
import com.seven.movie.commonservice.lvideo.service.UploadService;
import com.seven.movie.commonservice.lvideo.service.UploadTask;
import com.seven.movie.commonservice.uploadfile.bean.PhoneMedia;
import com.seven.movie.commonservice.user.bean.FeedBackNewq;
import com.seven.movie.commonservice.user.bean.QaTypeInfo;
import com.seven.movie.commonservice.user.bean.QuestionQAp;
import com.seven.movie.commonservice.user.bean.UploadTokenFeedBackResponse;
import com.seven.movie.commonservice.user.service.UserModelService;
import com.seven.movie.user.mvp.contract.FeedBackDetail2Contract;
import com.seven.movie.user.mvp.model.entity.data.FeedBackTypeManager;
import com.seven.movie.user.mvp.model.listener.RefreshSubmitListener;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.Subscriber;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0010\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020EH\u0002J\u0010\u0010F\u001a\u00020C2\u0006\u0010G\u001a\u00020\bH\u0007J\u0012\u0010H\u001a\u00020C2\b\u0010I\u001a\u0004\u0018\u00010JH\u0016J\u000e\u0010K\u001a\u00020C2\u0006\u0010-\u001a\u00020,J\b\u0010L\u001a\u00020CH\u0002J\b\u0010M\u001a\u00020CH\u0002J\b\u0010N\u001a\u00020CH\u0016J\b\u0010O\u001a\u00020CH\u0002J\u0006\u0010P\u001a\u00020CJ\u000e\u0010Q\u001a\u00020C2\u0006\u0010D\u001a\u00020EJ\u0010\u0010R\u001a\u00020C2\u0006\u0010-\u001a\u00020,H\u0002J\u0010\u0010S\u001a\u00020C2\u0006\u0010-\u001a\u00020,H\u0002J\u0006\u0010T\u001a\u00020CJ\b\u0010U\u001a\u00020CH\u0002J\u0010\u0010V\u001a\u00020C2\u0006\u0010D\u001a\u00020EH\u0002J\u000e\u0010W\u001a\u00020C2\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u0010X\u001a\u00020C2\u0006\u0010Y\u001a\u00020ZJ\b\u0010[\u001a\u00020CH\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u000e\u0010\u001b\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010 \u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u000e\u001a\u0004\b\"\u0010#R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010(\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010)X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010-\u001a\u00020,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001a\u00102\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001b\u00107\u001a\u0002088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u0010\u000e\u001a\u0004\b9\u0010:R\u001b\u0010<\u001a\u00020=8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b@\u0010\u000e\u001a\u0004\b>\u0010?R\u000e\u0010A\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\\"}, d2 = {"Lcom/seven/movie/user/mvp/presenter/FeedBackDetail2Presenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/user/mvp/contract/FeedBackDetail2Contract$Model;", "Lcom/seven/movie/user/mvp/contract/FeedBackDetail2Contract$View;", "model", "rootView", "(Lcom/seven/movie/user/mvp/contract/FeedBackDetail2Contract$Model;Lcom/seven/movie/user/mvp/contract/FeedBackDetail2Contract$View;)V", "clientFailReason", "", "conversionRenameService", "Lcom/seven/movie/commonservice/lvideo/service/ConversionRenameService;", "getConversionRenameService", "()Lcom/seven/movie/commonservice/lvideo/service/ConversionRenameService;", "conversionRenameService$delegate", "Lkotlin/Lazy;", "feedBackTypeManager", "Lcom/seven/movie/user/mvp/model/entity/data/FeedBackTypeManager;", "getFeedBackTypeManager", "()Lcom/seven/movie/user/mvp/model/entity/data/FeedBackTypeManager;", "setFeedBackTypeManager", "(Lcom/seven/movie/user/mvp/model/entity/data/FeedBackTypeManager;)V", "filmName", "isInputText", "", "()Z", "setInputText", "(Z)V", "isOtherInto", "mHandler", "Landroid/os/Handler;", "mPhoneMedia", "Lcom/seven/movie/commonservice/uploadfile/bean/PhoneMedia;", "mPopupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "getMPopupWindowService", "()Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "mPopupWindowService$delegate", "mRunnable", "Ljava/lang/Runnable;", "orderId", "postFiles", "", "Lcom/seven/movie/commonres/entity/PostFile;", "rechargeId", "", "status", "getStatus", "()I", "setStatus", "(I)V", "title", "getTitle", "()Ljava/lang/String;", j.d, "(Ljava/lang/String;)V", "uploadService", "Lcom/seven/movie/commonservice/lvideo/service/UploadService;", "getUploadService", "()Lcom/seven/movie/commonservice/lvideo/service/UploadService;", "uploadService$delegate", "userModelService", "Lcom/seven/movie/commonservice/user/service/UserModelService;", "getUserModelService", "()Lcom/seven/movie/commonservice/user/service/UserModelService;", "userModelService$delegate", "videoId", "compressPic", "", "postContent", "Lcom/seven/movie/commonservice/community/bean/PostContent;", "getOrderId", "id", "init", "dataIntent", "Landroid/content/Intent;", "initData", "initPhoneMedia", "initRunabale", "onDestroy", "queryQa", "queryQaTypePage", "sendPost", "setFeedBackInfo", "setOtherIntoData", "setSubmitEvent", "setSubmitFeedBack", "setVideoInfo", "setmInputText", "submitFeedback", "feedbackq", "Lcom/seven/movie/commonservice/user/bean/FeedBackNewq;", "uploadVideo", "module_user_hlwRelease"}, k = 1, mv = {1, 4, 0})
@ActivityScope
/* loaded from: classes.dex */
public final class FeedBackDetail2Presenter extends HLWBasePresenter<FeedBackDetail2Contract.Model, FeedBackDetail2Contract.View> {
    private final Lazy conversionRenameService$delegate;
    @Nullable
    private FeedBackTypeManager feedBackTypeManager;
    private boolean isInputText;
    private boolean isOtherInto;
    private final Lazy mPopupWindowService$delegate;
    private Runnable mRunnable;
    private List<PostFile> postFiles;
    private int rechargeId;
    private final Lazy uploadService$delegate;
    private final Lazy userModelService$delegate;
    private int videoId;
    private int status = 4;
    @NotNull
    private String title = "";
    private PhoneMedia mPhoneMedia = new PhoneMedia();
    private final Handler mHandler = new Handler();
    private String orderId = "";
    private String filmName = "";
    private String clientFailReason = "";

    private final ConversionRenameService getConversionRenameService() {
        return (ConversionRenameService) this.conversionRenameService$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PopupWindowService getMPopupWindowService() {
        return (PopupWindowService) this.mPopupWindowService$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UploadService getUploadService() {
        return (UploadService) this.uploadService$delegate.getValue();
    }

    private final UserModelService getUserModelService() {
        return (UserModelService) this.userModelService$delegate.getValue();
    }

    public static final /* synthetic */ FeedBackDetail2Contract.View access$getMRootView$p(FeedBackDetail2Presenter feedBackDetail2Presenter) {
        return (FeedBackDetail2Contract.View) feedBackDetail2Presenter.mRootView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public FeedBackDetail2Presenter(@NotNull FeedBackDetail2Contract.Model model, @NotNull FeedBackDetail2Contract.View rootView) {
        super(model, rootView);
        Lazy lazy;
        Lazy lazy2;
        Lazy lazy3;
        Lazy lazy4;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        lazy = LazyKt__LazyJVMKt.lazy(FeedBackDetail2Presenter$uploadService$2.INSTANCE);
        this.uploadService$delegate = lazy;
        lazy2 = LazyKt__LazyJVMKt.lazy(FeedBackDetail2Presenter$mPopupWindowService$2.INSTANCE);
        this.mPopupWindowService$delegate = lazy2;
        lazy3 = LazyKt__LazyJVMKt.lazy(FeedBackDetail2Presenter$userModelService$2.INSTANCE);
        this.userModelService$delegate = lazy3;
        lazy4 = LazyKt__LazyJVMKt.lazy(FeedBackDetail2Presenter$conversionRenameService$2.INSTANCE);
        this.conversionRenameService$delegate = lazy4;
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

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(@Nullable Intent intent) {
        String str;
        String str2;
        String str3;
        String str4;
        super.init(intent);
        int i = 4;
        if (intent != null) {
            i = intent.getIntExtra("type", 4);
        }
        this.status = i;
        if (intent == null || (str = intent.getStringExtra("title")) == null) {
            str = "";
        }
        this.title = str;
        int i2 = 0;
        this.isOtherInto = intent != null ? intent.getBooleanExtra(ApiConstant.IS_OTHER_INTO, false) : false;
        this.videoId = intent != null ? intent.getIntExtra(ApiConstant.VIDEO_ID, 0) : 0;
        if (intent == null || (str2 = intent.getStringExtra(ApiConstant.GOODS_ID)) == null) {
            str2 = "";
        }
        this.orderId = str2;
        if (intent != null) {
            i2 = intent.getIntExtra(ApiConstant.RECHARGE_ID, 0);
        }
        this.rechargeId = i2;
        if (intent == null || (str3 = intent.getStringExtra(ApiConstant.FILM_NAME)) == null) {
            str3 = "";
        }
        this.filmName = str3;
        if (intent == null || (str4 = intent.getStringExtra(ApiConstant.CLIENT_FAIL_REASON)) == null) {
            str4 = "";
        }
        this.clientFailReason = str4;
        ((FeedBackDetail2Contract.View) this.mRootView).setTitle(this.title);
        initData(this.status);
        initPhoneMedia();
    }

    public final void initData(int i) {
        if (i == 4) {
            ((FeedBackDetail2Contract.View) this.mRootView).setExampleHeaderView();
        }
        if (this.isOtherInto) {
            setOtherIntoData(i);
        } else {
            setFeedBackInfo(i);
        }
    }

    private final void setOtherIntoData(int i) {
        if (i == 4 || i == 5 || i == 9) {
            ((FeedBackDetail2Contract.View) this.mRootView).showNewLoading();
            queryQaTypePage();
        } else if (i != 10) {
            queryQa();
        } else {
            ((FeedBackDetail2Contract.View) this.mRootView).showNewLoading();
            setFeedBackInfo(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setFeedBackInfo(int i) {
        FrameLayout frameLayout = ((FeedBackDetail2Contract.View) this.mRootView).getFrameLayout();
        V mRootView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
        Activity hActivity = ((FeedBackDetail2Contract.View) mRootView).getHActivity();
        Intrinsics.checkNotNullExpressionValue(hActivity, "mRootView.hActivity");
        this.feedBackTypeManager = new FeedBackTypeManager(frameLayout, i, hActivity, this.orderId, this.rechargeId);
        FeedBackTypeManager feedBackTypeManager = this.feedBackTypeManager;
        if (feedBackTypeManager != null) {
            feedBackTypeManager.refreshSubmit(new RefreshSubmitListener() { // from class: com.seven.movie.user.mvp.presenter.FeedBackDetail2Presenter$setFeedBackInfo$1
                @Override // com.seven.movie.user.mvp.model.listener.RefreshSubmitListener
                public void refreshSubmit() {
                    FeedBackDetail2Contract.View access$getMRootView$p = FeedBackDetail2Presenter.access$getMRootView$p(FeedBackDetail2Presenter.this);
                    boolean z = false;
                    if (FeedBackDetail2Presenter.this.isInputText()) {
                        FeedBackTypeManager feedBackTypeManager2 = FeedBackDetail2Presenter.this.getFeedBackTypeManager();
                        if (feedBackTypeManager2 != null ? feedBackTypeManager2.isSubmit() : false) {
                            z = true;
                        }
                    }
                    access$getMRootView$p.refreshBtn(z);
                }
            });
        }
    }

    private final void queryQa() {
        ((FeedBackDetail2Contract.View) this.mRootView).showNewLoading();
        BasePageReq basePageReq = new BasePageReq();
        basePageReq.setCurrentPage(1);
        basePageReq.setPageSize(40);
        getUserModelService().queryQa(composeNoLoading(), new NetModelCallback<List<? extends QuestionQAp>>() { // from class: com.seven.movie.user.mvp.presenter.FeedBackDetail2Presenter$queryQa$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            public void onSuccess(@Nullable List<? extends QuestionQAp> list) {
                FeedBackDetail2Presenter.this.queryQaTypePage();
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@Nullable String str) {
                FeedBackDetail2Presenter.access$getMRootView$p(FeedBackDetail2Presenter.this).showErrorView();
                FeedBackDetail2Presenter.access$getMRootView$p(FeedBackDetail2Presenter.this).hiddenNewLoading();
            }
        }, basePageReq);
    }

    public final void queryQaTypePage() {
        getUserModelService().queryQaTypePage(composeNoLoading(), new NetModelCallback<QaTypeInfo>() { // from class: com.seven.movie.user.mvp.presenter.FeedBackDetail2Presenter$queryQaTypePage$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            public void onSuccess(@Nullable QaTypeInfo qaTypeInfo) {
                FeedBackDetail2Presenter.access$getMRootView$p(FeedBackDetail2Presenter.this).hiddenNewLoading();
                FeedBackDetail2Presenter feedBackDetail2Presenter = FeedBackDetail2Presenter.this;
                feedBackDetail2Presenter.setFeedBackInfo(feedBackDetail2Presenter.getStatus());
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@Nullable String str) {
                FeedBackDetail2Presenter.access$getMRootView$p(FeedBackDetail2Presenter.this).showErrorView();
                FeedBackDetail2Presenter.access$getMRootView$p(FeedBackDetail2Presenter.this).hiddenNewLoading();
            }
        });
    }

    public final void setmInputText(boolean z) {
        this.isInputText = z;
        FeedBackDetail2Contract.View view = (FeedBackDetail2Contract.View) this.mRootView;
        boolean z2 = false;
        if (z) {
            FeedBackTypeManager feedBackTypeManager = this.feedBackTypeManager;
            if (feedBackTypeManager != null ? feedBackTypeManager.isSubmit() : false) {
                z2 = true;
            }
        }
        view.refreshBtn(z2);
    }

    @Subscriber(tag = EventBusHub.FEEDBACK_ORDER_ID)
    public final void getOrderId(@NotNull String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        FeedBackTypeManager feedBackTypeManager = this.feedBackTypeManager;
        if (feedBackTypeManager != null) {
            feedBackTypeManager.setOrderId(id);
        }
        FeedBackDetail2Contract.View view = (FeedBackDetail2Contract.View) this.mRootView;
        boolean z = false;
        if (this.isInputText) {
            FeedBackTypeManager feedBackTypeManager2 = this.feedBackTypeManager;
            if (feedBackTypeManager2 != null ? feedBackTypeManager2.isSubmit() : false) {
                z = true;
            }
        }
        view.refreshBtn(z);
    }

    private final void initPhoneMedia() {
        UploadTokenFeedBackResponse uploadConfig = UploadFeedBackInfoUtils.INSTANCE.getUploadConfig();
        PhoneMedia phoneMedia = this.mPhoneMedia;
        Intrinsics.checkNotNull(uploadConfig);
        phoneMedia.setMaxDuration(uploadConfig.getUploadMaxDuration());
        this.mPhoneMedia.setMinDuration(uploadConfig.getUploadMinDuration());
        this.mPhoneMedia.setFileMaxSize(uploadConfig.getUploadMaxSize());
        ((FeedBackDetail2Contract.View) this.mRootView).setPhoneMedia(this.mPhoneMedia);
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0026, code lost:
        if (r0.get(0).getViewType() == 0) goto L_0x0028;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setSubmitEvent() {
        /*
            r3 = this;
            V extends com.jess.arms.mvp.IView r0 = r3.mRootView
            com.seven.movie.user.mvp.contract.FeedBackDetail2Contract$View r0 = (com.seven.movie.user.mvp.contract.FeedBackDetail2Contract.View) r0
            java.util.List r0 = r0.getPostfile()
            r3.postFiles = r0
            java.util.List<com.seven.movie.commonres.entity.PostFile> r0 = r3.postFiles
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.size()
            r1 = 1
            if (r0 != r1) goto L_0x0028
            java.util.List<com.seven.movie.commonres.entity.PostFile> r0 = r3.postFiles
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r2 = 0
            java.lang.Object r0 = r0.get(r2)
            com.seven.movie.commonres.entity.PostFile r0 = (com.seven.movie.commonres.entity.PostFile) r0
            int r0 = r0.getViewType()
            if (r0 != 0) goto L_0x0033
        L_0x0028:
            java.util.List<com.seven.movie.commonres.entity.PostFile> r0 = r3.postFiles
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.size()
            if (r0 <= r1) goto L_0x0037
        L_0x0033:
            r3.uploadVideo()
            goto L_0x003a
        L_0x0037:
            r3.setSubmitFeedBack()
        L_0x003a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.user.mvp.presenter.FeedBackDetail2Presenter.setSubmitEvent():void");
    }

    private final void setSubmitFeedBack() {
        FeedBackNewq feedBackNewq = new FeedBackNewq();
        feedBackNewq.setQuestionDesc(((FeedBackDetail2Contract.View) this.mRootView).getEtUserFeedBackText());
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
            FeedBackTypeManager feedBackTypeManager2 = this.feedBackTypeManager;
            feedBackNewq.setObjId(feedBackTypeManager2 != null ? feedBackTypeManager2.getOrderId() : null);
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
        ArrayList arrayList = new ArrayList();
        List<PostFile> list = this.postFiles;
        Intrinsics.checkNotNull(list);
        int size = list.size();
        for (int i = 0; i < size; i++) {
            List<PostFile> list2 = this.postFiles;
            Intrinsics.checkNotNull(list2);
            PostFile postFile = list2.get(i);
            int viewType = postFile.getViewType();
            if (viewType == 1) {
                arrayList.add(postFile.getFilePath());
            } else if (viewType == 2) {
                postContent.setVodPath(postFile.getFilePath());
                postContent.setCoverImg(postFile.getCoverVideoPath());
            }
        }
        postContent.setImgs(arrayList);
        if (!TextUtils.isEmpty(postContent.getVodPath())) {
            setVideoInfo(postContent);
        } else {
            compressPic(postContent);
        }
    }

    private final void compressPic(final PostContent postContent) {
        List<String> imgs = postContent.getImgs();
        if (imgs == null || !(!imgs.isEmpty())) {
            sendPost(postContent);
            return;
        }
        ConversionRenameService conversionRenameService = getConversionRenameService();
        V mRootView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
        Activity hActivity = ((FeedBackDetail2Contract.View) mRootView).getHActivity();
        Intrinsics.checkNotNullExpressionValue(hActivity, "mRootView.hActivity");
        List<String> imgs2 = postContent.getImgs();
        Intrinsics.checkNotNull(imgs2);
        conversionRenameService.getCompressPic(hActivity, imgs2, new NetModelCallback<ArrayList<String>>() { // from class: com.seven.movie.user.mvp.presenter.FeedBackDetail2Presenter$compressPic$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            public void onSuccess(@Nullable ArrayList<String> arrayList) {
                postContent.setImgs(arrayList);
                FeedBackDetail2Presenter.this.sendPost(postContent);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@Nullable String str) {
                FeedBackDetail2Presenter.this.sendPost(postContent);
            }
        });
    }

    public final void submitFeedback(@NotNull FeedBackNewq feedbackq) {
        Intrinsics.checkNotNullParameter(feedbackq, "feedbackq");
        getUserModelService().save(composeNoLoading(), new NetModelCallback<String>() { // from class: com.seven.movie.user.mvp.presenter.FeedBackDetail2Presenter$submitFeedback$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            /* JADX WARN: Code restructure failed: missing block: B:5:0x000f, code lost:
                if (r0 == 0) goto L_0x0011;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void onSuccess(@org.jetbrains.annotations.Nullable java.lang.String r3) {
                /*
                    r2 = this;
                    com.seven.movie.user.mvp.presenter.FeedBackDetail2Presenter r0 = com.seven.movie.user.mvp.presenter.FeedBackDetail2Presenter.this
                    int r0 = r0.getStatus()
                    r1 = 7
                    if (r0 != r1) goto L_0x0011
                    com.seven.movie.user.mvp.presenter.FeedBackDetail2Presenter r0 = com.seven.movie.user.mvp.presenter.FeedBackDetail2Presenter.this
                    int r0 = com.seven.movie.user.mvp.presenter.FeedBackDetail2Presenter.access$getVideoId$p(r0)
                    if (r0 != 0) goto L_0x0014
                L_0x0011:
                    com.seven.movie.common.utils.StartActivityUtils.startChatOrder(r3)
                L_0x0014:
                    com.seven.movie.user.mvp.presenter.FeedBackDetail2Presenter r3 = com.seven.movie.user.mvp.presenter.FeedBackDetail2Presenter.this
                    com.seven.movie.user.mvp.contract.FeedBackDetail2Contract$View r3 = com.seven.movie.user.mvp.presenter.FeedBackDetail2Presenter.access$getMRootView$p(r3)
                    r3.killMyself()
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.user.mvp.presenter.FeedBackDetail2Presenter$submitFeedback$1.onSuccess(java.lang.String):void");
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@Nullable String str) {
                FeedBackDetail2Contract.View access$getMRootView$p = FeedBackDetail2Presenter.access$getMRootView$p(FeedBackDetail2Presenter.this);
                if (str == null) {
                    str = "";
                }
                access$getMRootView$p.showMessage(str);
            }
        }, feedbackq);
    }

    private final void setVideoInfo(PostContent postContent) {
        getConversionRenameService().getVideoInfo(postContent, new NetModelCallback<PostContent>() { // from class: com.seven.movie.user.mvp.presenter.FeedBackDetail2Presenter$setVideoInfo$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            public void onSuccess(@NotNull PostContent data) {
                Intrinsics.checkNotNullParameter(data, "data");
                FeedBackDetail2Presenter.this.sendPost(data);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@Nullable String str) {
                if (str != null) {
                    FeedBackDetail2Presenter.access$getMRootView$p(FeedBackDetail2Presenter.this).showMessage(str);
                }
            }
        });
    }

    public final void sendPost(@NotNull PostContent postContent) {
        String str;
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
        uploadTask.setFeedbackContent(((FeedBackDetail2Contract.View) this.mRootView).getEtUserFeedBackText());
        int i = this.videoId;
        int i2 = 0;
        if (i != 0) {
            uploadTask.setObjId(String.valueOf(i));
            uploadTask.setPlayFlag(1);
            uploadTask.setFilmName(this.filmName);
            uploadTask.setClientFailReason(this.clientFailReason);
        } else {
            FeedBackTypeManager feedBackTypeManager = this.feedBackTypeManager;
            if (feedBackTypeManager == null || (str = feedBackTypeManager.getOrderId()) == null) {
                str = "";
            }
            uploadTask.setObjId(str);
            uploadTask.setPlayFlag(0);
        }
        if (this.status == 10) {
            uploadTask.setQaCfId(100001);
        } else {
            FeedBackTypeManager feedBackTypeManager2 = this.feedBackTypeManager;
            if (feedBackTypeManager2 != null) {
                i2 = feedBackTypeManager2.getQaCfId();
            }
            uploadTask.setQaCfId(i2);
        }
        uploadTask.setQaId(this.status);
        uploadTask.setImgLocalUrl(postContent.getCoverImg());
        getUploadService().setUploadTask(uploadTask);
        getUploadService().startUploadVideo(uploadTask);
        PopupWindowService mPopupWindowService = getMPopupWindowService();
        V mRootView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
        mPopupWindowService.uploadProgressBar(((FeedBackDetail2Contract.View) mRootView).getHActivity(), new View.OnClickListener() { // from class: com.seven.movie.user.mvp.presenter.FeedBackDetail2Presenter$sendPost$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PopupWindowService mPopupWindowService2;
                mPopupWindowService2 = FeedBackDetail2Presenter.this.getMPopupWindowService();
                FeedBackDetail2Contract.View mRootView2 = FeedBackDetail2Presenter.access$getMRootView$p(FeedBackDetail2Presenter.this);
                Intrinsics.checkNotNullExpressionValue(mRootView2, "mRootView");
                mPopupWindowService2.cancelUploadView(mRootView2.getHActivity(), new OnConfirm() { // from class: com.seven.movie.user.mvp.presenter.FeedBackDetail2Presenter$sendPost$1.1
                    @Override // com.seven.movie.commonservice.lvideo.service.OnConfirm
                    public final void onConfirm() {
                        UploadService uploadService;
                        UploadService uploadService2;
                        PopupWindowService mPopupWindowService3;
                        uploadService = FeedBackDetail2Presenter.this.getUploadService();
                        uploadService.cancelUploadTask();
                        uploadService2 = FeedBackDetail2Presenter.this.getUploadService();
                        uploadService2.deleteAllTask();
                        mPopupWindowService3 = FeedBackDetail2Presenter.this.getMPopupWindowService();
                        mPopupWindowService3.hiddenUploadLoading();
                    }
                }, new OnConfirm() { // from class: com.seven.movie.user.mvp.presenter.FeedBackDetail2Presenter$sendPost$1.2
                    @Override // com.seven.movie.commonservice.lvideo.service.OnConfirm
                    public final void onConfirm() {
                        FeedBackDetail2Presenter.access$getMRootView$p(FeedBackDetail2Presenter.this).showMessage("已取消上传");
                    }
                });
            }
        });
        initRunabale();
        this.mHandler.postDelayed(this.mRunnable, 300L);
    }

    private final void initRunabale() {
        this.mRunnable = new Runnable() { // from class: com.seven.movie.user.mvp.presenter.FeedBackDetail2Presenter$initRunabale$1
            @Override // java.lang.Runnable
            public final void run() {
                UploadService uploadService;
                uploadService = FeedBackDetail2Presenter.this.getUploadService();
                uploadService.setListener(new DownloadCallBack() { // from class: com.seven.movie.user.mvp.presenter.FeedBackDetail2Presenter$initRunabale$1.1
                    @Override // com.seven.movie.commonservice.lvideo.service.DownloadCallBack
                    public void workOrdersuccess(@Nullable UploadTask uploadTask) {
                    }

                    /* JADX WARN: Code restructure failed: missing block: B:5:0x0032, code lost:
                        if (r0 == 0) goto L_0x0034;
                     */
                    @Override // com.seven.movie.commonservice.lvideo.service.DownloadCallBack
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    public void success(@org.jetbrains.annotations.NotNull java.lang.String r5) {
                        /*
                            r4 = this;
                            java.lang.String r0 = "workCode"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                            com.seven.movie.user.mvp.presenter.FeedBackDetail2Presenter$initRunabale$1 r0 = com.seven.movie.user.mvp.presenter.FeedBackDetail2Presenter$initRunabale$1.this
                            com.seven.movie.user.mvp.presenter.FeedBackDetail2Presenter r0 = com.seven.movie.user.mvp.presenter.FeedBackDetail2Presenter.this
                            com.seven.movie.commonservice.dialog.service.PopupWindowService r0 = com.seven.movie.user.mvp.presenter.FeedBackDetail2Presenter.access$getMPopupWindowService$p(r0)
                            r1 = 100
                            r3 = 3
                            r0.setUploadProgress(r1, r3)
                            com.seven.movie.user.mvp.presenter.FeedBackDetail2Presenter$initRunabale$1 r0 = com.seven.movie.user.mvp.presenter.FeedBackDetail2Presenter$initRunabale$1.this
                            com.seven.movie.user.mvp.presenter.FeedBackDetail2Presenter r0 = com.seven.movie.user.mvp.presenter.FeedBackDetail2Presenter.this
                            com.seven.movie.commonservice.dialog.service.PopupWindowService r0 = com.seven.movie.user.mvp.presenter.FeedBackDetail2Presenter.access$getMPopupWindowService$p(r0)
                            r0.hiddenUploadLoading()
                            com.seven.movie.user.mvp.presenter.FeedBackDetail2Presenter$initRunabale$1 r0 = com.seven.movie.user.mvp.presenter.FeedBackDetail2Presenter$initRunabale$1.this
                            com.seven.movie.user.mvp.presenter.FeedBackDetail2Presenter r0 = com.seven.movie.user.mvp.presenter.FeedBackDetail2Presenter.this
                            int r0 = r0.getStatus()
                            r1 = 7
                            if (r0 != r1) goto L_0x0034
                            com.seven.movie.user.mvp.presenter.FeedBackDetail2Presenter$initRunabale$1 r0 = com.seven.movie.user.mvp.presenter.FeedBackDetail2Presenter$initRunabale$1.this
                            com.seven.movie.user.mvp.presenter.FeedBackDetail2Presenter r0 = com.seven.movie.user.mvp.presenter.FeedBackDetail2Presenter.this
                            int r0 = com.seven.movie.user.mvp.presenter.FeedBackDetail2Presenter.access$getVideoId$p(r0)
                            if (r0 != 0) goto L_0x0037
                        L_0x0034:
                            com.seven.movie.common.utils.StartActivityUtils.startChatOrder(r5)
                        L_0x0037:
                            com.seven.movie.user.mvp.presenter.FeedBackDetail2Presenter$initRunabale$1 r5 = com.seven.movie.user.mvp.presenter.FeedBackDetail2Presenter$initRunabale$1.this
                            com.seven.movie.user.mvp.presenter.FeedBackDetail2Presenter r5 = com.seven.movie.user.mvp.presenter.FeedBackDetail2Presenter.this
                            com.seven.movie.user.mvp.contract.FeedBackDetail2Contract$View r5 = com.seven.movie.user.mvp.presenter.FeedBackDetail2Presenter.access$getMRootView$p(r5)
                            r5.killMyself()
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.user.mvp.presenter.FeedBackDetail2Presenter$initRunabale$1.AnonymousClass1.success(java.lang.String):void");
                    }

                    @Override // com.seven.movie.commonservice.lvideo.service.DownloadCallBack
                    public void onProgress(int i) {
                        PopupWindowService mPopupWindowService;
                        mPopupWindowService = FeedBackDetail2Presenter.this.getMPopupWindowService();
                        mPopupWindowService.setUploadProgress(i, 1);
                    }

                    @Override // com.seven.movie.commonservice.lvideo.service.DownloadCallBack
                    public void onFail(@NotNull String code) {
                        PopupWindowService mPopupWindowService;
                        UploadService uploadService2;
                        UploadService uploadService3;
                        Intrinsics.checkNotNullParameter(code, "code");
                        mPopupWindowService = FeedBackDetail2Presenter.this.getMPopupWindowService();
                        mPopupWindowService.hiddenUploadLoading();
                        uploadService2 = FeedBackDetail2Presenter.this.getUploadService();
                        uploadService2.cancelUploadTask();
                        uploadService3 = FeedBackDetail2Presenter.this.getUploadService();
                        uploadService3.deleteAllTask();
                        FeedBackDetail2Presenter.access$getMRootView$p(FeedBackDetail2Presenter.this).showMessage(code);
                    }
                });
            }
        };
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void onDestroy() {
        Runnable runnable;
        super.onDestroy();
        if (getUploadService() != null) {
            getUploadService().removeCallBack();
        }
        Handler handler = this.mHandler;
        if (handler != null && (runnable = this.mRunnable) != null) {
            handler.removeCallbacks(runnable);
        }
    }
}
