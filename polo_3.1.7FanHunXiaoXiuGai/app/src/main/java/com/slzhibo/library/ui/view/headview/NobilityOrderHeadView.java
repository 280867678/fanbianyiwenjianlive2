package com.slzhibo.library.ui.view.headview;

import android.content.Context;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.UserInfoManager;
import p067e.slzhibo.library.utils.C5970b0;

/* renamed from: com.slzhibo.library.ui.view.headview.NobilityOrderHeadView */
/* loaded from: classes2.dex */
public class NobilityOrderHeadView extends LinearLayout {

    /* renamed from: b */
    public ImageView f7884b;

    /* renamed from: c */
    public ImageView f7885c;

    /* renamed from: d */
    public TextView f7886d;

    /* renamed from: e */
    public TextView f7887e;

    /* renamed from: f */
    public TextView f7888f;

    /* renamed from: g */
    public TextView f7889g;

    public NobilityOrderHeadView(Context context) {
        super(context);
        m14505a(context);
    }

    /* renamed from: a */
    public final void m14505a(Context context) {
        LinearLayout.inflate(context, R$layout.fq_layout_head_view_nobility_open_order, this);
        this.f7884b = (ImageView) findViewById(R$id.iv_avatar);
        this.f7885c = (ImageView) findViewById(R$id.iv_badge);
        this.f7886d = (TextView) findViewById(R$id.tv_anchor);
        this.f7887e = (TextView) findViewById(R$id.tv_nick_name);
        this.f7888f = (TextView) findViewById(R$id.tv_over_pay);
        this.f7889g = (TextView) findViewById(R$id.tv_valid_date);
        this.f7889g.setText(getContext().getString(R$string.fq_nobility_open_valid_date, "1"));
        this.f7888f.setText(R$string.fq_userover_loading);
        GlideUtils.loadAvatar(getContext(), this.f7884b, UserInfoManager.getInstance().getAvatar());
        this.f7887e.setText(UserInfoManager.getInstance().getUserNickname());
    }

    public NobilityOrderHeadView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        m14505a(context);
    }

    /* renamed from: a */
    public void m14503a(String str, String str2, boolean z) {
        m14502a(z);
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            this.f7886d.setText("");
            return;
        }
        this.f7886d.setText(getContext().getString(R$string.fq_nobility_benefit_anchor, C5970b0.m1622a(str, 5), str2));
    }

    /* renamed from: a */
    public void m14506a(int i) {
        this.f7885c.setImageResource(AppUtils.getNobilityBadgeDrawableRes(i));
    }

    /* renamed from: a */
    public void m14504a(String str) {
        this.f7888f.setText(getContext().getString(R$string.fq_nobility_over_available, AppUtils.formatDisplayPrice(str, true)));
    }

    /* renamed from: a */
    public void m14507a() {
        this.f7888f.setText(R$string.fq_userover_loading_fail);
    }

    /* renamed from: a */
    public void m14502a(boolean z) {
        this.f7886d.setVisibility(z ? 0 : 4);
    }
}
