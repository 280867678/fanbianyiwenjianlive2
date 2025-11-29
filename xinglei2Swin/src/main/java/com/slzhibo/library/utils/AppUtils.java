package com.slzhibo.library.utils;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.ActivityManager.RunningAppProcessInfo;
import android.app.Application;
import android.app.IntentService;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Bitmap.Config;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.alipay.sdk.sys.a;
import com.blankj.utilcode.util.ConvertUtils;
import com.blankj.utilcode.util.ImageUtils;
import com.blankj.utilcode.util.PathUtils;
import com.blankj.utilcode.util.StringUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.eclipsesource.v8.Platform;
import com.facebook.imagepipeline.producers.HttpUrlConnectionNetworkFetcher;
import com.iceteck.silicompressorr.FileUtils;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.common.utils.IOUtils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.pay.bean.rep.PayResultp;
import com.slzhibo.library.R;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.SLLiveSDK.OnCommonCallbackListener;
import com.slzhibo.library.download.CarDownLoadManager;
import com.slzhibo.library.download.DownLoadRetrofit;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.EventReportRetrofit;
import com.slzhibo.library.http.MLApiRetrofit;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.http.exception.ExceptionEngine;
import com.slzhibo.library.http.utils.EncryptUtil;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.BannerEntity;
import com.slzhibo.library.model.BaseGiftBackpackEntity;
import com.slzhibo.library.model.BaseUserEntity;
import com.slzhibo.library.model.ChatEntity;
import com.slzhibo.library.model.ComponentsEntity;
import com.slzhibo.library.model.GiftDownloadItemEntity;
import com.slzhibo.library.model.GiftItemEntity;
import com.slzhibo.library.model.IconEntity;
import com.slzhibo.library.model.ImpressionEntity;
import com.slzhibo.library.model.LiveAdEntity;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.model.SocketMessageEvent.ResultData;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.model.WeekStarAnchorEntity;
import com.slzhibo.library.service.TokenDialogService;
import com.slzhibo.library.ui.activity.home.WebViewActivity;
import com.slzhibo.library.ui.activity.live.SLLiveActivity;
import com.slzhibo.library.ui.activity.noble.NobilityOpenActivity;
import com.slzhibo.library.ui.view.custom.UserGradeView;
import com.slzhibo.library.ui.view.dialog.alert.TokenInvalidDialog;
import com.slzhibo.library.ui.view.dialog.confirm.SureCancelDialog;
import com.slzhibo.library.ui.view.gift.GiftAnimModel;
import com.slzhibo.library.ui.view.span.FDynamicDrawableSpan;
import com.slzhibo.library.ui.view.span.NetImageSpan;
import com.slzhibo.library.ui.view.span.VerticalImageSpan;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.utils.live.LiveManagerUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.MultipartBody$Builder;
import okhttp3.RequestBody;

public class AppUtils {
    public static final int ANCHOR_GRADE_MAX = 30;
    public static final int USER_GRADE_MAX = 120;
    private static final int invalidImgResID = -1;
    private static final String placeholderStr = "  ";

    public static boolean cannotBannedNobility(int i, int i2) {
        return i >= i2;
    }

    public static int getAnchorGradeInterval(int i) {
        return (i < 1 || i > 5) ? (i < 6 || i > 10) ? (i < 11 || i > 15) ? (i < 16 || i > 20) ? (i < 21 || i > 25) ? (i < 26 || i > 30) ? 1 : 6 : 5 : 4 : 3 : 2 : 1;
    }

    public static String getLocalGiftFilePath(String str) {
        return str;
    }

    public static int getUserGradeInterval(int i) {
        return (i < 1 || i > 14) ? (i < 15 || i > 29) ? (i < 30 || i > 39) ? (i < 40 || i > 49) ? (i < 50 || i > 59) ? (i < 60 || i > 69) ? (i < 70 || i > 79) ? (i < 80 || i > 89) ? (i < 90 || i > 99) ? (i < 100 || i > 109) ? (i < 110 || i > 119) ? i >= 120 ? 12 : 1 : 11 : 10 : 9 : 8 : 7 : 6 : 5 : 4 : 3 : 2 : 1;
    }

    public static boolean highThanBoJue(int i) {
        return i > 3;
    }

    public static boolean isAnchorLiveType(int i) {
        return i == 1;
    }

    public static boolean isAudienceLiveType(int i) {
        return i == 2;
    }

    public static boolean isCanShowOpenNobilityAnim(int i) {
        return i > 2;
    }

    public static boolean isEnableNewYearSkin() {
        return false;
    }

    public static boolean isKickOutErrorCode(int i) {
        return i == ConstantUtils.KICK_OUT_ERROR_CODE;
    }

    public static boolean isNoEnterLivePermissionErrorCode(int i) {
        return i == ConstantUtils.NO_ENTER_LIVE_PERMISSION_ERROR_CODE;
    }

    public static boolean isNobilityUser(int i) {
        return i > 0;
    }

    public static boolean isTokenInvalidErrorCode(int i) {
        return i == ConstantUtils.TOKEN_INVALID_ERROR_CODE;
    }

    public static boolean isYearGuard(int i) {
        return i == 3;
    }

    private AppUtils() {
    }

    public static String getApiURl() {
        return formatUrl(SLLiveSDK.getSingleton().API_URL);
    }

    public static String getUploadUrl() {
        return formatUrl(SLLiveSDK.getSingleton().IMG_UP_URL);
    }

    public static String getImgDownloadURl() {
        return formatUrl(SLLiveSDK.getSingleton().IMG_DOWN_URL);
    }

    public static String getImgUploadUrl() {
        String formatUrl = formatUrl(SLLiveSDK.getSingleton().IMG_UP_URL);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(formatUrl);
        stringBuilder.append("v2/stream_upload_chunk");
        return stringBuilder.toString();
    }

    public static String getDataReportUrl() {
        return formatUrl(SLLiveSDK.getSingleton().DATA_REPORT_URL);
    }

    public static String getDataReportConfigUrl() {
        return formatUrl(SLLiveSDK.getSingleton().DATA_REPORT_CONFIG_URL);
    }

    public static String getVideoCallUrl() {
        return formatUrl(SLLiveSDK.getSingleton().ML_CALL_SERVER_URL);
    }

    public static boolean isEnableVideoCallUrl() {
        return !TextUtils.isEmpty(getVideoCallUrl()) && MLApiRetrofit.getInstance().isApiService();
    }

    public static boolean isEnableVideoCallUrlAndRequest(Context context) {
        if (isEnableVideoCallUrl()) {
            return true;
        }
        ToastUtils.showShort(context.getString(R.string.fq_ml_call_url_error_tips));
        SLLiveSDK.getSingleton().onSendMLCallUrlRequest();
        return null;
    }

