package com.p262mh.webappStart.util.p265a;

import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;

/* renamed from: com.mh.webappStart.util.a.a */
/* loaded from: classes4.dex */
public class C8221a {

    /* renamed from: a */
    private static AlertDialog.Builder f26434a;

    /* renamed from: b */
    private static ProgressDialog f26435b;

    /* renamed from: a */
    public static AlertDialog.Builder m43408a(Context context) {
        AlertDialog.Builder builder = f26434a;
        if (builder == null) {
            f26434a = new AlertDialog.Builder(context);
        } else if (builder.getContext() != context) {
            f26434a = new AlertDialog.Builder(context);
        }
        return f26434a;
    }

    /* renamed from: a */
    public static AlertDialog.Builder m43407a(Context context, String str, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2) {
        AlertDialog.Builder a = m43408a(context);
        a.setMessage(str);
        a.setPositiveButton("确定", onClickListener);
        a.setNegativeButton("取消", onClickListener2);
        return a;
    }

    /* renamed from: a */
    public static AlertDialog.Builder m43406a(Context context, String str, String[] strArr, DialogInterface.OnClickListener onClickListener) {
        AlertDialog.Builder a = m43408a(context);
        a.setItems(strArr, onClickListener);
        if (!TextUtils.isEmpty(str)) {
            a.setTitle(str);
        }
        return a;
    }

    /* renamed from: a */
    public static AlertDialog.Builder m43404a(Context context, String[] strArr, DialogInterface.OnClickListener onClickListener) {
        return m43406a(context, "", strArr, onClickListener);
    }

    /* renamed from: a */
    public static ProgressDialog m43405a(Context context, String... strArr) {
        ProgressDialog progressDialog = f26435b;
        if (progressDialog == null) {
            f26435b = new ProgressDialog(context);
        } else if (progressDialog.getContext() != context) {
            f26435b = new ProgressDialog(context);
        }
        f26435b.setProgressStyle(0);
        f26435b.setIndeterminate(false);
        f26435b.setCancelable(true);
        if (strArr == null || strArr.length <= 0) {
            f26435b.setMessage("正在加载...");
        } else {
            f26435b.setMessage(strArr[0]);
        }
        return f26435b;
    }
}
