package com.niming.weipa.utils;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import androidx.fragment.app.g;
import androidx.work.NetworkType;
import androidx.work.b;
import androidx.work.d;
import androidx.work.k;
import androidx.work.q;
import androidx.work.s;
import com.blankj.utilcode.util.LogUtils;
import com.bumptech.glide.load.k.j;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.niming.framework.basedb.h;
import com.niming.weipa.model.Ad2;
import com.niming.weipa.model.AuthLoginDeviceModel;
import com.niming.weipa.notice.AlterDialogFragment;
import com.niming.weipa.ui.vip.VipDetailActivity4;
import com.niming.weipa.work.UploadVideoWatchHistoryWork;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MyAppUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bJ\u0018\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\bJ\u0010\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\n\u001a\u00020\bJ\u0006\u0010\u000f\u001a\u00020\u0010J\n\u0010\u0011\u001a\u0004\u0018\u00010\bH\u0002J\b\u0010\u0012\u001a\u0004\u0018\u00010\bJ\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014J\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014J\u0006\u0010\u0019\u001a\u00020\u0017J\u0006\u0010\u001a\u001a\u00020\u0010J\u001e\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001eJ&\u0010\u001f\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u00172\u0006\u0010!\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020\u00172\u0006\u0010#\u001a\u00020\b¨\u0006$"}, d2 = {"Lcom/niming/weipa/utils/MyAppUtil;", "", "()V", "copyContent", "", "context", "Landroid/content/Context;", FirebaseAnalytics.b.N, "", "createGaoFangHeader", "url", "getApplicationMetaValue", "name", "getGlideUrl", "Lcom/bumptech/glide/load/model/GlideUrl;", "getIsOpenGame", "", "getReferer", "getShopTips", "getVideoInAd", "", "Lcom/niming/weipa/model/Ad2;", "getVideoInStep", "", "getVideoOutAd", "getVideoOutStep", "isShopUser", "showCheckVipAlterDialog", "activity", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "uploadWatchHistory", "video_id", "duration", "is_long", "type_ids", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class v {

    /* renamed from: a  reason: collision with root package name */
    public static final v f9338a = new v();

    /* compiled from: MyAppUtil.kt */
    /* loaded from: classes2.dex */
    public static final class a implements AlterDialogFragment.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f9339a;

        a(Context context) {
            this.f9339a = context;
        }

        @Override // com.niming.weipa.notice.AlterDialogFragment.b
        public void a() {
        }

        @Override // com.niming.weipa.notice.AlterDialogFragment.b
        public void b() {
            VipDetailActivity4.t0.a(this.f9339a);
        }
    }

    private v() {
    }

    private final String h() {
        AuthLoginDeviceModel.ConfigBean config;
        AuthLoginDeviceModel.ConfigBean.SysBean sys;
        AuthLoginDeviceModel authLoginDeviceModel = (AuthLoginDeviceModel) h.a().a(com.niming.weipa.b.a.i, (Class<Object>) AuthLoginDeviceModel.class);
        if (authLoginDeviceModel == null || (config = authLoginDeviceModel.getConfig()) == null || (sys = config.getSys()) == null) {
            return "http://www.qq.com";
        }
        LogUtils.b("getRequest_referer = " + sys.getRequest_referer());
        return TextUtils.isEmpty(sys.getRequest_referer()) ? "http://www.qq.com" : sys.getRequest_referer();
    }

    public final void a(@NotNull String content, @NotNull Context activity, @NotNull g fragmentManager) {
        Intrinsics.checkParameterIsNotNull(content, "content");
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        Intrinsics.checkParameterIsNotNull(fragmentManager, "fragmentManager");
        AlterDialogFragment.z0.a(content, "开通VIP", "取消").b(new a(activity)).show(fragmentManager, "AlterDialogFragment");
    }

    @Nullable
    public final String b(@NotNull Context context, @NotNull String name) {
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

    @Nullable
    public final List<Ad2> c() {
        List<Ad2> video_in;
        AuthLoginDeviceModel authLoginDeviceModel = (AuthLoginDeviceModel) h.a().a(com.niming.weipa.b.a.i, (Class<Object>) AuthLoginDeviceModel.class);
        if (authLoginDeviceModel == null || (video_in = authLoginDeviceModel.getVideo_in()) == null) {
            return null;
        }
        return video_in;
    }

    public final int d() {
        AuthLoginDeviceModel.ConfigBean config;
        AuthLoginDeviceModel.ConfigBean.RuleBean rule;
        AuthLoginDeviceModel authLoginDeviceModel = (AuthLoginDeviceModel) h.a().a(com.niming.weipa.b.a.i, (Class<Object>) AuthLoginDeviceModel.class);
        if (authLoginDeviceModel == null || (config = authLoginDeviceModel.getConfig()) == null || (rule = config.getRule()) == null) {
            return 0;
        }
        String adSkip = rule.getAd_skip();
        Intrinsics.checkExpressionValueIsNotNull(adSkip, "adSkip");
        return Integer.parseInt(adSkip);
    }

    @Nullable
    public final List<Ad2> e() {
        List<Ad2> video_out;
        AuthLoginDeviceModel authLoginDeviceModel = (AuthLoginDeviceModel) h.a().a(com.niming.weipa.b.a.i, (Class<Object>) AuthLoginDeviceModel.class);
        if (authLoginDeviceModel == null || (video_out = authLoginDeviceModel.getVideo_out()) == null) {
            return null;
        }
        return video_out;
    }

    public final int f() {
        AuthLoginDeviceModel.ConfigBean config;
        AuthLoginDeviceModel.ConfigBean.RuleBean rule;
        AuthLoginDeviceModel authLoginDeviceModel = (AuthLoginDeviceModel) h.a().a(com.niming.weipa.b.a.i, (Class<Object>) AuthLoginDeviceModel.class);
        if (authLoginDeviceModel == null || (config = authLoginDeviceModel.getConfig()) == null || (rule = config.getRule()) == null) {
            return 0;
        }
        String shortAdSkip = rule.getShort_ad_skip();
        Intrinsics.checkExpressionValueIsNotNull(shortAdSkip, "shortAdSkip");
        return Integer.parseInt(shortAdSkip);
    }

    public final boolean g() {
        return j.b().getIs_shop_auth() == 1;
    }

    @NotNull
    public final String a(@NotNull String url) {
        ArrayList arrayListOf;
        String joinToString$default;
        ArrayList arrayListOf2;
        String joinToString$default2;
        Intrinsics.checkParameterIsNotNull(url, "url");
        String key = TestUtil.getSecret();
        String valueOf = String.valueOf((System.currentTimeMillis() / 1000) + 30);
        String a2 = cc.shinichi.library.b.a.e.a.a(valueOf);
        Intrinsics.checkExpressionValueIsNotNull(a2, "MD5Util.md5Encode(timestamp)");
        if (a2 != null) {
            String substring = a2.substring(0, 8);
            Intrinsics.checkExpressionValueIsNotNull(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            Intrinsics.checkExpressionValueIsNotNull(key, "key");
            arrayListOf = CollectionsKt__CollectionsKt.arrayListOf("md5", key, valueOf, substring, url);
            joinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayListOf, "|", null, null, 0, null, null, 62, null);
            LogUtils.b("HEADER", joinToString$default);
            arrayListOf2 = CollectionsKt__CollectionsKt.arrayListOf("md5", valueOf, substring, cc.shinichi.library.b.a.e.a.a(joinToString$default));
            joinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(arrayListOf2, "|", null, null, 0, null, null, 62, null);
            return joinToString$default2;
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }

    @Nullable
    public final String b() {
        AuthLoginDeviceModel.ConfigBean config;
        AuthLoginDeviceModel authLoginDeviceModel = (AuthLoginDeviceModel) h.a().a(com.niming.weipa.b.a.i, (Class<Object>) AuthLoginDeviceModel.class);
        if (authLoginDeviceModel == null || (config = authLoginDeviceModel.getConfig()) == null) {
            return "温馨提示：\n1、请认准商家联系方式，服务过程中如遇到服务与描述不一致，额外收费等情况，请及时停止，以防被骗\n2、可与商家在抖阴内私信沟通，如遇到被骗或服务与描述不一致，沟通内容可作为凭证向官方投诉";
        }
        AuthLoginDeviceModel.ConfigBean.RuleBean rule = config.getRule();
        Intrinsics.checkExpressionValueIsNotNull(rule, "config.rule");
        String shop_tips = rule.getShop_tips();
        return TextUtils.isEmpty(shop_tips) ? "温馨提示：\n1、请认准商家联系方式，服务过程中如遇到服务与描述不一致，额外收费等情况，请及时停止，以防被骗\n2、可与商家在抖阴内私信沟通，如遇到被骗或服务与描述不一致，沟通内容可作为凭证向官方投诉" : shop_tips;
    }

    @Nullable
    public final com.bumptech.glide.load.k.g b(@NotNull String url) {
        Intrinsics.checkParameterIsNotNull(url, "url");
        LogUtils.b("getGlideUrl = " + url);
        if (TextUtils.isEmpty(url)) {
            url = "aa";
        }
        j.a aVar = new j.a();
        String h = h();
        if (h == null) {
            Intrinsics.throwNpe();
        }
        return new com.bumptech.glide.load.k.g(url, aVar.a("referer", h).a());
    }

    public final void a(@NotNull Context context, @NotNull String content) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(content, "content");
        Object systemService = context.getSystemService("clipboard");
        if (systemService != null) {
            ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText(null, content));
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.content.ClipboardManager");
    }

    public final boolean a() {
        AuthLoginDeviceModel.ConfigBean config;
        AuthLoginDeviceModel.ConfigBean.RuleBean rule;
        AuthLoginDeviceModel authLoginDeviceModel = (AuthLoginDeviceModel) h.a().a(com.niming.weipa.b.a.i, (Class<Object>) AuthLoginDeviceModel.class);
        return (authLoginDeviceModel == null || (config = authLoginDeviceModel.getConfig()) == null || (rule = config.getRule()) == null || rule.getIs_open_game() != 1) ? false : true;
    }

    public final void a(int i, int i2, int i3, @NotNull String type_ids) {
        Intrinsics.checkParameterIsNotNull(type_ids, "type_ids");
        d a2 = new d.a().a("video_id", i).a("duration", i2).a("is_long", i3).a("type_ids", type_ids).a();
        Intrinsics.checkExpressionValueIsNotNull(a2, "Data.Builder()\n         …\n                .build()");
        k a3 = new k.a(UploadVideoWatchHistoryWork.class).a(new b.a().a(NetworkType.CONNECTED).a()).a(a2).a();
        Intrinsics.checkExpressionValueIsNotNull(a3, "OneTimeWorkRequest.Build…\n                .build()");
        q.e().a((s) a3);
    }
}
