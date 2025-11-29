package com.one.cucumber.widget;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.p292ui.video.AbstractC10556h;

/* renamed from: com.one.cucumber.widget.l */
/* loaded from: classes4.dex */
public class C11061l {

    /* renamed from: a */
    public static Dialog f37865a;

    /* renamed from: a */
    public static void m34818a(Activity activity, AbstractC10556h hVar, AbstractC10556h hVar2, boolean z) {
        Dialog a = m34820a(activity);
        m34819a(activity, a, hVar, hVar2, z);
        m34817a(a);
    }

    /* renamed from: a */
    private static void m34819a(Activity activity, final Dialog dialog, final AbstractC10556h hVar, final AbstractC10556h hVar2, boolean z) {
        if (z) {
            String str = "官方客服订单(您有未完成订单)";
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(activity.getResources().getColor(C8607R.color.remind)), 6, str.length(), 33);
            ((TextView) dialog.findViewById(C8607R.C8610id.tv_agency_inquiry_order)).setText(spannableStringBuilder);
        }
        dialog.findViewById(C8607R.C8610id.tv_agency_inquiry_order).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.widget.l.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AbstractC10556h hVar3 = AbstractC10556h.this;
                if (hVar3 != null) {
                    hVar3.refreshAction(true);
                }
                dialog.dismiss();
            }
        });
        dialog.findViewById(C8607R.C8610id.tv_other_inquiry_order).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.widget.l.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AbstractC10556h hVar3 = AbstractC10556h.this;
                if (hVar3 != null) {
                    hVar3.refreshAction(true);
                }
                dialog.dismiss();
            }
        });
        dialog.findViewById(C8607R.C8610id.tv_cancel).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.widget.l.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                dialog.dismiss();
            }
        });
    }

    /* renamed from: a */
    private static Dialog m34820a(Activity activity) {
        Dialog dialog = f37865a;
        if (dialog != null) {
            dialog.dismiss();
            f37865a = null;
        }
        f37865a = new Dialog(activity, C8607R.style.Dialog_Fullscreen);
        m34816a(f37865a, activity, C8607R.color.black);
        f37865a.setContentView(C8607R.C8611layout.dialog_inquiry_order_layout);
        f37865a.setCancelable(true);
        f37865a.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.one.cucumber.widget.l.4
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                dialogInterface.dismiss();
            }
        });
        return f37865a;
    }

    /* renamed from: a */
    private static void m34817a(Dialog dialog) {
        dialog.getWindow().getAttributes();
        dialog.getWindow().setWindowAnimations(C8607R.style.AnimBottom);
        dialog.show();
    }

    /* renamed from: a */
    private static void m34816a(Dialog dialog, Activity activity, int i) {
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
    public static void m34821a() {
        Dialog dialog = f37865a;
        if (dialog != null) {
            dialog.dismiss();
            f37865a = null;
        }
    }
}
