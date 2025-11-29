package com.slzhibo.library.p018ui.view.headview;

import android.content.Context;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.HJProductEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;

/* renamed from: com.slzhibo.library.ui.view.headview.HJProductDetailHeadView */
/* loaded from: classes2.dex */
public class HJProductDetailHeadView extends LinearLayout {

    /* renamed from: b */
    public Context f7812b;

    /* renamed from: c */
    public ImageView f7813c;

    /* renamed from: d */
    public TextView f7814d;

    /* renamed from: e */
    public TextView f7815e;

    /* renamed from: f */
    public TextView f7816f;

    /* renamed from: g */
    public TextView f7817g;

    /* renamed from: h */
    public TextView f7818h;

    /* renamed from: i */
    public TextView f7819i;

    /* renamed from: j */
    public TextView f7820j;

    /* renamed from: k */
    public TextView f7821k;

    /* renamed from: l */
    public TextView f7822l;

    /* renamed from: m */
    public View f7823m;

    /* renamed from: n */
    public View f7824n;

    public HJProductDetailHeadView(Context context) {
        super(context);
        m14552a(context);
    }

    /* renamed from: a */
    public final void m14552a(Context context) {
        this.f7812b = context;
        LinearLayout.inflate(context, R$layout.fq_layout_head_view_hj_product_detail, this);
        this.f7813c = (ImageView) findViewById(R$id.iv_cover);
        this.f7814d = (TextView) findViewById(R$id.tv_product_name);
        this.f7815e = (TextView) findViewById(R$id.tv_rebate);
        this.f7816f = (TextView) findViewById(R$id.tv_price);
        this.f7817g = (TextView) findViewById(R$id.tv_rebate_price);
        this.f7818h = (TextView) findViewById(R$id.tv_lately_update);
        this.f7819i = (TextView) findViewById(R$id.tv_desc);
        this.f7820j = (TextView) findViewById(R$id.tv_video_num);
        this.f7821k = (TextView) findViewById(R$id.tv_sort);
        this.f7822l = (TextView) findViewById(R$id.tv_tag);
        this.f7823m = findViewById(R$id.ll_subscribe_bg);
        this.f7824n = findViewById(R$id.ll_bought_bg);
    }

    public void setSortTypeClickListener(View.OnClickListener onClickListener) {
        this.f7821k.setOnClickListener(onClickListener);
    }

    public void setSortTypeText(boolean z) {
        this.f7821k.setText(z ? R$string.fq_hj_current_new : R$string.fq_hj_current_hot);
    }

    public void setSubscribeClickListener(View.OnClickListener onClickListener) {
        this.f7823m.setOnClickListener(onClickListener);
    }

    public HJProductDetailHeadView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        m14552a(context);
    }

    /* renamed from: a */
    public void m14551a(HJProductEntity hJProductEntity, boolean z) {
        this.f7814d.setText(hJProductEntity.formatProductNameStr());
        int i = 0;
        this.f7816f.setText(AppUtils.formatDisplayPrice(hJProductEntity.getPurchasedPrice(), false));
        this.f7819i.setText(this.f7812b.getString(R$string.fq_hj_product_detail_desc, hJProductEntity.description));
        this.f7818h.setText(this.f7812b.getString(R$string.fq_hj_lately_update, hJProductEntity.getLatelyUpdateDateStr()));
        this.f7817g.getPaint().setAntiAlias(true);
        this.f7817g.getPaint().setFlags(17);
        this.f7817g.setText(AppUtils.formatMoneyUnitStr(this.f7812b, hJProductEntity.getOriginalPrice(), false));
        this.f7817g.setVisibility(hJProductEntity.isPromotionFlag() ? 0 : 4);
        this.f7815e.setVisibility(hJProductEntity.isPromotionFlag() ? 0 : 8);
        GlideUtils.loadRoundCornersImage(this.f7812b, this.f7813c, hJProductEntity.image, 6, R$drawable.fq_ic_hj_cover_default);
        TextView textView = this.f7822l;
        if (TextUtils.isEmpty(hJProductEntity.tag)) {
            i = 4;
        }
        textView.setVisibility(i);
        this.f7822l.setText(hJProductEntity.tag);
        m14550a(z);
    }

    /* renamed from: a */
    public void m14553a(int i) {
        int i2 = 0;
        this.f7820j.setText(this.f7812b.getString(R$string.fq_hj_video_num, String.valueOf(i)));
        TextView textView = this.f7821k;
        if (i <= 0) {
            i2 = 4;
        }
        textView.setVisibility(i2);
    }

    /* renamed from: a */
    public void m14550a(boolean z) {
        int i = 4;
        this.f7823m.setVisibility(z ? 4 : 0);
        View view = this.f7824n;
        if (z) {
            i = 0;
        }
        view.setVisibility(i);
    }
}
