package e.f.a.d;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import com.comod.baselib.R$id;
import com.comod.baselib.R$layout;
import com.comod.baselib.R$style;

/* compiled from: DialogUtil.java */
/* loaded from: classes.dex */
public class m {
    public static Dialog a(Context context) {
        return a(context, "");
    }

    public static Dialog a(Context context, String str) {
        TextView textView;
        Dialog dialog = new Dialog(context, R$style.dialog_style);
        dialog.setContentView(R$layout.dialog_loading);
        dialog.setCancelable(false);
        dialog.setCanceledOnTouchOutside(false);
        if (!TextUtils.isEmpty(str) && (textView = (TextView) dialog.findViewById(R$id.text)) != null) {
            textView.setText(str);
        }
        return dialog;
    }

    public static void a(Context context, Dialog dialog) {
        if (dialog != null && !dialog.isShowing() && !((Activity) context).isFinishing()) {
            dialog.show();
        }
    }

    public static void a(Dialog dialog) {
        if (dialog != null && dialog.isShowing()) {
            dialog.dismiss();
        }
    }
}
