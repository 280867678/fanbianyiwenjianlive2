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

/* renamed from: com.one.cucumber.widget.o */
/* loaded from: classes4.dex */
public class C11080o {

    /* renamed from: a */
    static final boolean[] f37899a = new boolean[1];

    /* renamed from: b */
    public static Dialog f37900b = null;

    /* renamed from: c */
    private static Dialog f37901c;

    /* renamed from: a */
    public static void m34778a(Activity activity, AbstractC10556h hVar, String str, String str2, boolean z, AbstractC10556h hVar2) {
        Dialog a = m34779a(activity, hVar);
        m34774a(a, activity, hVar, str, str2, false, "", z, hVar2);
        m34776a(a);
    }

    /* renamed from: a */
    public static void m34777a(Activity activity, AbstractC10556h hVar, String str, String str2, boolean z, String str3, boolean z2, AbstractC10556h hVar2) {
        Dialog a = m34779a(activity, hVar);
        m34774a(a, activity, hVar, str, str2, z, str3, z2, hVar2);
        m34776a(a);
    }

    /* renamed from: a */
    private static void m34774a(final Dialog dialog, Activity activity, final AbstractC10556h hVar, String str, String str2, boolean z, String str3, boolean z2, final AbstractC10556h hVar2) {
        ((TextView) dialog.findViewById(C8607R.C8610id.tv_real_name_tip)).setText(str);
        ((TextView) dialog.findViewById(C8607R.C8610id.tv_des)).setText(str2);
        TextView textView = (TextView) dialog.findViewById(C8607R.C8610id.tv_pay_name);
        if (z) {
            textView.setVisibility(0);
            textView.setText(C10709n.m36136a(C10709n.f36359a, str3 + "", activity.getResources().getString(C8607R.string.pay_txt_pay_name)));
        } else {
            textView.setText("");
        }
        dialog.findViewById(C8607R.C8610id.tv_success_payment_confirm).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.widget.o.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AbstractC10556h hVar3 = AbstractC10556h.this;
                if (hVar3 != null) {
                    hVar3.refreshAction(true);
                }
                dialog.dismiss();
            }
        });
        if (z2) {
            dialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.one.cucumber.widget.o.2
                @Override // android.content.DialogInterface.OnCancelListener
                public void onCancel(DialogInterface dialogInterface) {
                    AbstractC10556h.this.refreshAction(true);
                }
            });
        }
    }

    /* renamed from: a */
    private static Dialog m34779a(Activity activity, AbstractC10556h hVar) {
        Dialog dialog = f37901c;
        if (dialog != null) {
            dialog.dismiss();
            f37901c = null;
        }
        f37901c = new Dialog(activity, C8607R.style.Dialog_Fullscreen);
        m34775a(f37901c, activity, C8607R.color.black);
        f37901c.setContentView(C8607R.C8611layout.pay_successful_payment_layout);
        f37901c.setCancelable(true);
        f37901c.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.one.cucumber.widget.o.3
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                dialogInterface.dismiss();
            }
        });
        return f37901c;
    }

    /* renamed from: a */
    private static void m34776a(Dialog dialog) {
        dialog.getWindow().getAttributes();
        dialog.getWindow().setWindowAnimations(C8607R.style.AnimBottom);
        dialog.show();
    }

    /* renamed from: a */
    private static void m34775a(Dialog dialog, Activity activity, int i) {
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
    public static void m34780a() {
        Dialog dialog = f37901c;
        if (dialog != null) {
            dialog.dismiss();
            f37901c = null;
        }
    }
}
