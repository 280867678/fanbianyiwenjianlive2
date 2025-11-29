package com.one.cucumber.widget;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.Guess;
import com.one.cucumber.entity.VideoDetail;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p292ui.video.AbstractC10556h;
import com.one.cucumber.recyclerview.BaseRecyclerViewAdapter;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class BriefIntroductionDialog {

    /* renamed from: a */
    public static Dialog f36953a;

    /* renamed from: c */
    private static ArrayList<Guess> f36955c;

    /* renamed from: d */
    private static ArrayList<Guess> f36956d;

    /* renamed from: f */
    private static int f36958f;

    /* renamed from: g */
    private static ActorViewAdapter<Guess> f36959g;

    /* renamed from: h */
    private static ArrayList<String> f36960h;

    /* renamed from: b */
    static final boolean[] f36954b = new boolean[1];

    /* renamed from: e */
    private static int f36957e = 1;

    /* renamed from: a */
    public static void m35601a(Activity activity, VideoDetail videoDetail, AbstractC10556h hVar) {
        f36955c = new ArrayList<>();
        f36956d = new ArrayList<>();
        f36960h = new ArrayList<>();
        f36959g = new ActorViewAdapter<>(activity, C8607R.C8611layout.item_detail);
        Dialog a = m35600a(activity, hVar);
        m35597a(a, videoDetail, activity);
        m35599a(a);
    }

    /* loaded from: classes4.dex */
    public static class ActorViewAdapter<Object> extends BaseRecyclerViewAdapter<Object> {

        /* renamed from: a */
        private Context f36966a;

        @Override // com.one.cucumber.recyclerview.BaseRecyclerViewAdapter
        /* renamed from: b */
        public void mo35595b(int i) {
        }

        public ActorViewAdapter(Context context, int i) {
            super(context, i);
            this.f36966a = context;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.one.cucumber.recyclerview.BaseRecyclerViewAdapter, com.chad.library.adapter.base.BaseQuickAdapter
        public void convert(BaseViewHolder baseViewHolder, Object obj) {
            super.convert(baseViewHolder, obj);
            VideoDetail.ActorListBean actorListBean = (VideoDetail.ActorListBean) obj;
            ((TextView) baseViewHolder.getView(C8607R.C8610id.actor_name)).setText(actorListBean.getNameCn());
            C8930b.m41341a((ImageView) baseViewHolder.getView(C8607R.C8610id.actor_img), actorListBean.getPhotoUrl(), C8607R.C8609drawable.video_head_default_img);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0125  */
    @android.annotation.SuppressLint({"SetTextI18n"})
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void m35597a(final android.app.Dialog r16, com.one.cucumber.entity.VideoDetail r17, final android.app.Activity r18) {
        /*
            Method dump skipped, instructions count: 349
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.one.cucumber.widget.BriefIntroductionDialog.m35597a(android.app.Dialog, com.one.cucumber.entity.VideoDetail, android.app.Activity):void");
    }

    /* renamed from: a */
    private static Dialog m35600a(Activity activity, AbstractC10556h hVar) {
        Dialog dialog = f36953a;
        if (dialog != null) {
            dialog.dismiss();
            f36953a = null;
            f36957e = 1;
        }
        f36953a = new Dialog(activity, C8607R.style.Dialog_Fullscreen);
        m35598a(f36953a, activity, C8607R.color.black);
        f36953a.setContentView(C8607R.C8611layout.dialog_brief_introducation_layout);
        f36953a.setCancelable(true);
        f36953a.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.one.cucumber.widget.BriefIntroductionDialog.3
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                dialogInterface.dismiss();
            }
        });
        return f36953a;
    }

    /* renamed from: a */
    private static void m35599a(Dialog dialog) {
        dialog.getWindow().getAttributes();
        dialog.getWindow().setWindowAnimations(C8607R.style.AnimBottom);
        dialog.show();
    }

    /* renamed from: a */
    private static void m35598a(Dialog dialog, Activity activity, int i) {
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
    public static void m35602a() {
        Dialog dialog = f36953a;
        if (dialog != null) {
            dialog.dismiss();
            f36953a = null;
            f36957e = 1;
        }
    }
}
