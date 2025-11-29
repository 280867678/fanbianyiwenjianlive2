package com.hex.wanshiwu.v2.util;

import android.content.Context;
import android.widget.Toast;
import com.hjq.toast.ToastUtils;

/* renamed from: com.hex.wanshiwu.v2.util.ToastUtil */
/* loaded from: classes2.dex */
public class ToastUtil {
    /* renamed from: a */
    public static void m8893a(String str) {
        ToastUtils.m8718a((CharSequence) str);
    }

    /* renamed from: a */
    public static void m8894a(Context context, String str) {
        Toast.makeText(context, str, 0).show();
    }
}
