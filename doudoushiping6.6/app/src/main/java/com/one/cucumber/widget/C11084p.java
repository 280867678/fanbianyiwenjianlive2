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
import com.one.cucumber.C8932e;
import com.one.cucumber.entity.AmountBalanceBean;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.p287g.C8967c;
import com.one.cucumber.p290i.C8987b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.pay.wallet.WalletActivity;
import com.one.cucumber.p292ui.video.AbstractC10556h;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10724x;

/* renamed from: com.one.cucumber.widget.p */
/* loaded from: classes4.dex */
public class C11084p {

    /* renamed from: a */
    static final boolean[] f37905a = new boolean[1];

    /* renamed from: b */
    private static Dialog f37906b;

    /* renamed from: a */
    public static void m34772a(Activity activity, AmountBalanceBean amountBalanceBean, int i, String str, int i2, int i3, int i4, AbstractC10556h hVar, AbstractC10556h hVar2, boolean z) {
        Dialog a = m34773a(activity);
        m34769a(a, activity, amountBalanceBean, i, str, i2, i3, i4, hVar, hVar2, z);
        m34771a(a);
    }

    /* renamed from: a */
    private static void m34769a(final Dialog dialog, final Activity activity, AmountBalanceBean amountBalanceBean, final int i, final String str, final int i2, int i3, int i4, final AbstractC10556h hVar, final AbstractC10556h hVar2, boolean z) {
        ImageView imageView = (ImageView) dialog.findViewById(C8607R.C8610id.img_close);
        if (z) {
            imageView.setVisibility(0);
        }
        TextView textView = (TextView) dialog.findViewById(C8607R.C8610id.tv_price);
        TextView textView2 = (TextView) dialog.findViewById(C8607R.C8610id.tv_balance_name);
        TextView textView3 = (TextView) dialog.findViewById(C8607R.C8610id.tv_confirm);
        ((TextView) dialog.findViewById(C8607R.C8610id.tv_my_balance)).setText(C10724x.m35990c(amountBalanceBean.getConsumerBalance()));
        UserInfoBean l = C10633an.m36595a().m36558l();
        boolean z2 = true;
        if (l == null || l.getIsExpired() != 1) {
            if (i4 <= Integer.valueOf(amountBalanceBean.getConsumerBalance()).intValue()) {
                z2 = false;
            }
            textView.setText(C10724x.m35990c(i4) + "元");
        } else {
            if (i3 <= Integer.valueOf(amountBalanceBean.getConsumerBalance()).intValue()) {
                z2 = false;
            }
            textView.setText(C10724x.m35990c(i3) + "元");
        }
        final boolean z3 = z2;
        if (z3) {
            textView2.setText("我的余额不足");
            textView3.setText(C8987b.C9021h.C9022a.f29731g);
            textView2.setTextColor(activity.getResources().getColor(C8607R.color.remind));
        } else {
            textView2.setText("我的余额");
            textView2.setTextColor(activity.getResources().getColor(C8607R.color.dd_black_title));
            textView3.setText(activity.getResources().getString(C8607R.string.confirm_payment));
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.widget.p.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AbstractC10556h hVar3 = AbstractC10556h.this;
                if (hVar3 != null) {
                    hVar3.refreshAction(true);
                }
                dialog.dismiss();
            }
        });
        dialog.findViewById(C8607R.C8610id.tv_confirm).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.widget.p.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                String str2 = "短视频";
                if (z3) {
                    WalletActivity.m38330a(activity);
                    if (i2 == 3) {
                        String[] strArr = new String[3];
                        strArr[0] = C9025c.C9044an.C9048d.f29849e;
                        if (i2 != 9) {
                            str2 = "长视频";
                        }
                        strArr[1] = str2;
                        strArr[2] = i + C10724x.m35987d(str);
                        C8932e.m41311a("视频详情", "购买影片", strArr);
                        C8967c.m41225a(C8987b.C9021h.C9022a.f29731g);
                    }
                } else {
                    AbstractC10556h hVar3 = hVar;
                    if (hVar3 != null) {
                        hVar3.refreshAction(true);
                        String[] strArr2 = new String[3];
                        strArr2[0] = C9025c.C9044an.C9048d.f29848d;
                        if (i2 != 9) {
                            str2 = "长视频";
                        }
                        strArr2[1] = str2;
                        strArr2[2] = i + C10724x.m35987d(str);
                        C8932e.m41311a("视频详情", "购买影片", strArr2);
                        C8967c.m41225a(C8987b.C9021h.C9022a.f29730f);
                    }
                }
                dialog.dismiss();
            }
        });
        dialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.one.cucumber.widget.p.3
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                AbstractC10556h hVar3 = AbstractC10556h.this;
                if (hVar3 != null) {
                    hVar3.refreshAction(true);
                }
            }
        });
    }

    /* renamed from: a */
    private static Dialog m34773a(Activity activity) {
        Dialog dialog = f37906b;
        if (dialog != null) {
            dialog.dismiss();
            f37906b = null;
        }
        f37906b = new Dialog(activity, C8607R.style.Dialog_Fullscreen);
        m34770a(f37906b, activity, C8607R.color.black);
        f37906b.setContentView(C8607R.C8611layout.dialog_pay_mov_price_layout);
        f37906b.setCancelable(true);
        f37906b.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.one.cucumber.widget.p.4
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                dialogInterface.dismiss();
            }
        });
        return f37906b;
    }

    /* renamed from: a */
    private static void m34771a(Dialog dialog) {
        dialog.getWindow().getAttributes();
        dialog.getWindow().setWindowAnimations(C8607R.style.AnimBottom);
        dialog.show();
    }

    /* renamed from: a */
    private static void m34770a(Dialog dialog, Activity activity, int i) {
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
