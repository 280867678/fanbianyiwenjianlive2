package com.one.cucumber.widget;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.p292ui.video.AbstractC10556h;
import com.one.cucumber.utils.C10680c;

/* renamed from: com.one.cucumber.widget.z */
/* loaded from: classes4.dex */
public class C11138z {

    /* renamed from: b */
    private static Dialog f38080b;

    /* renamed from: a */
    static final boolean[] f38079a = new boolean[1];

    /* renamed from: c */
    private static DialogInterface.OnKeyListener f38081c = new DialogInterface.OnKeyListener() { // from class: com.one.cucumber.widget.z.3
        @Override // android.content.DialogInterface.OnKeyListener
        public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
            if (i != 4 || keyEvent.getAction() != 0) {
                return true;
            }
            dialogInterface.dismiss();
            C10680c.m36262v();
            return true;
        }
    };

    /* renamed from: a */
    public static void m34546a(Activity activity, AbstractC10556h hVar, String str) {
        Dialog a = m34547a(activity);
        m34543a(a, activity, hVar, str);
        m34545a(a);
    }

    /* renamed from: a */
    private static void m34543a(final Dialog dialog, Activity activity, final AbstractC10556h hVar, String str) {
        ((TextView) dialog.findViewById(C8607R.C8610id.tv_reward_des)).setText(str);
        dialog.findViewById(C8607R.C8610id.tv_confirm).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.widget.z.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AbstractC10556h hVar2 = AbstractC10556h.this;
                if (hVar2 != null) {
                    hVar2.refreshAction(true);
                    dialog.dismiss();
                }
            }
        });
    }

    /* renamed from: a */
    private static Dialog m34547a(Activity activity) {
        Dialog dialog = f38080b;
        if (dialog != null) {
            dialog.dismiss();
            f38080b = null;
        }
        f38080b = new Dialog(activity, C8607R.style.Dialog_Fullscreen);
        m34544a(f38080b, activity, C8607R.color.black);
        f38080b.setContentView(C8607R.C8611layout.dialog_get_reward_version_update);
        f38080b.setCancelable(true);
        f38080b.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.one.cucumber.widget.z.2
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                dialogInterface.dismiss();
            }
        });
        f38080b.setOnKeyListener(f38081c);
        return f38080b;
    }

    /* renamed from: a */
    private static void m34545a(Dialog dialog) {
        dialog.getWindow().getAttributes();
        dialog.getWindow().setWindowAnimations(C8607R.style.AnimBottom);
        dialog.show();
    }

    /* renamed from: a */
    private static void m34544a(Dialog dialog, Activity activity, int i) {
        try {
            if (Build.VERSION.SDK_INT >= 21) {
                Window window = dialog.getWindow();
                window.addFlags(Integer.MIN_VALUE);
                window.setNavigationBarColor(activity.getResources().getColor(i));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
