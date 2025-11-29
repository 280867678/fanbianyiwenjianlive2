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
import com.zhihu.matisse.p451a.C17380d;

/* renamed from: com.one.cucumber.widget.q */
/* loaded from: classes4.dex */
public class C11089q {

    /* renamed from: a */
    static final boolean[] f37917a = new boolean[1];

    /* renamed from: b */
    private static Dialog f37918b;

    /* renamed from: a */
    public static void m34767a(Activity activity, AbstractC10556h hVar, AbstractC10556h hVar2, String str, String str2, String str3, String str4, boolean z) {
        Dialog a = m34768a(activity, hVar);
        m34763a(a, activity, hVar, hVar2, str, str2, str3, str4, z);
        m34765a(a);
    }

    /* renamed from: a */
    public static void m34766a(Activity activity, AbstractC10556h hVar, String str, String str2, String str3) {
        Dialog a = m34768a(activity, hVar);
        m34763a(a, activity, hVar, null, str, str2, str3, "", false);
        m34765a(a);
    }

    /* renamed from: a */
    private static void m34763a(final Dialog dialog, Activity activity, final AbstractC10556h hVar, final AbstractC10556h hVar2, String str, String str2, String str3, String str4, boolean z) {
        ((TextView) dialog.findViewById(C8607R.C8610id.tv_real_name_tip)).setText(str);
        ((TextView) dialog.findViewById(C8607R.C8610id.tv_des)).setText(str2);
        ((TextView) dialog.findViewById(C8607R.C8610id.tv_repayment_confirm)).setText(str3);
        TextView textView = (TextView) dialog.findViewById(C8607R.C8610id.tv_cancel);
        if (!C17380d.m18554a((CharSequence) str4)) {
            textView.setText(str4);
        }
        dialog.findViewById(C8607R.C8610id.tv_cancel).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.widget.q.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AbstractC10556h hVar3 = AbstractC10556h.this;
                if (hVar3 != null) {
                    hVar3.refreshAction(true);
                }
                dialog.dismiss();
            }
        });
        dialog.findViewById(C8607R.C8610id.tv_repayment_confirm).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.widget.q.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AbstractC10556h hVar3 = AbstractC10556h.this;
                if (hVar3 != null) {
                    hVar3.refreshAction(true);
                }
                dialog.dismiss();
            }
        });
        if (z) {
            dialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.one.cucumber.widget.q.3
                @Override // android.content.DialogInterface.OnKeyListener
                public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    return i == 4;
                }
            });
        }
    }

    /* renamed from: a */
    private static Dialog m34768a(Activity activity, AbstractC10556h hVar) {
        Dialog dialog = f37918b;
        if (dialog != null) {
            dialog.dismiss();
            f37918b = null;
        }
        f37918b = new Dialog(activity, C8607R.style.Dialog_Fullscreen);
        m34764a(f37918b, activity, C8607R.color.black);
        f37918b.setContentView(C8607R.C8611layout.pay_payment_failed_result_layout);
        f37918b.setCancelable(true);
        f37918b.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.one.cucumber.widget.q.4
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                dialogInterface.dismiss();
            }
        });
        return f37918b;
    }

    /* renamed from: a */
    private static void m34765a(Dialog dialog) {
        dialog.getWindow().getAttributes();
        dialog.getWindow().setWindowAnimations(C8607R.style.AnimBottom);
        dialog.show();
    }

    /* renamed from: a */
    private static void m34764a(Dialog dialog, Activity activity, int i) {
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
