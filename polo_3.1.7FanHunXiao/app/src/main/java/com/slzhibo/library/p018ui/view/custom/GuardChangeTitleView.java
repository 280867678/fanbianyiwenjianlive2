package com.slzhibo.library.p018ui.view.custom;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.support.annotation.Nullable;
import android.support.p001v4.content.ContextCompat;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.model.GuardItemEntity;
import com.slzhibo.library.utils.AppUtils;

/* renamed from: com.slzhibo.library.ui.view.custom.GuardChangeTitleView */
/* loaded from: classes2.dex */
public class GuardChangeTitleView extends RelativeLayout {

    /* renamed from: b */
    public Context f5987b;

    /* renamed from: c */
    public ImageView f5988c;

    /* renamed from: d */
    public ImageView f5989d;

    /* renamed from: e */
    public TextView f5990e;

    /* renamed from: f */
    public TextView f5991f;

    /* renamed from: g */
    public GuardItemEntity f5992g;

    public GuardChangeTitleView(Context context) {
        super(context);
        m16523a(context);
    }

    /* renamed from: a */
    public final void m16523a(Context context) {
        RelativeLayout.inflate(context, R$layout.fq_layout_guard_change_title_view, this);
        this.f5987b = context;
        this.f5988c = (ImageView) findViewById(R$id.iv_label);
        this.f5989d = (ImageView) findViewById(R$id.iv_arrow);
        this.f5990e = (TextView) findViewById(R$id.tv_guard_title);
        this.f5991f = (TextView) findViewById(R$id.tv_guard_money);
    }

    public GuardItemEntity getGuardItemEntity() {
        return this.f5992g;
    }

    @Override // android.view.View
    public boolean isSelected() {
        return this.f5989d.getVisibility() == 0;
    }

    public GuardChangeTitleView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        m16523a(context);
    }

    /* renamed from: a */
    public void m16522a(GuardItemEntity guardItemEntity, String str) {
        this.f5992g = guardItemEntity;
        if (guardItemEntity != null) {
            this.f5992g.anchorId = str;
            this.f5988c.setVisibility(TextUtils.equals(guardItemEntity.type, "1") ? 0 : 4);
            this.f5990e.setText(guardItemEntity.name);
            AppUtils.formatTvNumTypeface(this.f5987b, this.f5991f, AppUtils.formatDisplayPrice(guardItemEntity.price, false));
            Drawable drawable = ContextCompat.getDrawable(this.f5987b, R$drawable.fq_ic_guard_year_label);
            TextView textView = this.f5990e;
            if (!TextUtils.equals(guardItemEntity.type, "3")) {
                drawable = null;
            }
            textView.setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    /* renamed from: a */
    public void m16521a(boolean z) {
        this.f5989d.setVisibility(z ? 0 : 4);
    }
}