    private static String formatUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String str2 = "/";
        if (!str.endsWith(str2)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(str2);
            str = stringBuilder.toString();
        }
        return str;
    }

    public static boolean isApiService() {
        return ApiRetrofit.getInstance().isApiService();
    }

    public static boolean isDownloadService() {
        return DownLoadRetrofit.getInstance().isApiService();
    }

    public static boolean isEventStatisticsService() {
        return EventReportRetrofit.getInstance().isApiService();
    }

    public static boolean isApiDomainError(Context context) {
        if (isApiService()) {
            return null;
        }
        ToastUtils.showShort(context.getString(R.string.fq_api_domain_error_tips));
        return true;
    }

    public static boolean isLiving(String str) {
        return TextUtils.equals("1", str);
    }

    public static boolean isVisitor() {
        return UserInfoManager.getInstance().isVisitorUser();
    }

    public static boolean isConsumptionPermissionUser() {
        boolean z = true;
        if (isLogin()) {
            return true;
        }
        if (!isVisitor() || !SysConfigInfoManager.getInstance().isEnableVisitorPermission()) {
            z = false;
        }
        return z;
    }

    public static boolean isConsumptionPermissionUser(Context context) {
        if (isConsumptionPermissionUser()) {
            return true;
        }
        onLoginListener(context);
        return null;
    }

    public static boolean isLogin() {
        return UserInfoManager.getInstance().isLogin() && !isVisitor();
    }

    public static boolean isLogin(Context context) {
        if (isLogin()) {
            return true;
        }
        onLoginListener(context);
        return null;
    }

    public static void onLoginListener(Context context) {
        if (SLLiveSDK.getSingleton().sdkCallbackListener != null) {
            SLLiveSDK.getSingleton().sdkCallbackListener.onLoginListener(context);
        }
    }

    public static void onRechargeListener(Context context) {
        if (SLLiveSDK.getSingleton().sdkCallbackListener != null) {
            SLLiveSDK.getSingleton().sdkCallbackListener.onGiftRechargeListener(context);
        }
    }

    public static void onScoreListener(Context context) {
        if (SLLiveSDK.getSingleton().sdkCallbackListener != null) {
            SLLiveSDK.getSingleton().sdkCallbackListener.onScoreListener(context);
        }
    }

    public static void onCustomAdBannerClickListener(Context context, String str) {
        if (SLLiveSDK.getSingleton().sdkCallbackListener != null) {
            SLLiveSDK.getSingleton().sdkCallbackListener.onAdClickListener(context, str);
        }
    }

    public static void onAdvChannelHitsListener(Context context, String str, String str2) {
        SLLiveSDK.getSingleton().clickBannerReport(context, str);
        if (!SLLiveSDK.getSingleton().isLiveAdvChannel() && SLLiveSDK.getSingleton().sdkCallbackListener != null) {
            SLLiveSDK.getSingleton().sdkCallbackListener.onAdvChannelHitsListener(context, str, str2);
        }
    }

    public static void onBalanceUpdateCallback(Context context) {
        if (SLLiveSDK.getSingleton().sdkCallbackListener != null) {
            SLLiveSDK.getSingleton().sdkCallbackListener.onSDKCommonCallbackListener(context, 277, null);
        }
    }

    public static void startSLLiveActivityByHomeList(Context context, LiveEntity liveEntity, String str) {
        if (liveEntity == null) {
            ToastUtils.showShort(context.getString(R.string.fq_yh_enter_live_fail_tips));
        } else if (liveEntity.isAd) {
            onLiveListClickAdEvent(context, liveEntity);
        } else {
            if (liveEntity.isToLiveRoomByItemType()) {
                startSLLiveActivity(context, liveEntity, "1", str);
            }
        }
    }

    public static void startSLLiveActivityBySearch(Context context, LiveEntity liveEntity) {
        startSLLiveActivity(context, liveEntity, "2", context.getString(R.string.fq_live_enter_source_search));
    }

    public static void startSLLiveActivity(Context context, LiveEntity liveEntity, String str, String str2) {
        if (!isApiDomainError(context)) {
            if (TextUtils.isEmpty(UserInfoManager.getInstance().getToken())) {
                onLoginListener(context);
            } else if (isVisitor() && !SysConfigInfoManager.getInstance().isEnableVisitorLive()) {
                onLoginListener(context);
            } else if (UserInfoManager.getInstance().isEnterLivePermission()) {
                LiveManagerUtils.getInstance().initCurrentLiveItemInfo(liveEntity.liveId, liveEntity);
                if (LiveManagerUtils.getInstance().getCurrentLiveItem() == null) {
                    ToastUtils.showShort(context.getString(R.string.fq_yh_enter_live_fail_tips));
                    return;
                }
                liveEntity = new Intent(context, SLLiveActivity.class);
                liveEntity.putExtra(ConstantUtils.RESULT_FLAG, str);
                liveEntity.putExtra(ConstantUtils.RESULT_ENTER_SOURCE, str2);
                liveEntity.addFlags(268435456);
                context.startActivity(liveEntity);
            } else {
                if (SLLiveSDK.getSingleton().sdkCallbackListener != null) {
                    SLLiveSDK.getSingleton().sdkCallbackListener.onEnterLivePermissionListener(context, 1);
                }
            }
        }
    }

    public static LiveEntity formatLiveEntity(AnchorEntity anchorEntity) {
        BaseUserEntity liveEntity = new LiveEntity();
        liveEntity.anchorId = anchorEntity.userId;
        liveEntity.liveId = anchorEntity.liveId;
        liveEntity.isLiving = anchorEntity.isLiving;
        liveEntity.liveStatus = anchorEntity.liveStatus;
        liveEntity.avatar = anchorEntity.avatar;
        liveEntity.pullStreamUrl = anchorEntity.pullStreamUrl;
        liveEntity.sex = anchorEntity.sex;
        liveEntity.nickname = anchorEntity.nickname;
        return liveEntity;
    }

    public static LiveEntity formatLiveEntity(WeekStarAnchorEntity weekStarAnchorEntity) {
        BaseUserEntity liveEntity = new LiveEntity();
        liveEntity.liveId = weekStarAnchorEntity.liveId;
        liveEntity.userId = weekStarAnchorEntity.anchorId;
        liveEntity.avatar = weekStarAnchorEntity.avatar;
        liveEntity.sex = weekStarAnchorEntity.sex;
        liveEntity.nickname = weekStarAnchorEntity.anchorName;
        liveEntity.expGrade = weekStarAnchorEntity.expGrade;
        return liveEntity;
    }

    public static boolean isAttentionUser(Context context, String str) {
        if (context == null || !isConsumptionPermissionUser(context)) {
            return false;
        }
        if (TextUtils.equals(UserInfoManager.getInstance().getUserId(), str) == null) {
            return true;
        }
        ToastUtils.showShort(context.getString(R.string.fq_text_no_attention_oneself));
        return false;
    }

    public static String getLiveSysMsgStr() {
        Application application = SLLiveSDK.getSingleton().getApplication();
        return application != null ? application.getResources().getString(R.string.fq_system_msg) : "";
    }

    public static int getLiveSysMsgStrLen() {
        return getLiveSysMsgStr().length();
    }

    public static RequestBody getImgUploadRequestBody(File file) {
        MultipartBody$Builder addFormDataPart = new MultipartBody$Builder().setType(MultipartBody.FORM).addFormDataPart("offset", "0");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(System.currentTimeMillis());
        String str = "";
        stringBuilder.append(str);
        String str2 = "md5";
        addFormDataPart = addFormDataPart.addFormDataPart("clienttime", stringBuilder.toString()).addFormDataPart("clientver", ResultHandleSubscriber.ERROR_CODE_DATA_PARSE).addFormDataPart(str2, StringUtils.getFileMD5(file)).addFormDataPart("mid", "1f76c6e987e4bc406ac6092fb127e2ae370dd078");
        stringBuilder = new StringBuilder();
        stringBuilder.append(file.length());
        stringBuilder.append(str);
        str2 = "key";
        str2 = "extend_name";
        addFormDataPart = addFormDataPart.addFormDataPart("size", stringBuilder.toString()).addFormDataPart(str2, MD5Utils.getMd5(file.getName())).addFormDataPart("type", "cover").addFormDataPart(str2, getExtendName(file.getName())).addFormDataPart("appid", ResultHandleSubscriber.ERROR_CODE_BAD_NET);
        stringBuilder = new StringBuilder();
        stringBuilder.append(file.length());
        stringBuilder.append(str);
        return addFormDataPart.addFormDataPart("chunk_size", stringBuilder.toString()).addFormDataPart("file", file.getName(), RequestBody.create(MediaType.parse(FileUtils.MIME_TYPE_IMAGE), file)).build();
    }

    private static java.lang.String getExtendName(java.lang.String r1) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = "\\.";	 Catch:{ Exception -> 0x000a }
        r1 = r1.split(r0);	 Catch:{ Exception -> 0x000a }
        r0 = 1;	 Catch:{ Exception -> 0x000a }
        r1 = r1[r0];	 Catch:{ Exception -> 0x000a }
        return r1;
    L_0x000a:
        r1 = "jpg";
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.AppUtils.getExtendName(java.lang.String):java.lang.String");
    }

    public static String formatLivePopularityCount(long j) {
        if (j < 10000) {
            return String.valueOf(j);
        }
        if (j < 10000) {
            return "0";
        }
        j = Math.ceil(Math.floor((double) (j / 100)) / 4621819117588971520L) / 4621819117588971520L;
        NumberFormat decimalFormat = new DecimalFormat("###0.0");
        decimalFormat.setGroupingUsed(false);
        decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(NumberUtils.CovertFloat(decimalFormat.format(j)));
        stringBuilder.append(SystemUtils.getResString(R.string.fq_count_unit_w));
        return stringBuilder.toString();
    }

    public static String formatTenThousandUnit(String str) {
        if (TextUtils.isEmpty(str)) {
            return "0";
        }
        return NumberUtils.formatStarNum(NumberUtils.string2long(str), null);
    }

    public static String formatOnlineUserCount(String str) {
        return formatTenThousandUnit(str);
    }

    public static void formatTvNumTypeface(Context context, TextView textView, String str) {
        textView.setText(str);
    }

    @DrawableRes
    public static int getGenderRes(String str) {
        if (TextUtils.equals("1", str)) {
            return R.drawable.fq_ic_gender_male;
        }
        if (TextUtils.equals("2", str) != null) {
            return R.drawable.fq_ic_gender_female;
        }
        return R.drawable.fq_ic_gender_male;
    }

    @DrawableRes
    public static int getUserGradeBackgroundResource(boolean z, int i) {
        switch (getUserGradeInterval(i)) {
            case 1:
                if (z) {
                    z = R.drawable.fq_shape_user_grade_second_bg_white_1;
                } else {
                    z = R.drawable.fq_shape_user_grade_second_bg_1;
                }
                return z;
            case 2:
                return z ? R.drawable.fq_shape_user_grade_second_bg_white_2 : R.drawable.fq_shape_user_grade_second_bg_2;
            case 3:
                return z ? R.drawable.fq_shape_user_grade_second_bg_white_3 : R.drawable.fq_shape_user_grade_second_bg_3;
            case 4:
                return z ? R.drawable.fq_shape_user_grade_second_bg_white_4 : R.drawable.fq_shape_user_grade_second_bg_4;
            case 5:
                return z ? R.drawable.fq_shape_user_grade_second_bg_white_5 : R.drawable.fq_shape_user_grade_second_bg_5;
            case 6:
                return z ? R.drawable.fq_shape_user_grade_second_bg_white_6 : R.drawable.fq_shape_user_grade_second_bg_6;
            case 7:
                return z ? R.drawable.fq_shape_user_grade_second_bg_white_7 : R.drawable.fq_shape_user_grade_second_bg_7;
            case 8:
                return z ? R.drawable.fq_shape_user_grade_second_bg_white_8 : R.drawable.fq_shape_user_grade_second_bg_8;
            case 9:
                return z ? R.drawable.fq_shape_user_grade_second_bg_white_9 : R.drawable.fq_shape_user_grade_second_bg_9;
            case 10:
                return z ? R.drawable.fq_shape_user_grade_second_bg_white_10 : R.drawable.fq_shape_user_grade_second_bg_10;
            case 11:
                return z ? R.drawable.fq_shape_user_grade_second_bg_white_11 : R.drawable.fq_shape_user_grade_second_bg_11;
            case 12:
                return z ? R.drawable.fq_shape_user_grade_second_bg_white_12 : R.drawable.fq_shape_user_grade_second_bg_12;
            default:
                return z ? R.drawable.fq_shape_user_grade_second_bg_white_1 : R.drawable.fq_shape_user_grade_second_bg_1;
        }
    }

    @DrawableRes
    public static int getUserGradeIconResource(boolean z, int i) {
        switch (getUserGradeInterval(i)) {
            case 1:
                if (z) {
                    z = R.drawable.fq_ic_grade_user_second_1_small;
                } else {
                    z = R.drawable.fq_ic_grade_user_second_1;
                }
                return z;
            case 2:
                return z ? R.drawable.fq_ic_grade_user_second_2_small : R.drawable.fq_ic_grade_user_second_2;
            case 3:
                return z ? R.drawable.fq_ic_grade_user_second_3_small : R.drawable.fq_ic_grade_user_second_3;
            case 4:
                return z ? R.drawable.fq_ic_grade_user_second_4_small : R.drawable.fq_ic_grade_user_second_4;
            case 5:
                return z ? R.drawable.fq_ic_grade_user_second_5_small : R.drawable.fq_ic_grade_user_second_5;
            case 6:
                return z ? R.drawable.fq_ic_grade_user_second_6_small : R.drawable.fq_ic_grade_user_second_6;
            case 7:
                return z ? R.drawable.fq_ic_grade_user_second_7_small : R.drawable.fq_ic_grade_user_second_7;
            case 8:
                return z ? R.drawable.fq_ic_grade_user_second_8_small : R.drawable.fq_ic_grade_user_second_8;
            case 9:
                return z ? R.drawable.fq_ic_grade_user_second_9_small : R.drawable.fq_ic_grade_user_second_9;
            case 10:
                return z ? R.drawable.fq_ic_grade_user_second_10_small : R.drawable.fq_ic_grade_user_second_10;
            case 11:
                return z ? R.drawable.fq_ic_grade_user_second_11_small : R.drawable.fq_ic_grade_user_second_11;
            case 12:
                return z ? R.drawable.fq_ic_grade_user_second_12_small : R.drawable.fq_ic_grade_user_second_12;
            default:
                return z ? R.drawable.fq_ic_grade_user_second_1_small : R.drawable.fq_ic_grade_user_second_1;
        }
    }

    @DrawableRes
    public static int getUserGradeBgDrawableRes(String str) {
        switch (getUserGradeInterval(NumberUtils.string2int(str))) {
            case 1:
                return R.drawable.fq_ic_grade_user_second_bg_1;
            case 2:
                return R.drawable.fq_ic_grade_user_second_bg_2;
            case 3:
                return R.drawable.fq_ic_grade_user_second_bg_3;
            case 4:
                return R.drawable.fq_ic_grade_user_second_bg_4;
            case 5:
                return R.drawable.fq_ic_grade_user_second_bg_5;
            case 6:
                return R.drawable.fq_ic_grade_user_second_bg_6;
            case 7:
                return R.drawable.fq_ic_grade_user_second_bg_7;
            case 8:
                return R.drawable.fq_ic_grade_user_second_bg_8;
            case 9:
                return R.drawable.fq_ic_grade_user_second_bg_9;
            case 10:
                return R.drawable.fq_ic_grade_user_second_bg_10;
            case 11:
                return R.drawable.fq_ic_grade_user_second_bg_11;
            case 12:
                return R.drawable.fq_ic_grade_user_second_bg_12;
            default:
                return R.drawable.fq_ic_grade_user_second_bg_1;
        }
    }

    public static boolean isMaxGradeForAnchor(String str) {
        return NumberUtils.string2int(formatExpGrade(str)) >= 30 ? true : null;
    }

    public static List<BannerEntity> getImgBannerItem(List<BannerEntity> list) {
        List<BannerEntity> arrayList = new ArrayList();
        if (list != null) {
            if (!list.isEmpty()) {
                for (BannerEntity bannerEntity : list) {
                    if (bannerEntity != null && (bannerEntity.terminal.contains("all") || bannerEntity.terminal.contains(Platform.ANDROID))) {
                        arrayList.add(bannerEntity);
                    }
                }
            }
        }
        return arrayList;
    }

    public static String formatExpGrade(String str) {
        return TextUtils.isEmpty(str) ? "1" : str;
    }

    public static String formatExp(String str) {
        return TextUtils.isEmpty(str) ? "0" : str;
    }

    public static long getOnlineCountSynInterval() {
        return NumberUtils.string2long(SysConfigInfoManager.getInstance().getOnlineCountSynInterval(), NumberUtils.string2long("10"));
    }

    public static long getGiftNoticeInterval() {
        return NumberUtils.string2long(SysConfigInfoManager.getInstance().getGiftTrumpetPlayPeriod(), NumberUtils.string2long(ConstantUtils.DEFAULT_GIFT_INTERVAL_MILLISECOND));
    }

    public static String getEnableTranslationLevel() {
        String enableTranslationLevel = SysConfigInfoManager.getInstance().getEnableTranslationLevel();
        return TextUtils.isEmpty(enableTranslationLevel) ? "5" : enableTranslationLevel;
    }

    public static boolean isEnableTranslation(String str) {
        return NumberUtils.string2int(str) >= NumberUtils.string2int(getEnableTranslationLevel(), NumberUtils.string2int("5")) ? true : null;
    }

    public static String getEnableJoinLevel() {
        String entryNoticeLevelThreshold = SysConfigInfoManager.getInstance().getEntryNoticeLevelThreshold();
        return TextUtils.isEmpty(entryNoticeLevelThreshold) ? "10" : entryNoticeLevelThreshold;
    }

    public static boolean isEnableJoinLevel(String str) {
        return NumberUtils.string2int(str) >= NumberUtils.string2int(getEnableJoinLevel(), NumberUtils.string2int("10")) ? true : null;
    }

    public static int getGradeSet10CharacterLimit() {
        return NumberUtils.string2int(SysConfigInfoManager.getInstance().getGradeSet10CharacterLimit(), NumberUtils.string2int(ConstantUtils.DEFAULT_CHARACTER_LIMIT));
    }

    public static int getNobilityTypeThresholdForHasPreventBanned() {
        return SysConfigInfoManager.getInstance().getNobilityTypeThresholdForHasPreventBanned();
    }

    public static long getSocketHeartBeatInterval() {
        return SysConfigInfoManager.getInstance().getSocketHeartBeatInterval() * 1000;
    }

    public static LiveEntity formatLiveEntity(BannerEntity bannerEntity) {
        BaseUserEntity liveEntity = new LiveEntity();
        if (bannerEntity == null) {
            return null;
        }
        liveEntity.liveId = bannerEntity.url;
        return liveEntity;
    }

    public static String formatLiveSocketUrl(String str, String str2, String str3, String str4, String str5, String str6) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str2);
        str2 = a.b;
        stringBuilder.append(str2);
        stringBuilder.append(str4);
        stringBuilder.append(str2);
        stringBuilder.append(str5);
        stringBuilder.append(str2);
        stringBuilder.append(UserInfoManager.getInstance().getAppId());
        stringBuilder.append(str2);
        stringBuilder.append(str3);
        str2 = "/";
        stringBuilder.append(str2);
        stringBuilder.append(UserInfoManager.getInstance().getToken());
        stringBuilder.append(str2);
        stringBuilder.append(str6);
        if (SLLiveSDK.getSingleton().isLiveAdvChannel() == null) {
            stringBuilder.append(str2);
            stringBuilder.append(SLLiveSDK.getSingleton().ADV_CHANNEL_ID);
        } else {
            stringBuilder.append(str2);
            stringBuilder.append("-1");
        }
        stringBuilder.append(str2);
        stringBuilder.append("v330");
        stringBuilder.append(str2);
        stringBuilder.append("1");
        try {
            str3 = EncryptUtil.DESEncrypt(CommonTransferUtils.getSingleton().ENCRYPT_SOCKET_KEY, stringBuilder.toString());
            str4 = new StringBuffer();
            str4.append(str);
            str4.append(str2);
            str4.append(str3);
            str = str4.toString();
            return str;
        } catch (String str32) {
            str32.printStackTrace();
            str32 = new StringBuffer();
            str32.append(str);
            str32.append(str2);
            str32.append(stringBuilder.toString());
            return str32.toString();
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String getGuardTypeStr(android.content.Context r3, java.lang.String r4) {
        /*
        r0 = r4.hashCode();
        r1 = 2;
        r2 = 1;
        switch(r0) {
            case 49: goto L_0x001e;
            case 50: goto L_0x0014;
            case 51: goto L_0x000a;
            default: goto L_0x0009;
        };
    L_0x0009:
        goto L_0x0028;
    L_0x000a:
        r0 = "3";
        r4 = r4.equals(r0);
        if (r4 == 0) goto L_0x0028;
    L_0x0012:
        r4 = 2;
        goto L_0x0029;
    L_0x0014:
        r0 = "2";
        r4 = r4.equals(r0);
        if (r4 == 0) goto L_0x0028;
    L_0x001c:
        r4 = 1;
        goto L_0x0029;
    L_0x001e:
        r0 = "1";
        r4 = r4.equals(r0);
        if (r4 == 0) goto L_0x0028;
    L_0x0026:
        r4 = 0;
        goto L_0x0029;
    L_0x0028:
        r4 = -1;
    L_0x0029:
        if (r4 == 0) goto L_0x0040;
    L_0x002b:
        if (r4 == r2) goto L_0x0039;
    L_0x002d:
        if (r4 == r1) goto L_0x0032;
    L_0x002f:
        r3 = "";
        return r3;
    L_0x0032:
        r4 = com.slzhibo.library.R.string.fq_guard_year;
        r3 = r3.getString(r4);
        return r3;
    L_0x0039:
        r4 = com.slzhibo.library.R.string.fq_guard_month;
        r3 = r3.getString(r4);
        return r3;
    L_0x0040:
        r4 = com.slzhibo.library.R.string.fq_guard_week;
        r3 = r3.getString(r4);
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.AppUtils.getGuardTypeStr(android.content.Context, java.lang.String):java.lang.String");
    }

    public static boolean isShowUserAvatarDialog(ChatEntity chatEntity) {
        boolean z = false;
        if (chatEntity == null) {
            return false;
        }
        if (chatEntity.getMsgType() == 3 || chatEntity.getMsgType() == 1 || chatEntity.getMsgType() == 0 || chatEntity.getMsgType() == 15) {
            z = true;
        }
        return z;
    }

    public static void startDialogService(Context context, Class<? extends IntentService> cls) {
        startDialogService(context, cls, null);
    }

    public static void startDialogService(Context context, Class<? extends IntentService> cls, String str) {
        if (!isRunBackground(context)) {
            if (!(context instanceof Activity) || !((Activity) context).isFinishing()) {
                Intent intent = new Intent(context, cls);
                if (TextUtils.isEmpty(str) == null) {
                    intent.putExtra(ConstantUtils.RESULT_ITEM, str);
                }
                context.startService(intent);
            }
        }
    }

    public static boolean isRunBackground(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        List<RunningAppProcessInfo> runningAppProcesses = activityManager != null ? activityManager.getRunningAppProcesses() : null;
        boolean z = false;
        if (runningAppProcesses == null) {
            return false;
        }
        for (RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.processName.equals(context.getPackageName())) {
                if (runningAppProcessInfo.importance == 400) {
                    z = true;
                }
                return z;
            }
        }
        return z;
    }

    public static boolean isHouseManager(String str) {
        return TextUtils.equals(str, "3");
    }

    public static boolean isHouseSuperManager(String str) {
        return TextUtils.equals(str, "5");
    }

    public static boolean isAudience(String str) {
        return TextUtils.equals(str, "2");
    }

    public static boolean isAnchor(String str) {
        return TextUtils.equals(str, "1");
    }

    public static boolean isGuardUser(int i) {
        return i > NumberUtils.string2int("0");
    }

    public static boolean isSuperAdmin() {
        return UserInfoManager.getInstance().isSuperAdmin();
    }

    public static boolean isSuperAdmin(String str) {
        return (TextUtils.equals(UserInfoManager.getInstance().getAppId(), str) == null || UserInfoManager.getInstance().isSuperAdmin() == null) ? null : true;
    }

    public static boolean isYearGuard(String str) {
        return TextUtils.equals(str, "3");
    }

    public static boolean isSocketEventSuc(String str) {
        return TextUtils.equals(str, "1");
    }

    public static boolean isGiftNeedUpdate(String str) {
        return TextUtils.equals(str, ConstantUtils.GIFT_NEED_UPDATE);
    }

    public static boolean hasCar(String str) {
        return (TextUtils.isEmpty(str) || TextUtils.equals(str, "-1") != null) ? null : true;
    }

    public static File getLocalCarResAbsoluteFile(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return FileUtils.getFileByPath(str);
    }

    public static InputStream getCarSVGAFileInputStream(String str) throws Exception {
        str = CarDownLoadManager.getInstance().getCarItemEntity(str);
        if (str == null || TextUtils.isEmpty(str.animLocalPath)) {
            return null;
        }
        str = getLocalCarResAbsoluteFile(str.animLocalPath);
        if (str != null && str.exists()) {
            return new FileInputStream(str);
        }
        return null;
    }

    public static InputStream getCarSVGAFileInputStream(String str, String str2) throws Exception {
        str = CarDownLoadManager.getInstance().getCarItemEntity(str);
        if (str == null || TextUtils.equals(str.versionCode, str2) == null || TextUtils.isEmpty(str.animLocalPath) != null) {
            return null;
        }
        str = getLocalCarResAbsoluteFile(str.animLocalPath);
        if (str == null || str.exists() == null) {
            return null;
        }
        return new FileInputStream(str);
    }

    public static String getStickerWaterImgPath() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(PathUtils.getExternalAppFilesPath());
        stringBuilder.append(File.separator);
        String str = "waterLogo";
        stringBuilder.append(str);
        File file = new File(stringBuilder.toString());
        if (!file.exists()) {
            file.mkdirs();
        }
        stringBuilder.append(File.separator);
        stringBuilder.append(str);
        stringBuilder.append(UserInfoManager.getInstance().getUserId());
        stringBuilder.append(".png");
        return stringBuilder.toString();
    }

    public static String formatContributionValue(ResultData resultData) {
        String str = TextUtils.isEmpty(resultData.giftNum) ? "1" : resultData.giftNum;
        resultData = resultData.price;
        if (TextUtils.isEmpty(resultData)) {
            return String.valueOf(new Double(0.0d).longValue());
        }
        return String.valueOf(new Double(NumberUtils.mul(getFormatVirtualGold(resultData), NumberUtils.string2Double(str))).longValue());
    }

    public static double getFormatVirtualGold(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0.0d;
        }
        return NumberUtils.mul(changeF2Y(str), 10.0d);
    }

    public static HttpResultPageModel<LiveEntity> formatHttpResultPageModel(HttpResultPageModel<LiveAdEntity> httpResultPageModel) {
        HttpResultPageModel<LiveEntity> httpResultPageModel2 = new HttpResultPageModel();
        httpResultPageModel2.pageNumber = httpResultPageModel.pageNumber;
        httpResultPageModel2.pageSize = httpResultPageModel.pageSize;
        httpResultPageModel2.totalRowsCount = httpResultPageModel.totalRowsCount;
        httpResultPageModel2.totalPageCount = httpResultPageModel.totalPageCount;
        httpResultPageModel2.dataList = formatLiveEntityList(httpResultPageModel.dataList);
        return httpResultPageModel2;
    }

    private static List<LiveEntity> formatLiveEntityList(List<LiveAdEntity> list) {
        List<LiveEntity> arrayList = new ArrayList();
        if (list == null) {
            return arrayList;
        }
        for (LiveAdEntity newStarLiveEntity : list) {
            arrayList.add(newStarLiveEntity.getNewStarLiveEntity());
        }
        return arrayList;
    }

    public static void clickBannerEvent(Context context, BannerEntity bannerEntity) {
        if (bannerEntity != null) {
            String str = "2";
            onAdvChannelHitsListener(context, bannerEntity.id, str);
            if (bannerEntity.isLiveSDKCallback()) {
                onCustomAdBannerClickListener(context, bannerEntity.url);
            } else if (bannerEntity.isJumpLiveRoom()) {
                LiveEntity formatLiveEntity = formatLiveEntity(bannerEntity);
                if (bannerEntity != null) {
                    startSLLiveActivity(context, formatLiveEntity, str, context.getString(R.string.fq_live_enter_source_ad));
                }
            } else {
                if (bannerEntity.isJumpWebUrl()) {
                    if (bannerEntity.isJumpCustomUrl()) {
                        onSysWebView(context, bannerEntity.url);
                    } else {
                        Intent intent = new Intent(context, WebViewActivity.class);
                        intent.putExtra("url", bannerEntity.url);
                        intent.putExtra("title", bannerEntity.name);
                        context.startActivity(intent);
                    }
                }
            }
        }
    }

    public static void onLiveListClickAdEvent(Context context, LiveEntity liveEntity) {
        if (liveEntity != null) {
            onAdvChannelHitsListener(context, liveEntity.id, "2");
            if (TextUtils.equals(liveEntity.liveType, "3")) {
                onCustomAdBannerClickListener(context, liveEntity.tag);
                return;
            }
            if (TextUtils.equals(liveEntity.role, "1")) {
                Intent intent = new Intent(context, WebViewActivity.class);
                intent.putExtra("url", liveEntity.tag);
                intent.putExtra("title", liveEntity.nickname);
                context.startActivity(intent);
            } else {
                onSysWebView(context, liveEntity.tag);
            }
        }
    }

    public static void onSysWebView(android.content.Context r2, java.lang.String r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        if (r2 == 0) goto L_0x0024;
    L_0x0002:
        r0 = android.text.TextUtils.isEmpty(r3);
        if (r0 == 0) goto L_0x0009;
    L_0x0008:
        goto L_0x0024;
    L_0x0009:
        r0 = com.blankj.utilcode.util.RegexUtils.isURL(r3);
        if (r0 != 0) goto L_0x0010;
    L_0x000f:
        return;
    L_0x0010:
        r0 = new android.content.Intent;	 Catch:{ Exception -> 0x0024 }
        r0.<init>();	 Catch:{ Exception -> 0x0024 }
        r1 = "android.intent.action.VIEW";	 Catch:{ Exception -> 0x0024 }
        r0.setAction(r1);	 Catch:{ Exception -> 0x0024 }
        r3 = android.net.Uri.parse(r3);	 Catch:{ Exception -> 0x0024 }
        r0.setData(r3);	 Catch:{ Exception -> 0x0024 }
        r2.startActivity(r0);	 Catch:{ Exception -> 0x0024 }
    L_0x0024:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.AppUtils.onSysWebView(android.content.Context, java.lang.String):void");
    }

    public static String getScreenshotPath() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(PathUtils.getExternalAppCachePath());
        stringBuilder.append(File.separator);
        stringBuilder.append("imgCache");
        com.blankj.utilcode.util.FileUtils.createOrExistsDir(stringBuilder.toString());
        stringBuilder.append(File.separator);
        stringBuilder.append("screenshot.png");
        return stringBuilder.toString();
    }

    public static Bitmap getViewBitmap(Activity activity, View view) {
        view.setDrawingCacheEnabled(true);
        view.setWillNotCacheDrawing(false);
        Bitmap drawingCache = view.getDrawingCache();
        if (drawingCache == null) {
            return null;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        activity = Bitmap.createBitmap(drawingCache, 0, 0, displayMetrics.widthPixels, displayMetrics.heightPixels);
        view.destroyDrawingCache();
        return activity;
    }

    public static Bitmap toConformBitmap(Bitmap bitmap, Bitmap bitmap2) {
        if (!(bitmap == null || bitmap.isRecycled() || bitmap2 == null)) {
            if (!bitmap2.isRecycled()) {
                int width = bitmap2.getWidth();
                int height = bitmap2.getHeight();
                bitmap = Bitmap.createScaledBitmap(bitmap, width, height, true);
                Bitmap createBitmap = Bitmap.createBitmap(width, height, Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, null);
                canvas.drawBitmap(bitmap2, 0.0f, 0.0f, null);
                canvas.save();
                canvas.restore();
                return createBitmap;
            }
        }
        return null;
    }

    public static void updateRefreshLayoutFinishStatus(SmartRefreshLayout smartRefreshLayout, boolean z, boolean z2) {
        if (z2) {
            smartRefreshLayout.resetNoMoreData();
            if (z) {
                smartRefreshLayout.finishLoadMoreWithNoMoreData();
            }
        } else if (z) {
            smartRefreshLayout.finishLoadMoreWithNoMoreData();
        } else {
            smartRefreshLayout.finishLoadMore();
        }
    }

    @DrawableRes
    public static int getNobilityBadgeDrawableRes(int i) {
        switch (i) {
            case 1:
                return R.drawable.fq_ic_nobility_badge_1;
            case 2:
                return R.drawable.fq_ic_nobility_badge_2;
            case 3:
                return R.drawable.fq_ic_nobility_badge_3;
            case 4:
                return R.drawable.fq_ic_nobility_badge_4;
            case 5:
                return R.drawable.fq_ic_nobility_badge_5;
            case 6:
                return R.drawable.fq_ic_nobility_badge_6;
            case 7:
                return R.drawable.fq_ic_nobility_badge_7;
            default:
                return R.drawable.fq_ic_nobility_badge_1;
        }
    }

    @DrawableRes
    public static int getNobilityBadgeMsgDrawableRes(int i) {
        switch (i) {
            case 1:
                return R.drawable.fq_ic_nobility_badge_msg_1;
            case 2:
                return R.drawable.fq_ic_nobility_badge_msg_2;
            case 3:
                return R.drawable.fq_ic_nobility_badge_msg_3;
            case 4:
                return R.drawable.fq_ic_nobility_badge_msg_4;
            case 5:
                return R.drawable.fq_ic_nobility_badge_msg_5;
            case 6:
                return R.drawable.fq_ic_nobility_badge_msg_6;
            case 7:
                return R.drawable.fq_ic_nobility_badge_msg_7;
            default:
                return R.drawable.fq_ic_nobility_badge_msg_1;
        }
    }

    @DrawableRes
    public static int getNobilityEnterBadgeDrawableRes(int i) {
        if (i == 5) {
            return R.drawable.fq_ic_nobility_welcome_avatar_bg_gj;
        }
        if (i != 6) {
            return i != 7 ? -1 : R.drawable.fq_ic_nobility_welcome_avatar_bg_hd;
        } else {
            return R.drawable.fq_ic_nobility_welcome_avatar_bg_gw;
        }
    }

    @DrawableRes
    public static int getNobilityAvatarBgDrawableRes(int i) {
        switch (i) {
            case 1:
                return R.drawable.fq_shape_nobility_avatar_bg_1;
            case 2:
                return R.drawable.fq_shape_nobility_avatar_bg_2;
            case 3:
                return R.drawable.fq_shape_nobility_avatar_bg_3;
            case 4:
                return R.drawable.fq_shape_nobility_avatar_bg_4;
            case 5:
                return R.drawable.fq_shape_nobility_avatar_bg_5;
            case 6:
                return R.drawable.fq_shape_nobility_avatar_bg_6;
            case 7:
                return R.drawable.fq_shape_nobility_avatar_bg_7;
            default:
                return R.drawable.fq_shape_nobility_avatar_bg_1;
        }
    }

    @DrawableRes
    public static int getNobilityCardBgDrawableRes(int i) {
        switch (i) {
            case 1:
                return R.drawable.fq_ic_nobility_card_bg_1;
            case 2:
                return R.drawable.fq_ic_nobility_card_bg_2;
            case 3:
                return R.drawable.fq_ic_nobility_card_bg_3;
            case 4:
                return R.drawable.fq_ic_nobility_card_bg_4;
            case 5:
                return R.drawable.fq_ic_nobility_card_bg_5;
            case 6:
                return R.drawable.fq_ic_nobility_card_bg_6;
            case 7:
                return R.drawable.fq_ic_nobility_card_bg_7;
            default:
                return R.drawable.fq_ic_nobility_card_bg_1;
        }
    }

    public static String getNobilityBadgeName(Context context, int i) {
        context = context.getResources().getStringArray(R.array.fq_nobility_name);
        switch (i) {
            case 1:
                return context[0];
            case 2:
                return context[1];
            case 3:
                return context[2];
            case 4:
                return context[3];
            case 5:
                return context[4];
            case 6:
                return context[5];
            case 7:
                return context[6];
            default:
                return "";
        }
    }

    public static boolean isNobilityUser() {
        return isNobilityUser(UserInfoManager.getInstance().getNobilityType());
    }

    public static AnchorEntity formatAnchorEntity(UserEntity userEntity) {
        BaseUserEntity anchorEntity = new AnchorEntity();
        anchorEntity.userId = userEntity.getUserId();
        anchorEntity.avatar = userEntity.getAvatar();
        anchorEntity.nickname = TextUtils.isEmpty(userEntity.getName()) ? userEntity.nickname : userEntity.getName();
        anchorEntity.sex = userEntity.getSex();
        anchorEntity.expGrade = userEntity.getExpGrade();
        anchorEntity.role = userEntity.getRole();
        anchorEntity.signature = userEntity.getSignature();
        anchorEntity.openId = userEntity.getOpenId();
        anchorEntity.appId = userEntity.getAppId();
        if (TextUtils.isEmpty(userEntity.getUserRole())) {
            anchorEntity.userRole = isAnchor(userEntity.getRole()) ? "1" : userEntity.getUserRole();
        } else {
            anchorEntity.userRole = userEntity.getUserRole();
        }
        anchorEntity.nobilityType = userEntity.getNobilityType();
        anchorEntity.guardType = userEntity.guardType;
        anchorEntity.isRankHide = userEntity.isRankHide;
        return anchorEntity;
    }

    public static UserEntity formatUserEntity(AnchorEntity anchorEntity) {
        BaseUserEntity userEntity = new UserEntity();
        userEntity.setUserId(anchorEntity.userId);
        userEntity.setAvatar(anchorEntity.avatar);
        userEntity.setName(!TextUtils.isEmpty(anchorEntity.nickname) ? anchorEntity.nickname : anchorEntity.name);
        userEntity.setSex(anchorEntity.sex);
        userEntity.setExpGrade(anchorEntity.expGrade);
        userEntity.setGuardType(NumberUtils.string2int(anchorEntity.guardType));
        userEntity.setRole(anchorEntity.role);
        userEntity.setNobilityType(anchorEntity.nobilityType);
        userEntity.setLiveId(anchorEntity.liveId);
        userEntity.setOpenId(anchorEntity.openId);
        userEntity.setAppId(anchorEntity.appId);
        userEntity.setLiveStatus(anchorEntity.isLiving);
        userEntity.setUserRole(anchorEntity.userRole);
        userEntity.isRankHide = anchorEntity.isRankHide;
        return userEntity;
    }

    public static UserEntity formatUserEntity(ChatEntity chatEntity) {
        UserEntity userEntity = new UserEntity();
        userEntity.setUserId(chatEntity.getUid());
        userEntity.setAvatar(chatEntity.getUserAvatar());
        userEntity.setName(chatEntity.getMsgSendName());
        userEntity.setSex(chatEntity.getSex());
        userEntity.setExpGrade(chatEntity.getExpGrade());
        userEntity.setGuardType(chatEntity.getGuardType());
        userEntity.setRole(chatEntity.getRole());
        userEntity.setNobilityType(chatEntity.getNobilityType());
        userEntity.setOpenId(chatEntity.getOpenId());
        userEntity.setAppId(chatEntity.getAppId());
        userEntity.setUserRole(chatEntity.getUserRole());
        return userEntity;
    }

    public static UserEntity formatUserEntity(GiftAnimModel giftAnimModel) {
        UserEntity userEntity = new UserEntity();
        userEntity.setAvatar(giftAnimModel.getSendUserAvatar());
        userEntity.setUserId(giftAnimModel.getSendUserId());
        userEntity.setName(giftAnimModel.getSendUserName());
        userEntity.setSex(giftAnimModel.getSendUserSex());
        userEntity.setExpGrade(giftAnimModel.getSendUserExpGrade());
        userEntity.setGuardType(giftAnimModel.getSendUserGuardType());
        userEntity.setRole(giftAnimModel.getSendRole());
        userEntity.setUserRole(giftAnimModel.getSendUserRole());
        userEntity.setNobilityType(giftAnimModel.getSendUserNobilityType());
        userEntity.setOpenId(giftAnimModel.openId);
        userEntity.setAppId(giftAnimModel.appId);
        return userEntity;
    }

    public static String formatLiveVipCount(long j) {
        if (j > 10000) {
            return formatTenThousandUnit(String.valueOf(j));
        }
        return NumberUtils.formatThreeNumStr(j);
    }

    public static boolean isEnableTurntable() {
        return SysConfigInfoManager.getInstance().isEnableTurntable();
    }

    public static boolean isEnableNobility() {
        return SysConfigInfoManager.getInstance().isEnableNobility();
    }

    public static boolean isEnableGuard() {
        return SysConfigInfoManager.getInstance().isEnableGuard();
    }

    public static boolean isEnableScore() {
        return SysConfigInfoManager.getInstance().isEnableScore();
    }

    public static boolean isEnableWeekStar() {
        return SysConfigInfoManager.getInstance().isEnableWeekStar();
    }

    public static boolean isEnableCommerce() {
        return SysConfigInfoManager.getInstance().isEnableCommerce();
    }

    public static boolean isEnableGiftWall() {
        return SysConfigInfoManager.getInstance().isEnableGiftWall();
    }

    public static boolean isEnableAchievement() {
        return SysConfigInfoManager.getInstance().isEnableAchievement();
    }

    public static boolean isEnableComponents() {
        return SysConfigInfoManager.getInstance().isEnableComponents();
    }

    public static boolean isEnablePrivateMsg() {
        return SysConfigInfoManager.getInstance().isEnablePrivateMsg();
    }

    public static boolean isEnableLiveHelperJump() {
        return SysConfigInfoManager.getInstance().isEnableLiveHelperJump();
    }

    public static boolean isEnableLogEventReport() {
        return SysConfigInfoManager.getInstance().isEnableLogEventReport();
    }

    public static boolean isEnableQMInteract() {
        return SysConfigInfoManager.getInstance().isEnableQMInteract();
    }

    public static boolean isEnableYYLink() {
        return SysConfigInfoManager.getInstance().isEnableYYLink();
    }

    public static boolean isAttentionAnchor(String str) {
        return (!isConsumptionPermissionUser() || DBUtils.isAttentionAnchor(str) == null) ? null : true;
    }

    public static void toNobilityOpenActivity(Context context, AnchorEntity anchorEntity) {
        if (context == null || !isConsumptionPermissionUser(context)) {
            return;
        }
        if (isEnableNobility()) {
            Intent intent = new Intent(context, NobilityOpenActivity.class);
            if (anchorEntity != null) {
                intent.putExtra(ConstantUtils.RESULT_ITEM, anchorEntity);
            }
            context.startActivity(intent);
            return;
        }
        ToastUtils.showShort(context.getString(R.string.fq_nobility_model_close));
    }

    public static void onUserHomepageListener(Context context, AnchorEntity anchorEntity) {
        anchorEntity.role = "1";
        onUserHomepageListener(context, formatUserEntity(anchorEntity));
    }

    public static void onUserHomepageListener(Context context, UserEntity userEntity) {
        if (context != null && isConsumptionPermissionUser(context) && userEntity != null) {
            if (TextUtils.equals(userEntity.getAppId(), UserInfoManager.getInstance().getAppId())) {
                userEntity.setUserId(userEntity.getOpenId());
                if (SLLiveSDK.getSingleton().sdkCallbackListener != null) {
                    SLLiveSDK.getSingleton().sdkCallbackListener.onUserHomepageListener(context, userEntity);
                }
                return;
            }
            ToastUtils.showShort(context.getString(R.string.fq_open_homepage_tips));
        }
    }

    public static String getUploadPicPath() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(PathUtils.getExternalAppFilesPath());
        stringBuilder.append(File.separator);
        stringBuilder.append(ConstantUtils.IMG_DIR);
        stringBuilder.append(File.separator);
        File file = new File(stringBuilder.toString());
        if (!file.exists()) {
            file.mkdirs();
        }
        return stringBuilder.toString();
    }

    public static List<LiveEntity> removeDuplicateList(List<LiveEntity> list, List<LiveEntity> list2) {
        List<LiveEntity> arrayList = new ArrayList();
        if (list2 != null) {
            if (list != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap((int) ((((float) list2.size()) / 0.75f) + 1.0f));
                for (LiveEntity liveEntity : list2) {
                    linkedHashMap.put(liveEntity.userId, liveEntity);
                }
                for (LiveEntity liveEntity2 : list) {
                    linkedHashMap.remove(liveEntity2.userId);
                }
                arrayList.addAll(linkedHashMap.values());
            }
        }
        return arrayList;
    }

    public static List<GiftDownloadItemEntity> formatWeekStarGiftList(Context context, List<GiftDownloadItemEntity> list) {
        if (list != null) {
            if (!list.isEmpty()) {
                return list;
            }
        }
        list = new ArrayList();
        for (int i = 0; i < 5; i++) {
            BaseGiftBackpackEntity giftDownloadItemEntity = new GiftDownloadItemEntity();
            giftDownloadItemEntity.name = context.getString(R.string.fq_week_star_unspecified);
            String str = "";
            giftDownloadItemEntity.imgurl = str;
            giftDownloadItemEntity.markId = str;
            list.add(giftDownloadItemEntity);
        }
        return list;
    }

    public static ImpressionEntity getAnchorImpressionEntity(AnchorEntity anchorEntity) {
        if (anchorEntity == null) {
            return null;
        }
        ImpressionEntity impressionEntity = new ImpressionEntity();
        impressionEntity.anchorId = anchorEntity.userId;
        impressionEntity.anchorName = anchorEntity.nickname;
        impressionEntity.anchorOpenId = anchorEntity.openId;
        impressionEntity.anchorAppId = anchorEntity.appId;
        return impressionEntity;
    }

    public static String formatUserNickName(String str) {
        return StringUtils.formatStrLen(str, 7);
    }

    public static String formatUserNickNameByNotice(String str) {
        return StringUtils.formatStrLen(str, 5);
    }

    public static String formatDisplayPrice(double d, boolean z) {
        if (d < 0.0d) {
            d = 0.0d;
        }
        return formatDisplayPrice(String.valueOf(new Double(d).longValue()), z);
    }

    public static String formatDisplayPrice(String str, boolean z) {
        Object obj = "0";
        if (!TextUtils.isEmpty(str)) {
            if (!TextUtils.equals(str, obj)) {
                double formatPriceExchangeProportion = formatPriceExchangeProportion(str);
                str = NumberFormat.getInstance();
                str.setGroupingUsed(z);
                if (formatPriceExchangeProportion > 0.0d) {
                    str.setMinimumFractionDigits(true);
                }
                str = str.format(formatPriceExchangeProportion);
                if (str.endsWith(".00")) {
                    str = str.substring(false, str.length() - 3);
                }
                return str;
            }
        }
        return obj;
    }

    public static String formatGameDisplayPrice(String str, boolean z) {
        Object obj = "0";
        if (!TextUtils.isEmpty(str)) {
            if (!TextUtils.equals(str, obj)) {
                double formatPriceExchangeProportion = formatPriceExchangeProportion(str);
                str = NumberFormat.getInstance();
                str.setGroupingUsed(z);
                if (formatPriceExchangeProportion > 0.0d) {
                    str.setMinimumFractionDigits(true);
                }
                return str.format(formatPriceExchangeProportion);
            }
        }
        return obj;
    }

    public static double formatPriceExchangeProportion(String str) {
        double changeF2Y = changeF2Y(str);
        return SysConfigInfoManager.getInstance().isEnableExchangeProportion() != null ? changeF2Y : NumberUtils.mul(changeF2Y, 10.0d);
    }

    public static double changeF2Y(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0.0d;
        }
        return new BigDecimal(str).divide(new BigDecimal(Double.toString(100.0d))).doubleValue();
    }

    public static String formatMoneyUnitStr(Context context, String str, boolean z) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(getLiveMoneyUnitStr(context));
        stringBuilder.append(formatDisplayPrice(str, z));
        return stringBuilder.toString();
    }

    public static String getLiveMoneyUnitStr(Context context) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(context.getString(R.string.fq_sl_money_str));
        stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        return stringBuilder.toString();
    }

    public static String getLiveMoneyUnitStr(Context context, String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(getLiveMoneyUnitStr(context));
        stringBuilder.append(str);
        return stringBuilder.toString();
    }

    public static String getNobilityGoldUnitStr(Context context) {
        return context.getString(R.string.fq_nobility_gold);
    }

    public static String getComponentsGameWebUrl(ComponentsEntity componentsEntity, String str, String str2, String str3, String str4) {
        String str5 = SLLiveSDK.getSingleton().GAME_CHANNEL;
        String str6 = SLLiveSDK.getSingleton().APP_NAME;
        String str7 = componentsEntity.targetUrl;
        Object obj = componentsEntity.gameId;
        str7 = formatUrl(str7);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str7);
        stringBuilder.append("?");
        boolean isEmpty = TextUtils.isEmpty(obj);
        String str8 = a.b;
        String str9 = "=";
        if (!isEmpty) {
            stringBuilder.append(ApiConstant.GAME_ID);
            stringBuilder.append(str9);
            stringBuilder.append(obj);
            stringBuilder.append(str8);
        }
        stringBuilder.append("token");
        stringBuilder.append(str9);
        stringBuilder.append(str);
        stringBuilder.append(str8);
        stringBuilder.append("appid");
        stringBuilder.append(str9);
        stringBuilder.append(str5);
        stringBuilder.append(str8);
        stringBuilder.append("app_name");
        stringBuilder.append(str9);
        stringBuilder.append(str6);
        stringBuilder.append(str8);
        stringBuilder.append("platform");
        stringBuilder.append(str9);
        stringBuilder.append(UserInfoManager.getInstance().getAppId());
        stringBuilder.append(str8);
        stringBuilder.append(LogConstants.ACCOUNT);
        stringBuilder.append(str9);
        stringBuilder.append(UserInfoManager.getInstance().getAppOpenId());
        if (componentsEntity.isPartRecommendFlag() != null) {
            stringBuilder.append(str8);
            stringBuilder.append("anchor_appid");
            stringBuilder.append(str9);
            stringBuilder.append(str3);
            stringBuilder.append(str8);
            stringBuilder.append("anchor_openid");
            stringBuilder.append(str9);
            stringBuilder.append(str2);
            stringBuilder.append(str8);
            stringBuilder.append("ratio");
            stringBuilder.append(str9);
            stringBuilder.append(str4);
        }
        return stringBuilder.toString();
    }

    public static void initUserCardDynamicMark(Context context, TextView textView, UserGradeView userGradeView, String str, String str2, int i, List<String> list, boolean z) {
        context = getDynamicMarkIconEntity(context, userGradeView, str, str2, i, list, z);
        userGradeView = context.getMarkUrls();
        str = new SpannableString(context.value);
        list = null;
        for (boolean z2 = false; z2 < userGradeView.size(); z2++) {
            String str3 = (String) userGradeView.get(z2);
            int i2 = (list + 2) - 1;
            int i3 = -1;
            switch (str3.hashCode()) {
                case -2082608924:
                    if (str3.equals(ConstantUtils.NOBILITY_TYPE_ICON_KEY)) {
                        i3 = 3;
                        break;
                    }
                    break;
                case -1962995782:
                    if (str3.equals(ConstantUtils.EXP_GRADE_ICON_KEY)) {
                        i3 = 0;
                        break;
                    }
                    break;
                case -186628225:
                    if (str3.equals(ConstantUtils.GUARD_TYPE_ICON_KEY)) {
                        i3 = 2;
                        break;
                    }
                    break;
                case 3506294:
                    if (str3.equals(ConstantUtils.ROLE_ICON_KEY)) {
                        i3 = 1;
                        break;
                    }
                    break;
                default:
                    break;
            }
            if (i3 == 0) {
                z = context.userGradeDrawable;
                if (z) {
                    str.setSpan(new VerticalImageSpan(z), list, i2, 33);
                }
            } else if (i3 == 1) {
                z = context.roleDrawable;
                if (z) {
                    str.setSpan(new VerticalImageSpan(z), list, i2, 33);
                }
            } else if (i3 == 2) {
                z = context.guardDrawable;
                if (z) {
                    str.setSpan(new VerticalImageSpan(z), list, i2, 33);
                }
            } else if (i3 == 3) {
                z = context.nobilityDrawable;
                if (z) {
                    str.setSpan(new VerticalImageSpan(z), list, i2, 33);
                }
            } else if (textView != null) {
                FDynamicDrawableSpan netImageSpan = new NetImageSpan(textView);
                netImageSpan.setUrl(str3);
                netImageSpan.setHeight(ConvertUtils.dp2px(true));
                str.setSpan(netImageSpan, list, i2, 33);
            }
            list = i2 + 1;
        }
        textView.setText(str);
    }

    private static IconEntity getDynamicMarkIconEntity(Context context, UserGradeView userGradeView, String str, String str2, int i, List<String> list, boolean z) {
        Context context2 = context;
        List<String> list2 = list;
        IconEntity iconEntity = new IconEntity();
        iconEntity.urls = new ArrayList();
        if (list2 != null) {
            StringBuilder stringBuilder = new StringBuilder();
            for (int i2 = 0; i2 < list.size(); i2++) {
                String str3;
                UserGradeView userGradeView2;
                String str4;
                boolean z2;
                Bitmap viewBitmap;
                String str5 = (String) list2.get(i2);
                int hashCode = str5.hashCode();
                if (hashCode != -1962995782) {
                    if (hashCode != -186628225) {
                        if (hashCode == 3506294) {
                            if (str5.equals(ConstantUtils.ROLE_ICON_KEY)) {
                                hashCode = 1;
                                str3 = "  ";
                                if (hashCode == 0) {
                                    if (hashCode == 1) {
                                        hashCode = getRoleMsgIconRes(str);
                                        if (hashCode != -1) {
                                            iconEntity.roleDrawable = formatDrawableBounds(ContextCompat.getDrawable(context, hashCode));
                                            if (iconEntity.roleDrawable != null) {
                                                stringBuilder.append(str3);
                                                iconEntity.urls.add(str5);
                                            }
                                        }
                                    } else if (hashCode == 2) {
                                        hashCode = getGuardIconRes(i);
                                        if (hashCode != -1) {
                                            iconEntity.guardDrawable = formatDrawableBounds(ContextCompat.getDrawable(context, hashCode));
                                            if (iconEntity.guardDrawable != null) {
                                                stringBuilder.append(str3);
                                                iconEntity.urls.add(str5);
                                            }
                                        }
                                    } else if (!TextUtils.isEmpty(str5)) {
                                        iconEntity.urls.add(str5);
                                        stringBuilder.append(str3);
                                    }
                                    userGradeView2 = userGradeView;
                                    str4 = str2;
                                    z2 = z;
                                } else {
                                    userGradeView2 = userGradeView;
                                    str4 = str2;
                                    userGradeView.initUserGradeMsg(str2, z);
                                    viewBitmap = getViewBitmap(userGradeView);
                                    if (viewBitmap == null) {
                                        iconEntity.userGradeDrawable = formatDrawableBounds(ImageUtils.bitmap2Drawable(viewBitmap));
                                        if (iconEntity.userGradeDrawable == null) {
                                            stringBuilder.append(str3);
                                            iconEntity.urls.add(str5);
                                        }
                                    }
                                }
                            }
                        }
                    } else if (str5.equals(ConstantUtils.GUARD_TYPE_ICON_KEY)) {
                        hashCode = 2;
                        str3 = "  ";
                        if (hashCode == 0) {
                            userGradeView2 = userGradeView;
                            str4 = str2;
                            userGradeView.initUserGradeMsg(str2, z);
                            viewBitmap = getViewBitmap(userGradeView);
                            if (viewBitmap == null) {
                                iconEntity.userGradeDrawable = formatDrawableBounds(ImageUtils.bitmap2Drawable(viewBitmap));
                                if (iconEntity.userGradeDrawable == null) {
                                    stringBuilder.append(str3);
                                    iconEntity.urls.add(str5);
                                }
                            }
                        } else {
                            if (hashCode == 1) {
                                hashCode = getRoleMsgIconRes(str);
                                if (hashCode != -1) {
                                    iconEntity.roleDrawable = formatDrawableBounds(ContextCompat.getDrawable(context, hashCode));
                                    if (iconEntity.roleDrawable != null) {
                                        stringBuilder.append(str3);
                                        iconEntity.urls.add(str5);
                                    }
                                }
                            } else if (hashCode == 2) {
                                hashCode = getGuardIconRes(i);
                                if (hashCode != -1) {
                                    iconEntity.guardDrawable = formatDrawableBounds(ContextCompat.getDrawable(context, hashCode));
                                    if (iconEntity.guardDrawable != null) {
                                        stringBuilder.append(str3);
                                        iconEntity.urls.add(str5);
                                    }
                                }
                            } else if (TextUtils.isEmpty(str5)) {
                                iconEntity.urls.add(str5);
                                stringBuilder.append(str3);
                            }
                            userGradeView2 = userGradeView;
                            str4 = str2;
                            z2 = z;
                        }
                    }
                } else if (str5.equals(ConstantUtils.EXP_GRADE_ICON_KEY)) {
                    hashCode = 0;
                    str3 = "  ";
                    if (hashCode == 0) {
                        if (hashCode == 1) {
                            hashCode = getRoleMsgIconRes(str);
                            if (hashCode != -1) {
                                iconEntity.roleDrawable = formatDrawableBounds(ContextCompat.getDrawable(context, hashCode));
                                if (iconEntity.roleDrawable != null) {
                                    stringBuilder.append(str3);
                                    iconEntity.urls.add(str5);
                                }
                            }
                        } else if (hashCode == 2) {
                            hashCode = getGuardIconRes(i);
                            if (hashCode != -1) {
                                iconEntity.guardDrawable = formatDrawableBounds(ContextCompat.getDrawable(context, hashCode));
                                if (iconEntity.guardDrawable != null) {
                                    stringBuilder.append(str3);
                                    iconEntity.urls.add(str5);
                                }
                            }
                        } else if (TextUtils.isEmpty(str5)) {
                            iconEntity.urls.add(str5);
                            stringBuilder.append(str3);
                        }
                        userGradeView2 = userGradeView;
                        str4 = str2;
                        z2 = z;
                    } else {
                        userGradeView2 = userGradeView;
                        str4 = str2;
                        userGradeView.initUserGradeMsg(str2, z);
                        viewBitmap = getViewBitmap(userGradeView);
                        if (viewBitmap == null) {
                            iconEntity.userGradeDrawable = formatDrawableBounds(ImageUtils.bitmap2Drawable(viewBitmap));
                            if (iconEntity.userGradeDrawable == null) {
                                stringBuilder.append(str3);
                                iconEntity.urls.add(str5);
                            }
                        }
                    }
                }
                hashCode = -1;
                str3 = "  ";
                if (hashCode == 0) {
                    userGradeView2 = userGradeView;
                    str4 = str2;
                    userGradeView.initUserGradeMsg(str2, z);
                    viewBitmap = getViewBitmap(userGradeView);
                    if (viewBitmap == null) {
                        iconEntity.userGradeDrawable = formatDrawableBounds(ImageUtils.bitmap2Drawable(viewBitmap));
                        if (iconEntity.userGradeDrawable == null) {
                            stringBuilder.append(str3);
                            iconEntity.urls.add(str5);
                        }
                    }
                } else {
                    if (hashCode == 1) {
                        hashCode = getRoleMsgIconRes(str);
                        if (hashCode != -1) {
                            iconEntity.roleDrawable = formatDrawableBounds(ContextCompat.getDrawable(context, hashCode));
                            if (iconEntity.roleDrawable != null) {
                                stringBuilder.append(str3);
                                iconEntity.urls.add(str5);
                            }
                        }
                    } else if (hashCode == 2) {
                        hashCode = getGuardIconRes(i);
                        if (hashCode != -1) {
                            iconEntity.guardDrawable = formatDrawableBounds(ContextCompat.getDrawable(context, hashCode));
                            if (iconEntity.guardDrawable != null) {
                                stringBuilder.append(str3);
                                iconEntity.urls.add(str5);
                            }
                        }
                    } else if (TextUtils.isEmpty(str5)) {
                        iconEntity.urls.add(str5);
                        stringBuilder.append(str3);
                    }
                    userGradeView2 = userGradeView;
                    str4 = str2;
                    z2 = z;
                }
            }
            iconEntity.value = stringBuilder.toString();
        }
        return iconEntity;
    }

    public static Drawable formatDrawableBounds(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
        return drawable;
    }

    public static android.graphics.Bitmap getViewBitmap(android.view.View r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = 0;
        r1 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r0);	 Catch:{ Exception -> 0x0023 }
        r2 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r0);	 Catch:{ Exception -> 0x0023 }
        r3.measure(r1, r2);	 Catch:{ Exception -> 0x0023 }
        r1 = r3.getMeasuredWidth();	 Catch:{ Exception -> 0x0023 }
        r2 = r3.getMeasuredHeight();	 Catch:{ Exception -> 0x0023 }
        r3.layout(r0, r0, r1, r2);	 Catch:{ Exception -> 0x0023 }
        r3.buildDrawingCache();	 Catch:{ Exception -> 0x0023 }
        r3 = r3.getDrawingCache();	 Catch:{ Exception -> 0x0023 }
        r3 = android.graphics.Bitmap.createBitmap(r3);	 Catch:{ Exception -> 0x0023 }
        return r3;
    L_0x0023:
        r3 = 0;
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.AppUtils.getViewBitmap(android.view.View):android.graphics.Bitmap");
    }

    @DrawableRes
    private static int getRoleMsgIconRes(String str) {
        if (isAnchor(str)) {
            return R.drawable.fq_ic_live_msg_anchor_big_2;
        }
        if (isHouseManager(str)) {
            return R.drawable.fq_ic_live_msg_manager_big_2;
        }
        return isHouseSuperManager(str) != null ? R.drawable.fq_ic_live_msg_super_big_2 : -1;
    }

    @DrawableRes
    public static int getGuardIconRes(int i) {
        if (i == 1 || i == 2) {
            return R.drawable.fq_ic_live_msg_mouth_guard_big;
        }
        return i != 3 ? -1 : R.drawable.fq_ic_live_msg_year_guard_big;
    }

    public static String appendGiftStringWithIndex(GiftItemEntity giftItemEntity) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(StringUtils.getString(R.string.fq_give_to_anchor));
        stringBuilder.append(giftItemEntity.name);
        stringBuilder.append(StringUtils.getString(R.string.fq_text_gift_multiple));
        stringBuilder.append(giftItemEntity.sendIndex);
        return stringBuilder.toString();
    }

    public static String appendGiftStringNoIndex(GiftItemEntity giftItemEntity) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(StringUtils.getString(R.string.fq_give_to_anchor));
        stringBuilder.append(giftItemEntity.name);
        return stringBuilder.toString();
    }

    public static String appendBatchGiftString(GiftItemEntity giftItemEntity) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(StringUtils.getString(R.string.fq_give_to_anchor));
        stringBuilder.append(giftItemEntity.name);
        stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        stringBuilder.append(giftItemEntity.giftNum);
        stringBuilder.append(StringUtils.getString(R.string.fq_text_gift_multiple));
        stringBuilder.append(giftItemEntity.sendIndex);
        return stringBuilder.toString();
    }

    public static String getBluetoothDeviceText(Context context) {
        return context.getString(R.string.fq_bluetooth_device_text_tips);
    }

    public static void setTextViewLeftDrawable(Context context, TextView textView, @DrawableRes int i, int i2, int i3) {
        context = ContextCompat.getDrawable(context, i);
        context.setBounds(0, 0, ConvertUtils.dp2px((float) i2), ConvertUtils.dp2px((float) i3));
        textView.setCompoundDrawables(context, null, null, null);
    }

    public static boolean isChatEnterMsg(String str, String str2, String str3, int i) {
        if (isGuardUser(NumberUtils.string2int(str2)) == null && hasCar(str3) == null && isHouseSuperManager(str) == null && isHouseManager(str) == null) {
            if (isNobilityUser(i) == null) {
                return null;
            }
        }
        return true;
    }

    public static java.lang.String getCurrentOnlineUserXORField(java.lang.String r6) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x002f }
        r0.<init>();	 Catch:{ Exception -> 0x002f }
        r1 = 0;	 Catch:{ Exception -> 0x002f }
    L_0x0006:
        r2 = r6.length();	 Catch:{ Exception -> 0x002f }
        if (r1 >= r2) goto L_0x001f;	 Catch:{ Exception -> 0x002f }
    L_0x000c:
        r2 = r6.charAt(r1);	 Catch:{ Exception -> 0x002f }
        r2 = (long) r2;	 Catch:{ Exception -> 0x002f }
        r4 = 486179962918; // 0x7132958026 float:1.7404158E-8 double:2.40204817374E-312;	 Catch:{ Exception -> 0x002f }
        r2 = r2 ^ r4;	 Catch:{ Exception -> 0x002f }
        r3 = (int) r2;	 Catch:{ Exception -> 0x002f }
        r2 = (char) r3;	 Catch:{ Exception -> 0x002f }
        r0.append(r2);	 Catch:{ Exception -> 0x002f }
        r1 = r1 + 1;	 Catch:{ Exception -> 0x002f }
        goto L_0x0006;	 Catch:{ Exception -> 0x002f }
    L_0x001f:
        r6 = r0.toString();	 Catch:{ Exception -> 0x002f }
        r0 = "UTF-8";	 Catch:{ Exception -> 0x002f }
        r6 = com.slzhibo.library.http.utils.Base64Util.decode(r6, r0);	 Catch:{ Exception -> 0x002f }
        r0 = new java.lang.String;	 Catch:{ Exception -> 0x002f }
        r0.<init>(r6);	 Catch:{ Exception -> 0x002f }
        return r0;
    L_0x002f:
        r6 = "";
        return r6;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.AppUtils.getCurrentOnlineUserXORField(java.lang.String):java.lang.String");
    }

    public static void toLiveHelperApp(final Context context, final String str, final String str2, FragmentManager fragmentManager) {
        if (!TextUtils.isEmpty(str)) {
            if (!com.blankj.utilcode.util.AppUtils.isAppInstalled(str)) {
                SureCancelDialog.newInstance(context.getString(R.string.fq_tip), context.getString(R.string.fq_live_helper_download_tips), context.getString(R.string.fq_btn_cancel), context.getString(R.string.fq_download_now), new OnClickListener() {
                    public void onClick(View view) {
                        AppUtils.onSysWebView(context, str2);
                    }
                }).show(fragmentManager);
            } else if (SLLiveSDK.getSingleton().sdkCallbackListener != null) {
                SLLiveSDK.getSingleton().sdkCallbackListener.onAppCommonCallbackListener(context, 275, new OnCommonCallbackListener() {
                    public void onDataSuccess(android.content.Context r4, java.lang.Object r5) {
                        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
                        /*
                        r3 = this;
                        r0 = r5 instanceof java.lang.String;	 Catch:{ Exception -> 0x002e }
                        if (r0 == 0) goto L_0x002e;	 Catch:{ Exception -> 0x002e }
                    L_0x0004:
                        r5 = (java.lang.String) r5;	 Catch:{ Exception -> 0x002e }
                        r0 = "246887c3-ee20-4fe8-a320-1fde4a8d10b6";	 Catch:{ Exception -> 0x002e }
                        r5 = com.slzhibo.library.http.utils.EncryptUtil.DESEncrypt(r0, r5);	 Catch:{ Exception -> 0x002e }
                        r0 = r4.getPackageManager();	 Catch:{ Exception -> 0x002e }
                        r1 = r5;	 Catch:{ Exception -> 0x002e }
                        r0 = r0.getLaunchIntentForPackage(r1);	 Catch:{ Exception -> 0x002e }
                        r1 = 268435456; // 0x10000000 float:2.5243549E-29 double:1.32624737E-315;	 Catch:{ Exception -> 0x002e }
                        r0.addFlags(r1);	 Catch:{ Exception -> 0x002e }
                        r1 = "branchChannelId";	 Catch:{ Exception -> 0x002e }
                        r2 = com.slzhibo.library.SLLiveSDK.getSingleton();	 Catch:{ Exception -> 0x002e }
                        r2 = r2.ADV_CHANNEL_ID;	 Catch:{ Exception -> 0x002e }
                        r0.putExtra(r1, r2);	 Catch:{ Exception -> 0x002e }
                        r1 = "channelToken";	 Catch:{ Exception -> 0x002e }
                        r0.putExtra(r1, r5);	 Catch:{ Exception -> 0x002e }
                        r4.startActivity(r0);	 Catch:{ Exception -> 0x002e }
                    L_0x002e:
                        return;
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.AppUtils.1.onDataSuccess(android.content.Context, java.lang.Object):void");
                    }

                    public void onDataFail(Throwable th, int i) {
                        th = context.getPackageManager().getLaunchIntentForPackage(str);
                        th.addFlags(268435456);
                        th.putExtra("branchChannelId", SLLiveSDK.getSingleton().ADV_CHANNEL_ID);
                        th.putExtra("channelToken", "");
                        context.startActivity(th);
                    }
                });
            }
        }
    }

    public static void handlerTokenInvalid(Context context) {
        if (context instanceof SLLiveActivity) {
            startDialogService(context, TokenDialogService.class);
            ((SLLiveActivity) context).finish();
            return;
        }
        if (!TextUtils.isEmpty(UserInfoManager.getInstance().getToken())) {
            TokenInvalidDialog.newInstance().show(((FragmentActivity) context).getSupportFragmentManager());
        }
    }

    public static boolean isCurrentLoginUser(String str) {
        return TextUtils.equals(str, UserInfoManager.getInstance().getUserId());
    }

    public static String getUserApplyLinkErrorCodeTips(String str) {
        String<String> listByCommaSplit = StringUtils.getListByCommaSplit(str);
        if (listByCommaSplit == null) {
            return "";
        }
        StringBuilder stringBuilder = new StringBuilder();
        int i = 0;
        for (String str2 : listByCommaSplit) {
            i++;
            stringBuilder.append(i);
            stringBuilder.append(".");
            stringBuilder.append(str2);
            stringBuilder.append(IOUtils.LINE_SEPARATOR_UNIX);
        }
        return stringBuilder.toString();
    }

    public static boolean isToastAPIRequestErrorMsg(int i, String str) {
        boolean z = false;
        if (TextUtils.isEmpty(str) != null) {
            return false;
        }
        if (!(i == HttpUrlConnectionNetworkFetcher.HTTP_DEFAULT_TIMEOUT || i == 30001 || i == ConstantUtils.KICK_OUT_ERROR_CODE || i == ConstantUtils.NO_ENTER_LIVE_PERMISSION_ERROR_CODE || i == ConstantUtils.BALANCE_NOT_ENOUGH_ERROR_CODE || i == ConstantUtils.LIVE_CHARGE_CHANGE_ERROR_CODE || i == ConstantUtils.ANCHOR_LEVEL_LIMIT_ERROR_CODE || i == ConstantUtils.NOBILITY_RECOMMEND_STATUS_ERROR_CODE || i == ConstantUtils.NOBILITY_RECOMMEND_USED_ERROR_CODE || i == ConstantUtils.USER_APPLY_ERROR_CODE || i == ConstantUtils.ML_NOT_BALANCE_ENOUGH_ERROR_CODE || i == ConstantUtils.ML_CALL_STATUS_BUSY_ERROR_CODE || i == ConstantUtils.ML_REFUSE_CALL_INVITE_ERROR_CODE || i == ConstantUtils.ML_OPEN_ORDER_RECEIVING_ERROR_CODE || ExceptionEngine.isExceptionErrorCode(i) != 0)) {
            z = true;
        }
        return z;
    }

    public static java.lang.String getTimePickerTimeLabel(android.content.Context r2, int r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = "";
        if (r2 != 0) goto L_0x0005;
    L_0x0004:
        return r0;
    L_0x0005:
        if (r3 >= 0) goto L_0x0008;
    L_0x0007:
        return r0;
    L_0x0008:
        r2 = r2.getResources();	 Catch:{ Exception -> 0x0015 }
        r1 = com.slzhibo.library.R.array.fq_time_picker_time_label_menu;	 Catch:{ Exception -> 0x0015 }
        r2 = r2.getStringArray(r1);	 Catch:{ Exception -> 0x0015 }
        r2 = r2[r3];	 Catch:{ Exception -> 0x0015 }
        return r2;
    L_0x0015:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.AppUtils.getTimePickerTimeLabel(android.content.Context, int):java.lang.String");
    }

    public static String getH5ReadConfigInfoJson() {
        Map hashMap = new HashMap();
        hashMap.put("type", "ready");
        Map hashMap2 = new HashMap();
        hashMap2.put("token", UserInfoManager.getInstance().getToken());
        hashMap2.put(LogConstants.APP_ID, UserInfoManager.getInstance().getAppId());
        hashMap2.put(LogConstants.OPEN_ID, UserInfoManager.getInstance().getAppOpenId());
        hashMap2.put("baseUrl", formatApiUrl());
        hashMap.put("data", hashMap2);
        return GsonUtils.toJson(hashMap);
    }

    private static String formatApiUrl() {
        String apiURl = getApiURl();
        return apiURl.endsWith("/") ? apiURl.substring(0, apiURl.length() - 1) : apiURl;
    }

    public static boolean isBalanceNotEnoughToRecharge(Context context, int i) {
        i = i == ConstantUtils.BALANCE_NOT_ENOUGH_ERROR_CODE ? 1 : 0;
        if (i != 0) {
            onRechargeListener(context);
        }
        return i;
    }

    public static String formatPriceByCent(String str) {
        double string2Double = NumberUtils.string2Double(str);
        if (SysConfigInfoManager.getInstance().isEnableExchangeProportion() != null) {
            string2Double = NumberUtils.mul(string2Double, 100.0d);
        } else {
            string2Double = new BigDecimal(Double.toString(NumberUtils.mul(string2Double, 100.0d))).divide(new BigDecimal(10)).doubleValue();
        }
        return String.valueOf(new Double(string2Double).longValue());
    }

    public static void initMLStatusView(Context context, TextView textView, String str) {
        if (!TextUtils.isEmpty(str)) {
            int i = -1;
            switch (str.hashCode()) {
                case 48:
                    if (str.equals("0") != null) {
                        i = 2;
                        break;
                    }
                    break;
                case 49:
                    if (str.equals("1") != null) {
                        i = 0;
                        break;
                    }
                    break;
                case 50:
                    if (str.equals("2") != null) {
                        i = 1;
                        break;
                    }
                    break;
                default:
                    break;
            }
            if (i == 0) {
                textView.setText(R.string.fq_ml_status_kx);
                textView.setTextColor(ContextCompat.getColor(context, R.color.fq_ml_status_kx));
                textView.setBackgroundResource(R.drawable.fq_ml_shape_status_kx_bg);
                context = ContextCompat.getDrawable(context, R.drawable.fq_ml_shape_dot_kx_bg);
            } else if (i == 1) {
                textView.setText(R.string.fq_ml_status_busy);
                textView.setTextColor(ContextCompat.getColor(context, R.color.fq_ml_status_busy));
                textView.setBackgroundResource(R.drawable.fq_ml_shape_status_busy_bg);
                context = ContextCompat.getDrawable(context, R.drawable.fq_ml_shape_dot_busy_bg);
            } else if (i != 2) {
                context = null;
            } else {
                textView.setText(R.string.fq_ml_status_offline);
                textView.setTextColor(ContextCompat.getColor(context, R.color.fq_ml_status_offline));
                textView.setBackgroundResource(R.drawable.fq_ml_shape_status_offline_bg);
                context = ContextCompat.getDrawable(context, R.drawable.fq_ml_shape_dot_offline_bg);
            }
            if (context != null) {
                context.setBounds(0, 0, context.getMinimumWidth(), context.getMinimumHeight());
                textView.setCompoundDrawables(context, null, null, null);
            }
        }
    }

    public static String formatMLVideoCallSocketUrl(String str, String str2) {
        try {
            str2 = EncryptUtil.AESEncrypt(CommonTransferUtils.getSingleton().ML_ENCRYPT_SOCKET_KEY, str2);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append("/");
            stringBuilder.append(str2);
            return stringBuilder.toString();
        } catch (String str3) {
            str3.printStackTrace();
            return "";
        }
    }

    public static String getAnchorAcademyH5Url() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(getUploadUrl());
        stringBuilder.append(PayResultp.HTML);
        stringBuilder.append("/");
        stringBuilder.append("dist/index.html");
        stringBuilder.append("?");
        stringBuilder.append(System.currentTimeMillis());
        return stringBuilder.toString();
    }
}
