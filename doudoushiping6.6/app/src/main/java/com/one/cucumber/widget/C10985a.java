package com.one.cucumber.widget;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Build;
import android.text.TextUtils;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestOptions;
import com.one.cucumber.C8607R;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p292ui.video.AbstractC10556h;
import com.one.cucumber.utils.C10709n;

/* renamed from: com.one.cucumber.widget.a */
/* loaded from: classes4.dex */
public class C10985a {

    /* renamed from: a */
    static final boolean[] f37637a = new boolean[1];

    /* renamed from: b */
    private static Dialog f37638b;

    /* renamed from: a */
    public static void m35117a(Activity activity, AbstractC10556h hVar, String str, String str2, String str3) {
        Dialog a = m35118a(activity, hVar);
        m35114a(a, activity, hVar, str, str2, str3);
        m35116a(a);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    private static void m35114a(Dialog dialog, Activity activity, AbstractC10556h hVar, String str, String str2, String str3) {
        char c;
        TextView textView = (TextView) dialog.findViewById(C8607R.C8610id.tv_title_center);
        TextView textView2 = (TextView) dialog.findViewById(C8607R.C8610id.tv_title_top);
        TextView textView3 = (TextView) dialog.findViewById(C8607R.C8610id.tv_title_bottom);
        TextView textView4 = (TextView) dialog.findViewById(C8607R.C8610id.tv_payment_des);
        TextView textView5 = (TextView) dialog.findViewById(C8607R.C8610id.tv_payment_amount);
        ImageView imageView = (ImageView) dialog.findViewById(C8607R.C8610id.img_title);
        ImageView imageView2 = (ImageView) dialog.findViewById(C8607R.C8610id.img_payment_code);
        switch (str.hashCode()) {
            case -1414960566:
                if (str.equals("alipay")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case -1352291591:
                if (str.equals("credit")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 3322:
                if (str.equals("hb")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case 3809:
                if (str.equals("wx")) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case 3016252:
                if (str.equals("bank")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case 115273022:
                if (str.equals("ysf_1")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 115273023:
                if (str.equals("ysf_2")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 115273024:
                if (str.equals("ysf_3")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 1727531901:
                if (str.equals("alipay_2")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 1984986705:
                if (str.equals("temporary")) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                textView.setVisibility(0);
                textView2.setVisibility(8);
                textView3.setVisibility(8);
                textView.setText(activity.getResources().getString(C8607R.string.pay_txt_use_cloud_flash_payment));
                textView4.setText(activity.getResources().getString(C8607R.string.pay_txt_use_cloud_flash_payment_des));
                if (!TextUtils.isEmpty(str2) && Double.parseDouble(str2) > 0.0d) {
                    textView5.setVisibility(0);
                    textView5.setText(C10709n.m36136a(C10709n.f36361c, str2 + "", activity.getResources().getString(C8607R.string.pay_txt_payment_amount)));
                }
                Glide.with(activity).asBitmap().load(Integer.valueOf(C8607R.C8609drawable.icon_cloud_flash_pay)).into(imageView);
                break;
            case 1:
                textView.setVisibility(0);
                textView2.setVisibility(8);
                textView3.setVisibility(8);
                textView.setText(activity.getResources().getString(C8607R.string.pay_txt_use_cloud_flash_payment));
                textView4.setText(activity.getResources().getString(C8607R.string.pay_txt_use_cloud_flash_payment_des));
                if (!TextUtils.isEmpty(str2) && Double.parseDouble(str2) > 0.0d) {
                    textView5.setVisibility(0);
                    textView5.setText(C10709n.m36136a(C10709n.f36361c, str2 + "", activity.getResources().getString(C8607R.string.pay_txt_payment_amount)));
                }
                Glide.with(activity).asBitmap().load(Integer.valueOf(C8607R.C8609drawable.icon_cloud_flash_pay)).into(imageView);
                break;
            case 2:
                textView.setVisibility(0);
                textView2.setVisibility(8);
                textView3.setVisibility(8);
                textView.setText(activity.getResources().getString(C8607R.string.pay_txt_use_cloud_flash_payment));
                textView4.setText(activity.getResources().getString(C8607R.string.pay_txt_use_cloud_flash_payment_des));
                if (!TextUtils.isEmpty(str2) && Double.parseDouble(str2) > 0.0d) {
                    textView5.setVisibility(0);
                    textView5.setText(C10709n.m36136a(C10709n.f36361c, str2 + "", activity.getResources().getString(C8607R.string.pay_txt_payment_amount)));
                }
                Glide.with(activity).asBitmap().load(Integer.valueOf(C8607R.C8609drawable.icon_cloud_flash_pay)).into(imageView);
                break;
            case 3:
                textView.setVisibility(0);
                textView2.setVisibility(8);
                textView3.setVisibility(8);
                textView.setText(activity.getResources().getString(C8607R.string.pay_txt_use_alipay_payment));
                textView4.setText(activity.getResources().getString(C8607R.string.pay_txt_use_alipay_payment_des));
                if (!TextUtils.isEmpty(str2) && Double.parseDouble(str2) > 0.0d) {
                    textView5.setVisibility(0);
                    textView5.setText(C10709n.m36136a(C10709n.f36361c, str2 + "", activity.getResources().getString(C8607R.string.pay_txt_payment_amount)));
                }
                Glide.with(activity).asBitmap().load(Integer.valueOf(C8607R.C8609drawable.pay_icon_zfb)).into(imageView);
                break;
            case 4:
                textView.setVisibility(0);
                textView2.setVisibility(8);
                textView3.setVisibility(8);
                textView.setText(activity.getResources().getString(C8607R.string.pay_txt_use_alipay_payment));
                textView4.setText(activity.getResources().getString(C8607R.string.pay_txt_use_alipay_payment_des));
                if (!TextUtils.isEmpty(str2) && Double.parseDouble(str2) > 0.0d) {
                    textView5.setVisibility(0);
                    textView5.setText(C10709n.m36136a(C10709n.f36361c, str2 + "", activity.getResources().getString(C8607R.string.pay_txt_payment_amount)));
                }
                Glide.with(activity).asBitmap().load(Integer.valueOf(C8607R.C8609drawable.pay_icon_zfb)).into(imageView);
                break;
            case 5:
                textView2.setText(activity.getResources().getString(C8607R.string.pay_txt_use_credit_payment));
                textView4.setText(activity.getResources().getString(C8607R.string.pay_txt_use_credit_payment_des));
                if (!TextUtils.isEmpty(str2) && Double.parseDouble(str2) > 0.0d) {
                    textView5.setVisibility(0);
                    textView5.setText(C10709n.m36136a(C10709n.f36361c, str2 + "", activity.getResources().getString(C8607R.string.pay_txt_payment_amount)));
                }
                Glide.with(activity).asBitmap().load(Integer.valueOf(C8607R.C8609drawable.icon_line_card)).into(imageView);
                break;
            case 6:
                textView2.setText(activity.getResources().getString(C8607R.string.pay_txt_use_huabei_payment));
                textView4.setText(activity.getResources().getString(C8607R.string.pay_txt_use_huabei_payment_des));
                textView5.setVisibility(8);
                Glide.with(activity).asBitmap().load(Integer.valueOf(C8607R.C8609drawable.icon_huabei)).into(imageView);
                if (!TextUtils.isEmpty(str2) && Double.parseDouble(str2) > 0.0d) {
                    textView5.setVisibility(0);
                    textView5.setText(C10709n.m36136a(C10709n.f36361c, str2 + "", activity.getResources().getString(C8607R.string.pay_txt_payment_amount)));
                    break;
                }
                break;
            case 7:
                textView2.setText(activity.getResources().getString(C8607R.string.pay_txt_use_official_payment));
                textView4.setText(activity.getResources().getString(C8607R.string.pay_txt_use_official_payment_des));
                textView5.setVisibility(8);
                Glide.with(activity).asBitmap().load(Integer.valueOf(C8607R.C8609drawable.icon_official)).into(imageView);
                break;
            case '\t':
                textView.setVisibility(0);
                textView2.setVisibility(8);
                textView3.setVisibility(8);
                textView.setText(activity.getResources().getString(C8607R.string.pay_txt_use_wx_payment));
                textView4.setText(activity.getResources().getString(C8607R.string.pay_txt_use_wx_payment_des));
                if (!TextUtils.isEmpty(str2) && Double.parseDouble(str2) > 0.0d) {
                    textView5.setVisibility(0);
                    textView5.setText(C10709n.m36136a(C10709n.f36361c, str2 + "", activity.getResources().getString(C8607R.string.pay_txt_payment_amount)));
                }
                Glide.with(activity).asBitmap().load(Integer.valueOf(C8607R.C8609drawable.pay_icon_wx)).into(imageView);
                break;
        }
        if (!TextUtils.isEmpty(str3)) {
            C8930b.m41332c(imageView2, str3, (RequestOptions) null);
        }
    }

    /* renamed from: a */
    private static Dialog m35118a(Activity activity, AbstractC10556h hVar) {
        Dialog dialog = f37638b;
        if (dialog != null) {
            dialog.dismiss();
            f37638b = null;
        }
        f37638b = new Dialog(activity, C8607R.style.Dialog_Fullscreen);
        m35115a(f37638b, activity, C8607R.color.black);
        f37638b.setContentView(C8607R.C8611layout.pay_agency_payment_type_dialog_layout);
        f37638b.setCancelable(true);
        f37638b.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.one.cucumber.widget.a.1
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                dialogInterface.dismiss();
            }
        });
        return f37638b;
    }

    /* renamed from: a */
    private static void m35116a(Dialog dialog) {
        dialog.getWindow().getAttributes();
        dialog.getWindow().setWindowAnimations(C8607R.style.AnimBottom);
        dialog.show();
    }

    /* renamed from: a */
    private static void m35115a(Dialog dialog, Activity activity, int i) {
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
