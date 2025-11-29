package com.alipay.sdk.widget;

import android.app.AlertDialog.Builder;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface.OnClickListener;
import android.text.TextUtils;
import com.alipay.sdk.cons.a;
import com.alipay.sdk.util.c;

public class e {
    public static Dialog a(Context context, String str, String str2, String str3, OnClickListener onClickListener, String str4, OnClickListener onClickListener2) {
        context = a(context, str, str3, onClickListener, str4, onClickListener2);
        context.setTitle(str);
        context.setMessage(str2);
        context = context.create();
        context.setCanceledOnTouchOutside(null);
        context.setOnKeyListener(new f());
        try {
            context.show();
        } catch (String str5) {
            c.a(a.x, "showDialog ", str5);
        }
        return context;
    }

    private static Builder a(Context context, String str, String str2, OnClickListener onClickListener, String str3, OnClickListener onClickListener2) {
        str = new Builder(context);
        if (TextUtils.isEmpty(str3) == null && onClickListener2 != null) {
            str.setPositiveButton(str3, onClickListener2);
        }
        if (TextUtils.isEmpty(str2) == null && onClickListener != null) {
            str.setNegativeButton(str2, onClickListener);
        }
        return str;
    }
}
