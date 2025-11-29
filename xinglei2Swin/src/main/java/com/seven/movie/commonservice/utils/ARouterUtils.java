package com.seven.movie.commonservice.utils;

import android.content.Context;
import android.os.Bundle;
import com.alibaba.android.arouter.core.LogisticsCenter;
import com.alibaba.android.arouter.launcher.ARouter;
import com.common.use.util.ToastUtils;
import com.jess.arms.utils.PermissionUtil;
import com.jess.arms.utils.PermissionUtil.RequestPermission;
import java.util.List;

public class ARouterUtils {
    private ARouterUtils() {
        throw new IllegalStateException("you can't instantiate me!");
    }

    public static <T> T convertServiceForUri(String str) {
        return ARouter.getInstance().build(str).navigation();
    }

    public static Class convertClazzForUri(String str) {
        str = ARouter.getInstance().build(str);
        try {
            LogisticsCenter.completion(str);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return str.getDestination();
    }

    public static String convertClazzStrForUri(String str) {
        str = convertClazzForUri(str);
        if (str == null) {
            return "";
        }
        return str.getName();
    }

    public static void navigation(String str) {
        ARouter.getInstance().build(str).navigation();
    }

    public static void navigation(String str, Bundle bundle) {
        ARouter.getInstance().build(str).with(bundle).navigation();
    }

    public static void navigation(Context context, String str) {
        ARouter.getInstance().build(str).navigation(context);
    }

    public static void navigation(Context context, String str, Bundle bundle) {
        ARouter.getInstance().build(str).with(bundle).navigation(context);
    }

    public static void navigation(final Context context, final String str, final Bundle bundle, String... strArr) {
        PermissionUtil.requestPermission(context, new RequestPermission() {
            public void onRequestPermissionSuccess() {
                ARouter.getInstance().build(str).with(bundle).navigation(context);
            }

            public void onRequestPermissionFailure(List<String> list) {
                ToastUtils.showShort("请开启对应权限");
            }
        }, strArr);
    }
}
