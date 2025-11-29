package com.seven.movie.p060ad.link;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.alipay.sdk.sys.C1031a;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.ArmsUtils;
import com.jess.arms.utils.PermissionUtil;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.common.utils.ChatUitls;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.api.ClientIdentity;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.p069ad.bean.UserWelfareByAd;
import com.seven.movie.p060ad.mvp.model.api.Api;
import com.seven.movie.p060ad.mvp.p061ui.activity.WebViewActivity;
import com.yanzhenjie.permission.runtime.Permission;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;

/* renamed from: com.seven.movie.ad.link.AdLink */
/* loaded from: classes8.dex */
public class AdLink {
    public static final String GOTYPE_1 = "1";
    public static final String GOTYPE_2 = "2";
    public static final String GOTYPE_3 = "3";

    private static void gotoPage(int i, String str) {
    }

    public static boolean isHttpUrl(String str) {
        String upperCase = str.toUpperCase();
        return upperCase.startsWith("HTTP://") || upperCase.startsWith("HTTPS://");
    }

    public static String paramUrl(String str) {
        if (str.contains("t=0")) {
            String replace = str.replace("a=0", "a=" + ClientIdentity.getDefault().getChannel());
            return replace.replace("t=0", "t=" + SessionManager.getDefault().getSessionUser().getInvitationCode());
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        String str2 = "?";
        if (str.contains(str2)) {
            str2 = C1031a.f565b;
        }
        sb.append(str2);
        sb.append("a=");
        sb.append(ClientIdentity.getDefault().getChannel());
        sb.append("&t=");
        sb.append(SessionManager.getDefault().getSessionUser().getInvitationCode());
        return sb.toString();
    }

    public static void openWeb(String str, int i, int i2, int i3) {
        if (ChatUitls.isPtUrl(str)) {
            ChatUitls.setShowDialog(str);
        } else if (isHttpUrl(str)) {
            if (!str.equals("")) {
                boolean contains = str.toLowerCase().contains(".apk");
                boolean hasPermission = PermissionUtil.hasPermission(AppManager.getAppManager().getTopActivity(), Permission.READ_EXTERNAL_STORAGE);
                if (contains && hasPermission) {
                    try {
                        SystemDownload.getSystemDownload().download(str, "apk下载", "apk下载");
                        return;
                    } catch (Exception e) {
                        e.printStackTrace();
                        Uri parse = Uri.parse(str);
                        Intent intent = new Intent();
                        intent.setAction("android.intent.action.VIEW");
                        intent.setData(parse);
                        ArmsUtils.startActivity(intent);
                        return;
                    }
                }
            }
            if (i2 == 1) {
                Uri parse2 = Uri.parse(str);
                Intent intent2 = new Intent();
                intent2.setAction("android.intent.action.VIEW");
                intent2.setData(parse2);
                ArmsUtils.startActivity(intent2);
            } else if (!(AppManager.getAppManager().getTopActivity() instanceof WebViewActivity)) {
                Bundle bundle = new Bundle();
                bundle.putString(ApiConstant.WEB_URL, str);
                bundle.putBoolean(ApiConstant.WEB_HAS_RIGHT_ICON, true);
                StartActivityUtils.normalWebviewActivity(bundle);
            }
        } else if (i2 == 3) {
            gotoPage(i2, str);
        }
    }

    public static void userWelfareByAd(int i, int i2) {
        UserWelfareByAd userWelfareByAd = new UserWelfareByAd();
        userWelfareByAd.setAdvertiseId(i);
        userWelfareByAd.setAdType(i2);
        BaseReq<UserWelfareByAd> baseReq = new BaseReq<>();
        baseReq.setData(userWelfareByAd);
        ((Api) ArmsUtils.obtainAppComponentFromContext(AppManager.getAppManager().getApp()).repositoryManager().obtainRetrofitService(Api.class)).addUserWelfareByAd(baseReq).subscribeOn(Schedulers.m107io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new ResultHandleSubscriber<String>() { // from class: com.seven.movie.ad.link.AdLink.1
            public void onSuccessHandler(String str) {
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
            }
        });
    }
}
