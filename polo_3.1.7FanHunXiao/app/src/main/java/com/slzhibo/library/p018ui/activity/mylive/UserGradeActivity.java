package com.slzhibo.library.p018ui.activity.mylive;

import android.os.Bundle;
import android.text.Html;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.p018ui.view.widget.StateView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import java.text.NumberFormat;
import p067e.p304t.p305a.p316h.p327e.UserGradePresenter;
import p067e.p304t.p305a.p316h.p328f.p341g.IUserGradeView;

/* renamed from: com.slzhibo.library.ui.activity.mylive.UserGradeActivity */
/* loaded from: classes2.dex */
public class UserGradeActivity extends BaseActivity<UserGradePresenter> implements IUserGradeView {

    /* renamed from: n */
    public ImageView f5408n;

    /* renamed from: o */
    public ImageView f5409o;

    /* renamed from: p */
    public TextView f5410p;

    /* renamed from: q */
    public TextView f5411q;

    /* renamed from: r */
    public TextView f5412r;

    /* renamed from: s */
    public TextView f5413s;

    /* renamed from: t */
    public TextView f5414t;

    /* renamed from: u */
    public LinearLayout f5415u;

    /* renamed from: v */
    public ProgressBar f5416v;

    /* renamed from: com.slzhibo.library.ui.activity.mylive.UserGradeActivity$a */
    /* loaded from: classes2.dex */
    public class C2162a implements StateView.AbstractC2856e {
        public C2162a() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.StateView.AbstractC2856e
        /* renamed from: a */
        public void mo3390a() {
            ((UserGradePresenter) UserGradeActivity.this.f4602d).m3881a(UserGradeActivity.this.f4604f, true);
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: B */
    public int mo17093B() {
        return R$layout.fq_activity_user_grade;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: G */
    public void mo17092G() {
        super.mo17092G();
        this.f4604f.setOnRetryClickListener(new C2162a());
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: Q */
    public View mo17146Q() {
        return findViewById(R$id.fl_content_view);
    }

    /* renamed from: c */
    public final String m17355c(UserEntity userEntity) {
        int string2int = NumberUtils.string2int(userEntity.nextGradeExp, 0) - NumberUtils.string2int(userEntity.exp, 0);
        if (string2int < 0) {
            string2int = Math.abs(string2int);
        }
        return m17354d(userEntity) ? getString(R$string.fq_my_live_grade_current_experience_tips, new Object[]{String.valueOf(userEntity.exp)}) : getString(R$string.fq_my_live_grade_experience_tips, new Object[]{String.valueOf(string2int), String.valueOf(m17351k(userEntity.expGrade))});
    }

    /* renamed from: d */
    public final boolean m17354d(UserEntity userEntity) {
        return m17353j(userEntity.expGrade) >= 120;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        m18395i(R$string.fq_my_live_user_grade);
        this.f5408n = (ImageView) findViewById(R$id.iv_avatar);
        this.f5409o = (ImageView) findViewById(R$id.iv_grade);
        this.f5410p = (TextView) findViewById(R$id.tv_nick_name);
        this.f5411q = (TextView) findViewById(R$id.tv_grade);
        this.f5412r = (TextView) findViewById(R$id.tv_experience);
        this.f5413s = (TextView) findViewById(R$id.tv_lv);
        this.f5414t = (TextView) findViewById(R$id.tv_percentage);
        this.f5415u = (LinearLayout) findViewById(R$id.rl_grade_bg);
        this.f5416v = (ProgressBar) findViewById(R$id.progressBar);
        ((TextView) findViewById(R$id.tv_send_gift_tips)).setText(getString(R$string.fq_my_live_send_gift_tips, new Object[]{AppUtils.getLiveMoneyUnitStr(this.f4601c)}));
        ((UserGradePresenter) this.f4602d).m3881a(this.f4604f, true);
    }

    /* renamed from: j */
    public final int m17353j(String str) {
        return NumberUtils.string2int(AppUtils.formatExpGrade(str), 1);
    }

    /* renamed from: k */
    public final void m17352k(int i) {
        AppUtils.formatTvNumTypeface(this.f4601c, this.f5411q, "");
        this.f5411q.setText(String.valueOf(i));
        this.f5415u.setBackgroundResource(AppUtils.getUserGradeBackgroundResource(false, i));
        this.f5409o.setImageResource(AppUtils.getUserGradeIconResource(false, i));
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IUserGradeView
    /* renamed from: a */
    public void mo3172a(UserEntity userEntity) {
        GlideUtils.loadAvatar(this.f4601c, this.f5408n, userEntity.avatar, R$drawable.fq_ic_placeholder_avatar_white);
        this.f5410p.setText(userEntity.name);
        this.f5412r.setText(Html.fromHtml(m17355c(userEntity)));
        this.f5413s.setText(String.format(getString(R$string.fq_lv), AppUtils.formatExpGrade(userEntity.expGrade)));
        this.f5416v.setMax(NumberUtils.string2int(userEntity.nextGradeExp, 100));
        this.f5416v.setProgress(NumberUtils.string2int(userEntity.exp, 1));
        m17352k(NumberUtils.string2int(AppUtils.formatExpGrade(userEntity.expGrade)));
        if (m17354d(userEntity)) {
            this.f5414t.setText("∞");
            return;
        }
        NumberFormat percentInstance = NumberFormat.getPercentInstance();
        percentInstance.setMinimumFractionDigits(1);
        double string2Double = NumberUtils.string2Double(userEntity.exp) / NumberUtils.string2Double(userEntity.nextGradeExp);
        if (Double.isNaN(string2Double) || Double.isInfinite(string2Double)) {
            this.f5414t.setText("0%");
        } else if (this.f5416v.getProgress() >= this.f5416v.getMax()) {
            this.f5414t.setText("100%");
        } else {
            this.f5414t.setText(percentInstance.format(string2Double));
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: z  reason: avoid collision after fix types in other method */
    public UserGradePresenter mo17085z() {
        return new UserGradePresenter(this.f4601c, this);
    }

    /* renamed from: k */
    public final int m17351k(String str) {
        int j = m17353j(str) + 1;
        if (j > 120) {
            return 120;
        }
        return j;
    }
}
