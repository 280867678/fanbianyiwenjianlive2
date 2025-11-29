package com.seven.movie.lvideo.mvp.presenter;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import com.ffmpeg.util.ConcatVideo;
import com.ffmpeg.util.ConcatVideoListener;
import com.ffmpeg.util.entity.VideoInfo;
import com.ffmpeg.util.entity.VideoSet;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.utils.BitmapUtil;
import com.seven.movie.commonres.utils.CommonUtils;
import com.seven.movie.commonres.utils.NumberUtils;
import com.seven.movie.commonres.utils.VideoPathUtils;
import com.seven.movie.commonres.utils.data.UploadInfoUtils;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.lvideo.bean.LocalVideoInfo;
import com.seven.movie.commonservice.lvideo.bean.SearchTypep;
import com.seven.movie.commonservice.lvideo.bean.TitleCheckBean;
import com.seven.movie.commonservice.lvideo.bean.TranscodeBean;
import com.seven.movie.commonservice.lvideo.bean.UploadInfoConfig;
import com.seven.movie.commonservice.lvideo.service.LVideoModelService;
import com.seven.movie.commonservice.lvideo.service.UploadService;
import com.seven.movie.commonservice.lvideo.service.UploadTask;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.lvideo.C4717R;
import com.seven.movie.lvideo.mvp.contract.UploadLVideoContract;
import com.seven.movie.lvideo.mvp.model.api.Api;
import com.seven.movie.lvideo.mvp.model.data.TagDataManager;
import com.seven.movie.lvideo.mvp.model.entity.TagBean;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.Subscriber;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J.\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u001aJ\u0010\u0010$\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020&H\u0007J\b\u0010'\u001a\u00020\u0010H\u0002J\b\u0010(\u001a\u00020\u0010H\u0002J\u0006\u0010)\u001a\u00020\u001aJ\u000e\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00100+H\u0002J\u0006\u0010,\u001a\u00020\u001aJ\b\u0010-\u001a\u00020\u001eH\u0002J \u0010.\u001a\u00020\u001e2\b\u0010/\u001a\u0004\u0018\u00010\u00102\f\u00100\u001a\b\u0012\u0004\u0012\u00020201H\u0002J\u0012\u00103\u001a\u00020\u001e2\b\u00104\u001a\u0004\u0018\u000105H\u0016J\b\u00106\u001a\u00020\u001eH\u0002J\u001a\u00107\u001a\u00020\u001e2\b\u0010/\u001a\u0004\u0018\u00010\u00102\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0012\u00108\u001a\u00020\u001e2\b\u0010/\u001a\u0004\u0018\u00010\u0010H\u0002J\b\u00109\u001a\u00020\u001eH\u0016J\b\u0010:\u001a\u00020\u001eH\u0002J\b\u0010;\u001a\u00020\u001eH\u0002J\u0012\u0010<\u001a\u00020\u001e2\b\u0010=\u001a\u0004\u0018\u00010\u0010H\u0002J\u0010\u0010>\u001a\u00020\u001e2\b\u0010/\u001a\u0004\u0018\u00010\u0010J\u0018\u0010?\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\u00102\b\u0010=\u001a\u0004\u0018\u00010\u0010J\u0018\u0010@\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\u00102\b\u0010=\u001a\u0004\u0018\u00010\u0010R\u001a\u0010\u0007\u001a\u00020\bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082.¢\u0006\u0002\n\u0000¨\u0006A"}, m104d2 = {"Lcom/seven/movie/lvideo/mvp/presenter/UploadLVideoPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/lvideo/mvp/contract/UploadLVideoContract$Model;", "Lcom/seven/movie/lvideo/mvp/contract/UploadLVideoContract$View;", "model", "rootView", "(Lcom/seven/movie/lvideo/mvp/contract/UploadLVideoContract$Model;Lcom/seven/movie/lvideo/mvp/contract/UploadLVideoContract$View;)V", HBaseModel.cacheApiKey, "Lcom/seven/movie/lvideo/mvp/model/api/Api;", "getApi", "()Lcom/seven/movie/lvideo/mvp/model/api/Api;", "setApi", "(Lcom/seven/movie/lvideo/mvp/model/api/Api;)V", "duration", "", "durationConfig", "", "fileName", "mLVideoModelService", "Lcom/seven/movie/commonservice/lvideo/service/LVideoModelService;", "mPopupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "size", "transcodeBean", "Lcom/seven/movie/commonservice/lvideo/bean/TranscodeBean;", "type", "", "uploadService", "Lcom/seven/movie/commonservice/lvideo/service/UploadService;", "addData", "", "canDownload", "coverAddr", "playAddr", "title", ApiConstant.PRICE, "explanation", "agree", "", "getLongTagsId", "getLongTagsName", "getPrice", "getTags", "", "getType", "getUploadConfig", "getVideoInfo", "moviePath", "emitter", "Lio/reactivex/ObservableEmitter;", "Lcom/ffmpeg/util/entity/VideoInfo;", "init", "dataIntent", "Landroid/content/Intent;", "initData", "initVideoInfo", "newVideoUrl", "onDestroy", "queryHotTag", "queryVideoTag", "savePic", "videoUrl", "setVideoInfo", "validateUpLevelUpload", "videoTitleCheck", "module_little_video_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
@ActivityScope
/* loaded from: classes.dex */
public final class UploadLVideoPresenter extends HLWBasePresenter<UploadLVideoContract.Model, UploadLVideoContract.View> {
    @NotNull
    public Api api;
    private long duration;
    private String durationConfig;
    private LVideoModelService mLVideoModelService;
    private PopupWindowService mPopupWindowService;
    private long size;
    private TranscodeBean transcodeBean;
    private UploadService uploadService;
    private String fileName = "";
    private int type = 1;

