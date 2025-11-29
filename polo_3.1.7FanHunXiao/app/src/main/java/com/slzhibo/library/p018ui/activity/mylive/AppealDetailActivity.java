package com.slzhibo.library.p018ui.activity.mylive;

import android.content.Intent;
import android.os.Bundle;
import android.support.p001v4.content.ContextCompat;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.AppealInfoEntity;
import com.slzhibo.library.p018ui.activity.mylive.AppealDetailActivity;
import com.slzhibo.library.p018ui.adapter.AppealHistoryAdapter;
import com.slzhibo.library.p018ui.view.dialog.base.BaseDialogBuilder;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import p067e.p304t.p305a.p316h.p327e.AppealDetailPresenter;
import p067e.p304t.p305a.p316h.p328f.p341g.IAppealInfoView;
import p067e.p304t.p305a.p432i.C5991i;

/* renamed from: com.slzhibo.library.ui.activity.mylive.AppealDetailActivity */
/* loaded from: classes2.dex */
public class AppealDetailActivity extends BaseActivity<AppealDetailPresenter> implements IAppealInfoView {

    /* renamed from: n */
    public String f5197n;

    /* renamed from: o */
    public ImageView[] f5198o = new ImageView[3];

    /* renamed from: p */
    public TextView f5199p;

    /* renamed from: q */
    public int f5200q;

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: B */
    public int mo17093B() {
        return R$layout.fq_activity_appeal_detail;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IAppealInfoView
    /* renamed from: L */
    public void mo3146L() {
        m18393j(R$string.fq_hd_cancel_appeal_failure);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: Q */
    public View mo17146Q() {
        return findViewById(R$id.fl_content_view);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IAppealInfoView
    /* renamed from: X */
    public void mo3145X() {
        m18393j(R$string.fq_hd_cancel_appeal_success);
        finish();
    }

    /* renamed from: a */
    public /* synthetic */ void m17633a(View view) {
        BaseDialogBuilder baseDialogBuilder = new BaseDialogBuilder();
        baseDialogBuilder.m14674c(R$string.fq_hd_cancel_appeal);
        baseDialogBuilder.m14679a(R$string.fq_hd_cancel_appeal_content);
        baseDialogBuilder.m14676b(R$string.fq_hd_sure_submit);
        baseDialogBuilder.m14678a(new View.OnClickListener() { // from class: e.t.a.h.a.c.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AppealDetailActivity.this.m17632b(view2);
            }
        });
        baseDialogBuilder.m14680a().show(getSupportFragmentManager());
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IAppealInfoView
    /* renamed from: b */
    public void mo3143b(int i, String str) {
    }

    /* renamed from: b */
    public /* synthetic */ void m17632b(View view) {
        ((AppealDetailPresenter) this.f4602d).m3844a(this.f5197n);
    }

    /* renamed from: h0 */
    public final void m17630h0() {
        ((AppealDetailPresenter) this.f4602d).m3846a(this.f4604f, this.f5197n, true);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        Intent intent = getIntent();
        this.f5197n = intent.getStringExtra(ConstantUtils.RESULT_ID);
        this.f5200q = intent.getIntExtra(ConstantUtils.RESULT_FLAG, 0);
        if (m17628k(this.f5200q)) {
            m18416a(R$string.fq_hd_appeal_detail, R$string.fq_hd_cancel_appeal, new View.OnClickListener() { // from class: e.t.a.h.a.c.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AppealDetailActivity.this.m17633a(view);
                }
            });
        } else {
            m18395i(R$string.fq_hd_appeal_detail);
        }
        findViewById(R$id.et_appeal_content).setVisibility(8);
        findViewById(R$id.tv_current_max_length).setVisibility(8);
        findViewById(R$id.tv_appeal_tip).setVisibility(8);
        findViewById(R$id.tv_submit_appeal).setVisibility(8);
        this.f5199p = (TextView) findViewById(R$id.tv_placeholder_tip);
        this.f5199p.setVisibility(0);
        this.f5198o[0] = (ImageView) findViewById(R$id.iv_appeal_img0);
        this.f5198o[0].setImageResource(R$drawable.fq_hd_ic_no_img_placeholder);
        this.f5198o[1] = (ImageView) findViewById(R$id.iv_appeal_img1);
        this.f5198o[2] = (ImageView) findViewById(R$id.iv_appeal_img2);
        m17630h0();
    }

    /* renamed from: j */
    public final String m17629j(String str) {
        if ("1".equals(str)) {
            return getString(R$string.fq_hd_gift_lottery);
        }
        return getString(R$string.fq_hd_gift_lottery);
    }

    /* renamed from: k */
    public final boolean m17628k(int i) {
        return i == 1 || i == 2;
    }

    /* renamed from: b */
    public final boolean m17631b(AppealInfoEntity appealInfoEntity) {
        return (appealInfoEntity.getImage1() != null && !appealInfoEntity.getImage1().isEmpty()) || (appealInfoEntity.getImage2() != null && !appealInfoEntity.getImage2().isEmpty()) || (appealInfoEntity.getImage3() != null && !appealInfoEntity.getImage3().isEmpty());
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: z  reason: avoid collision after fix types in other method */
    public AppealDetailPresenter mo17085z() {
        return new AppealDetailPresenter(this.f4601c, this);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IAppealInfoView
    /* renamed from: a */
    public void mo3144a(AppealInfoEntity appealInfoEntity) {
        ((TextView) findViewById(R$id.tv_prize_name)).setText(appealInfoEntity.getPrizeName());
        ((TextView) findViewById(R$id.tv_live_name)).setText(appealInfoEntity.getLiveId());
        ((TextView) findViewById(R$id.tv_winning_time)).setText(C5991i.m1479c(appealInfoEntity.getWinningTime(), "yyyy-MM-dd HH:mm"));
        ((TextView) findViewById(R$id.tv_live_draw_type)).setText(m17629j(appealInfoEntity.getLiveDrawType()));
        ((TextView) findViewById(R$id.tv_user_name)).setText(getString(R$string.fq_hd_name_id, new Object[]{appealInfoEntity.getAnchorName(), appealInfoEntity.getAnchorOpenId()}));
        TextView textView = (TextView) findViewById(R$id.tv_appeal_status);
        textView.setText(AppealHistoryAdapter.m17076a(this.f4601c, appealInfoEntity.getAppealStatus()));
        textView.setTextColor(ContextCompat.getColor(this.f4601c, AppealHistoryAdapter.m17077a(appealInfoEntity.getAppealStatus())));
        ((TextView) findViewById(R$id.tv_appeal_desc)).setText(appealInfoEntity.getAppealDesc());
        if (m17631b(appealInfoEntity)) {
            this.f5199p.setVisibility(8);
        }
        if (appealInfoEntity.getImage1() != null && !appealInfoEntity.getImage1().isEmpty()) {
            GlideUtils.loadRoundCornersImage(this.f4601c, (ImageView) findViewById(R$id.iv_appeal_img0), appealInfoEntity.getImage1(), 4);
        }
        if (appealInfoEntity.getImage2() != null && !appealInfoEntity.getImage2().isEmpty()) {
            GlideUtils.loadRoundCornersImage(this.f4601c, (ImageView) findViewById(R$id.iv_appeal_img1), appealInfoEntity.getImage2(), 4);
        }
        if (appealInfoEntity.getImage3() != null && !appealInfoEntity.getImage3().isEmpty()) {
            GlideUtils.loadRoundCornersImage(this.f4601c, (ImageView) findViewById(R$id.iv_appeal_img2), appealInfoEntity.getImage3(), 4);
        }
    }
}
