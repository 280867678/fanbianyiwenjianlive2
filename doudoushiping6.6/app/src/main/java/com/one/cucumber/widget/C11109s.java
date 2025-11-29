package com.one.cucumber.widget;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Build;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.CommunityBean;
import com.one.cucumber.entity.event.ReportVideosEvent;
import com.one.cucumber.p280d.C8930b;
import de.greenrobot.event.EventBus;
import java.util.Arrays;

/* renamed from: com.one.cucumber.widget.s */
/* loaded from: classes4.dex */
public class C11109s {

    /* renamed from: b */
    private static Dialog f38026b;

    /* renamed from: a */
    static final boolean[] f38025a = new boolean[1];

    /* renamed from: c */
    private static int[] f38027c = {0};

    /* renamed from: a */
    public static void m34608a(Activity activity, CommunityBean communityBean, int i) {
        Dialog a = m34609a(activity);
        m34605a(a, activity, communityBean, i);
        m34607a(a);
    }

    /* renamed from: a */
    private static void m34605a(final Dialog dialog, Activity activity, final CommunityBean communityBean, int i) {
        String[] strArr = {activity.getString(C8607R.string.career_type3_child1), activity.getString(C8607R.string.horror_horror), activity.getString(C8607R.string.reactionary), activity.getString(C8607R.string.fraudulent_or_malicious_marketing), activity.getString(C8607R.string.title_exaggeration), activity.getString(C8607R.string.plagiarism)};
        RecyclerView recyclerView = (RecyclerView) dialog.findViewById(C8607R.C8610id.recycler_reasons);
        recyclerView.setLayoutManager(new LinearLayoutManager(activity, 1, false));
        final BaseQuickAdapter<String, BaseViewHolder> baseQuickAdapter = new BaseQuickAdapter<String, BaseViewHolder>(C8607R.C8611layout.item_reasons_reporting, Arrays.asList(strArr)) { // from class: com.one.cucumber.widget.s.1
            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public void convert(BaseViewHolder baseViewHolder, String str) {
                if (str != null) {
                    ImageView imageView = (ImageView) baseViewHolder.itemView.findViewById(C8607R.C8610id.img_reason);
                    ((TextView) baseViewHolder.itemView.findViewById(C8607R.C8610id.tv_reason)).setText(str);
                    if (C11109s.f38027c[0] == baseViewHolder.getAdapterPosition()) {
                        C8930b.m41347a(imageView, C8607R.C8609drawable.common_icon_selected_circle_yellow);
                    } else {
                        C8930b.m41347a(imageView, C8607R.color.transparent);
                    }
                }
            }
        };
        baseQuickAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.one.cucumber.widget.s.2
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter2, View view, int i2) {
                C11109s.f38027c[0] = i2;
                BaseQuickAdapter.this.notifyDataSetChanged();
            }
        });
        recyclerView.setAdapter(baseQuickAdapter);
        dialog.findViewById(C8607R.C8610id.tv_confirm).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.widget.s.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                EventBus.getDefault().post(new ReportVideosEvent(CommunityBean.this.getId(), C11109s.f38027c[0]));
                dialog.dismiss();
            }
        });
        dialog.findViewById(C8607R.C8610id.tv_cancel).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.widget.s.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                dialog.dismiss();
            }
        });
        dialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.one.cucumber.widget.s.5
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
            }
        });
    }

    /* renamed from: a */
    private static Dialog m34609a(Activity activity) {
        Dialog dialog = f38026b;
        if (dialog != null) {
            dialog.dismiss();
            f38026b = null;
        }
        f38026b = new Dialog(activity, C8607R.style.Dialog_Fullscreen);
        m34606a(f38026b, activity, C8607R.color.black);
        f38026b.setContentView(C8607R.C8611layout.dialog_reasons_reporting);
        f38026b.setCancelable(true);
        f38026b.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.one.cucumber.widget.s.6
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                dialogInterface.dismiss();
            }
        });
        return f38026b;
    }

    /* renamed from: a */
    private static void m34607a(Dialog dialog) {
        dialog.getWindow().getAttributes();
        dialog.getWindow().setWindowAnimations(C8607R.style.AnimBottom);
        dialog.show();
    }

    /* renamed from: a */
    private static void m34606a(Dialog dialog, Activity activity, int i) {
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