    public static final /* synthetic */ UploadLVideoContract.View access$getMRootView$p(UploadLVideoPresenter uploadLVideoPresenter) {
        return (UploadLVideoContract.View) uploadLVideoPresenter.mRootView;
    }

    public static final /* synthetic */ TranscodeBean access$getTranscodeBean$p(UploadLVideoPresenter uploadLVideoPresenter) {
        TranscodeBean transcodeBean = uploadLVideoPresenter.transcodeBean;
        if (transcodeBean == null) {
            Intrinsics.throwUninitializedPropertyAccessException("transcodeBean");
        }
        return transcodeBean;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public UploadLVideoPresenter(@NotNull UploadLVideoContract.Model model, @NotNull UploadLVideoContract.View rootView) {
        super(model, rootView);
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }

    @NotNull
    public final Api getApi() {
        Api api = this.api;
        if (api == null) {
            Intrinsics.throwUninitializedPropertyAccessException(HBaseModel.cacheApiKey);
        }
        return api;
    }

    public final void setApi(@NotNull Api api) {
        Intrinsics.checkNotNullParameter(api, "<set-?>");
        this.api = api;
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(@Nullable Intent intent) {
        super.init(intent);
        String str = null;
        String stringExtra = intent != null ? intent.getStringExtra(ApiConstant.DATA) : null;
        long j = 0;
        this.duration = intent != null ? intent.getLongExtra("duration", 0L) : 0L;
        if (intent != null) {
            str = intent.getStringExtra(ApiConstant.DURATION_UPLOAD_CONFIG);
        }
        this.durationConfig = str;
        if (intent != null) {
            j = intent.getLongExtra(ApiConstant.VIDEO_SIZE, 0L);
        }
        this.size = j;
        long j2 = 1000;
        initVideoInfo(stringExtra, this.duration / j2);
        ((UploadLVideoContract.View) this.mRootView).setMovieDuration((int) (this.duration / j2), NumberUtils.getMinTrialDuration(this.durationConfig), NumberUtils.getMaxTrialDuration(this.duration / j2, this.durationConfig));
    }

    private final void initData() {
        TranscodeBean transcodeBean = this.transcodeBean;
        if (transcodeBean == null) {
            Intrinsics.throwUninitializedPropertyAccessException("transcodeBean");
        }
        this.type = transcodeBean.getType();
        UploadLVideoContract.View view = (UploadLVideoContract.View) this.mRootView;
        TranscodeBean transcodeBean2 = this.transcodeBean;
        if (transcodeBean2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("transcodeBean");
        }
        view.setCutVideo(transcodeBean2.getMoviePath());
        Object convertServiceForUri = ARouterUtils.convertServiceForUri(RouterHub.LittleVideoComponent.LVIDEO_MODEL_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri, "ARouterUtils.convertServ…ent.LVIDEO_MODEL_SERVICE)");
        this.mLVideoModelService = (LVideoModelService) convertServiceForUri;
        Object convertServiceForUri2 = ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri2, "ARouterUtils.convertServ…ent.POPUP_WINDOW_SERVICE)");
        this.mPopupWindowService = (PopupWindowService) convertServiceForUri2;
        Object convertServiceForUri3 = ARouterUtils.convertServiceForUri(RouterHub.UploadComponent.UPLOAD_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri3, "ARouterUtils.convertServ…Component.UPLOAD_SERVICE)");
        this.uploadService = (UploadService) convertServiceForUri3;
        LVideoModelService lVideoModelService = this.mLVideoModelService;
        if (lVideoModelService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLVideoModelService");
        }
        lVideoModelService.initModelService(this.mRepositoryManager);
        getUploadConfig();
        if (this.type == 1) {
            queryVideoTag();
            ((UploadLVideoContract.View) this.mRootView).showAgreeView(false);
            return;
        }
        queryHotTag();
        ((UploadLVideoContract.View) this.mRootView).showAgreeView(false);
    }

    private final void initVideoInfo(String str, long j) {
        this.transcodeBean = new TranscodeBean();
        UploadInfoConfig uploadConfig = UploadInfoUtils.getUploadConfig();
        Intrinsics.checkNotNullExpressionValue(uploadConfig, "UploadInfoUtils.getUploadConfig()");
        int minDuration = uploadConfig.getMinDuration();
        UploadInfoConfig uploadConfig2 = UploadInfoUtils.getUploadConfig();
        Intrinsics.checkNotNullExpressionValue(uploadConfig2, "UploadInfoUtils.getUploadConfig()");
        long longMinDuration = uploadConfig2.getLongMinDuration();
        if (minDuration <= j && longMinDuration > j) {
            TranscodeBean transcodeBean = this.transcodeBean;
            if (transcodeBean == null) {
                Intrinsics.throwUninitializedPropertyAccessException("transcodeBean");
            }
            transcodeBean.setType(2);
        } else {
            TranscodeBean transcodeBean2 = this.transcodeBean;
            if (transcodeBean2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("transcodeBean");
            }
            transcodeBean2.setType(1);
        }
        newVideoUrl(str);
        initData();
    }

    private final void newVideoUrl(String str) {
        TranscodeBean transcodeBean = this.transcodeBean;
        if (transcodeBean == null) {
            Intrinsics.throwUninitializedPropertyAccessException("transcodeBean");
        }
        transcodeBean.setMoviePath(str);
    }

    private final void getUploadConfig() {
        Integer[] numArr;
        UploadInfoConfig data = UploadInfoUtils.getUploadConfig();
        Intrinsics.checkNotNullExpressionValue(data, "data");
        ((UploadLVideoContract.View) this.mRootView).setTips(data, this.type);
        ((UploadLVideoContract.View) this.mRootView).showPrice(data.isOpenBuy());
        if (this.type == 2) {
            numArr = data.getPaidVodUpload();
        } else {
            numArr = data.getLongPaidVodUpload();
        }
        String str = this.type == 2 ? "短" : "长";
        Integer valueOf = numArr != null ? Integer.valueOf(numArr.length) : null;
        Intrinsics.checkNotNull(valueOf);
        if (valueOf.intValue() >= 6) {
            Integer num = numArr[4];
            if (num != null && num.intValue() == 0) {
                ((UploadLVideoContract.View) this.mRootView).isSetPrice(false);
                StringBuilder sb = new StringBuilder();
                sb.append("（再传");
                sb.append(numArr[5]);
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                V mRootView = this.mRootView;
                Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
                Activity hActivity = ((UploadLVideoContract.View) mRootView).getHActivity();
                Intrinsics.checkNotNullExpressionValue(hActivity, "mRootView.hActivity");
                String string = hActivity.getResources().getString(C4717R.string.upload_price_tips_tips);
                Intrinsics.checkNotNullExpressionValue(string, "mRootView.hActivity.reso…g.upload_price_tips_tips)");
                Object[] objArr = {str, str};
                String format = String.format(string, Arrays.copyOf(objArr, objArr.length));
                Intrinsics.checkNotNullExpressionValue(format, "java.lang.String.format(format, *args)");
                sb.append(format);
                ((UploadLVideoContract.View) this.mRootView).showConfigInfo(sb.toString());
            } else {
                ((UploadLVideoContract.View) this.mRootView).isSetPrice(true);
                StringBuilder sb2 = new StringBuilder();
                sb2.append("（可上传");
                sb2.append(numArr[4]);
                StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                Object[] objArr2 = {str};
                String format2 = String.format("个收费%s视频）", Arrays.copyOf(objArr2, objArr2.length));
                Intrinsics.checkNotNullExpressionValue(format2, "java.lang.String.format(format, *args)");
                sb2.append(format2);
                ((UploadLVideoContract.View) this.mRootView).showConfigInfo(sb2.toString());
            }
            V mRootView2 = this.mRootView;
            UploadLVideoContract.View view = (UploadLVideoContract.View) mRootView2;
            StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(mRootView2, "mRootView");
            Activity hActivity2 = ((UploadLVideoContract.View) mRootView2).getHActivity();
            Intrinsics.checkNotNullExpressionValue(hActivity2, "mRootView.hActivity");
            String string2 = hActivity2.getResources().getString(C4717R.string.upload_price_tips_two);
            Intrinsics.checkNotNullExpressionValue(string2, "mRootView.hActivity.reso…ng.upload_price_tips_two)");
            Object[] objArr3 = {numArr[0], str, numArr[1], str};
            String format3 = String.format(string2, Arrays.copyOf(objArr3, objArr3.length));
            Intrinsics.checkNotNullExpressionValue(format3, "java.lang.String.format(format, *args)");
            view.setPriceInfoTwo(format3);
            UploadLVideoContract.View view2 = (UploadLVideoContract.View) this.mRootView;
            Integer num2 = numArr[4];
            view2.isSetPrice(num2 == null || num2.intValue() != 0);
            V mRootView3 = this.mRootView;
            UploadLVideoContract.View view3 = (UploadLVideoContract.View) mRootView3;
            StringCompanionObject stringCompanionObject4 = StringCompanionObject.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(mRootView3, "mRootView");
            Activity hActivity3 = ((UploadLVideoContract.View) mRootView3).getHActivity();
            Intrinsics.checkNotNullExpressionValue(hActivity3, "mRootView.hActivity");
            String string3 = hActivity3.getResources().getString(C4717R.string.upload_price_tips_three);
            Intrinsics.checkNotNullExpressionValue(string3, "mRootView.hActivity.reso….upload_price_tips_three)");
            Object[] objArr4 = {numArr[2], str, numArr[3], str};
            String format4 = String.format(string3, Arrays.copyOf(objArr4, objArr4.length));
            Intrinsics.checkNotNullExpressionValue(format4, "java.lang.String.format(format, *args)");
            view3.setPriceInfoThree(format4);
            ((UploadLVideoContract.View) this.mRootView).showThreeText(true);
        } else {
            ((UploadLVideoContract.View) this.mRootView).isSetPrice(true);
            V mRootView4 = this.mRootView;
            UploadLVideoContract.View view4 = (UploadLVideoContract.View) mRootView4;
            Intrinsics.checkNotNullExpressionValue(mRootView4, "mRootView");
            Activity hActivity4 = ((UploadLVideoContract.View) mRootView4).getHActivity();
            Intrinsics.checkNotNullExpressionValue(hActivity4, "mRootView.hActivity");
            String string4 = hActivity4.getResources().getString(C4717R.string.upload_price_tips_disable_two);
            Intrinsics.checkNotNullExpressionValue(string4, "mRootView.hActivity.reso…d_price_tips_disable_two)");
            view4.setPriceInfoTwo(string4);
            ((UploadLVideoContract.View) this.mRootView).showThreeText(false);
        }
        if (data.getMaxPrice() != 0) {
            int price = getPrice();
            V mRootView5 = this.mRootView;
            UploadLVideoContract.View view5 = (UploadLVideoContract.View) mRootView5;
            StringCompanionObject stringCompanionObject5 = StringCompanionObject.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(mRootView5, "mRootView");
            Activity hActivity5 = ((UploadLVideoContract.View) mRootView5).getHActivity();
            Intrinsics.checkNotNullExpressionValue(hActivity5, "mRootView.hActivity");
            String string5 = hActivity5.getResources().getString(C4717R.string.upload_price_tips_one);
            Intrinsics.checkNotNullExpressionValue(string5, "mRootView.hActivity.reso…ng.upload_price_tips_one)");
            Object[] objArr5 = {Integer.valueOf(price / 100)};
            String format5 = String.format(string5, Arrays.copyOf(objArr5, objArr5.length));
            Intrinsics.checkNotNullExpressionValue(format5, "java.lang.String.format(format, *args)");
            view5.setPriceInfo(format5);
            return;
        }
        V mRootView6 = this.mRootView;
        UploadLVideoContract.View view6 = (UploadLVideoContract.View) mRootView6;
        Intrinsics.checkNotNullExpressionValue(mRootView6, "mRootView");
        Activity hActivity6 = ((UploadLVideoContract.View) mRootView6).getHActivity();
        Intrinsics.checkNotNullExpressionValue(hActivity6, "mRootView.hActivity");
        String string6 = hActivity6.getResources().getString(C4717R.string.upload_price_tips_disable_one);
        Intrinsics.checkNotNullExpressionValue(string6, "mRootView.hActivity.reso…d_price_tips_disable_one)");
        view6.setPriceInfo(string6);
    }

    public final void validateUpLevelUpload(@NotNull final String title, @Nullable final String str) {
        Intrinsics.checkNotNullParameter(title, "title");
        LVideoModelService lVideoModelService = this.mLVideoModelService;
        if (lVideoModelService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLVideoModelService");
        }
        lVideoModelService.validateUpLevelUpload(composeNoLoading(), new NetModelCallback<Integer>() { // from class: com.seven.movie.lvideo.mvp.presenter.UploadLVideoPresenter$validateUpLevelUpload$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str2, String str3) {
                NetModelCallback.CC.$default$onFail(this, str2, str3);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* bridge */ /* synthetic */ void onSuccess(Integer num) {
                onSuccess(num.intValue());
            }

            public void onSuccess(int i) {
                UploadLVideoPresenter.this.videoTitleCheck(title, str);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@Nullable String str2) {
                UploadLVideoPresenter.access$getMRootView$p(UploadLVideoPresenter.this).setSubmitEnable(true);
                UploadLVideoPresenter.access$getMRootView$p(UploadLVideoPresenter.this).hiddenLoading();
            }
        }, this.type - 1);
    }

    public final void videoTitleCheck(@NotNull String title, @Nullable final String str) {
        Intrinsics.checkNotNullParameter(title, "title");
        TitleCheckBean titleCheckBean = new TitleCheckBean();
        titleCheckBean.setTitle(title);
        titleCheckBean.setVodTagNames(getTags());
        titleCheckBean.setPrice(((UploadLVideoContract.View) this.mRootView).getPrice());
        TranscodeBean transcodeBean = this.transcodeBean;
        if (transcodeBean == null) {
            Intrinsics.throwUninitializedPropertyAccessException("transcodeBean");
        }
        titleCheckBean.setVodTable(transcodeBean.getType() == 1 ? TitleCheckBean.LONG : TitleCheckBean.SHORT);
        LVideoModelService lVideoModelService = this.mLVideoModelService;
        if (lVideoModelService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLVideoModelService");
        }
        lVideoModelService.videoTitleCheck(composeNoLoading(), titleCheckBean, new NetModelCallback<Object>() { // from class: com.seven.movie.lvideo.mvp.presenter.UploadLVideoPresenter$videoTitleCheck$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str2, String str3) {
                NetModelCallback.CC.$default$onFail(this, str2, str3);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onSuccess(@Nullable Object obj) {
                UploadLVideoPresenter.this.savePic(str);
                UploadLVideoPresenter.this.setVideoInfo(str);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@Nullable String str2) {
                UploadLVideoPresenter.access$getMRootView$p(UploadLVideoPresenter.this).setSubmitEnable(true);
                UploadLVideoPresenter.access$getMRootView$p(UploadLVideoPresenter.this).hiddenLoading();
            }
        });
    }

    public final void setVideoInfo(@Nullable final String str) {
        Observable.create(new ObservableOnSubscribe<VideoInfo>() { // from class: com.seven.movie.lvideo.mvp.presenter.UploadLVideoPresenter$setVideoInfo$1
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(@NotNull ObservableEmitter<VideoInfo> it2) {
                Intrinsics.checkNotNullParameter(it2, "it");
                UploadLVideoPresenter.this.getVideoInfo(str, it2);
            }
        }).subscribeOn(Schedulers.m107io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer<VideoInfo>() { // from class: com.seven.movie.lvideo.mvp.presenter.UploadLVideoPresenter$setVideoInfo$2
            public final void accept(VideoInfo videoInfo) {
                String str2;
                UploadLVideoPresenter.access$getMRootView$p(UploadLVideoPresenter.this).hiddenLoading();
                UploadLVideoPresenter.access$getMRootView$p(UploadLVideoPresenter.this).setSubmitEnable(true);
                UploadLVideoPresenter uploadLVideoPresenter = UploadLVideoPresenter.this;
                int canDownload = UploadLVideoPresenter.access$getMRootView$p(uploadLVideoPresenter).canDownload();
                str2 = UploadLVideoPresenter.this.fileName;
                String str3 = str;
                Intrinsics.checkNotNull(str3);
                uploadLVideoPresenter.addData(canDownload, str2, str3, UploadLVideoPresenter.access$getMRootView$p(UploadLVideoPresenter.this).getVideoTitle(), UploadLVideoPresenter.access$getMRootView$p(UploadLVideoPresenter.this).getPrice());
            }
        }, new Consumer<Throwable>() { // from class: com.seven.movie.lvideo.mvp.presenter.UploadLVideoPresenter$setVideoInfo$3
            public final void accept(Throwable th) {
                UploadLVideoPresenter.access$getMRootView$p(UploadLVideoPresenter.this).setSubmitEnable(true);
                UploadLVideoPresenter.access$getMRootView$p(UploadLVideoPresenter.this).hiddenLoading();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getVideoInfo(String str, final ObservableEmitter<VideoInfo> observableEmitter) {
        VideoSet videoSet = new VideoSet();
        videoSet.setMainVideoPath(str);
        new ConcatVideo(videoSet).getVideoInfo(new ConcatVideoListener() { // from class: com.seven.movie.lvideo.mvp.presenter.UploadLVideoPresenter$getVideoInfo$1
            @Override // com.ffmpeg.util.ConcatVideoListener
            public /* synthetic */ void onProgress(int i) {
                ConcatVideoListener.CC.$default$onProgress(this, i);
            }

            @Override // com.ffmpeg.util.ConcatVideoListener
            public void onSuccess(@Nullable String str2) {
                observableEmitter.onComplete();
            }

            @Override // com.ffmpeg.util.ConcatVideoListener
            public void onError(int i) {
                observableEmitter.onError(new Throwable());
                UploadLVideoPresenter.access$getMRootView$p(UploadLVideoPresenter.this).showMessage("获取视频信息错误");
            }

            @Override // com.ffmpeg.util.ConcatVideoListener
            public void onInfo(@Nullable VideoInfo videoInfo) {
                String codec;
                CharSequence trim;
                String str2 = null;
                if ((videoInfo != null ? Integer.valueOf(videoInfo.getRotate()) : null) != null) {
                    UploadLVideoPresenter.access$getTranscodeBean$p(UploadLVideoPresenter.this).setRotate(videoInfo.getRotate());
                }
                TranscodeBean access$getTranscodeBean$p = UploadLVideoPresenter.access$getTranscodeBean$p(UploadLVideoPresenter.this);
                if (!(videoInfo == null || (codec = videoInfo.getCodec()) == null)) {
                    if (codec != null) {
                        trim = StringsKt__StringsKt.trim((CharSequence) codec);
                        String obj = trim.toString();
                        if (obj != null) {
                            if (obj != null) {
                                str2 = obj.toLowerCase();
                                Intrinsics.checkNotNullExpressionValue(str2, "(this as java.lang.String).toLowerCase()");
                            } else {
                                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                            }
                        }
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
                    }
                }
                access$getTranscodeBean$p.setTranscode(!Intrinsics.areEqual("h264", str2) ? 1 : 0);
                ObservableEmitter observableEmitter2 = observableEmitter;
                Intrinsics.checkNotNull(videoInfo);
                observableEmitter2.onNext(videoInfo);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void savePic(String str) {
        String newPicFile = VideoPathUtils.getNewPicFile(str);
        Intrinsics.checkNotNullExpressionValue(newPicFile, "VideoPathUtils.getNewPicFile(videoUrl)");
        this.fileName = newPicFile;
        V mRootView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
        BitmapUtil.saveFile2Cache(((UploadLVideoContract.View) mRootView).getHActivity(), this.fileName, ((UploadLVideoContract.View) this.mRootView).getBitmap());
    }

    public final void addData(int i, @NotNull String coverAddr, @NotNull String playAddr, @NotNull String title, int i2) {
        Intrinsics.checkNotNullParameter(coverAddr, "coverAddr");
        Intrinsics.checkNotNullParameter(playAddr, "playAddr");
        Intrinsics.checkNotNullParameter(title, "title");
        UploadTask uploadTask = new UploadTask();
        LocalVideoInfo localVideoInfo = new LocalVideoInfo(playAddr);
        uploadTask.setCanDownload(1);
        uploadTask.setImgLocalUrl(coverAddr);
        uploadTask.setDimension(localVideoInfo.getDimension());
        uploadTask.setDuration(localVideoInfo.getDuration() / 1000);
        uploadTask.setVideoLocalUrl(playAddr);
        long j = this.size;
        if (j != 0) {
            uploadTask.setTotalSize(j / 1024);
        } else {
            uploadTask.setTotalSize(localVideoInfo.getSize() / 1024);
        }
        uploadTask.setTitle(VideoPathUtils.removeSpecialStr(title));
        TranscodeBean transcodeBean = this.transcodeBean;
        if (transcodeBean == null) {
            Intrinsics.throwUninitializedPropertyAccessException("transcodeBean");
        }
        uploadTask.setTranscode(transcodeBean.getTranscode());
        uploadTask.setPrice(i2);
        TranscodeBean transcodeBean2 = this.transcodeBean;
        if (transcodeBean2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("transcodeBean");
        }
        uploadTask.setRotate(transcodeBean2.getRotate());
        uploadTask.setType(this.type);
        uploadTask.setFromType(101);
        uploadTask.setFreeTime(new int[]{i2 != 0 ? ((UploadLVideoContract.View) this.mRootView).getStartFreeTime() : 0, i2 != 0 ? ((UploadLVideoContract.View) this.mRootView).getEndreeTime() : 0});
        if (this.type == 2) {
            uploadTask.setTags(getTags());
        } else {
            uploadTask.setVodTypeList(getLongTagsId());
            uploadTask.setVodTypeNameList(getLongTagsName());
        }
        UploadService uploadService = this.uploadService;
        if (uploadService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uploadService");
        }
        uploadService.setUploadTask(uploadTask);
        UploadService uploadService2 = this.uploadService;
        if (uploadService2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uploadService");
        }
        uploadService2.startUploadVideo(uploadTask);
        StartActivityUtils.uploadList(this.type, 100);
        ((UploadLVideoContract.View) this.mRootView).killMyself();
    }

    @Subscriber(tag = EventBusHub.UPLOAD_EXPLANATION)
    public final void explanation(boolean z) {
        ((UploadLVideoContract.View) this.mRootView).agreeExplanation(true);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void onDestroy() {
        super.onDestroy();
    }

    private final List<String> getTags() {
        ArrayList arrayList = new ArrayList();
        Iterator<TagBean> it2 = ((UploadLVideoContract.View) this.mRootView).getVodTagNames().iterator();
        while (it2.hasNext()) {
            TagBean tag = it2.next();
            Intrinsics.checkNotNullExpressionValue(tag, "tag");
            arrayList.add(tag.getName());
        }
        return arrayList;
    }

    private final String getLongTagsId() {
        StringBuilder sb = new StringBuilder();
        Iterator<TagBean> it2 = ((UploadLVideoContract.View) this.mRootView).getVodTagNames().iterator();
        while (it2.hasNext()) {
            TagBean tag = it2.next();
            Intrinsics.checkNotNullExpressionValue(tag, "tag");
            sb.append(tag.getId());
            sb.append(CommonUtils.COMMA_STR);
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "tags.toString()");
        int length = sb.toString().length() - 1;
        if (sb2 != null) {
            String substring = sb2.substring(0, length);
            Intrinsics.checkNotNullExpressionValue(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return substring;
        }
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    private final String getLongTagsName() {
        StringBuilder sb = new StringBuilder();
        Iterator<TagBean> it2 = ((UploadLVideoContract.View) this.mRootView).getVodTagNames().iterator();
        while (it2.hasNext()) {
            TagBean tag = it2.next();
            Intrinsics.checkNotNullExpressionValue(tag, "tag");
            sb.append(tag.getName());
            sb.append(CommonUtils.COMMA_STR);
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "tags.toString()");
        int length = sb.toString().length() - 1;
        if (sb2 != null) {
            String substring = sb2.substring(0, length);
            Intrinsics.checkNotNullExpressionValue(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return substring;
        }
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    private final void queryHotTag() {
        ObservableSource compose = ((UploadLVideoContract.Model) this.mModel).queryHotShortVideoTagList().compose(composeHasLoading(this.mApplication, this.mRootView));
        final Application application = this.mApplication;
        compose.subscribe(new ResultHandleSubscriber<List<? extends TagBean>>(application) { // from class: com.seven.movie.lvideo.mvp.presenter.UploadLVideoPresenter$queryHotTag$1
            public void onSuccessHandler(@NotNull List<? extends TagBean> result) {
                int i;
                Intrinsics.checkNotNullParameter(result, "result");
                UploadLVideoContract.View access$getMRootView$p = UploadLVideoPresenter.access$getMRootView$p(UploadLVideoPresenter.this);
                i = UploadLVideoPresenter.this.type;
                access$getMRootView$p.setHotLabel(result, i);
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerMsg(@NotNull String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.onErrorHandlerMsg(msg);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void queryVideoTag() {
        LVideoModelService lVideoModelService = this.mLVideoModelService;
        if (lVideoModelService == 0) {
            Intrinsics.throwUninitializedPropertyAccessException("mLVideoModelService");
        }
        lVideoModelService.getSearchTypeInfo(composeHasLoading(this.mRootView), new NetModelCallback<List<? extends SearchTypep>>() { // from class: com.seven.movie.lvideo.mvp.presenter.UploadLVideoPresenter$queryVideoTag$1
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

            public void onSuccess(@Nullable List<? extends SearchTypep> list) {
                int i;
                UploadLVideoContract.View access$getMRootView$p = UploadLVideoPresenter.access$getMRootView$p(UploadLVideoPresenter.this);
                List<TagBean> tagData = TagDataManager.getTagData(list);
                Intrinsics.checkNotNullExpressionValue(tagData, "TagDataManager.getTagData(data)");
                i = UploadLVideoPresenter.this.type;
                access$getMRootView$p.setHotLabel(tagData, i);
            }
        }, 2);
    }

    public final int getType() {
        return this.type;
    }

    public final int getPrice() {
        UploadInfoConfig data = UploadInfoUtils.getUploadConfig();
        int i = this.type;
        Intrinsics.checkNotNullExpressionValue(data, "data");
        return i == 1 ? data.getLongMaxPrice() : data.getMaxPrice();
    }
}
