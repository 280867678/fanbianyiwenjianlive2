package com.wasai.apk.p436j;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.text.TextUtils;
import com.huawei.hms.framework.common.ContainerUtils;
import com.wasai.apk.R;
import com.wasai.apk.activity.CommonWebViewActivity;
import com.wasai.apk.p429d.SharedPreferenceHelper;
import java.io.PrintStream;
import java.util.List;

/* renamed from: com.wasai.apk.j.d */
/* loaded from: classes2.dex */
public class CodeUtil {
    /* renamed from: a */
    public static void m3881a(Activity activity) {
        String h = SharedPreferenceHelper.m4325h(activity.getApplicationContext());
        if (!TextUtils.isEmpty(h)) {
            if (h.startsWith("http")) {
                CommonWebViewActivity.start(activity, "客服", h);
            } else if (m3876d(activity)) {
                String h2 = SharedPreferenceHelper.m4325h(activity.getApplicationContext());
                if (TextUtils.isEmpty(h2)) {
                    ToastUtil.m3822a(activity.getApplicationContext(), (int) R.string.qq_not_exist);
                    return;
                }
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("mqqwpa://im/chat?chat_type=wpa&uin=" + h2));
                if (m3879a(activity, intent)) {
                    activity.startActivity(intent);
                } else {
                    ToastUtil.m3822a(activity, (int) R.string.system_error);
                }
            } else {
                ToastUtil.m3822a(activity, (int) R.string.not_install_qq);
            }
        }
    }

    /* renamed from: d */
    private static boolean m3876d(Context context) {
        List<PackageInfo> installedPackages = context.getPackageManager().getInstalledPackages(0);
        if (installedPackages != null) {
            for (int i = 0; i < installedPackages.size(); i++) {
                String str = installedPackages.get(i).packageName;
                if (str.equalsIgnoreCase("com.tencent.qqlite") || str.equalsIgnoreCase("com.tencent.mobileqq")) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    private static boolean m3879a(Context context, Intent intent) {
        return !context.getPackageManager().queryIntentActivities(intent, 0).isEmpty();
    }

    /* renamed from: a */
    public static String m3880a(Context context) {
        ClipData primaryClip;
        ClipData.Item itemAt;
        try {
            String n = SharedPreferenceHelper.m4313n(context);
            if (!TextUtils.isEmpty(n) && !n.equals("0")) {
                return n;
            }
            ClipboardManager clipboardManager = (ClipboardManager) context.getSystemService("clipboard");
            if (clipboardManager == null || (primaryClip = clipboardManager.getPrimaryClip()) == null || primaryClip.getItemCount() <= 0 || (itemAt = primaryClip.getItemAt(0)) == null) {
                return "0";
            }
            CharSequence text = itemAt.getText();
            if (TextUtils.isEmpty(text)) {
                return "0";
            }
            String trim = text.toString().trim();
            if (trim.contains(ContainerUtils.FIELD_DELIMITER)) {
                trim = trim.substring(0, trim.indexOf(ContainerUtils.FIELD_DELIMITER));
            }
            PrintStream printStream = System.out;
            printStream.println("text: " + trim);
            if (!trim.startsWith("chat:userId=")) {
                return "0";
            }
            String[] split = trim.split(ContainerUtils.KEY_VALUE_DELIMITER);
            if (split.length <= 0) {
                return "0";
            }
            String str = split[1];
            return !TextUtils.isEmpty(str) ? str : "0";
        } catch (Exception e) {
            e.printStackTrace();
            return "0";
        }
    }

    /* renamed from: b */
    public static String m3878b(Context context) {
        ClipData primaryClip;
        ClipData.Item itemAt;
        try {
            ClipboardManager clipboardManager = (ClipboardManager) context.getSystemService("clipboard");
            if (clipboardManager == null || (primaryClip = clipboardManager.getPrimaryClip()) == null || primaryClip.getItemCount() <= 0 || (itemAt = primaryClip.getItemAt(0)) == null) {
                return "0";
            }
            CharSequence text = itemAt.getText();
            if (TextUtils.isEmpty(text)) {
                return "0";
            }
            String trim = text.toString().trim();
            if (trim.contains(ContainerUtils.FIELD_DELIMITER)) {
                trim = trim.substring(0, trim.indexOf(ContainerUtils.FIELD_DELIMITER));
            }
            PrintStream printStream = System.out;
            printStream.println("text: " + trim);
            if (!trim.startsWith("chat:userId=")) {
                return "0";
            }
            String[] split = trim.split(ContainerUtils.KEY_VALUE_DELIMITER);
            if (split.length <= 0) {
                return "0";
            }
            String str = split[1];
            return !TextUtils.isEmpty(str) ? str : "0";
        } catch (Exception e) {
            e.printStackTrace();
            return "0";
        }
    }

    /* renamed from: c */
    public static void m3877c(Context context) {
        SharedPreferenceHelper.m4320j(context, "");
        ClipboardManager clipboardManager = (ClipboardManager) context.getSystemService("clipboard");
        ClipData newPlainText = ClipData.newPlainText(null, "");
        if (clipboardManager != null && newPlainText != null) {
            clipboardManager.setPrimaryClip(newPlainText);
        }
    }
}
