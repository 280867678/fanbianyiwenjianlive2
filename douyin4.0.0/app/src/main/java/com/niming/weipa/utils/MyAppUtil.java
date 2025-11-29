package com.niming.weipa.utils;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import androidx.fragment.app.FragmentManager;
import androidx.work.Constraints;
import androidx.work.Data;
import androidx.work.NetworkType;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;
import androidx.work.WorkRequest;
import cc.shinichi.library.p074b.p075a.p080e.MD5Util;
import com.blankj.utilcode.util.LogUtils;
import com.bumptech.glide.load.p144b.GlideUrl;
import com.bumptech.glide.load.p144b.LazyHeaders;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.weipa.model.Ad2;
import com.niming.weipa.model.AuthLoginDeviceModel;
import com.niming.weipa.notice.AlterDialogFragment;
import com.niming.weipa.p292a.AbstractC5211a;
import com.niming.weipa.p298ui.vip.VipDetailActivity4;
import com.niming.weipa.work.UploadVideoWatchHistoryWork;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MyAppUtil.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bJ\u0018\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\bJ\u0010\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\n\u001a\u00020\bJ\n\u0010\u000f\u001a\u0004\u0018\u00010\bH\u0002J\b\u0010\u0010\u001a\u0004\u0018\u00010\bJ\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012J\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012J\u0006\u0010\u0017\u001a\u00020\u0015J\u0006\u0010\u0018\u001a\u00020\u0019J\u001e\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001dJ&\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\b¨\u0006#"}, m3940d2 = {"Lcom/niming/weipa/utils/MyAppUtil;", "", "()V", "copyContent", "", "context", "Landroid/content/Context;", FirebaseAnalytics.C4375b.f24926N, "", "createGaoFangHeader", "url", "getApplicationMetaValue", "name", "getGlideUrl", "Lcom/bumptech/glide/load/model/GlideUrl;", "getReferer", "getShopTips", "getVideoInAd", "", "Lcom/niming/weipa/model/Ad2;", "getVideoInStep", "", "getVideoOutAd", "getVideoOutStep", "isShopUser", "", "showCheckVipAlterDialog", "activity", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "uploadWatchHistory", "video_id", "duration", "is_long", "type_ids", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.utils.v  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class MyAppUtil {

    /* renamed from: a */
    public static final MyAppUtil f32702a = new MyAppUtil();

    private MyAppUtil() {
    }

    /* renamed from: a */
    public final void m6434a(@NotNull String content, @NotNull Context activity, @NotNull FragmentManager fragmentManager) {
        Intrinsics.checkParameterIsNotNull(content, "content");
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        Intrinsics.checkParameterIsNotNull(fragmentManager, "fragmentManager");
        AlterDialogFragment.f29350e.m11122a(content, "开通VIP", "取消").m11137b(new C6562a(activity)).show(fragmentManager, "AlterDialogFragment");
    }

    /* compiled from: MyAppUtil.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, m3940d2 = {"com/niming/weipa/utils/MyAppUtil$showCheckVipAlterDialog$1", "Lcom/niming/weipa/notice/AlterDialogFragment$OnAlterClickListener;", "onCancelClick", "", "onMakeSureClick", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.utils.v$a */
    /* loaded from: classes2.dex */
    public static final class C6562a implements AlterDialogFragment.AbstractC5261b {

        /* renamed from: a */
        final /* synthetic */ Context f32703a;

        @Override // com.niming.weipa.notice.AlterDialogFragment.AbstractC5261b
        /* renamed from: b */
        public void mo6424b() {
        }

        C6562a(Context context) {
            this.f32703a = context;
        }

        @Override // com.niming.weipa.notice.AlterDialogFragment.AbstractC5261b
        /* renamed from: a */
        public void mo6425a() {
            VipDetailActivity4.f32256b.m6939a(this.f32703a);
        }
    }

    @Nullable
    /* renamed from: a */
    public final String m6436a(@NotNull Context context, @NotNull String name) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(name, "name");
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            Intrinsics.checkExpressionValueIsNotNull(applicationInfo, "context.getPackageManage…ageManager.GET_META_DATA)");
            String string = applicationInfo.metaData.getString(name);
            Intrinsics.checkExpressionValueIsNotNull(string, "appInfo.metaData.getString(name)");
            return string;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return "";
        }
    }

    @NotNull
    /* renamed from: a */
    public final String m6435a(@NotNull String url) {
        Intrinsics.checkParameterIsNotNull(url, "url");
        String key = TestUtil.getSecret();
        String valueOf = String.valueOf((System.currentTimeMillis() / 1000) + 30);
        String a = MD5Util.m34070a(valueOf);
        Intrinsics.checkExpressionValueIsNotNull(a, "MD5Util.md5Encode(timestamp)");
        if (a != null) {
            String substring = a.substring(0, 8);
            Intrinsics.checkExpressionValueIsNotNull(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            Intrinsics.checkExpressionValueIsNotNull(key, "key");
            String joinToString$default = CollectionsKt.joinToString$default(CollectionsKt.arrayListOf("md5", key, valueOf, substring, url), "|", null, null, 0, null, null, 62, null);
            LogUtils.m31413b("HEADER", joinToString$default);
            return CollectionsKt.joinToString$default(CollectionsKt.arrayListOf("md5", valueOf, substring, MD5Util.m34070a(joinToString$default)), "|", null, null, 0, null, null, 62, null);
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }

    /* renamed from: b */
    public final void m6432b(@NotNull Context context, @NotNull String content) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(content, "content");
        Object systemService = context.getSystemService("clipboard");
        if (systemService != null) {
            ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText(null, content));
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.content.ClipboardManager");
    }

    @Nullable
    /* renamed from: a */
    public final String m6438a() {
        AuthLoginDeviceModel.ConfigBean config;
        AuthLoginDeviceModel authLoginDeviceModel = (AuthLoginDeviceModel) ConfigUtil.m12047a().m12045a(AbstractC5211a.f29091i, (Class<Object>) AuthLoginDeviceModel.class);
        if (authLoginDeviceModel == null || (config = authLoginDeviceModel.getConfig()) == null) {
            return "温馨提示：\n1、请认准商家联系方式，服务过程中如遇到服务与描述不一致，额外收费等情况，请及时停止，以防被骗\n2、可与商家在抖阴内私信沟通，如遇到被骗或服务与描述不一致，沟通内容可作为凭证向官方投诉";
        }
        AuthLoginDeviceModel.ConfigBean.RuleBean rule = config.getRule();
        Intrinsics.checkExpressionValueIsNotNull(rule, "config.rule");
        String shop_tips = rule.getShop_tips();
        return TextUtils.isEmpty(shop_tips) ? "温馨提示：\n1、请认准商家联系方式，服务过程中如遇到服务与描述不一致，额外收费等情况，请及时停止，以防被骗\n2、可与商家在抖阴内私信沟通，如遇到被骗或服务与描述不一致，沟通内容可作为凭证向官方投诉" : shop_tips;
    }

    /* renamed from: g */
    private final String m6426g() {
        AuthLoginDeviceModel.ConfigBean config;
        AuthLoginDeviceModel.ConfigBean.SysBean sys;
        AuthLoginDeviceModel authLoginDeviceModel = (AuthLoginDeviceModel) ConfigUtil.m12047a().m12045a(AbstractC5211a.f29091i, (Class<Object>) AuthLoginDeviceModel.class);
        if (authLoginDeviceModel == null || (config = authLoginDeviceModel.getConfig()) == null || (sys = config.getSys()) == null) {
            return "http://www.qq.com";
        }
        LogUtils.m31413b("getRequest_referer = " + sys.getRequest_referer());
        return TextUtils.isEmpty(sys.getRequest_referer()) ? "http://www.qq.com" : sys.getRequest_referer();
    }

    /* renamed from: b */
    public final int m6433b() {
        AuthLoginDeviceModel.ConfigBean config;
        AuthLoginDeviceModel.ConfigBean.RuleBean rule;
        AuthLoginDeviceModel authLoginDeviceModel = (AuthLoginDeviceModel) ConfigUtil.m12047a().m12045a(AbstractC5211a.f29091i, (Class<Object>) AuthLoginDeviceModel.class);
        if (authLoginDeviceModel == null || (config = authLoginDeviceModel.getConfig()) == null || (rule = config.getRule()) == null) {
            return 0;
        }
        String shortAdSkip = rule.getShort_ad_skip();
        Intrinsics.checkExpressionValueIsNotNull(shortAdSkip, "shortAdSkip");
        return Integer.parseInt(shortAdSkip);
    }

    /* renamed from: c */
    public final int m6430c() {
        AuthLoginDeviceModel.ConfigBean config;
        AuthLoginDeviceModel.ConfigBean.RuleBean rule;
        AuthLoginDeviceModel authLoginDeviceModel = (AuthLoginDeviceModel) ConfigUtil.m12047a().m12045a(AbstractC5211a.f29091i, (Class<Object>) AuthLoginDeviceModel.class);
        if (authLoginDeviceModel == null || (config = authLoginDeviceModel.getConfig()) == null || (rule = config.getRule()) == null) {
            return 0;
        }
        String adSkip = rule.getAd_skip();
        Intrinsics.checkExpressionValueIsNotNull(adSkip, "adSkip");
        return Integer.parseInt(adSkip);
    }

    @Nullable
    /* renamed from: d */
    public final List<Ad2> m6429d() {
        List<Ad2> video_out;
        AuthLoginDeviceModel authLoginDeviceModel = (AuthLoginDeviceModel) ConfigUtil.m12047a().m12045a(AbstractC5211a.f29091i, (Class<Object>) AuthLoginDeviceModel.class);
        if (authLoginDeviceModel == null || (video_out = authLoginDeviceModel.getVideo_out()) == null) {
            return null;
        }
        return video_out;
    }

    @Nullable
    /* renamed from: e */
    public final List<Ad2> m6428e() {
        List<Ad2> video_in;
        AuthLoginDeviceModel authLoginDeviceModel = (AuthLoginDeviceModel) ConfigUtil.m12047a().m12045a(AbstractC5211a.f29091i, (Class<Object>) AuthLoginDeviceModel.class);
        if (authLoginDeviceModel == null || (video_in = authLoginDeviceModel.getVideo_in()) == null) {
            return null;
        }
        return video_in;
    }

    /* renamed from: f */
    public final boolean m6427f() {
        return CommonExt.m6550a().getIs_shop_auth() == 1;
    }

    @Nullable
    /* renamed from: b */
    public final GlideUrl m6431b(@NotNull String url) {
        Intrinsics.checkParameterIsNotNull(url, "url");
        LogUtils.m31413b("getGlideUrl = " + url);
        if (TextUtils.isEmpty(url)) {
            url = "aa";
        }
        LazyHeaders.C2092a aVar = new LazyHeaders.C2092a();
        String g = m6426g();
        if (g == null) {
            Intrinsics.throwNpe();
        }
        return new GlideUrl(url, aVar.m28338a("referer", g).m28341a());
    }

    /* renamed from: a */
    public final void m6437a(int i, int i2, int i3, @NotNull String type_ids) {
        Intrinsics.checkParameterIsNotNull(type_ids, "type_ids");
        Data a = new Data.C1300a().m34880a("video_id", i).m34880a("duration", i2).m34880a("is_long", i3).m34877a("type_ids", type_ids).m34885a();
        Intrinsics.checkExpressionValueIsNotNull(a, "Data.Builder()\n         …\n                .build()");
        OneTimeWorkRequest e = new OneTimeWorkRequest.C1412a(UploadVideoWatchHistoryWork.class).m34344a(new Constraints.C1298a().m34924a(NetworkType.CONNECTED).m34927a()).m34343a(a).m34334e();
        Intrinsics.checkExpressionValueIsNotNull(e, "OneTimeWorkRequest.Build…\n                .build()");
        WorkManager.m34391a().m34386a((WorkRequest) e);
    }
}
