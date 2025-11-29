package com.toad.jccustomer.widgets;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.support.p022v7.app.AlertDialog;
import android.text.SpannableString;
import android.util.DisplayMetrics;
import android.view.Window;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.basic.JCUtil;
import com.toad.jccustomer.C14030R;
import com.toad.jccustomer.JCCustomerInterface;

/* loaded from: classes5.dex */
public class JCCustomerDialog {
    public static AlertDialog alertDialog;

    public static void configDialog(Context context, AlertDialog alertDialog2) {
        DisplayMetrics screenRelatedInformation;
        Window window;
        if (alertDialog2 != null && context != null && (screenRelatedInformation = JCUtil.getScreenRelatedInformation(context)) != null && (window = alertDialog2.getWindow()) != null) {
            window.setBackgroundDrawableResource(C14030R.C14032drawable.jccustomer_shape_dialog_bg);
            window.setLayout((int) (screenRelatedInformation.widthPixels - JCUtil.dp2px(context, 78.0f)), -2);
        }
    }

    public static SpannableString getGrayText(String str) {
        SpannableString spannableString = new SpannableString(str);
        JCCoreInterface.getInstance().richTextSub(spannableString, str, str, Color.parseColor("#999999"));
        return spannableString;
    }

    public static SpannableString getTitle(String str) {
        SpannableString spannableString = new SpannableString(str);
        JCCustomerInterface.getInstance().richTextSub(spannableString, str, str, Color.parseColor("#232323"));
        return spannableString;
    }

    public static void showAddWorkorderErrorDialog(Context context, String str) {
        AlertDialog alertDialog2 = alertDialog;
        if (alertDialog2 != null) {
            alertDialog2.hide();
            alertDialog = null;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(getTitle("" + str));
        builder.setPositiveButton("确定", (DialogInterface.OnClickListener) null);
        AlertDialog show = builder.show();
        alertDialog = show;
        configDialog(context, show);
    }

    public static void showCancleWaitDialog(Context context, DialogInterface.OnClickListener onClickListener) {
        AlertDialog alertDialog2 = alertDialog;
        if (alertDialog2 != null) {
            try {
                alertDialog2.hide();
                alertDialog = null;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        SpannableString spannableString = new SpannableString("离开此页将会自动取消排队");
        JCCustomerInterface.getInstance().richTextSub(spannableString, "离开此页将会自动取消排队", "离开此页将会自动取消排队", Color.parseColor("#727272"));
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(getTitle("确定离开吗？"));
        builder.setMessage(spannableString);
        builder.setNegativeButton(getGrayText("关闭"), (DialogInterface.OnClickListener) null);
        builder.setPositiveButton("确定", onClickListener);
        try {
            AlertDialog show = builder.show();
            alertDialog = show;
            configDialog(context, show);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void showDialog(Context context, String str, String str2, String str3, String str4, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2) {
        AlertDialog alertDialog2 = alertDialog;
        if (alertDialog2 != null) {
            alertDialog2.hide();
            alertDialog = null;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        if (!JCCoreHttpInterface.isNull(str)) {
            builder.setTitle(getTitle(str));
        }
        if (!JCCoreHttpInterface.isNull(str2)) {
            SpannableString spannableString = new SpannableString(str2);
            JCCustomerInterface.getInstance().richTextSub(spannableString, str2, str2, Color.parseColor("#727272"));
            builder.setMessage(spannableString);
        }
        if (!JCCoreHttpInterface.isNull(str3)) {
            builder.setNegativeButton(getGrayText(str3), onClickListener);
        }
        if (!JCCoreHttpInterface.isNull(str4)) {
            builder.setPositiveButton(str4, onClickListener2);
        }
        AlertDialog show = builder.show();
        alertDialog = show;
        configDialog(context, show);
    }

    public static void showReSendDialog(Context context, DialogInterface.OnClickListener onClickListener) {
        AlertDialog alertDialog2 = alertDialog;
        if (alertDialog2 != null) {
            alertDialog2.hide();
            alertDialog = null;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        SpannableString spannableString = new SpannableString("是否重发消息？");
        JCCustomerInterface.getInstance().richTextSub(spannableString, "是否重发消息？", "是否重发消息？", Color.parseColor("#727272"));
        builder.setMessage(spannableString);
        builder.setNegativeButton(getGrayText("取消"), (DialogInterface.OnClickListener) null);
        builder.setPositiveButton("确定", onClickListener);
        AlertDialog show = builder.show();
        alertDialog = show;
        configDialog(context, show);
    }
}
