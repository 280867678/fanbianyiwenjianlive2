package com.slzhibo.library.p018ui.activity.mylive;

import android.content.Context;
import android.os.Bundle;
import android.support.p001v4.content.ContextCompat;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.p018ui.activity.mylive.AnchorGradeActivity;
import com.slzhibo.library.p018ui.view.custom.AnchorGradeView;
import com.slzhibo.library.p018ui.view.widget.StateView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import p067e.p304t.p305a.p316h.p327e.AnchorGradePresenter;
import p067e.p304t.p305a.p316h.p328f.p341g.IAnchorGradeView;

/* renamed from: com.slzhibo.library.ui.activity.mylive.AnchorGradeActivity */
/* loaded from: classes2.dex */
public class AnchorGradeActivity extends BaseActivity<AnchorGradePresenter> implements IAnchorGradeView {

    /* renamed from: n */
    public TextView f5190n;

    /* renamed from: o */
    public TextView f5191o;

    /* renamed from: p */
    public TextView f5192p;

    /* renamed from: q */
    public TextView f5193q;

    /* renamed from: r */
    public ImageView f5194r;

    /* renamed from: s */
    public AnchorGradeView f5195s;

    /* renamed from: t */
    public AnchorGradeView f5196t;

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: B */
    public int mo17093B() {
        return R$layout.fq_activity_anchor_grade;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: G */
    public void mo17092G() {
        super.mo17092G();
        this.f4604f.setOnRetryClickListener(new StateView.AbstractC2856e() { // from class: e.t.a.h.a.c.a
            @Override // com.slzhibo.library.p018ui.view.widget.StateView.AbstractC2856e
            /* renamed from: a */
            public final void mo3390a() {
                AnchorGradeActivity.this.m17636h0();
            }
        });
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: Q */
    public View mo17146Q() {
        return findViewById(R$id.fl_content_view);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IAnchorGradeView
    /* renamed from: b */
    public void mo3161b(AnchorEntity anchorEntity) {
        if (anchorEntity != null) {
            Context context = this.f4601c;
            GlideUtils.loadAvatar(context, this.f5194r, anchorEntity.avatar, 6, ContextCompat.getColor(context, R$color.fq_colorWhite));
            this.f5190n.setText(anchorEntity.nickname);
            this.f5191o.setText(m17638e(anchorEntity));
            this.f5192p.setText(m17639d(anchorEntity));
            this.f5193q.setText(m17637f(anchorEntity));
            if (AppUtils.isMaxGradeForAnchor(anchorEntity.expGrade)) {
                this.f5196t.setVisibility(4);
                this.f5195s.m16616a(m17635j(String.valueOf(30)));
            } else {
                this.f5196t.setVisibility(0);
                this.f5195s.m16616a(m17635j(anchorEntity.expGrade));
            }
            this.f5196t.m16616a(m17634k(anchorEntity.expGrade));
        }
    }

    /* renamed from: d */
    public final String m17639d(AnchorEntity anchorEntity) {
        return AppUtils.isMaxGradeForAnchor(anchorEntity.expGrade) ? getString(R$string.fq_my_live_grade_current_exp, new Object[]{String.valueOf(30), AppUtils.formatExp(anchorEntity.exp)}) : getString(R$string.fq_my_live_grade_current_exp, new Object[]{AppUtils.formatExpGrade(anchorEntity.expGrade), AppUtils.formatExp(anchorEntity.exp)});
    }

    /* renamed from: e */
    public final String m17638e(AnchorEntity anchorEntity) {
        if (AppUtils.isMaxGradeForAnchor(anchorEntity.expGrade)) {
            return getString(R$string.fq_my_live_grade_current_next_exp_tips, new Object[]{String.valueOf(anchorEntity.exp)});
        }
        int string2int = NumberUtils.string2int(anchorEntity.nextGradeExp, 0) - NumberUtils.string2int(anchorEntity.exp, 0);
        if (string2int < 0) {
            string2int = Math.abs(string2int);
        }
        return getString(R$string.fq_my_live_grade_next_exp_tips, new Object[]{String.valueOf(string2int), String.valueOf(m17634k(anchorEntity.expGrade))});
    }

    /* renamed from: f */
    public final String m17637f(AnchorEntity anchorEntity) {
        if (AppUtils.isMaxGradeForAnchor(anchorEntity.expGrade)) {
            return "";
        }
        return getString(R$string.fq_my_live_grade_current_exp, new Object[]{String.valueOf(m17634k(anchorEntity.expGrade)), AppUtils.formatExp(anchorEntity.nextGradeExp)});
    }

    /* renamed from: h0 */
    public /* synthetic */ void m17636h0() {
        ((AnchorGradePresenter) this.f4602d).m3878a(this.f4604f, true);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        m18395i(R$string.fq_my_live_anchor_grade);
        this.f5190n = (TextView) findViewById(R$id.tv_nick_name);
        this.f5191o = (TextView) findViewById(R$id.tv_experience);
        this.f5192p = (TextView) findViewById(R$id.tv_current_lv);
        this.f5193q = (TextView) findViewById(R$id.tv_next_lv);
        this.f5194r = (ImageView) findViewById(R$id.iv_avatar);
        this.f5195s = (AnchorGradeView) findViewById(R$id.current_grade_view);
        this.f5196t = (AnchorGradeView) findViewById(R$id.next_grade_view);
        ((AnchorGradePresenter) this.f4602d).m3878a(this.f4604f, true);
    }

    /* renamed from: j */
    public final int m17635j(String str) {
        return NumberUtils.string2int(AppUtils.formatExpGrade(str), 1);
    }

    /* renamed from: k */
    public final int m17634k(String str) {
        int j = m17635j(str) + 1;
        if (j > 30) {
            return 30;
        }
        return j;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: z  reason: avoid collision after fix types in other method */
    public AnchorGradePresenter mo17085z() {
        return new AnchorGradePresenter(this.f4601c, this);
    }
}
