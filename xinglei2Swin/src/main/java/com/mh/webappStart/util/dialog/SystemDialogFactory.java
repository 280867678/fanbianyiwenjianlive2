package com.mh.webappStart.util.dialog;

import android.app.AlertDialog.Builder;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface.OnClickListener;
import android.text.TextUtils;

public class SystemDialogFactory {
    private static Builder alertDialogBuilder;
    private static ProgressDialog progDialog;

    public static Builder getDialog(Context context) {
        Builder builder = alertDialogBuilder;
        if (builder == null) {
            alertDialogBuilder = new Builder(context);
        } else if (builder.getContext() != context) {
            alertDialogBuilder = new Builder(context);
        }
        return alertDialogBuilder;
    }

    public static Builder getConfirmDialog(Context context, String str, OnClickListener onClickListener, OnClickListener onClickListener2) {
        context = getDialog(context);
        context.setMessage(str);
        context.setPositiveButton("确定", onClickListener);
        context.setNegativeButton("取消", onClickListener2);
        return context;
    }

    public static Builder getItemDialog(Context context, String str, String[] strArr, OnClickListener onClickListener) {
        context = getDialog(context);
        context.setItems(strArr, onClickListener);
        if (TextUtils.isEmpty(str) == null) {
            context.setTitle(str);
        }
        return context;
    }

    public static Builder getItemDialog(Context context, String[] strArr, OnClickListener onClickListener) {
        return getItemDialog(context, "", strArr, onClickListener);
    }

    public static ProgressDialog getProgressDialog(Context context, String... strArr) {
        ProgressDialog progressDialog = progDialog;
        if (progressDialog == null) {
            progDialog = new ProgressDialog(context);
        } else if (progressDialog.getContext() != context) {
            progDialog = new ProgressDialog(context);
        }
        progDialog.setProgressStyle(0);
        progDialog.setIndeterminate(false);
        progDialog.setCancelable(true);
        if (strArr == null || strArr.length <= null) {
            progDialog.setMessage("正在加载...");
        } else {
            progDialog.setMessage(strArr[0]);
        }
        return progDialog;
    }
}
