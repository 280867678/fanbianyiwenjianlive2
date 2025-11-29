package com.slzhibo.library.p018ui.activity.shelf;

import android.content.Intent;
import android.os.Bundle;
import android.support.p001v4.content.ContextCompat;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.HJShopEntity;
import com.slzhibo.library.p018ui.activity.home.WebViewActivity;
import com.slzhibo.library.p018ui.view.widget.StateView;
import com.slzhibo.library.utils.ConstantUtils;
import p067e.p304t.p305a.p316h.p327e.HJApplyOpenPresenter;
import p067e.p304t.p305a.p316h.p328f.p341g.IHJApplyOpenView;

/* renamed from: com.slzhibo.library.ui.activity.shelf.HJApplyOpenActivity */
/* loaded from: classes2.dex */
public class HJApplyOpenActivity extends BaseActivity<HJApplyOpenPresenter> implements IHJApplyOpenView {

    /* renamed from: n */
    public TextView f5495n;

    /* renamed from: o */
    public TextView f5496o;

    /* renamed from: p */
    public TextView f5497p;

    /* renamed from: q */
    public TextView f5498q;

    /* renamed from: r */
    public TextView f5499r;

    /* renamed from: s */
    public TextView f5500s;

    /* renamed from: t */
    public TextView f5501t;

    /* renamed from: u */
    public CheckBox f5502u;

    /* renamed from: v */
    public View f5503v;

    /* renamed from: w */
    public View f5504w;

    /* renamed from: x */
    public boolean f5505x = false;

    /* renamed from: com.slzhibo.library.ui.activity.shelf.HJApplyOpenActivity$a */
    /* loaded from: classes2.dex */
    public class C2178a implements CompoundButton.OnCheckedChangeListener {
        public C2178a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            HJApplyOpenActivity.this.f5500s.setEnabled(HJApplyOpenActivity.this.f5505x && z);
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.shelf.HJApplyOpenActivity$b */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2179b implements View.OnClickListener {
        public View$OnClickListenerC2179b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Intent intent = new Intent(HJApplyOpenActivity.this.f4601c, WebViewActivity.class);
            intent.putExtra(ConstantUtils.WEB_VIEW_FROM_SERVICE, true);
            intent.putExtra("url", ConstantUtils.APP_PARAM_PRODUCT_MANAGE_DESC);
            intent.putExtra("title", HJApplyOpenActivity.this.getString(R$string.fq_hj_product_manage_protocol_title));
            HJApplyOpenActivity.this.f4601c.startActivity(intent);
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.shelf.HJApplyOpenActivity$c */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2180c implements View.OnClickListener {
        public View$OnClickListenerC2180c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((HJApplyOpenPresenter) HJApplyOpenActivity.this.f4602d).m3632i();
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.shelf.HJApplyOpenActivity$d */
    /* loaded from: classes2.dex */
    public class C2181d implements StateView.AbstractC2856e {
        public C2181d() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.StateView.AbstractC2856e
        /* renamed from: a */
        public void mo3390a() {
            ((HJApplyOpenPresenter) HJApplyOpenActivity.this.f4602d).m3640a(HJApplyOpenActivity.this.f4604f, true);
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: B */
    public int mo17093B() {
        return R$layout.fq_hj_activity_apply_open;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: G */
    public void mo17092G() {
        super.mo17092G();
        this.f5502u.setOnCheckedChangeListener(new C2178a());
        this.f5499r.setOnClickListener(new View$OnClickListenerC2179b());
        this.f5500s.setOnClickListener(new View$OnClickListenerC2180c());
        this.f4604f.setOnRetryClickListener(new C2181d());
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: Q */
    public View mo17146Q() {
        return findViewById(R$id.fl_content_view);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IHJApplyOpenView
    /* renamed from: W */
    public void mo3077W() {
        m18393j(R$string.fq_submit_suc);
        setResult(-1);
        finish();
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IHJApplyOpenView
    /* renamed from: Y */
    public void mo3076Y() {
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        m18395i(R$string.fq_hj_product_title);
        this.f5495n = (TextView) findViewById(R$id.tv_fans_tips);
        this.f5496o = (TextView) findViewById(R$id.tv_fans_status);
        this.f5497p = (TextView) findViewById(R$id.tv_time_tips);
        this.f5498q = (TextView) findViewById(R$id.tv_time_status);
        this.f5500s = (TextView) findViewById(R$id.tv_apply_open);
        this.f5499r = (TextView) findViewById(R$id.tv_protocol);
        this.f5501t = (TextView) findViewById(R$id.tv_status);
        this.f5502u = (CheckBox) findViewById(R$id.cb_protocol);
        this.f5503v = findViewById(R$id.rl_content_bg);
        this.f5504w = findViewById(R$id.rl_verify_bg);
        this.f5499r.setText(Html.fromHtml(getString(R$string.fq_hj_open_product_protocol)));
        ((HJApplyOpenPresenter) this.f4602d).m3640a(this.f4604f, true);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IHJApplyOpenView
    /* renamed from: q */
    public void mo3074q() {
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IHJApplyOpenView
    /* renamed from: a */
    public void mo3075a(HJShopEntity hJShopEntity) {
        boolean z = false;
        if (TextUtils.isEmpty(hJShopEntity.f4638id)) {
            this.f5503v.setVisibility(0);
            this.f5504w.setVisibility(4);
            this.f5495n.setText(getString(R$string.fq_hj_reach_all_condition_tips_1, new Object[]{String.valueOf(hJShopEntity.limitFollowerCount)}));
            this.f5497p.setText(getString(R$string.fq_hj_reach_all_condition_tips_2, new Object[]{String.valueOf(hJShopEntity.formatLimitLiveDurationStr())}));
            m17263a(this.f5496o, hJShopEntity.isFillFansFlag());
            m17263a(this.f5498q, hJShopEntity.isFillDurationFlag());
            this.f5505x = hJShopEntity.isApplyOpenFlag();
            if (this.f5505x && this.f5502u.isChecked()) {
                z = true;
            }
            this.f5500s.setEnabled(z);
            return;
        }
        this.f5503v.setVisibility(4);
        this.f5504w.setVisibility(0);
        this.f5501t.setText(TextUtils.equals("2", hJShopEntity.status) ? R$string.fq_hj_apply_reject : R$string.fq_hj_apply_verify);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: z  reason: avoid collision after fix types in other method */
    public HJApplyOpenPresenter mo17085z() {
        return new HJApplyOpenPresenter(this.f4601c, this);
    }

    /* renamed from: a */
    public final void m17263a(TextView textView, boolean z) {
        textView.setTextColor(ContextCompat.getColor(this.f4601c, z ? R$color.fq_hj_status_green : R$color.fq_colorRed));
        textView.setText(z ? R$string.fq_hj_open_status_1 : R$string.fq_hj_open_status_2);
    }
}
