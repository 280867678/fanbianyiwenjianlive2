package com.seven.movie.commonres.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.net.Uri;
import com.common.use.util.ToastUtils;
import com.tencent.smtt.sdk.TbsConfig;

public class PayIsInstallUtils {
    public static boolean checkAliPayInstalled(Context context) {
        return new Intent("android.intent.action.VIEW", Uri.parse("alipays://platformapi/startApp")).resolveActivity(context.getPackageManager()) != null ? true : null;
    }

    public static boolean isWeixinAvilible(Context context) {
        context = context.getPackageManager().getInstalledPackages(0);
        if (context != null) {
            for (int i = 0; i < context.size(); i++) {
                if (((PackageInfo) context.get(i)).packageName.equals(TbsConfig.APP_WX)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void weixinPay(Activity activity, String str) {
        Intent intent = new Intent();
        intent.setAction("android.intent.action.VIEW");
        intent.setData(Uri.parse(str));
        activity.startActivity(intent);
    }

    public static void aliPay(Activity activity, String str) {
        try {
            str = Intent.parseUri(str, 1);
            str.addCategory("android.intent.category.BROWSABLE");
            str.setComponent(null);
            activity.startActivity(str);
        } catch (Activity activity2) {
            activity2.printStackTrace();
            ToastUtils.showShort("支付失败");
        }
    }

    public static boolean isQQClientAvailable(Context context) {
        context = context.getPackageManager().getInstalledPackages(0);
        if (context != null) {
            int i = 0;
            while (i < context.size()) {
                String str = ((PackageInfo) context.get(i)).packageName;
                if (!str.equalsIgnoreCase("com.tencent.qqlite")) {
                    if (!str.equalsIgnoreCase(TbsConfig.APP_QQ)) {
                        i++;
                    }
                }
                return true;
            }
        }
        return false;
    }
}
