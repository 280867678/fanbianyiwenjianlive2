package com.yanzhenjie.permission.task;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatDialog;
import com.yanzhenjie.permission.C8900R;

/* loaded from: classes10.dex */
public class WaitDialog extends AppCompatDialog {
    public WaitDialog(@NonNull Context context) {
        super(context, C8900R.C8907style.Permission_Theme_Dialog_Wait);
        setContentView(C8900R.C8906layout.permission_dialog_wait);
    }
}
