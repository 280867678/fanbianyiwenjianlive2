package com.luck.picture.lib.tools;

import android.content.Context;
import android.widget.Toast;

/* loaded from: classes3.dex */
public final class ToastManage {
    public static void s(Context context, String str) {
        Toast.makeText(context.getApplicationContext(), str, 1).show();
    }
}
