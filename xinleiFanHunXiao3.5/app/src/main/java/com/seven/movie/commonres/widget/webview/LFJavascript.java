package com.seven.movie.commonres.widget.webview;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.launcher.ARouter;
import com.google.gson.Gson;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonres.utils.WebViewUtils;
import com.seven.movie.commonsdk.RunEnv;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.utils.MoneyUtils;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import timber.log.Timber;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0007J\b\u0010\u0003\u001a\u00020\u0004H\u0002J\u0006\u0010\u0006\u001a\u00020\u0004J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0002J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0002J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u0018\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0002J\u0010\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u0004H\u0002J\u0006\u0010\u0016\u001a\u00020\u0011J\u000e\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u0004J\b\u0010\u000b\u001a\u00020\u0004H\u0002J\b\u0010\f\u001a\u00020\u0004H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0019"}, m104d2 = {"Lcom/seven/movie/commonres/widget/webview/LFJavascript;", "", "()V", "checkLogin", "", "finish", "getUserInfo", "isLogin", "openExternalUrl", "openUrl", "startChat", "startVipRecharge", "startWalletRecharge", "callNative", "name", "parame", "refreshWebview", "", "webView", "Landroid/webkit/WebView;", "setMethod", "startLF", "startLfList", "startLfMessage", "Companion", "CommonRes_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class LFJavascript {
    public static final Companion Companion = new Companion(null);
    @NotNull
    private static final String LF_TOKEN = "lf_token";
    @NotNull
    private static final String HGDD = "hgdd_";
    private final String checkLogin = "checkLogin";
    private final String isLogin = "isLogin";
    private final String getUserInfo = "getUserInfo";
    private final String openExternalUrl = "openExternalUrl";
    private final String openUrl = "openUrl";
    private final String startVipRecharge = "startVipRecharge";
    private final String finish = "finish";
    private final String startWalletRecharge = "startWalletRecharge";
    private final String startChat = "startChat";

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006¨\u0006\t"}, m104d2 = {"Lcom/seven/movie/commonres/widget/webview/LFJavascript$Companion;", "", "()V", "HGDD", "", "getHGDD", "()Ljava/lang/String;", "LF_TOKEN", "getLF_TOKEN", "CommonRes_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes10.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String getLF_TOKEN() {
            return LFJavascript.LF_TOKEN;
        }

        @NotNull
        public final String getHGDD() {
            return LFJavascript.HGDD;
        }
    }

    @JavascriptInterface
    @NotNull
    public final String callNative(@NotNull String name, @NotNull String parame) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(parame, "parame");
        return setMethod(name, parame);
    }

    public final void refreshWebview(@NotNull WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        webView.loadUrl("javascript:mtJsBridgeRefresh()");
    }

    private final String setMethod(String str, String str2) {
        if (Intrinsics.areEqual(str, this.checkLogin)) {
            return checkLogin();
        }
        if (Intrinsics.areEqual(str, this.isLogin)) {
            SessionManager sessionManager = SessionManager.getDefault();
            Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
            return sessionManager.isLogin() ? "1" : "0";
        } else if (Intrinsics.areEqual(str, this.getUserInfo)) {
            return getUserInfo();
        } else {
            if (Intrinsics.areEqual(str, this.openExternalUrl)) {
                return openExternalUrl(str2);
            }
            if (Intrinsics.areEqual(str, this.openUrl)) {
                return openUrl(str2);
            }
            if (Intrinsics.areEqual(str, this.startVipRecharge)) {
                return startVipRecharge();
            }
            if (Intrinsics.areEqual(str, this.startWalletRecharge)) {
                return startWalletRecharge();
            }
            if (Intrinsics.areEqual(str, this.finish)) {
                AppManager appManager = AppManager.getAppManager();
                Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
                Activity topActivity = appManager.getTopActivity();
                if (topActivity != null) {
                    topActivity.finish();
                }
                return "";
            }
            if (Intrinsics.areEqual(str, this.startChat)) {
                startLF(str2);
            }
            return "";
        }
    }

    @NotNull
    public final String getUserInfo() {
        String str;
        String str2;
        String str3;
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        SessionUser sessionUser = sessionManager.getSessionUser();
        HashMap hashMap = new HashMap();
        SessionManager sessionManager2 = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager2, "MMKVSessionManager.getDefault()");
        hashMap.put("isPaidVip", String.valueOf(sessionManager2.isYearCardVipUser()));
        SessionManager sessionManager3 = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager3, "MMKVSessionManager.getDefault()");
        hashMap.put("userCls", sessionManager3.isLogin() ? "2" : "1");
        hashMap.put("avatar", "");
        hashMap.put("userId", String.valueOf(sessionUser != null ? Integer.valueOf(sessionUser.getUserId()) : null));
        if (sessionUser == null || (str = sessionUser.getNickName()) == null) {
            str = "";
        }
        hashMap.put("nickname", str);
        if (sessionUser == null || (str2 = sessionUser.getInvitationCode()) == null) {
            str2 = "";
        }
        hashMap.put("inviteCode", str2);
        if (sessionUser == null || (str3 = sessionUser.getGender()) == null) {
            str3 = "1";
        }
        hashMap.put("gender", str3);
        hashMap.put("appKey", RunEnv.RUN_ENV_HLW);
        hashMap.put("apptext", "开通【超级VIP】无限查看");
        String commonCache = SessionManager.getDefault().getCommonCache(LF_TOKEN);
        if (commonCache == null) {
            commonCache = "";
        }
        hashMap.put("token", commonCache);
        Timber.tag("kkk").mo21e(new Gson().toJson(hashMap), new Object[0]);
        String json = new Gson().toJson(hashMap);
        Intrinsics.checkNotNullExpressionValue(json, "Gson().toJson(map)");
        return json;
    }

    private final String checkLogin() {
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        if (sessionManager.isLogin()) {
            return "1";
        }
        Bundle bundle = new Bundle();
        bundle.putInt("type", 1);
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        Utils.navigation(appManager.getTopActivity(), RouterHub.USER_NEW_LOGIN_ACTIVITY, bundle);
        return "0";
    }

    private final String openExternalUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return "0";
        }
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        WebViewUtils.startNoParamsWebViewActivity(appManager.getTopActivity(), str, "地址不存在");
        return "1";
    }

    private final String openUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return "0";
        }
        Bundle bundle = new Bundle();
        bundle.putString(ApiConstant.WEB_URL, str);
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        Utils.navigation(appManager.getTopActivity(), RouterHub.SHARE_NORMAL_ACTIVITY_WEB, bundle);
        return "1";
    }

    private final String startVipRecharge() {
        Bundle bundle = new Bundle();
        bundle.putInt("type", 1);
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        Utils.navigation(appManager.getTopActivity(), RouterHub.PAY_VIP, bundle);
        return "1";
    }

    private final String startWalletRecharge() {
        Bundle bundle = new Bundle();
        bundle.putInt("type", 4);
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        Utils.navigation(appManager.getTopActivity(), RouterHub.PAY_VIP, bundle);
        return "1";
    }

    private final void startLF(String str) {
        boolean contains$default;
        contains$default = StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) HGDD, false, 2, (Object) null);
        String replace$default = contains$default ? StringsKt__StringsJVMKt.replace$default(str, HGDD, "", false, 4, (Object) null) : "";
        if (Intrinsics.areEqual(replace$default, "@")) {
            startLfList();
        } else {
            startLfMessage(replace$default);
        }
    }

    public final void startLfList() {
        Bundle bundle = new Bundle();
        bundle.putBoolean(ApiConstant.IS_LOUFENG, true);
        Postcard with = ARouter.getInstance().build(RouterHub.ChatComponent.CHAT_LIST_ACTIVITY).with(bundle);
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        with.navigation(appManager.getTopActivity());
    }

    public final void startLfMessage(@NotNull String parame) {
        Intrinsics.checkNotNullParameter(parame, "parame");
        Bundle bundle = new Bundle();
        bundle.putInt(RouterHub.ChatComponent.ARGS_CHAT_SESSION_FROM_UID, MoneyUtils.getRealMoney(parame));
        bundle.putBoolean(ApiConstant.IS_LOUFENG, true);
        Postcard with = ARouter.getInstance().build(RouterHub.ChatComponent.CHAT_SESSION_ACTIVITY).with(bundle);
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        with.navigation(appManager.getTopActivity());
    }
}
