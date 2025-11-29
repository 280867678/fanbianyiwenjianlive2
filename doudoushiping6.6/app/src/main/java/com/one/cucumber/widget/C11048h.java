package com.one.cucumber.widget;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Build;
import android.view.View;
import android.view.Window;
import com.one.cucumber.C8607R;
import com.one.cucumber.p292ui.video.AbstractC10556h;

/* renamed from: com.one.cucumber.widget.h */
/* loaded from: classes4.dex */
public class C11048h {

    /* renamed from: a */
    public static Dialog f37834a;

    /* renamed from: a */
    public static void m34855a(Activity activity, AbstractC10556h hVar, AbstractC10556h hVar2, AbstractC10556h hVar3) {
        Dialog a = m34857a(activity);
        m34856a(activity, a, hVar, hVar3, hVar2);
        m34854a(a);
    }

    /* renamed from: a */
    private static void m34856a(Activity activity, final Dialog dialog, final AbstractC10556h hVar, final AbstractC10556h hVar2, final AbstractC10556h hVar3) {
        dialog.findViewById(C8607R.C8610id.tv_not_arrived).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.widget.h.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AbstractC10556h hVar4 = AbstractC10556h.this;
                if (hVar4 != null) {
                    hVar4.refreshAction(true);
                }
                dialog.dismiss();
            }
        });
        dialog.findViewById(C8607R.C8610id.tv_over_pay).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.widget.h.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AbstractC10556h hVar4 = AbstractC10556h.this;
                if (hVar4 != null) {
                    hVar4.refreshAction(true);
                }
                dialog.dismiss();
            }
        });
        dialog.findViewById(C8607R.C8610id.tv_under_pay).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.widget.h.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AbstractC10556h hVar4 = AbstractC10556h.this;
                if (hVar4 != null) {
                    hVar4.refreshAction(true);
                }
                dialog.dismiss();
            }
        });
        dialog.findViewById(C8607R.C8610id.tv_cancel).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.widget.h.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                dialog.dismiss();
            }
        });
    }

    /* renamed from: a */
    private static Dialog m34857a(Activity activity) {
        Dialog dialog = f37834a;
        if (dialog != null) {
            dialog.dismiss();
            f37834a = null;
        }
        f37834a = new Dialog(activity, C8607R.style.Dialog_Fullscreen);
        m34853a(f37834a, activity, C8607R.color.black);
        f37834a.setContentView(C8607R.C8611layout.dialog_feedback_order_layout);
        f37834a.setCancelable(true);
        f37834a.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.one.cucumber.widget.h.5
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                dialogInterface.dismiss();
            }
        });
        return f37834a;
    }

    /* renamed from: a */
    private static void m34854a(Dialog dialog) {
        dialog.getWindow().getAttributes();
        dialog.getWindow().setWindowAnimations(C8607R.style.AnimBottom);
        dialog.show();
    }

    /* renamed from: a */
    private static void m34853a(Dialog dialog, Activity activity, int i) {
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
    public static void m34858a() {
        Dialog dialog = f37834a;
        if (dialog != null) {
            dialog.dismiss();
            f37834a = null;
        }
    }
}
