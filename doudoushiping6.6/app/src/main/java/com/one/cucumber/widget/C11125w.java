package com.one.cucumber.widget;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Build;
import android.support.p019v4.widget.TextViewCompat;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.ADBean;
import com.one.cucumber.entity.SysNoteBean;
import com.one.cucumber.p292ui.video.AbstractC10556h;
import java.util.ArrayList;
import org.xutils.common.util.DensityUtil;

/* renamed from: com.one.cucumber.widget.w */
/* loaded from: classes4.dex */
public class C11125w {

    /* renamed from: a */
    private static Dialog f38050a;

    /* renamed from: com.one.cucumber.widget.w$a */
    /* loaded from: classes4.dex */
    public interface AbstractC11131a {
        /* renamed from: a */
        void mo34555a(ADBean aDBean);
    }

    /* renamed from: a */
    public static void m34562a(Activity activity, final AbstractC10556h hVar, ArrayList<SysNoteBean> arrayList, String str, DialogInterface.OnDismissListener onDismissListener, final AbstractC11131a aVar) {
        final Dialog a = m34564a(activity);
        m34559a(a, activity, hVar, arrayList, str);
        a.setOnDismissListener(onDismissListener);
        m34561a(a);
        final SysNoteBean sysNoteBean = arrayList.get(0);
        View findViewById = a.findViewById(C8607R.C8610id.sys_note_btns);
        TextView textView = (TextView) a.findViewById(C8607R.C8610id.sys_note_info_1);
        TextView textView2 = (TextView) a.findViewById(C8607R.C8610id.sys_note_info_2);
        TextView textView3 = (TextView) a.findViewById(C8607R.C8610id.sys_note_info_t);
        if (sysNoteBean.getBtnCount() == 1) {
            textView3.setVisibility(0);
            findViewById.setVisibility(8);
            if (!TextUtils.isEmpty(sysNoteBean.getButton1())) {
                textView3.setText(sysNoteBean.getButton1());
            } else {
                textView3.setText(sysNoteBean.getButton2());
            }
            textView3.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.widget.w.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    C11125w.m34556b(AbstractC10556h.this, aVar, TextUtils.isEmpty(sysNoteBean.getButton1()) ? sysNoteBean.toAdBean2() : sysNoteBean.toAdBean1(), a);
                }
            });
        } else if (sysNoteBean.getBtnCount() == 2) {
            findViewById.setVisibility(0);
            textView.setText(sysNoteBean.getButton1());
            m34558a(textView);
            textView2.setText(sysNoteBean.getButton2());
            m34558a(textView2);
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.widget.w.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    C11125w.m34556b(AbstractC10556h.this, aVar, sysNoteBean.toAdBean1(), a);
                }
            });
            textView2.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.widget.w.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    C11125w.m34556b(AbstractC10556h.this, aVar, sysNoteBean.toAdBean2(), a);
                }
            });
        } else {
            ((RelativeLayout.LayoutParams) a.findViewById(C8607R.C8610id.sys_note_content_l).getLayoutParams()).bottomMargin = DensityUtil.dip2px(20.0f);
        }
    }

    /* renamed from: a */
    private static void m34558a(TextView textView) {
        TextViewCompat.setAutoSizeTextTypeWithDefaults(textView, 1);
        TextViewCompat.setAutoSizeTextTypeUniformWithConfiguration(textView, 12, 16, 1, 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m34556b(AbstractC10556h hVar, AbstractC11131a aVar, ADBean aDBean, Dialog dialog) {
        if (hVar != null) {
            hVar.refreshAction(true);
        }
        if (aVar != null) {
            aVar.mo34555a(aDBean);
        }
        dialog.dismiss();
    }

    /* renamed from: a */
    public static void m34563a(Activity activity, AbstractC10556h hVar, ArrayList<SysNoteBean> arrayList, String str, DialogInterface.OnDismissListener onDismissListener) {
        Dialog a = m34564a(activity);
        m34559a(a, activity, hVar, arrayList, str);
        a.setOnDismissListener(onDismissListener);
        m34561a(a);
    }

    /* renamed from: a */
    private static void m34559a(final Dialog dialog, Activity activity, AbstractC10556h hVar, ArrayList<SysNoteBean> arrayList, String str) {
        dialog.findViewById(C8607R.C8610id.iv_close).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.widget.w.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                dialog.dismiss();
            }
        });
        ((TextView) dialog.findViewById(C8607R.C8610id.sys_note_title_t)).setText(arrayList.get(0).getTitle());
        ((CustomWebView) dialog.findViewById(C8607R.C8610id.sys_note_content_t)).loadDataWithBaseURL(null, arrayList.get(0).getContent(), "text/html", "UTF-8", null);
        ((TextView) dialog.findViewById(C8607R.C8610id.sys_note_info_t)).setText(str);
    }

    /* renamed from: a */
    private static Dialog m34564a(Activity activity) {
        f38050a = new Dialog(activity, C8607R.style.Dialog_Fullscreen);
        m34560a(f38050a, activity, C8607R.color.black);
        f38050a.setContentView(C8607R.C8611layout.layout_sys_note);
        f38050a.setCancelable(false);
        f38050a.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.one.cucumber.widget.w.5
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                dialogInterface.dismiss();
            }
        });
        return f38050a;
    }

    /* renamed from: a */
    private static void m34561a(Dialog dialog) {
        dialog.getWindow().getAttributes();
        dialog.getWindow().setWindowAnimations(C8607R.style.AnimBottom);
    }

    /* renamed from: a */
    private static void m34560a(Dialog dialog, Activity activity, int i) {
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
