package com.slzhibo.library.p018ui.view.widget.matisse.internal.p021ui.widget;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.support.p001v4.content.res.ResourcesCompat;
import android.support.p004v7.widget.AppCompatImageView;
import android.util.AttributeSet;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;

/* renamed from: com.slzhibo.library.ui.view.widget.matisse.internal.ui.widget.CheckRadioView */
/* loaded from: classes2.dex */
public class CheckRadioView extends AppCompatImageView {

    /* renamed from: b */
    public Drawable f8943b;

    /* renamed from: c */
    public int f8944c;

    /* renamed from: d */
    public int f8945d;

    public CheckRadioView(Context context) {
        super(context);
        m13737a();
    }

    /* renamed from: a */
    public final void m13737a() {
        this.f8944c = ResourcesCompat.getColor(getResources(), R$color.zhihu_item_checkCircle_backgroundColor, getContext().getTheme());
        this.f8945d = ResourcesCompat.getColor(getResources(), R$color.zhihu_check_original_radio_disable, getContext().getTheme());
        setChecked(false);
    }

    public void setChecked(boolean z) {
        if (z) {
            setImageResource(R$drawable.fq_ic_matisse_preview_radio_on);
            this.f8943b = getDrawable();
            this.f8943b.setColorFilter(this.f8944c, PorterDuff.Mode.SRC_IN);
            return;
        }
        setImageResource(R$drawable.fq_ic_matisse_preview_radio_off);
        this.f8943b = getDrawable();
        this.f8943b.setColorFilter(this.f8945d, PorterDuff.Mode.SRC_IN);
    }

    public void setColor(int i) {
        if (this.f8943b == null) {
            this.f8943b = getDrawable();
        }
        this.f8943b.setColorFilter(i, PorterDuff.Mode.SRC_IN);
    }

    public CheckRadioView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m13737a();
    }
}
