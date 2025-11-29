package co.tinode.tinodesdk;

import android.content.Context;
import android.graphics.Color;
import android.support.p022v7.app.AlertDialog;
import android.text.SpannableString;
import android.util.DisplayMetrics;
import android.view.Window;
import co.tinode.tinodesdk.basic.JCUtil;

/* loaded from: classes3.dex */
public class JCDialogUtil {
    private static AlertDialog banDialog;

    public static SpannableString getTitle(String str) {
        SpannableString spannableString = new SpannableString(str);
        JCCoreInterface.getInstance().richTextSub(spannableString, str, str, Color.parseColor("#232323"));
        return spannableString;
    }

    public static SpannableString getGrayText(String str) {
        SpannableString spannableString = new SpannableString(str);
        JCCoreInterface.getInstance().richTextSub(spannableString, str, str, Color.parseColor("#999999"));
        return spannableString;
    }

    public static void showBanDialog(Context context) {
        if (context != null && !isBanDialog()) {
            SpannableString spannableString = new SpannableString("抱歉的通知您，由于您违规操作，您的账号已被封禁！");
            JCCoreInterface.getInstance().richTextSub(spannableString, "抱歉的通知您，由于您违规操作，您的账号已被封禁！", "抱歉的通知您，由于您违规操作，您的账号已被封禁！", Color.parseColor("#727272"));
            AlertDialog.Builder builder = new AlertDialog.Builder(context);
            builder.setTitle(getTitle("账号被封禁"));
            builder.setMessage(spannableString);
            try {
                banDialog = builder.show();
                banDialog.setCanceledOnTouchOutside(false);
                banDialog.setCancelable(false);
                configDialog(context, banDialog);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static boolean isBanDialog() {
        AlertDialog alertDialog = banDialog;
        return alertDialog != null && alertDialog.isShowing();
    }

    public static void configDialog(Context context, AlertDialog alertDialog) {
        DisplayMetrics screenRelatedInformation;
        Window window;
        if (alertDialog != null && context != null && (screenRelatedInformation = JCUtil.getScreenRelatedInformation(context)) != null && (window = alertDialog.getWindow()) != null) {
            window.setBackgroundDrawableResource(C1908R.C1910drawable.jccore_shape_dialog_bg);
            window.setLayout((int) (screenRelatedInformation.widthPixels - JCUtil.dp2px(context, 78.0f)), -2);
        }
    }
}
