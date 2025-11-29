package com.one.cucumber.widget;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.p292ui.login.PhoneSignVerificationActivity;
import com.one.cucumber.p292ui.video.AbstractC10556h;
import com.success.wtsecret.base.C11999d;

/* renamed from: com.one.cucumber.widget.g */
/* loaded from: classes4.dex */
public class C11042g {

    /* renamed from: a */
    static final boolean[] f37822a = new boolean[1];

    /* renamed from: b */
    private static Dialog f37823b;

    /* renamed from: c */
    private static Dialog f37824c;

    /* renamed from: a */
    public static void m34866a(Activity activity, AbstractC10556h hVar, AbstractC10556h hVar2, String str, String str2, String str3, String str4) {
        Dialog a = m34868a(activity);
        m34862a(a, activity, hVar, hVar2, null, str, str2, str3, str4, false);
        m34864a(a);
    }

    /* renamed from: a */
    public static void m34867a(Activity activity, AbstractC10556h hVar, AbstractC10556h hVar2, AbstractC10556h hVar3, String str, String str2, String str3, String str4, boolean z) {
        Dialog a = m34868a(activity);
        m34862a(a, activity, hVar, hVar2, hVar3, str, str2, str3, str4, z);
        m34864a(a);
    }

    /* renamed from: a */
    private static void m34862a(final Dialog dialog, Activity activity, final AbstractC10556h hVar, final AbstractC10556h hVar2, final AbstractC10556h hVar3, String str, String str2, String str3, String str4, final boolean z) {
        TextView textView = (TextView) dialog.findViewById(C8607R.C8610id.tv_title);
        textView.setText(str);
        int i = 8;
        textView.setVisibility(C11999d.m31839a(str) ? 8 : 0);
        TextView textView2 = (TextView) dialog.findViewById(C8607R.C8610id.tv_des);
        textView2.setText(str2);
        if (!C11999d.m31839a(str2)) {
            i = 0;
        }
        textView2.setVisibility(i);
        ((TextView) dialog.findViewById(C8607R.C8610id.tv_confirm)).setText(str3);
        ((TextView) dialog.findViewById(C8607R.C8610id.tv_cancel)).setText(str4);
        ImageView imageView = (ImageView) dialog.findViewById(C8607R.C8610id.img_close);
        if (z) {
            imageView.setVisibility(0);
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.widget.g.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AbstractC10556h hVar4 = AbstractC10556h.this;
                if (hVar4 != null) {
                    hVar4.refreshAction(true);
                }
                dialog.dismiss();
            }
        });
        dialog.findViewById(C8607R.C8610id.tv_confirm).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.widget.g.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AbstractC10556h hVar4 = AbstractC10556h.this;
                if (hVar4 != null) {
                    hVar4.refreshAction(true);
                }
                if (!z) {
                    dialog.dismiss();
                }
            }
        });
        dialog.findViewById(C8607R.C8610id.tv_cancel).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.widget.g.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AbstractC10556h hVar4 = AbstractC10556h.this;
                if (hVar4 != null) {
                    hVar4.refreshAction(true);
                }
                if (!z) {
                    dialog.dismiss();
                }
            }
        });
        dialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.one.cucumber.widget.g.4
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                AbstractC10556h hVar4 = AbstractC10556h.this;
                if (hVar4 != null) {
                    hVar4.refreshAction(true);
                }
            }
        });
    }

    /* renamed from: a */
    private static Dialog m34868a(Activity activity) {
        Dialog dialog = f37823b;
        if (dialog != null) {
            dialog.dismiss();
            f37823b = null;
        }
        f37823b = new Dialog(activity, C8607R.style.Dialog_Fullscreen);
        m34863a(f37823b, activity, C8607R.color.black);
        f37823b.setContentView(C8607R.C8611layout.dialog_custom_common_layout);
        f37823b.setCancelable(true);
        f37823b.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.one.cucumber.widget.g.5
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                dialogInterface.dismiss();
            }
        });
        return f37823b;
    }

    /* renamed from: a */
    private static void m34864a(Dialog dialog) {
        dialog.getWindow().getAttributes();
        dialog.getWindow().setWindowAnimations(C8607R.style.AnimBottom);
    }

    /* renamed from: a */
    private static void m34863a(Dialog dialog, Activity activity, int i) {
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
    public static void m34869a() {
        Dialog dialog = f37824c;
        if (dialog != null) {
            dialog.dismiss();
            f37824c = null;
        }
    }

    /* renamed from: a */
    public static void m34865a(final Activity activity, Boolean bool, final View.OnClickListener onClickListener, DialogInterface.OnDismissListener onDismissListener) {
        f37824c = new Dialog(activity, C8607R.style.Dialog_Fullscreen);
        m34863a(f37824c, activity, C8607R.color.black);
        f37824c.setContentView(C8607R.C8611layout.dialog_show_regiest);
        f37824c.setCancelable(true);
        f37824c.setOnDismissListener(onDismissListener);
        TextView textView = (TextView) f37824c.findViewById(C8607R.C8610id.tv_user_title);
        TextView textView2 = (TextView) f37824c.findViewById(C8607R.C8610id.tv_content);
        TextView textView3 = (TextView) f37824c.findViewById(C8607R.C8610id.tv_des);
        TextView textView4 = (TextView) f37824c.findViewById(C8607R.C8610id.tv_confirm);
        if (bool.booleanValue()) {
            textView.setText("尊敬的用户");
            textView2.setText("绑定手机号，送");
            textView3.setText("您是非手机号注册用户，绑定手机号后即送3天VIP");
            textView4.setText("绑定手机号");
        } else {
            textView.setText("尊敬的游客用户");
            textView2.setText("手机号注册送");
            textView3.setText(activity.getResources().getString(C8607R.string.register_phone_content));
            textView4.setText("手机号注册");
        }
        f37824c.findViewById(C8607R.C8610id.img_close).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.widget.-$$Lambda$g$gQMfaGiN7EU12dCA-_emPVreCI8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C11042g.m34859a(onClickListener, view);
            }
        });
        f37824c.setOnCancelListener($$Lambda$g$YbSQwyciZl2C35BoKACAkrLZCDc.INSTANCE);
        f37824c.findViewById(C8607R.C8610id.tv_confirm).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.widget.-$$Lambda$g$GgBv1fpI3aB1B5ORspnqUZTa-q4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C11042g.m34860a(onClickListener, activity, view);
            }
        });
        m34864a(f37824c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m34859a(View.OnClickListener onClickListener, View view) {
        f37824c.dismiss();
        onClickListener.onClick(f37824c.findViewById(C8607R.C8610id.tv_confirm));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m34860a(View.OnClickListener onClickListener, Activity activity, View view) {
        onClickListener.onClick(f37824c.findViewById(C8607R.C8610id.tv_confirm));
        PhoneSignVerificationActivity.m39772a(activity);
    }
}
