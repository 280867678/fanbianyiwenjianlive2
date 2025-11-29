package com.one.tomato.utils;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.text.TextUtils;
import com.one.tomato.dialog.CustomAlertDialog;
import com.one.tomato.entity.AppIdHistory;
import com.one.tomato.mvp.base.BaseApplication;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsJVM;

/* compiled from: AppIdHistoryManger.kt */
public final class AppIdHistoryManger {
    public static final AppIdHistoryManger INSTANCE = new AppIdHistoryManger();

    private AppIdHistoryManger() {
    }

    public final void deleteHistoryAppId(Activity activity) {
        Intrinsics.checkParameterIsNotNull(activity, "context");
        String string = PreferencesUtil.getInstance().getString("appid_manger");
        if (!TextUtils.isEmpty(string)) {
            ArrayList<AppIdHistory> arrayList = (ArrayList) BaseApplication.getGson().fromJson(string, new AppIdHistoryManger$deleteHistoryAppId$fromJson$1().getType());
            if (arrayList instanceof ArrayList) {
                String packageName = activity.getPackageName();
                for (AppIdHistory appIdHistory : arrayList) {
                    if (!Intrinsics.areEqual(appIdHistory.getAppid(), packageName)) {
                        AppIdHistoryManger appIdHistoryManger = INSTANCE;
                        String appid = appIdHistory.getAppid();
                        Intrinsics.checkExpressionValueIsNotNull(appid, "it.appid");
                        if (appIdHistoryManger.isAvilible(activity, appid)) {
                            AppIdHistoryManger appIdHistoryManger2 = INSTANCE;
                            String appid2 = appIdHistory.getAppid();
                            Intrinsics.checkExpressionValueIsNotNull(appid2, "it.appid");
                            appIdHistoryManger2.showDeleteDialog(activity, appid2);
                        }
                    }
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public final void deletePackage(Activity activity, String str) {
        Intent intent = new Intent();
        intent.setAction("android.intent.action.DELETE");
        intent.setData(Uri.parse("package:" + str));
        intent.addFlags(268435456);
        activity.startActivity(intent);
    }

    private final boolean isAvilible(Activity activity, String str) {
        BaseApplication baseApplication = BaseApplication.instance;
        Intrinsics.checkExpressionValueIsNotNull(baseApplication, "BaseApplication.instance");
        List<PackageInfo> installedPackages = baseApplication.getPackageManager().getInstalledPackages(0);
        Intrinsics.checkExpressionValueIsNotNull(installedPackages, "pinfo");
        int size = installedPackages.size();
        for (int i = 0; i < size; i++) {
            PackageInfo packageInfo = installedPackages.get(i);
            if ((packageInfo.applicationInfo.flags & 1) == 0) {
                String str2 = packageInfo.packageName;
                LogUtil.m2057d("pm", str2);
                if (StringsJVM.equals(str2, str, true)) {
                    return true;
                }
            }
        }
        return false;
    }

    private final void showDeleteDialog(Activity activity, String str) {
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = (T) new CustomAlertDialog(activity);
        ref$ObjectRef.element.setTitle("提示");
        ref$ObjectRef.element.setMessage("检查到旧包存在，请删除老包避免影响新包使用！");
        ref$ObjectRef.element.setConfirmButton("删除", new AppIdHistoryManger$showDeleteDialog$1(activity, str, ref$ObjectRef));
        ref$ObjectRef.element.setCancelButton("取消", new AppIdHistoryManger$showDeleteDialog$2(ref$ObjectRef));
        ref$ObjectRef.element.show();
    }
}
