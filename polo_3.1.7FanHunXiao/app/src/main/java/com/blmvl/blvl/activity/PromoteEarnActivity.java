package com.blmvl.blvl.activity;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.activity.PromoteEarnActivity;
import com.blmvl.blvl.bean.PromoteEarnInfoBean;
import com.comod.baselib.view.CustomTextView;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p111i.HttpCallback;
import p067e.p103c.p104a.p111i.HttpUtil;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p130f.p131a.p135d.IntentUtil;
import p067e.p130f.p131a.p135d.NumberUtil;
import p067e.p130f.p131a.p135d.ToastUtil;

/* loaded from: classes.dex */
public class PromoteEarnActivity extends AbsActivity {

    /* renamed from: b */
    public CustomTextView f673b;

    /* renamed from: c */
    public CustomTextView f674c;

    /* renamed from: d */
    public CustomTextView f675d;

    /* renamed from: e */
    public ImageView f676e;

    /* renamed from: f */
    public ImageView f677f;

    /* renamed from: g */
    public ImageView f678g;

    /* renamed from: h */
    public TextView f679h;

    /* renamed from: com.blmvl.blvl.activity.PromoteEarnActivity$a */
    /* loaded from: classes.dex */
    public class C0652a extends HttpCallback {
        public C0652a() {
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            super.onError();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            if (!TextUtils.isEmpty(str)) {
                ToastUtil.m9102c(PromoteEarnActivity.this, str);
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onNetworkError() {
            super.onNetworkError();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            PromoteEarnInfoBean promoteEarnInfoBean;
            super.onSuccess(str, str2, z, z2);
            try {
                if (!TextUtils.isEmpty(str) && (promoteEarnInfoBean = (PromoteEarnInfoBean) JSON.parseObject(str, PromoteEarnInfoBean.class)) != null) {
                    PromoteEarnActivity.this.f673b.setText(NumberUtil.m9067a(promoteEarnInfoBean.getTotal_invited_num(), 2));
                    PromoteEarnActivity.this.f674c.setText(NumberUtil.m9067a(promoteEarnInfoBean.getTotal_invited_reg_num(), 2));
                    PromoteEarnActivity.this.f675d.setText(NumberUtil.m9066a(promoteEarnInfoBean.getTotal_tui_coins(), 2));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: G */
    public final void m20972G() {
        HttpUtil.m9655o(new C0652a());
    }

    /* renamed from: N */
    public final void m20971N() {
        try {
            this.f673b = (CustomTextView) findViewById(R.id.tv_invite_num);
            this.f674c = (CustomTextView) findViewById(R.id.tv_register_num);
            this.f675d = (CustomTextView) findViewById(R.id.tv_total_income);
            this.f676e = (ImageView) findViewById(R.id.img_income_detail);
            this.f677f = (ImageView) findViewById(R.id.img_promote_record);
            this.f678g = (ImageView) findViewById(R.id.img_go_promote);
            this.f676e.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.q0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PromoteEarnActivity.this.m20969a(view);
                }
            });
            this.f677f.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.p0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PromoteEarnActivity.this.m20967b(view);
                }
            });
            this.f678g.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.r0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PromoteEarnActivity.this.m20965c(view);
                }
            });
            this.f679h = (TextView) findViewById(R.id.tv_invite_hint);
            String string = getString(R.string.str_promote_earn_hint);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) string);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(-1547254), 11, string.length(), 33);
            this.f679h.setText(spannableStringBuilder);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: z */
    public int mo20588z() {
        return R.layout.activity_promote_earn;
    }

    /* renamed from: a */
    public static void m20970a(Context context) {
        IntentUtil.m9081a(context, PromoteEarnActivity.class);
    }

    /* renamed from: b */
    public /* synthetic */ void m20967b(View view) {
        InviteRecordActivity.m21067a(this);
    }

    /* renamed from: c */
    public /* synthetic */ void m20965c(View view) {
        MyQRCodeActivity.m21004a(this);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20592a(Bundle bundle) {
        m21291d(getString(R.string.str_invite_earn));
        m20971N();
        m20972G();
        LogUtil.m9410a("BL_PROMOTE_EARN_PAGE");
    }

    /* renamed from: a */
    public /* synthetic */ void m20969a(View view) {
        MyIncomeActivity.m21014a(this, 1);
    }
}
