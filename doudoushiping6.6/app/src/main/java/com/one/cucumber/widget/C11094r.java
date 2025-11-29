package com.one.cucumber.widget;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.p292ui.video.AbstractC10556h;
import com.one.cucumber.utils.C10709n;

/* renamed from: com.one.cucumber.widget.r */
/* loaded from: classes4.dex */
public class C11094r {

    /* renamed from: a */
    static final boolean[] f37923a = new boolean[1];

    /* renamed from: b */
    public static Dialog f37924b = null;

    /* renamed from: c */
    private static Dialog f37925c;

    /* renamed from: a */
    public static void m34760a(Activity activity, AbstractC10556h hVar, String str, String str2) {
        Dialog a = m34761a(activity, hVar);
        m34756a(a, activity, hVar, str, str2, false, "");
        m34758a(a);
    }

    /* renamed from: a */
    public static void m34759a(Activity activity, AbstractC10556h hVar, String str, String str2, boolean z, String str3) {
        Dialog a = m34761a(activity, hVar);
        m34756a(a, activity, hVar, str, str2, z, str3);
        m34758a(a);
    }

    /* renamed from: a */
    private static void m34756a(final Dialog dialog, Activity activity, final AbstractC10556h hVar, String str, String str2, boolean z, String str3) {
        ((TextView) dialog.findViewById(C8607R.C8610id.tv_real_name_tip)).setText(str);
        ((TextView) dialog.findViewById(C8607R.C8610id.tv_des)).setText(str2);
        TextView textView = (TextView) dialog.findViewById(C8607R.C8610id.tv_pay_name);
        if (z) {
            textView.setVisibility(0);
            textView.setText(C10709n.m36136a(C10709n.f36359a, str3 + "", activity.getResources().getString(C8607R.string.pay_txt_pay_name)));
        } else {
            textView.setText("");
        }
        dialog.findViewById(C8607R.C8610id.tv_success_payment_confirm).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.widget.r.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AbstractC10556h hVar2 = AbstractC10556h.this;
                if (hVar2 != null) {
                    hVar2.refreshAction(true);
                }
                dialog.dismiss();
            }
        });
    }

    /* renamed from: a */
    private static Dialog m34761a(Activity activity, AbstractC10556h hVar) {
        Dialog dialog = f37925c;
        if (dialog != null) {
            dialog.dismiss();
            f37925c = null;
        }
        f37925c = new Dialog(activity, C8607R.style.Dialog_Fullscreen);
        m34757a(f37925c, activity, C8607R.color.black);
        f37925c.setContentView(C8607R.C8611layout.pay_successful_payment_layout);
        f37925c.setCancelable(true);
        f37925c.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.one.cucumber.widget.r.2
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                dialogInterface.dismiss();
            }
        });
        return f37925c;
    }

    /* renamed from: a */
    private static void m34758a(Dialog dialog) {
        dialog.getWindow().getAttributes();
        dialog.getWindow().setWindowAnimations(C8607R.style.AnimBottom);
        dialog.show();
    }

    /* renamed from: a */
    private static void m34757a(Dialog dialog, Activity activity, int i) {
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

    /* renamed from: a */
    public static void m34762a() {
        Dialog dialog = f37925c;
        if (dialog != null) {
            dialog.dismiss();
            f37925c = null;
        }
    }
}
