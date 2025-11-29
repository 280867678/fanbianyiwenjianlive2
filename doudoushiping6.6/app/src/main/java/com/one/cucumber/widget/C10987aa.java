package com.one.cucumber.widget;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Build;
import android.support.p014f.C0460a;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.one.cucumber.C8607R;
import com.one.cucumber.net.NetUtils;
import com.one.cucumber.p292ui.video.AbstractC10556h;

/* renamed from: com.one.cucumber.widget.aa */
/* loaded from: classes4.dex */
public class C10987aa {

    /* renamed from: a */
    static final boolean[] f37639a = new boolean[1];

    /* renamed from: b */
    private static Dialog f37640b;

    /* renamed from: a */
    public static void m35112a(Activity activity, AbstractC10556h hVar) {
        Dialog b = m35107b(activity, hVar);
        m35109a(b, activity, hVar);
        m35111a(b);
    }

    /* renamed from: a */
    private static void m35109a(final Dialog dialog, Activity activity, final AbstractC10556h hVar) {
        final EditText editText = (EditText) dialog.findViewById(C8607R.C8610id.back_net_e);
        final EditText editText2 = (EditText) dialog.findViewById(C8607R.C8610id.back_pinpai_e);
        final EditText editText3 = (EditText) dialog.findViewById(C8607R.C8610id.back_xinghao_e);
        final EditText editText4 = (EditText) dialog.findViewById(C8607R.C8610id.back_version_e);
        String operatorName = NetUtils.isWifiConnected(activity) ? "WIFI" : NetUtils.getOperatorName(activity);
        String c = m35106c();
        String b = m35108b();
        String a = m35113a();
        editText.setText(operatorName);
        editText2.setText(c);
        editText3.setText(b);
        editText4.setText(a);
        dialog.findViewById(C8607R.C8610id.back_commit_b).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.widget.aa.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AbstractC10556h hVar2 = AbstractC10556h.this;
                if (hVar2 != null) {
                    hVar2.refreshAction(true);
                }
                dialog.dismiss();
            }
        });
        dialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.one.cucumber.widget.aa.2
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                InputMethodManager inputMethodManager = (InputMethodManager) editText.getContext().getSystemService("input_method");
                if (inputMethodManager.isActive()) {
                    inputMethodManager.hideSoftInputFromWindow(editText.getApplicationWindowToken(), 0);
                }
                InputMethodManager inputMethodManager2 = (InputMethodManager) editText2.getContext().getSystemService("input_method");
                if (inputMethodManager2.isActive()) {
                    inputMethodManager2.hideSoftInputFromWindow(editText2.getApplicationWindowToken(), 0);
                }
                InputMethodManager inputMethodManager3 = (InputMethodManager) editText3.getContext().getSystemService("input_method");
                if (inputMethodManager3.isActive()) {
                    inputMethodManager3.hideSoftInputFromWindow(editText3.getApplicationWindowToken(), 0);
                }
                InputMethodManager inputMethodManager4 = (InputMethodManager) editText4.getContext().getSystemService("input_method");
                if (inputMethodManager4.isActive()) {
                    inputMethodManager4.hideSoftInputFromWindow(editText4.getApplicationWindowToken(), 0);
                }
            }
        });
    }

    /* renamed from: a */
    public static String m35113a() {
        String str = Build.VERSION.RELEASE;
        return C0460a.f1906el + str;
    }

    /* renamed from: b */
    public static String m35108b() {
        return Build.MODEL;
    }

    /* renamed from: c */
    public static String m35106c() {
        return Build.BRAND;
    }

    /* renamed from: b */
    private static Dialog m35107b(Activity activity, AbstractC10556h hVar) {
        Dialog dialog = f37640b;
        if (dialog != null) {
            dialog.dismiss();
            f37640b = null;
        }
        f37640b = new Dialog(activity, C8607R.style.Dialog_Fullscreen);
        m35110a(f37640b, activity, C8607R.color.black);
        f37640b.setContentView(C8607R.C8611layout.activity_myback);
        f37640b.setCancelable(true);
        f37640b.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.one.cucumber.widget.aa.3
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                dialogInterface.dismiss();
            }
        });
        return f37640b;
    }

    /* renamed from: a */
    private static void m35111a(Dialog dialog) {
        dialog.getWindow().getAttributes();
        dialog.getWindow().setWindowAnimations(C8607R.style.AnimBottom);
        dialog.show();
    }

    /* renamed from: a */
    private static void m35110a(Dialog dialog, Activity activity, int i) {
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
