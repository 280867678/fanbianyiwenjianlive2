package com.fanchen.imovie.util;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.fanchen.imovie.base.BaseActivity;
import com.lody.virtual.remote.InstalledAppInfo;

@SuppressLint({"ShowToast"})
/* loaded from: classes.dex */
public class SystemUtil {
    /* renamed from: a */
    public static void m31505a(BaseActivity baseActivity, String str) {
        m31504a(baseActivity, str, null, null, null);
    }

    /* renamed from: a */
    public static void m31506a(Context context, String str) {
        try {
            Intent intent = new Intent();
            intent.setFlags(InstalledAppInfo.FLAG_XPOSED_MODULE);
            intent.setAction("android.intent.action.VIEW");
            intent.setData(Uri.parse(str));
            context.startActivity(intent);
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public static void m31504a(BaseActivity baseActivity, String str, String str2, String str3, Intent intent) {
        if (baseActivity != null && !baseActivity.isFinishing()) {
            try {
                Intent intent2 = new Intent();
                intent2.setFlags(InstalledAppInfo.FLAG_XPOSED_MODULE);
                intent2.setAction("android.intent.action.VIEW");
                if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                    intent2.setClassName(str2, str3);
                }
                if (!TextUtils.isEmpty(str)) {
                    intent2.setData(Uri.parse(str));
                }
                baseActivity.startActivityForResult(intent2, 0);
            } catch (Throwable th) {
                th.printStackTrace();
                if (intent != null) {
                    try {
                        baseActivity.showToast("应用未找到，请先下载");
                        baseActivity.startActivityForResult(intent, 0);
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                        baseActivity.showToast("未找到对应第三方应用");
                    }
                } else if (intent == null) {
                    baseActivity.showToast("未找到对应第三方应用");
                }
            }
        }
    }
}
