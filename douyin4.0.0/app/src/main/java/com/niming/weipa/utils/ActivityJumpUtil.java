package com.niming.weipa.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.alipay.sdk.util.C1708j;
import com.blankj.utilcode.util.BarUtils;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.JSONUtil;
import com.niming.weipa.browser.activity.WebViewActivity;
import com.niming.weipa.model.AuthLoginDeviceModel;
import com.niming.weipa.model.SplashAd;
import com.niming.weipa.model.VideoDetails;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.model.VideoLoadModel2;
import com.niming.weipa.p292a.AbstractC5211a;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.discovered.ClassifyDetailActivity;
import com.niming.weipa.p298ui.discovered.DiscoveredDetailActivity2;
import com.niming.weipa.p298ui.discovered.model.DiscoverRecommendModel;
import com.niming.weipa.p298ui.focus_on.activity.VideoDetailActivity;
import com.niming.weipa.p298ui.hot_video.activity.HotVideoControlActivity;
import com.niming.weipa.p298ui.main.MainActivity3;
import com.niming.weipa.p298ui.profile.profile_home.PersonalHomePageActivity;
import com.niming.weipa.p298ui.vip.DiamondDetailActivity;
import com.niming.weipa.p298ui.vip.VipDetailActivity4;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ActivityJumpUtil.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0002J.\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u0010J,\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00102\b\b\u0002\u0010\u0017\u001a\u00020\u0010H\u0007J$\u0010\u0018\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0019\u001a\u00020\u0010H\u0007J\u0016\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u0004J\u0010\u0010\u001c\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fJ\u0010\u0010\u001d\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fJ\u0010\u0010\u001e\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fJ\u0012\u0010\u001f\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0007J\u0018\u0010 \u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001b\u001a\u00020\u0015J\u000e\u0010!\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f¨\u0006\""}, m3940d2 = {"Lcom/niming/weipa/utils/ActivityJumpUtil;", "", "()V", "filterData", "", "datas", "Ljava/util/ArrayList;", "Lcom/niming/weipa/model/VideoInfo2;", "videoInfo2", "intentShortVideo", "", "context", "Landroid/content/Context;", "data", "position", "isOnlyOne", "", "jumpToAd", "activity", "Landroid/app/Activity;", "url", "", "isSplashAd", "isBackToMain", "jumpToBro", "showTitle", "jumpToCoinsWithdrawH5", "balance", "jumpToCreationInvite", "jumpToDateCenterInvite", "jumpToDateCheat", "jumpToEarnVip", "jumpToGameWithdrawH5", "jumpToJSG", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.utils.b */
/* loaded from: classes2.dex */
public final class ActivityJumpUtil {

    /* renamed from: a */
    public static final ActivityJumpUtil f32629a = new ActivityJumpUtil();

    @JvmStatic
    @JvmOverloads
    /* renamed from: a */
    public static final void m6613a(@NotNull Activity activity, @NotNull String str) {
        m6610a(activity, str, false, false, 12, null);
    }

    @JvmStatic
    @JvmOverloads
    /* renamed from: a */
    public static final void m6612a(@NotNull Activity activity, @NotNull String str, boolean z) {
        m6610a(activity, str, z, false, 8, null);
    }

    private ActivityJumpUtil() {
    }

    @JvmStatic
    @JvmOverloads
    /* renamed from: a */
    public static /* synthetic */ void m6610a(Activity activity, String str, boolean z, boolean z2, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            z2 = false;
        }
        m6611a(activity, str, z, z2);
    }

    @JvmStatic
    @JvmOverloads
    /* renamed from: a */
    public static final void m6611a(@NotNull Activity activity, @NotNull String url, boolean z, boolean z2) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        Intrinsics.checkParameterIsNotNull(url, "url");
        if (StringsKt.startsWith$default(url, "video://", false, 2, (Object) null)) {
            String substring = url.substring(8);
            Intrinsics.checkExpressionValueIsNotNull(substring, "(this as java.lang.String).substring(startIndex)");
            HttpHelper2 a = HttpHelper2.m11293a();
            Integer valueOf = Integer.valueOf(substring);
            Intrinsics.checkExpressionValueIsNotNull(valueOf, "Integer.valueOf(substring)");
            a.m11195i(valueOf.intValue(), new C6541a(z2, activity, z));
        } else if (StringsKt.startsWith$default(url, "buycoins://", false, 2, (Object) null)) {
            if (z) {
                MainActivity3.f31138a.m8643b(activity, SplashAd.DIAMENT_RECHARGE_DETAIL);
                activity.finish();
                return;
            }
            DiamondDetailActivity.f32216b.m7016a(activity);
        } else if (!StringsKt.startsWith$default(url, "buyvip://", false, 2, (Object) null)) {
            try {
                if (StringsKt.startsWith$default(url, "url://", false, 2, (Object) null)) {
                    String substring2 = url.substring(6);
                    Intrinsics.checkExpressionValueIsNotNull(substring2, "(this as java.lang.String).substring(startIndex)");
                    activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(substring2)));
                } else if (StringsKt.startsWith$default(url, "urlself://", false, 2, (Object) null)) {
                    String substring3 = url.substring(10);
                    Intrinsics.checkExpressionValueIsNotNull(substring3, "(this as java.lang.String).substring(startIndex)");
                    WebViewActivity.m11405a(activity, substring3, false, false);
                } else if (StringsKt.startsWith$default(url, "tag://", false, 2, (Object) null)) {
                    DiscoverRecommendModel.DataBean dataBean = new DiscoverRecommendModel.DataBean();
                    String substring4 = url.substring(6);
                    Intrinsics.checkExpressionValueIsNotNull(substring4, "(this as java.lang.String).substring(startIndex)");
                    dataBean.setKey_id(Integer.parseInt(substring4));
                    DiscoveredDetailActivity2.f29447c.m10961a(activity, dataBean);
                } else if (StringsKt.startsWith$default(url, "type://", false, 2, (Object) null)) {
                    String substring5 = url.substring(7);
                    Intrinsics.checkExpressionValueIsNotNull(substring5, "(this as java.lang.String).substring(startIndex)");
                    ClassifyDetailActivity.f29434a.m10999a(activity, substring5);
                } else if (StringsKt.startsWith$default(url, "user://", false, 2, (Object) null)) {
                    String substring6 = url.substring(7);
                    Intrinsics.checkExpressionValueIsNotNull(substring6, "(this as java.lang.String).substring(startIndex)");
                    PersonalHomePageActivity.f31430a.m8152a(activity, substring6);
                }
            } catch (Exception unused) {
            }
        } else if (z) {
            MainActivity3.f31138a.m8644a(activity, "MEMBER_RECHARGE_DETAIL");
            activity.finish();
        } else {
            VipDetailActivity4.f32256b.m6939a(activity);
        }
    }

    /* compiled from: ActivityJumpUtil.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/utils/ActivityJumpUtil$jumpToAd$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.utils.b$a */
    /* loaded from: classes2.dex */
    public static final class C6541a extends AbsHttpCallback {

        /* renamed from: a */
        final /* synthetic */ boolean f32630a;

        /* renamed from: b */
        final /* synthetic */ Activity f32631b;

        /* renamed from: c */
        final /* synthetic */ boolean f32632c;

        C6541a(boolean z, Activity activity, boolean z2) {
            this.f32630a = z;
            this.f32631b = activity;
            this.f32632c = z2;
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                VideoDetails videoDetails = (VideoDetails) JSONUtil.m12169a(result.getData(), VideoDetails.class);
                VideoInfo2 videoInfo2 = new VideoInfo2();
                Intrinsics.checkExpressionValueIsNotNull(videoDetails, "videoDetails");
                videoInfo2.setMu(videoDetails.getMu());
                videoInfo2.setId(videoDetails.getId());
                videoInfo2.setTitle(videoDetails.getTitle());
                videoInfo2.setCover(videoDetails.getCover());
                videoInfo2.setStatus(videoDetails.getStatus());
                videoInfo2.setCoins(videoDetails.getCoins());
                if (TextUtils.isEmpty(videoDetails.getMu())) {
                    videoInfo2.setSmu(videoDetails.getSmu());
                } else {
                    videoInfo2.setSmu(videoDetails.getMu());
                }
                videoInfo2.setLike(videoDetails.getLike());
                videoInfo2.setComment(videoDetails.getComment());
                videoInfo2.setIs_free(videoDetails.getIs_free());
                videoInfo2.setFrom(videoDetails.getFrom());
                videoInfo2.setIs_long(videoDetails.getIs_long() ? 1 : 0);
                videoInfo2.setUser(videoDetails.getUser());
                videoInfo2.setDuration(videoDetails.getDuration() / 1000);
                videoInfo2.setHot(videoDetails.getHot());
                videoInfo2.setPlay(videoDetails.getPlay());
                if (videoInfo2.getIs_long() == 1) {
                    if (this.f32630a) {
                        VideoDetailActivity.f29995c.m10229a(this.f32631b, videoInfo2, this.f32630a);
                    } else {
                        VideoDetailActivity.f29995c.m10230a(this.f32631b, videoInfo2, 0);
                    }
                    if (this.f32632c) {
                        this.f32631b.finish();
                        return;
                    }
                    return;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(videoInfo2);
                HotVideoControlActivity.f30668b.m9165a(this.f32631b, new VideoLoadModel2(arrayList));
                if (this.f32632c) {
                    this.f32631b.finish();
                    return;
                }
                return;
            }
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
            if (this.f32632c) {
                MainActivity3.f31138a.m8645a(this.f32631b);
                this.f32631b.finish();
            }
        }
    }

    @JvmStatic
    /* renamed from: a */
    public static final void m6609a(@Nullable Context context) {
        AuthLoginDeviceModel.ConfigBean config;
        AuthLoginDeviceModel.ConfigBean.SysBean sys;
        int a = BarUtils.m29550a();
        LogUtils.m31413b("statusBarHeight= " + a);
        AuthLoginDeviceModel authLoginDeviceModel = (AuthLoginDeviceModel) ConfigUtil.m12047a().m12045a(AbstractC5211a.f29091i, (Class<Object>) AuthLoginDeviceModel.class);
        if (authLoginDeviceModel != null && (config = authLoginDeviceModel.getConfig()) != null && (sys = config.getSys()) != null) {
            String invite_h5 = sys.getInvite_h5();
            LogUtils.m31413b("invite_h5= " + invite_h5);
            WebViewActivity.m11403a(context, invite_h5 + "?height=" + SizeUtils.m30305b(a), false, false);
        }
    }

    /* renamed from: b */
    public final void m6603b(@NotNull Context context) {
        AuthLoginDeviceModel.ConfigBean config;
        AuthLoginDeviceModel.ConfigBean.RuleBean rule;
        Intrinsics.checkParameterIsNotNull(context, "context");
        int a = BarUtils.m29550a();
        LogUtils.m31413b("statusBarHeight= " + a);
        AuthLoginDeviceModel authLoginDeviceModel = (AuthLoginDeviceModel) ConfigUtil.m12047a().m12045a(AbstractC5211a.f29091i, (Class<Object>) AuthLoginDeviceModel.class);
        if (authLoginDeviceModel != null && (config = authLoginDeviceModel.getConfig()) != null && (rule = config.getRule()) != null) {
            try {
                context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(rule.getJsg_url())));
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: c */
    public final void m6602c(@Nullable Context context) {
        AuthLoginDeviceModel.ConfigBean config;
        AuthLoginDeviceModel.ConfigBean.RuleBean rule;
        int a = BarUtils.m29550a();
        LogUtils.m31413b("statusBarHeight= " + a);
        AuthLoginDeviceModel authLoginDeviceModel = (AuthLoginDeviceModel) ConfigUtil.m12047a().m12045a(AbstractC5211a.f29091i, (Class<Object>) AuthLoginDeviceModel.class);
        if (authLoginDeviceModel != null && (config = authLoginDeviceModel.getConfig()) != null && (rule = config.getRule()) != null) {
            WebViewActivity.m11403a(context, rule.getYuepa_h5(), false, false);
        }
    }

    /* renamed from: d */
    public final void m6601d(@Nullable Context context) {
        AuthLoginDeviceModel.ConfigBean config;
        AuthLoginDeviceModel.ConfigBean.RuleBean rule;
        int a = BarUtils.m29550a();
        LogUtils.m31413b("statusBarHeight= " + a);
        AuthLoginDeviceModel authLoginDeviceModel = (AuthLoginDeviceModel) ConfigUtil.m12047a().m12045a(AbstractC5211a.f29091i, (Class<Object>) AuthLoginDeviceModel.class);
        if (authLoginDeviceModel != null && (config = authLoginDeviceModel.getConfig()) != null && (rule = config.getRule()) != null) {
            WebViewActivity.m11403a(context, rule.getCheat_h5(), false, false);
        }
    }

    /* renamed from: a */
    public final void m6614a(@NotNull Activity activity, int i) {
        AuthLoginDeviceModel.ConfigBean config;
        AuthLoginDeviceModel.ConfigBean.RuleBean rule;
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        AuthLoginDeviceModel authLoginDeviceModel = (AuthLoginDeviceModel) ConfigUtil.m12047a().m12045a(AbstractC5211a.f29091i, (Class<Object>) AuthLoginDeviceModel.class);
        if (authLoginDeviceModel != null && (config = authLoginDeviceModel.getConfig()) != null && (rule = config.getRule()) != null) {
            WebViewActivity.m11405a(activity, rule.getCoins_withdraw_h5() + "?balance=" + i, false, false);
        }
    }

    /* renamed from: a */
    public final void m6608a(@Nullable Context context, @NotNull String balance) {
        AuthLoginDeviceModel.ConfigBean config;
        AuthLoginDeviceModel.ConfigBean.RuleBean rule;
        Intrinsics.checkParameterIsNotNull(balance, "balance");
        AuthLoginDeviceModel authLoginDeviceModel = (AuthLoginDeviceModel) ConfigUtil.m12047a().m12045a(AbstractC5211a.f29091i, (Class<Object>) AuthLoginDeviceModel.class);
        if (authLoginDeviceModel != null && (config = authLoginDeviceModel.getConfig()) != null && (rule = config.getRule()) != null) {
            WebViewActivity.m11403a(context, rule.getGame_withdraw_h5() + "?balance=" + balance, false, false);
        }
    }

    /* renamed from: e */
    public final void m6600e(@Nullable Context context) {
        AuthLoginDeviceModel.ConfigBean config;
        AuthLoginDeviceModel.ConfigBean.RuleBean rule;
        int a = BarUtils.m29550a();
        LogUtils.m31413b("statusBarHeight= " + a);
        AuthLoginDeviceModel authLoginDeviceModel = (AuthLoginDeviceModel) ConfigUtil.m12047a().m12045a(AbstractC5211a.f29091i, (Class<Object>) AuthLoginDeviceModel.class);
        if (authLoginDeviceModel != null && (config = authLoginDeviceModel.getConfig()) != null && (rule = config.getRule()) != null) {
            WebViewActivity.m11403a(context, rule.getCreate_h5(), false, false);
        }
    }

    @JvmStatic
    /* renamed from: a */
    public static final void m6607a(@Nullable Context context, @Nullable String str, boolean z) {
        try {
            WebViewActivity.m11403a(context, str, false, z);
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m6605a(ActivityJumpUtil bVar, Context context, ArrayList arrayList, int i, boolean z, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            z = false;
        }
        bVar.m6606a(context, arrayList, i, z);
    }

    /* renamed from: a */
    public final void m6606a(@NotNull Context context, @NotNull ArrayList<VideoInfo2> data, int i, boolean z) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(data, "data");
        VideoInfo2 videoInfo2 = data.get(i);
        Intrinsics.checkExpressionValueIsNotNull(videoInfo2, "data[position]");
        VideoInfo2 videoInfo22 = videoInfo2;
        VideoInfo2 videoInfo23 = data.get(i);
        Intrinsics.checkExpressionValueIsNotNull(videoInfo23, "data[position]");
        int a = m6604a(data, videoInfo23);
        StringBuilder sb = new StringBuilder();
        if (!z && videoInfo22.getCategory() != null) {
            List<VideoInfo2.CategoryBean> category = videoInfo22.getCategory();
            Intrinsics.checkExpressionValueIsNotNull(category, "videoInfo2.category");
            for (VideoInfo2.CategoryBean it : category) {
                List<VideoInfo2.CategoryBean> category2 = videoInfo22.getCategory();
                Intrinsics.checkExpressionValueIsNotNull(category2, "videoInfo2.category");
                Object last = CollectionsKt.last((List<? extends Object>) category2);
                Intrinsics.checkExpressionValueIsNotNull(last, "videoInfo2.category.last()");
                int type_id = ((VideoInfo2.CategoryBean) last).getType_id();
                Intrinsics.checkExpressionValueIsNotNull(it, "it");
                if (type_id == it.getType_id()) {
                    sb.append(it.getType_id());
                } else {
                    sb.append(it.getType_id());
                    sb.append(",");
                }
            }
        }
        HotVideoControlActivity.f30668b.m9165a(context, new VideoLoadModel2(data, a, sb.toString()));
    }

    /* renamed from: a */
    private final int m6604a(ArrayList<VideoInfo2> arrayList, VideoInfo2 videoInfo2) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            VideoInfo2 videoInfo22 = arrayList.get(size);
            Intrinsics.checkExpressionValueIsNotNull(videoInfo22, "datas[index]");
            if (!videoInfo22.isAd()) {
                VideoInfo2 videoInfo23 = arrayList.get(size);
                Intrinsics.checkExpressionValueIsNotNull(videoInfo23, "datas[index]");
                if (videoInfo23.getIs_long() != 1) {
                }
            }
            arrayList.remove(size);
        }
        int indexOf = arrayList.indexOf(videoInfo2);
        if (indexOf < 0) {
            return 0;
        }
        return indexOf;
    }
}
