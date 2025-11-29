package com.seven.movie.lvideo.mvp.presenter;

import android.app.Activity;
import android.content.Intent;
import com.ffmpeg.util.ConcatVideo;
import com.ffmpeg.util.entity.VideoInfo;
import com.ffmpeg.util.entity.VideoSet;
import com.jess.arms.di.scope.ActivityScope;
import com.jess.arms.mvp.IView;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.utils.BitmapUtil;
import com.seven.movie.commonres.utils.NumberUtils;
import com.seven.movie.commonres.utils.VideoPathUtils;
import com.seven.movie.commonres.utils.data.UploadInfoUtils;
import com.seven.movie.commonsdk.core.RouterHub.DialogComponent;
import com.seven.movie.commonsdk.core.RouterHub.LittleVideoComponent;
import com.seven.movie.commonsdk.core.RouterHub.UploadComponent;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.common.ModelService;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.lvideo.bean.LocalVideoInfo;
import com.seven.movie.commonservice.lvideo.bean.TitleCheckBean;
import com.seven.movie.commonservice.lvideo.bean.TranscodeBean;
import com.seven.movie.commonservice.lvideo.bean.UploadInfoConfig;
import com.seven.movie.commonservice.lvideo.service.LVideoModelService;
import com.seven.movie.commonservice.lvideo.service.UploadService;
import com.seven.movie.commonservice.lvideo.service.UploadTask;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.lvideo.R;
import com.seven.movie.lvideo.mvp.contract.UploadLVideoContract$Model;
import com.seven.movie.lvideo.mvp.contract.UploadLVideoContract$View;
import com.seven.movie.lvideo.mvp.model.api.Api;
import com.seven.movie.lvideo.mvp.model.entity.TagBean;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.Subscriber;

