package com.one.cucumber.widget;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Build;
import android.view.View;
import android.view.Window;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.entity.CommunityBean;
import com.one.cucumber.entity.event.RefreshUploadVideosEvent;
import com.one.cucumber.entity.notification.FansBean;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.video.AbstractC10556h;
import com.one.cucumber.utils.C10724x;
import de.greenrobot.event.EventBus;

/* renamed from: com.one.cucumber.widget.y */
/* loaded from: classes4.dex */
public class C11133y {

    /* renamed from: a */
    public static Dialog f38065a;

    /* renamed from: b */
    static final boolean[] f38066b = new boolean[1];

    /* renamed from: c */
    private static int f38067c = 1;

    /* renamed from: d */
    private static int f38068d;

    /* renamed from: e */
    private static int f38069e;

    /* renamed from: a */
    public static void m34551a(Activity activity, CommunityBean communityBean, int i, AbstractC10556h hVar) {
        f38069e = i;
        if (communityBean != null) {
            Dialog a = m34552a(activity);
            m34548a(a, communityBean, f38069e, hVar, activity);
            m34550a(a);
        }
    }

    /* renamed from: a */
    private static void m34548a(final Dialog dialog, final CommunityBean communityBean, final int i, AbstractC10556h hVar, final Activity activity) {
        dialog.findViewById(C8607R.C8610id.tv_remove_concerns).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.widget.y.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C8932e.m41311a("首页", C9025c.C9089w.C9091b.f29993a, C9025c.C9089w.C9091b.f30003k, CommunityBean.this.getId() + C10724x.m35987d(CommunityBean.this.getTitle()));
                FansBean fansBean = new FansBean();
                fansBean.setType(0);
                fansBean.setMyInviteCode(CommunityBean.this.getMyInviteCode());
                fansBean.setIcon(CommunityBean.this.getIcon());
                fansBean.setName(CommunityBean.this.getAliasName());
                EventBus.getDefault().post(new RefreshUploadVideosEvent(fansBean, i));
                dialog.dismiss();
            }
        });
        if (communityBean.getType() == 7 || communityBean.getType() == 8 || communityBean.getType() == 9) {
            dialog.findViewById(C8607R.C8610id.tv_report_video).setVisibility(0);
        }
        dialog.findViewById(C8607R.C8610id.tv_report_video).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.widget.y.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C8932e.m41311a("首页", C9025c.C9089w.C9091b.f29993a, C9025c.C9089w.C9091b.f30002j, CommunityBean.this.getId() + C10724x.m35987d(CommunityBean.this.getTitle()));
                C11109s.m34608a(activity, CommunityBean.this, i);
                dialog.dismiss();
            }
        });
        dialog.findViewById(C8607R.C8610id.tv_cancel).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.widget.y.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C8932e.m41311a("首页", C9025c.C9089w.C9091b.f29993a, C9025c.C9089w.C9091b.f30004l, CommunityBean.this.getId() + C10724x.m35987d(CommunityBean.this.getTitle()));
                dialog.dismiss();
            }
        });
    }

    /* renamed from: a */
    private static Dialog m34552a(Activity activity) {
        Dialog dialog = f38065a;
        if (dialog != null) {
            dialog.dismiss();
            f38065a = null;
            f38067c = 1;
        }
        f38065a = new Dialog(activity, C8607R.style.Dialog_Fullscreen);
        m34549a(f38065a, activity, C8607R.color.black);
        f38065a.setContentView(C8607R.C8611layout.dialog_upload_video_more_layout);
        f38065a.setCancelable(true);
        f38065a.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.one.cucumber.widget.y.4
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                dialogInterface.dismiss();
            }
        });
        return f38065a;
    }

    /* renamed from: a */
    private static void m34550a(Dialog dialog) {
        dialog.getWindow().getAttributes();
        dialog.getWindow().setWindowAnimations(C8607R.style.AnimBottom);
        dialog.show();
    }

    /* renamed from: a */
    private static void m34549a(Dialog dialog, Activity activity, int i) {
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
    public static void m34553a() {
        Dialog dialog = f38065a;
        if (dialog != null) {
            dialog.dismiss();
            f38065a = null;
            f38067c = 1;
        }
    }
}
