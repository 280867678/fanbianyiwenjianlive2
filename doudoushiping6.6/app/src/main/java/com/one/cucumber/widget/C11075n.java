package com.one.cucumber.widget;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.ADBean;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p287g.C8967c;
import com.one.cucumber.p290i.C8987b;

/* renamed from: com.one.cucumber.widget.n */
/* loaded from: classes4.dex */
public class C11075n {

    /* renamed from: a */
    private static volatile C11075n f37890a;

    /* renamed from: com.one.cucumber.widget.n$a */
    /* loaded from: classes4.dex */
    public interface AbstractC11079a {
        /* renamed from: a */
        void mo34782a();

        /* renamed from: a */
        void mo34781a(ADBean aDBean);
    }

    private C11075n() {
    }

    /* renamed from: a */
    public static C11075n m34787a() {
        if (f37890a == null) {
            synchronized (C11075n.class) {
                if (f37890a == null) {
                    f37890a = new C11075n();
                }
            }
        }
        return f37890a;
    }

    /* renamed from: a */
    public void m34786a(Activity activity, final ADBean aDBean, final AbstractC11079a aVar) {
        final Dialog a = m34785a(activity, aVar);
        m34784a(a);
        ImageView imageView = (ImageView) a.findViewById(C8607R.C8610id.iv_photo);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.widget.n.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AbstractC11079a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.mo34781a(aDBean);
                }
                Dialog dialog = a;
                if (dialog != null && dialog.isShowing()) {
                    a.dismiss();
                }
            }
        });
        C8930b.m41336b(imageView, aDBean.getThumbnail());
        ((ImageView) a.findViewById(C8607R.C8610id.iv_close)).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.widget.n.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Dialog dialog = a;
                if (dialog != null && dialog.isShowing()) {
                    a.dismiss();
                    C8967c.m41225a(C8987b.C8997c.C8998a.f29677c);
                }
            }
        });
    }

    /* renamed from: a */
    private Dialog m34785a(Activity activity, final AbstractC11079a aVar) {
        Dialog dialog = new Dialog(activity, C8607R.style.Dialog_Fullscreen);
        m34783a(dialog, activity, C8607R.color.black);
        dialog.setContentView(C8607R.C8611layout.dialog_masking_photo);
        dialog.setCancelable(false);
        dialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.one.cucumber.widget.n.3
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                AbstractC11079a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.mo34782a();
                }
            }
        });
        return dialog;
    }

    /* renamed from: a */
    private void m34784a(Dialog dialog) {
        dialog.getWindow().setWindowAnimations(C8607R.style.AnimBottom);
        if (!dialog.isShowing()) {
            dialog.show();
        }
    }

    /* renamed from: a */
    private void m34783a(Dialog dialog, Activity activity, int i) {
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
