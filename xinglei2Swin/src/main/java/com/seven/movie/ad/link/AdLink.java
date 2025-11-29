package com.seven.movie.ad.link;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.alipay.sdk.sys.a;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.ArmsUtils;
import com.jess.arms.utils.PermissionUtil;
import com.seven.movie.ad.mvp.model.api.Api;
import com.seven.movie.ad.mvp.ui.activity.WebViewActivity;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.common.utils.ChatUitls;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonservice.ad.bean.UserWelfareByAd;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.api.ClientIdentity;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.yanzhenjie.permission.Permission;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;

public class AdLink {
    public static final String GOTYPE_1 = "1";
    public static final String GOTYPE_2 = "2";
    public static final String GOTYPE_3 = "3";

    private static void gotoPage(int i, String str) {
    }

    public static boolean isHttpUrl(String str) {
        str = str.toUpperCase();
        if (!str.startsWith("HTTP://")) {
            if (str.startsWith("HTTPS://") == null) {
                return null;
            }
        }
        return true;
    }

    public static String paramUrl(String str) {
        CharSequence charSequence = "t=0";
        String str2 = "a=";
        if (str.contains(charSequence)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str2);
            stringBuilder.append(ClientIdentity.getDefault().getChannel());
            str = str.replace("a=0", stringBuilder.toString());
            stringBuilder = new StringBuilder();
            stringBuilder.append("t=");
            stringBuilder.append(SessionManager.getDefault().getSessionUser().getInvitationCode());
            return str.replace(charSequence, stringBuilder.toString());
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(str);
        String str3 = "?";
        if (str.contains(str3) != null) {
            str3 = a.b;
        }
        stringBuilder2.append(str3);
        stringBuilder2.append(str2);
        stringBuilder2.append(ClientIdentity.getDefault().getChannel());
        stringBuilder2.append("&t=");
        stringBuilder2.append(SessionManager.getDefault().getSessionUser().getInvitationCode());
        return stringBuilder2.toString();
    }

    public static void openWeb(String str, int i, int i2, int i3) {
        i = "apk下载";
        if (ChatUitls.isPtUrl(str) != 0) {
            ChatUitls.setShowDialog(str);
        } else if (isHttpUrl(str) != 0) {
            String str2 = "android.intent.action.VIEW";
            if (str.equals("") == 0) {
                i3 = str.toLowerCase().contains(".apk");
                boolean hasPermission = PermissionUtil.hasPermission(AppManager.getAppManager().getTopActivity(), Permission.READ_EXTERNAL_STORAGE);
                if (i3 != 0 && hasPermission) {
                    try {
                        SystemDownload.getSystemDownload().download(str, i, i);
                    } catch (int i4) {
                        i4.printStackTrace();
                        str = Uri.parse(str);
                        i4 = new Intent();
                        i4.setAction(str2);
                        i4.setData(str);
                        ArmsUtils.startActivity(i4);
                    }
                    return;
                }
            }
            if (i2 == 1) {
                str = Uri.parse(str);
                i4 = new Intent();
                i4.setAction(str2);
                i4.setData(str);
                ArmsUtils.startActivity(i4);
            } else if ((AppManager.getAppManager().getTopActivity() instanceof WebViewActivity) == 0) {
                i2 = new Bundle();
                i2.putString(ApiConstant.WEB_URL, str);
                i2.putBoolean(ApiConstant.WEB_HAS_RIGHT_ICON, true);
                StartActivityUtils.normalWebviewActivity(i2);
            }
        } else {
            if (i2 == 3) {
                gotoPage(i2, str);
            }
        }
    }

    public static void userWelfareByAd(int i, int i2) {
        UserWelfareByAd userWelfareByAd = new UserWelfareByAd();
        userWelfareByAd.setAdvertiseId(i);
        userWelfareByAd.setAdType(i2);
        i = new BaseReq();
        i.setData(userWelfareByAd);
        ((Api) ArmsUtils.obtainAppComponentFromContext(AppManager.getAppManager().getApp()).repositoryManager().obtainRetrofitService(Api.class)).addUserWelfareByAd(i).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new ResultHandleSubscriber<String>() {
            public void onSuccessHandler(String str) {
            }

            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
            }
        });
    }
}
