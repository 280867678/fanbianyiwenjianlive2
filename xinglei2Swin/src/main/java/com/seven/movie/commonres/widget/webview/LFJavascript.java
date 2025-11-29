package com.seven.movie.commonres.widget.webview;

import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.launcher.ARouter;
import com.google.gson.Gson;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonres.utils.WebViewUtils;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.core.RouterHub.ChatComponent;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.entity.ISessionUser;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.utils.MoneyUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import timber.log.Timber;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0007J\b\u0010\u0003\u001a\u00020\u0004H\u0002J\u0006\u0010\u0006\u001a\u00020\u0004J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0002J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0002J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u0018\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0002J\u0010\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u0004H\u0002J\u0006\u0010\u0016\u001a\u00020\u0011J\u000e\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u0004J\b\u0010\u000b\u001a\u00020\u0004H\u0002J\b\u0010\f\u001a\u00020\u0004H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XD¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XD¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XD¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XD¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XD¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004XD¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004XD¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004XD¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004XD¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/seven/movie/commonres/widget/webview/LFJavascript;", "", "()V", "checkLogin", "", "finish", "getUserInfo", "isLogin", "openExternalUrl", "openUrl", "startChat", "startVipRecharge", "startWalletRecharge", "callNative", "name", "parame", "refreshWebview", "", "webView", "Landroid/webkit/WebView;", "setMethod", "startLF", "startLfList", "startLfMessage", "Companion", "CommonRes_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class LFJavascript {
    public static final Companion Companion = new Companion();
    @NotNull
    private static final String HGDD = "hgdd_";
    @NotNull
    private static final String LF_TOKEN = "lf_token";
    private final String checkLogin = "checkLogin";
    private final String finish = "finish";
    private final String getUserInfo = "getUserInfo";
    private final String isLogin = "isLogin";
    private final String openExternalUrl = "openExternalUrl";
    private final String openUrl = "openUrl";
    private final String startChat = "startChat";
    private final String startVipRecharge = "startVipRecharge";
    private final String startWalletRecharge = "startWalletRecharge";

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004XD¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u0004XD¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/seven/movie/commonres/widget/webview/LFJavascript$Companion;", "", "()V", "HGDD", "", "getHGDD", "()Ljava/lang/String;", "LF_TOKEN", "getLF_TOKEN", "CommonRes_hlwRelease"}, k = 1, mv = {1, 4, 0})
    public static final class Companion {
        private Companion() {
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
    public final String callNative(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(str2, "parame");
        return setMethod(str, str2);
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
            str = SessionManager.getDefault();
            Intrinsics.checkNotNullExpressionValue(str, "MMKVSessionManager.getDefault()");
            return str.isLogin() != null ? "1" : "0";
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
            String str3 = "";
            if (Intrinsics.areEqual(str, this.finish)) {
                str = AppManager.getAppManager();
                Intrinsics.checkNotNullExpressionValue(str, "AppManager.getAppManager()");
                str = str.getTopActivity();
                if (str != null) {
                    str.finish();
                }
                return str3;
            }
            if (Intrinsics.areEqual(str, this.startChat) != null) {
                startLF(str2);
            }
            return str3;
        }
    }

    @NotNull
    public final String getUserInfo() {
        Object nickName;
        Object gender;
        String toJson;
        ISessionUser iSessionUser = SessionManager.getDefault();
        String str = "MMKVSessionManager.getDefault()";
        Intrinsics.checkNotNullExpressionValue(iSessionUser, str);
        SessionUser sessionUser = iSessionUser.getSessionUser();
        Map hashMap = new HashMap();
        ISessionUser iSessionUser2 = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(iSessionUser2, str);
        hashMap.put("isPaidVip", String.valueOf(iSessionUser2.isYearCardVipUser()));
        iSessionUser2 = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(iSessionUser2, str);
        boolean isLogin = iSessionUser2.isLogin();
        String str2 = "1";
        hashMap.put("userCls", isLogin ? "2" : str2);
        str = "";
        hashMap.put("avatar", str);
        hashMap.put("userId", String.valueOf(sessionUser != null ? Integer.valueOf(sessionUser.getUserId()) : null));
        if (sessionUser != null) {
            nickName = sessionUser.getNickName();
            if (nickName != null) {
                hashMap.put("nickname", nickName);
                if (sessionUser != null) {
                    nickName = sessionUser.getInvitationCode();
                    if (nickName != null) {
                        hashMap.put("inviteCode", nickName);
                        if (sessionUser != null) {
                            gender = sessionUser.getGender();
                            if (gender != null) {
                                hashMap.put("gender", gender);
                                hashMap.put("appKey", "hlw");
                                hashMap.put("apptext", "开通【超级VIP】无限查看");
                                gender = SessionManager.getDefault().getCommonCache(LF_TOKEN);
                                if (gender == null) {
                                    gender = str;
                                }
                                hashMap.put("token", gender);
                                Timber.tag("kkk").e(new Gson().toJson(hashMap), new Object[0]);
                                toJson = new Gson().toJson(hashMap);
                                Intrinsics.checkNotNullExpressionValue(toJson, "Gson().toJson(map)");
                                return toJson;
                            }
                        }
                        gender = str2;
                        hashMap.put("gender", gender);
                        hashMap.put("appKey", "hlw");
                        hashMap.put("apptext", "开通【超级VIP】无限查看");
                        gender = SessionManager.getDefault().getCommonCache(LF_TOKEN);
                        if (gender == null) {
                            gender = str;
                        }
                        hashMap.put("token", gender);
                        Timber.tag("kkk").e(new Gson().toJson(hashMap), new Object[0]);
                        toJson = new Gson().toJson(hashMap);
                        Intrinsics.checkNotNullExpressionValue(toJson, "Gson().toJson(map)");
                        return toJson;
                    }
                }
                nickName = str;
                hashMap.put("inviteCode", nickName);
                if (sessionUser != null) {
                    gender = sessionUser.getGender();
                    if (gender != null) {
                        hashMap.put("gender", gender);
                        hashMap.put("appKey", "hlw");
                        hashMap.put("apptext", "开通【超级VIP】无限查看");
                        gender = SessionManager.getDefault().getCommonCache(LF_TOKEN);
                        if (gender == null) {
                            gender = str;
                        }
                        hashMap.put("token", gender);
                        Timber.tag("kkk").e(new Gson().toJson(hashMap), new Object[0]);
                        toJson = new Gson().toJson(hashMap);
                        Intrinsics.checkNotNullExpressionValue(toJson, "Gson().toJson(map)");
                        return toJson;
                    }
                }
                gender = str2;
                hashMap.put("gender", gender);
                hashMap.put("appKey", "hlw");
                hashMap.put("apptext", "开通【超级VIP】无限查看");
                gender = SessionManager.getDefault().getCommonCache(LF_TOKEN);
                if (gender == null) {
                    gender = str;
                }
                hashMap.put("token", gender);
                Timber.tag("kkk").e(new Gson().toJson(hashMap), new Object[0]);
                toJson = new Gson().toJson(hashMap);
                Intrinsics.checkNotNullExpressionValue(toJson, "Gson().toJson(map)");
                return toJson;
            }
        }
        nickName = str;
        hashMap.put("nickname", nickName);
        if (sessionUser != null) {
            nickName = sessionUser.getInvitationCode();
            if (nickName != null) {
                hashMap.put("inviteCode", nickName);
                if (sessionUser != null) {
                    gender = sessionUser.getGender();
                    if (gender != null) {
                        hashMap.put("gender", gender);
                        hashMap.put("appKey", "hlw");
                        hashMap.put("apptext", "开通【超级VIP】无限查看");
                        gender = SessionManager.getDefault().getCommonCache(LF_TOKEN);
                        if (gender == null) {
                            gender = str;
                        }
                        hashMap.put("token", gender);
                        Timber.tag("kkk").e(new Gson().toJson(hashMap), new Object[0]);
                        toJson = new Gson().toJson(hashMap);
                        Intrinsics.checkNotNullExpressionValue(toJson, "Gson().toJson(map)");
                        return toJson;
                    }
                }
                gender = str2;
                hashMap.put("gender", gender);
                hashMap.put("appKey", "hlw");
                hashMap.put("apptext", "开通【超级VIP】无限查看");
                gender = SessionManager.getDefault().getCommonCache(LF_TOKEN);
                if (gender == null) {
                    gender = str;
                }
                hashMap.put("token", gender);
                Timber.tag("kkk").e(new Gson().toJson(hashMap), new Object[0]);
                toJson = new Gson().toJson(hashMap);
                Intrinsics.checkNotNullExpressionValue(toJson, "Gson().toJson(map)");
                return toJson;
            }
        }
        nickName = str;
        hashMap.put("inviteCode", nickName);
        if (sessionUser != null) {
            gender = sessionUser.getGender();
            if (gender != null) {
                hashMap.put("gender", gender);
                hashMap.put("appKey", "hlw");
                hashMap.put("apptext", "开通【超级VIP】无限查看");
                gender = SessionManager.getDefault().getCommonCache(LF_TOKEN);
                if (gender == null) {
                    gender = str;
                }
                hashMap.put("token", gender);
                Timber.tag("kkk").e(new Gson().toJson(hashMap), new Object[0]);
                toJson = new Gson().toJson(hashMap);
                Intrinsics.checkNotNullExpressionValue(toJson, "Gson().toJson(map)");
                return toJson;
            }
        }
        gender = str2;
        hashMap.put("gender", gender);
        hashMap.put("appKey", "hlw");
        hashMap.put("apptext", "开通【超级VIP】无限查看");
        gender = SessionManager.getDefault().getCommonCache(LF_TOKEN);
        if (gender == null) {
            gender = str;
        }
        hashMap.put("token", gender);
        Timber.tag("kkk").e(new Gson().toJson(hashMap), new Object[0]);
        toJson = new Gson().toJson(hashMap);
        Intrinsics.checkNotNullExpressionValue(toJson, "Gson().toJson(map)");
        return toJson;
    }

    private final String checkLogin() {
        ISessionUser iSessionUser = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(iSessionUser, "MMKVSessionManager.getDefault()");
        if (iSessionUser.isLogin()) {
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
        str = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(str, "AppManager.getAppManager()");
        Utils.navigation(str.getTopActivity(), RouterHub.SHARE_NORMAL_ACTIVITY_WEB, bundle);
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
        if (StringsKt.contains$default(str, HGDD, false, 2, null)) {
            str = StringsKt.replace$default(str, HGDD, "", false, 4, null);
        } else {
            str = "";
        }
        if (Intrinsics.areEqual(str, "@")) {
            startLfList();
        } else {
            startLfMessage(str);
        }
    }

    public final void startLfList() {
        Bundle bundle = new Bundle();
        bundle.putBoolean(ApiConstant.IS_LOUFENG, true);
        Postcard with = ARouter.getInstance().build(ChatComponent.CHAT_LIST_ACTIVITY).with(bundle);
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        with.navigation(appManager.getTopActivity());
    }

    public final void startLfMessage(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "parame");
        Bundle bundle = new Bundle();
        bundle.putInt(ChatComponent.ARGS_CHAT_SESSION_FROM_UID, MoneyUtils.getRealMoney(str));
        bundle.putBoolean(ApiConstant.IS_LOUFENG, true);
        str = ARouter.getInstance().build(ChatComponent.CHAT_SESSION_ACTIVITY).with(bundle);
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        str.navigation(appManager.getTopActivity());
    }
}