@ActivityScope
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J.\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u001aJ\u0010\u0010$\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020&H\u0007J\b\u0010'\u001a\u00020\u0010H\u0002J\b\u0010(\u001a\u00020\u0010H\u0002J\u0006\u0010)\u001a\u00020\u001aJ\u000e\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00100+H\u0002J\u0006\u0010,\u001a\u00020\u001aJ\b\u0010-\u001a\u00020\u001eH\u0002J \u0010.\u001a\u00020\u001e2\b\u0010/\u001a\u0004\u0018\u00010\u00102\f\u00100\u001a\b\u0012\u0004\u0012\u00020201H\u0002J\u0012\u00103\u001a\u00020\u001e2\b\u00104\u001a\u0004\u0018\u000105H\u0016J\b\u00106\u001a\u00020\u001eH\u0002J\u001a\u00107\u001a\u00020\u001e2\b\u0010/\u001a\u0004\u0018\u00010\u00102\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0012\u00108\u001a\u00020\u001e2\b\u0010/\u001a\u0004\u0018\u00010\u0010H\u0002J\b\u00109\u001a\u00020\u001eH\u0016J\b\u0010:\u001a\u00020\u001eH\u0002J\b\u0010;\u001a\u00020\u001eH\u0002J\u0012\u0010<\u001a\u00020\u001e2\b\u0010=\u001a\u0004\u0018\u00010\u0010H\u0002J\u0010\u0010>\u001a\u00020\u001e2\b\u0010/\u001a\u0004\u0018\u00010\u0010J\u0018\u0010?\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\u00102\b\u0010=\u001a\u0004\u0018\u00010\u0010J\u0018\u0010@\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\u00102\b\u0010=\u001a\u0004\u0018\u00010\u0010R\u001a\u0010\u0007\u001a\u00020\bX.¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X.¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u000eX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X.¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX.¢\u0006\u0002\n\u0000¨\u0006A"}, d2 = {"Lcom/seven/movie/lvideo/mvp/presenter/UploadLVideoPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/lvideo/mvp/contract/UploadLVideoContract$Model;", "Lcom/seven/movie/lvideo/mvp/contract/UploadLVideoContract$View;", "model", "rootView", "(Lcom/seven/movie/lvideo/mvp/contract/UploadLVideoContract$Model;Lcom/seven/movie/lvideo/mvp/contract/UploadLVideoContract$View;)V", "api", "Lcom/seven/movie/lvideo/mvp/model/api/Api;", "getApi", "()Lcom/seven/movie/lvideo/mvp/model/api/Api;", "setApi", "(Lcom/seven/movie/lvideo/mvp/model/api/Api;)V", "duration", "", "durationConfig", "", "fileName", "mLVideoModelService", "Lcom/seven/movie/commonservice/lvideo/service/LVideoModelService;", "mPopupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "size", "transcodeBean", "Lcom/seven/movie/commonservice/lvideo/bean/TranscodeBean;", "type", "", "uploadService", "Lcom/seven/movie/commonservice/lvideo/service/UploadService;", "addData", "", "canDownload", "coverAddr", "playAddr", "title", "price", "explanation", "agree", "", "getLongTagsId", "getLongTagsName", "getPrice", "getTags", "", "getType", "getUploadConfig", "getVideoInfo", "moviePath", "emitter", "Lio/reactivex/ObservableEmitter;", "Lcom/ffmpeg/util/entity/VideoInfo;", "init", "dataIntent", "Landroid/content/Intent;", "initData", "initVideoInfo", "newVideoUrl", "onDestroy", "queryHotTag", "queryVideoTag", "savePic", "videoUrl", "setVideoInfo", "validateUpLevelUpload", "videoTitleCheck", "module_little_video_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class UploadLVideoPresenter extends HLWBasePresenter<UploadLVideoContract$Model, UploadLVideoContract$View> {
    @NotNull
    public Api api;
    private long duration;
    private String durationConfig;
    private String fileName = "";
    private LVideoModelService mLVideoModelService;
    private PopupWindowService mPopupWindowService;
    private long size;
    private TranscodeBean transcodeBean;
    private int type = 1;
    private UploadService uploadService;

    public static final /* synthetic */ TranscodeBean access$getTranscodeBean$p(UploadLVideoPresenter uploadLVideoPresenter) {
        uploadLVideoPresenter = uploadLVideoPresenter.transcodeBean;
        if (uploadLVideoPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("transcodeBean");
        }
        return uploadLVideoPresenter;
    }

    @Inject
    public UploadLVideoPresenter(@NotNull UploadLVideoContract$Model uploadLVideoContract$Model, @NotNull UploadLVideoContract$View uploadLVideoContract$View) {
        Intrinsics.checkNotNullParameter(uploadLVideoContract$Model, "model");
        Intrinsics.checkNotNullParameter(uploadLVideoContract$View, "rootView");
        super(uploadLVideoContract$Model, uploadLVideoContract$View);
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

    public void init(@Nullable Intent intent) {
        super.init(intent);
        String str = null;
        String stringExtra = intent != null ? intent.getStringExtra(ApiConstant.DATA) : null;
        long j = 0;
        this.duration = intent != null ? intent.getLongExtra("duration", 0) : 0;
        if (intent != null) {
            str = intent.getStringExtra(ApiConstant.DURATION_UPLOAD_CONFIG);
        }
        this.durationConfig = str;
        if (intent != null) {
            j = intent.getLongExtra(ApiConstant.VIDEO_SIZE, 0);
        }
        this.size = j;
        long j2 = (long) 1000;
        initVideoInfo(stringExtra, this.duration / j2);
        ((UploadLVideoContract$View) this.mRootView).setMovieDuration((int) (this.duration / j2), NumberUtils.getMinTrialDuration(this.durationConfig), NumberUtils.getMaxTrialDuration(this.duration / j2, this.durationConfig));
    }

    private final void initData() {
        TranscodeBean transcodeBean = this.transcodeBean;
        String str = "transcodeBean";
        if (transcodeBean == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        }
        this.type = transcodeBean.getType();
        UploadLVideoContract$View uploadLVideoContract$View = (UploadLVideoContract$View) this.mRootView;
        TranscodeBean transcodeBean2 = this.transcodeBean;
        if (transcodeBean2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        }
        uploadLVideoContract$View.setCutVideo(transcodeBean2.getMoviePath());
        Object convertServiceForUri = ARouterUtils.convertServiceForUri(LittleVideoComponent.LVIDEO_MODEL_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri, "ARouterUtils.convertServ…ent.LVIDEO_MODEL_SERVICE)");
        this.mLVideoModelService = (LVideoModelService) convertServiceForUri;
        convertServiceForUri = ARouterUtils.convertServiceForUri(DialogComponent.POPUP_WINDOW_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri, "ARouterUtils.convertServ…ent.POPUP_WINDOW_SERVICE)");
        this.mPopupWindowService = (PopupWindowService) convertServiceForUri;
        convertServiceForUri = ARouterUtils.convertServiceForUri(UploadComponent.UPLOAD_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri, "ARouterUtils.convertServ…Component.UPLOAD_SERVICE)");
        this.uploadService = (UploadService) convertServiceForUri;
        ModelService modelService = this.mLVideoModelService;
        if (modelService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLVideoModelService");
        }
        modelService.initModelService(this.mRepositoryManager);
        getUploadConfig();
        if (this.type == 1) {
            queryVideoTag();
        } else {
            queryHotTag();
        }
    }

    private final void initVideoInfo(String str, long j) {
        this.transcodeBean = new TranscodeBean();
        UploadInfoConfig uploadConfig = UploadInfoUtils.getUploadConfig();
        String str2 = "UploadInfoUtils.getUploadConfig()";
        Intrinsics.checkNotNullExpressionValue(uploadConfig, str2);
        int minDuration = uploadConfig.getMinDuration();
        UploadInfoConfig uploadConfig2 = UploadInfoUtils.getUploadConfig();
        Intrinsics.checkNotNullExpressionValue(uploadConfig2, str2);
        long longMinDuration = (long) uploadConfig2.getLongMinDuration();
        long j2 = (long) minDuration;
        String str3 = "transcodeBean";
        if (j2 <= j) {
            if (longMinDuration > j) {
                j = this.transcodeBean;
                if (j == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str3);
                }
                j.setType(2);
                newVideoUrl(str);
                initData();
            }
        }
        j = this.transcodeBean;
        if (j == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str3);
        }
        j.setType(1);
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
        Integer[] paidVodUpload;
        String format;
        UploadInfoConfig uploadConfig = UploadInfoUtils.getUploadConfig();
        UploadLVideoContract$View uploadLVideoContract$View = (UploadLVideoContract$View) this.mRootView;
        Intrinsics.checkNotNullExpressionValue(uploadConfig, "data");
        uploadLVideoContract$View.setTips(uploadConfig, this.type);
        ((UploadLVideoContract$View) this.mRootView).showPrice(uploadConfig.isOpenBuy());
        if (this.type == 2) {
            paidVodUpload = uploadConfig.getPaidVodUpload();
        } else {
            paidVodUpload = uploadConfig.getLongPaidVodUpload();
        }
        String str = this.type == 2 ? "短" : "长";
        Integer valueOf = paidVodUpload != null ? Integer.valueOf(paidVodUpload.length) : null;
        Intrinsics.checkNotNull(valueOf);
        String str2 = "java.lang.String.format(format, *args)";
        String str3 = "mRootView.hActivity";
        String str4 = "mRootView";
        if (valueOf.intValue() >= 6) {
            UploadLVideoContract$View uploadLVideoContract$View2;
            StringBuilder stringBuilder;
            StringCompanionObject stringCompanionObject;
            String string;
            IView iView;
            UploadLVideoContract$View uploadLVideoContract$View3;
            Activity hActivity;
            String string2;
            Object[] objArr;
            Integer num;
            boolean z;
            Object[] objArr2;
            Integer num2 = paidVodUpload[4];
            if (num2 != null) {
                if (num2.intValue() == 0) {
                    ((UploadLVideoContract$View) this.mRootView).isSetPrice(false);
                    uploadLVideoContract$View2 = (UploadLVideoContract$View) this.mRootView;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("（再传");
                    stringBuilder.append(paidVodUpload[5]);
                    stringCompanionObject = StringCompanionObject.INSTANCE;
                    IView iView2 = this.mRootView;
                    Intrinsics.checkNotNullExpressionValue(iView2, str4);
                    Activity hActivity2 = ((UploadLVideoContract$View) iView2).getHActivity();
                    Intrinsics.checkNotNullExpressionValue(hActivity2, str3);
                    string = hActivity2.getResources().getString(R.string.upload_price_tips_tips);
                    Intrinsics.checkNotNullExpressionValue(string, "mRootView.hActivity.reso…g.upload_price_tips_tips)");
                    Object[] objArr3 = new Object[]{str, str};
                    string = String.format(string, Arrays.copyOf(objArr3, objArr3.length));
                    Intrinsics.checkNotNullExpressionValue(string, str2);
                    stringBuilder.append(string);
                    uploadLVideoContract$View2.showConfigInfo(stringBuilder.toString());
                    iView = this.mRootView;
                    uploadLVideoContract$View3 = (UploadLVideoContract$View) iView;
                    stringCompanionObject = StringCompanionObject.INSTANCE;
                    Intrinsics.checkNotNullExpressionValue(iView, str4);
                    hActivity = ((UploadLVideoContract$View) iView).getHActivity();
                    Intrinsics.checkNotNullExpressionValue(hActivity, str3);
                    string2 = hActivity.getResources().getString(R.string.upload_price_tips_two);
                    Intrinsics.checkNotNullExpressionValue(string2, "mRootView.hActivity.reso…ng.upload_price_tips_two)");
                    objArr = new Object[]{paidVodUpload[0], str, paidVodUpload[1], str};
                    string2 = String.format(string2, Arrays.copyOf(objArr, objArr.length));
                    Intrinsics.checkNotNullExpressionValue(string2, str2);
                    uploadLVideoContract$View3.setPriceInfoTwo(string2);
                    uploadLVideoContract$View2 = (UploadLVideoContract$View) this.mRootView;
                    num = paidVodUpload[4];
                    if (num == null) {
                        if (num.intValue() == 0) {
                            z = false;
                            uploadLVideoContract$View2.isSetPrice(z);
                            iView = this.mRootView;
                            uploadLVideoContract$View3 = (UploadLVideoContract$View) iView;
                            stringCompanionObject = StringCompanionObject.INSTANCE;
                            Intrinsics.checkNotNullExpressionValue(iView, str4);
                            hActivity = ((UploadLVideoContract$View) iView).getHActivity();
                            Intrinsics.checkNotNullExpressionValue(hActivity, str3);
                            string2 = hActivity.getResources().getString(R.string.upload_price_tips_three);
                            Intrinsics.checkNotNullExpressionValue(string2, "mRootView.hActivity.reso….upload_price_tips_three)");
                            objArr2 = new Object[]{paidVodUpload[2], str, paidVodUpload[3], str};
                            format = String.format(string2, Arrays.copyOf(objArr2, objArr2.length));
                            Intrinsics.checkNotNullExpressionValue(format, str2);
                            uploadLVideoContract$View3.setPriceInfoThree(format);
                            ((UploadLVideoContract$View) this.mRootView).showThreeText(true);
                        }
                    }
                    z = true;
                    uploadLVideoContract$View2.isSetPrice(z);
                    iView = this.mRootView;
                    uploadLVideoContract$View3 = (UploadLVideoContract$View) iView;
                    stringCompanionObject = StringCompanionObject.INSTANCE;
                    Intrinsics.checkNotNullExpressionValue(iView, str4);
                    hActivity = ((UploadLVideoContract$View) iView).getHActivity();
                    Intrinsics.checkNotNullExpressionValue(hActivity, str3);
                    string2 = hActivity.getResources().getString(R.string.upload_price_tips_three);
                    Intrinsics.checkNotNullExpressionValue(string2, "mRootView.hActivity.reso….upload_price_tips_three)");
                    objArr2 = new Object[]{paidVodUpload[2], str, paidVodUpload[3], str};
                    format = String.format(string2, Arrays.copyOf(objArr2, objArr2.length));
                    Intrinsics.checkNotNullExpressionValue(format, str2);
                    uploadLVideoContract$View3.setPriceInfoThree(format);
                    ((UploadLVideoContract$View) this.mRootView).showThreeText(true);
                }
            }
            ((UploadLVideoContract$View) this.mRootView).isSetPrice(true);
            uploadLVideoContract$View2 = (UploadLVideoContract$View) this.mRootView;
            stringBuilder = new StringBuilder();
            stringBuilder.append("（可上传");
            stringBuilder.append(paidVodUpload[4]);
            stringCompanionObject = StringCompanionObject.INSTANCE;
            objArr = new Object[]{str};
            string = String.format("个收费%s视频）", Arrays.copyOf(objArr, objArr.length));
            Intrinsics.checkNotNullExpressionValue(string, str2);
            stringBuilder.append(string);
            uploadLVideoContract$View2.showConfigInfo(stringBuilder.toString());
            iView = this.mRootView;
            uploadLVideoContract$View3 = (UploadLVideoContract$View) iView;
            stringCompanionObject = StringCompanionObject.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(iView, str4);
            hActivity = ((UploadLVideoContract$View) iView).getHActivity();
            Intrinsics.checkNotNullExpressionValue(hActivity, str3);
            string2 = hActivity.getResources().getString(R.string.upload_price_tips_two);
            Intrinsics.checkNotNullExpressionValue(string2, "mRootView.hActivity.reso…ng.upload_price_tips_two)");
            objArr = new Object[]{paidVodUpload[0], str, paidVodUpload[1], str};
            string2 = String.format(string2, Arrays.copyOf(objArr, objArr.length));
            Intrinsics.checkNotNullExpressionValue(string2, str2);
            uploadLVideoContract$View3.setPriceInfoTwo(string2);
            uploadLVideoContract$View2 = (UploadLVideoContract$View) this.mRootView;
            num = paidVodUpload[4];
            if (num == null) {
                if (num.intValue() == 0) {
                    z = false;
                    uploadLVideoContract$View2.isSetPrice(z);
                    iView = this.mRootView;
                    uploadLVideoContract$View3 = (UploadLVideoContract$View) iView;
                    stringCompanionObject = StringCompanionObject.INSTANCE;
                    Intrinsics.checkNotNullExpressionValue(iView, str4);
                    hActivity = ((UploadLVideoContract$View) iView).getHActivity();
                    Intrinsics.checkNotNullExpressionValue(hActivity, str3);
                    string2 = hActivity.getResources().getString(R.string.upload_price_tips_three);
                    Intrinsics.checkNotNullExpressionValue(string2, "mRootView.hActivity.reso….upload_price_tips_three)");
                    objArr2 = new Object[]{paidVodUpload[2], str, paidVodUpload[3], str};
                    format = String.format(string2, Arrays.copyOf(objArr2, objArr2.length));
                    Intrinsics.checkNotNullExpressionValue(format, str2);
                    uploadLVideoContract$View3.setPriceInfoThree(format);
                    ((UploadLVideoContract$View) this.mRootView).showThreeText(true);
                }
            }
            z = true;
            uploadLVideoContract$View2.isSetPrice(z);
            iView = this.mRootView;
            uploadLVideoContract$View3 = (UploadLVideoContract$View) iView;
            stringCompanionObject = StringCompanionObject.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(iView, str4);
            hActivity = ((UploadLVideoContract$View) iView).getHActivity();
            Intrinsics.checkNotNullExpressionValue(hActivity, str3);
            string2 = hActivity.getResources().getString(R.string.upload_price_tips_three);
            Intrinsics.checkNotNullExpressionValue(string2, "mRootView.hActivity.reso….upload_price_tips_three)");
            objArr2 = new Object[]{paidVodUpload[2], str, paidVodUpload[3], str};
            format = String.format(string2, Arrays.copyOf(objArr2, objArr2.length));
            Intrinsics.checkNotNullExpressionValue(format, str2);
            uploadLVideoContract$View3.setPriceInfoThree(format);
            ((UploadLVideoContract$View) this.mRootView).showThreeText(true);
        } else {
            ((UploadLVideoContract$View) this.mRootView).isSetPrice(true);
            IView iView3 = this.mRootView;
            UploadLVideoContract$View uploadLVideoContract$View4 = (UploadLVideoContract$View) iView3;
            Intrinsics.checkNotNullExpressionValue(iView3, str4);
            Activity hActivity3 = ((UploadLVideoContract$View) iView3).getHActivity();
            Intrinsics.checkNotNullExpressionValue(hActivity3, str3);
            format = hActivity3.getResources().getString(R.string.upload_price_tips_disable_two);
            Intrinsics.checkNotNullExpressionValue(format, "mRootView.hActivity.reso…d_price_tips_disable_two)");
            uploadLVideoContract$View4.setPriceInfoTwo(format);
            ((UploadLVideoContract$View) this.mRootView).showThreeText(false);
        }
        if (uploadConfig.getMaxPrice() != 0) {
            int price = getPrice();
            iView3 = this.mRootView;
            uploadLVideoContract$View4 = (UploadLVideoContract$View) iView3;
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(iView3, str4);
            hActivity3 = ((UploadLVideoContract$View) iView3).getHActivity();
            Intrinsics.checkNotNullExpressionValue(hActivity3, str3);
            format = hActivity3.getResources().getString(R.string.upload_price_tips_one);
            Intrinsics.checkNotNullExpressionValue(format, "mRootView.hActivity.reso…ng.upload_price_tips_one)");
            Object[] objArr4 = new Object[]{Integer.valueOf(price / 100)};
            String format2 = String.format(format, Arrays.copyOf(objArr4, objArr4.length));
            Intrinsics.checkNotNullExpressionValue(format2, str2);
            uploadLVideoContract$View4.setPriceInfo(format2);
            return;
        }
        IView iView4 = this.mRootView;
        uploadLVideoContract$View = (UploadLVideoContract$View) iView4;
        Intrinsics.checkNotNullExpressionValue(iView4, str4);
        Activity hActivity4 = ((UploadLVideoContract$View) iView4).getHActivity();
        Intrinsics.checkNotNullExpressionValue(hActivity4, str3);
        format2 = hActivity4.getResources().getString(R.string.upload_price_tips_disable_one);
        Intrinsics.checkNotNullExpressionValue(format2, "mRootView.hActivity.reso…d_price_tips_disable_one)");
        uploadLVideoContract$View.setPriceInfo(format2);
    }

    public final void validateUpLevelUpload(@NotNull String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(str, "title");
        LVideoModelService lVideoModelService = this.mLVideoModelService;
        if (lVideoModelService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLVideoModelService");
        }
        lVideoModelService.validateUpLevelUpload(composeNoLoading(), new UploadLVideoPresenter$validateUpLevelUpload$1(this, str, str2), this.type - 1);
    }

    public final void videoTitleCheck(@NotNull String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(str, "title");
        TitleCheckBean titleCheckBean = new TitleCheckBean();
        titleCheckBean.setTitle(str);
        titleCheckBean.setVodTagNames(getTags());
        titleCheckBean.setPrice(((UploadLVideoContract$View) this.mRootView).getPrice());
        str = this.transcodeBean;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("transcodeBean");
        }
        titleCheckBean.setVodTable(str.getType() == 1 ? TitleCheckBean.LONG : TitleCheckBean.SHORT);
        str = this.mLVideoModelService;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLVideoModelService");
        }
        str.videoTitleCheck(composeNoLoading(), titleCheckBean, new UploadLVideoPresenter$videoTitleCheck$1(this, str2));
    }

    public final void setVideoInfo(@Nullable String str) {
        Observable.create(new UploadLVideoPresenter$setVideoInfo$1(this, str)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new UploadLVideoPresenter$setVideoInfo$2(this, str), new UploadLVideoPresenter$setVideoInfo$3(this));
    }

    private final void getVideoInfo(String str, ObservableEmitter<VideoInfo> observableEmitter) {
        VideoSet videoSet = new VideoSet();
        videoSet.setMainVideoPath(str);
        new ConcatVideo(videoSet).getVideoInfo(new UploadLVideoPresenter$getVideoInfo$1(this, observableEmitter));
    }

    private final void savePic(String str) {
        str = VideoPathUtils.getNewPicFile(str);
        Intrinsics.checkNotNullExpressionValue(str, "VideoPathUtils.getNewPicFile(videoUrl)");
        this.fileName = str;
        str = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(str, "mRootView");
        BitmapUtil.saveFile2Cache(((UploadLVideoContract$View) str).getHActivity(), this.fileName, ((UploadLVideoContract$View) this.mRootView).getBitmap());
    }

    public final void addData(int i, @NotNull String str, @NotNull String str2, @NotNull String str3, int i2) {
        Intrinsics.checkNotNullParameter(str, "coverAddr");
        Intrinsics.checkNotNullParameter(str2, "playAddr");
        Intrinsics.checkNotNullParameter(str3, "title");
        UploadTask uploadTask = new UploadTask();
        LocalVideoInfo localVideoInfo = new LocalVideoInfo(str2);
        uploadTask.setCanDownload(i);
        uploadTask.setImgLocalUrl(str);
        uploadTask.setDimension(localVideoInfo.getDimension());
        uploadTask.setDuration(localVideoInfo.getDuration() / 1000);
        uploadTask.setVideoLocalUrl(str2);
        i = this.size;
        if (i != 0) {
            uploadTask.setTotalSize(i / ((long) 1024));
        } else {
            uploadTask.setTotalSize(localVideoInfo.getSize() / ((long) 1024));
        }
        uploadTask.setTitle(VideoPathUtils.removeSpecialStr(str3));
        i = this.transcodeBean;
        str = "transcodeBean";
        if (i == 0) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        }
        uploadTask.setTranscode(i.getTranscode());
        uploadTask.setPrice(i2);
        i = this.transcodeBean;
        if (i == 0) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        }
        uploadTask.setRotate(i.getRotate());
        uploadTask.setType(this.type);
        uploadTask.setFromType(101);
        str = i2 != 0 ? ((UploadLVideoContract$View) this.mRootView).getStartFreeTime() : null;
        str2 = i2 != 0 ? ((UploadLVideoContract$View) this.mRootView).getEndreeTime() : null;
        uploadTask.setFreeTime(new int[]{str, str2});
        if (this.type == 2) {
            uploadTask.setTags(getTags());
        } else {
            uploadTask.setVodTypeList(getLongTagsId());
            uploadTask.setVodTypeNameList(getLongTagsName());
        }
        i = this.uploadService;
        str = "uploadService";
        if (i == 0) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        }
        i.setUploadTask(uploadTask);
        i = this.uploadService;
        if (i == 0) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        }
        i.startUploadVideo(uploadTask);
        StartActivityUtils.uploadList(this.type, 100);
        ((UploadLVideoContract$View) this.mRootView).killMyself();
    }

    @Subscriber(tag = "upload_explanation")
    public final void explanation(boolean z) {
        ((UploadLVideoContract$View) this.mRootView).agreeExplanation(true);
    }

    public void onDestroy() {
        super.onDestroy();
    }

    private final List<String> getTags() {
        List arrayList = new ArrayList();
        Iterator it = ((UploadLVideoContract$View) this.mRootView).getVodTagNames().iterator();
        while (it.hasNext()) {
            TagBean tagBean = (TagBean) it.next();
            Intrinsics.checkNotNullExpressionValue(tagBean, "tag");
            arrayList.add(tagBean.getName());
        }
        return arrayList;
    }

    private final String getLongTagsId() {
        StringBuilder stringBuilder = new StringBuilder();
        Iterator it = ((UploadLVideoContract$View) this.mRootView).getVodTagNames().iterator();
        while (it.hasNext()) {
            TagBean tagBean = (TagBean) it.next();
            Intrinsics.checkNotNullExpressionValue(tagBean, "tag");
            stringBuilder.append(tagBean.getId());
            stringBuilder.append(",");
        }
        String stringBuilder2 = stringBuilder.toString();
        Intrinsics.checkNotNullExpressionValue(stringBuilder2, "tags.toString()");
        int length = stringBuilder.toString().length() - 1;
        if (stringBuilder2 != null) {
            String substring = stringBuilder2.substring(0, length);
            Intrinsics.checkNotNullExpressionValue(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return substring;
        }
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    private final String getLongTagsName() {
        StringBuilder stringBuilder = new StringBuilder();
        Iterator it = ((UploadLVideoContract$View) this.mRootView).getVodTagNames().iterator();
        while (it.hasNext()) {
            TagBean tagBean = (TagBean) it.next();
            Intrinsics.checkNotNullExpressionValue(tagBean, "tag");
            stringBuilder.append(tagBean.getName());
            stringBuilder.append(",");
        }
        String stringBuilder2 = stringBuilder.toString();
        Intrinsics.checkNotNullExpressionValue(stringBuilder2, "tags.toString()");
        int length = stringBuilder.toString().length() - 1;
        if (stringBuilder2 != null) {
            String substring = stringBuilder2.substring(0, length);
            Intrinsics.checkNotNullExpressionValue(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return substring;
        }
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    private final void queryHotTag() {
        ((UploadLVideoContract$Model) this.mModel).queryHotShortVideoTagList().compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new UploadLVideoPresenter$queryHotTag$1(this, this.mApplication));
    }

    private final void queryVideoTag() {
        LVideoModelService lVideoModelService = this.mLVideoModelService;
        if (lVideoModelService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLVideoModelService");
        }
        lVideoModelService.getSearchTypeInfo(composeHasLoading(this.mRootView), new UploadLVideoPresenter$queryVideoTag$1(this), 2);
    }

    public final int getType() {
        return this.type;
    }

    public final int getPrice() {
        UploadInfoConfig uploadConfig = UploadInfoUtils.getUploadConfig();
        int i = this.type;
        Intrinsics.checkNotNullExpressionValue(uploadConfig, "data");
        return i == 1 ? uploadConfig.getLongMaxPrice() : uploadConfig.getMaxPrice();
    }
}
