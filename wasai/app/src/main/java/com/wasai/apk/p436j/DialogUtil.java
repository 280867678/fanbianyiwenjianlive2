package com.wasai.apk.p436j;

import android.app.Dialog;
import android.content.Context;
import com.wasai.apk.R;

/* renamed from: com.wasai.apk.j.g */
/* loaded from: classes2.dex */
public class DialogUtil {
    /* renamed from: a */
    public static Dialog m3871a(Context context) {
        Dialog dialog = new Dialog(context, R.style.DialogStyle);
        dialog.setContentView(R.layout.dialog_progress_loading);
        dialog.setCanceledOnTouchOutside(false);
        return dialog;
    }
}
