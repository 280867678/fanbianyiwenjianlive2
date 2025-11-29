package com.slzhibo.library.p018ui.view.emptyview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.support.p001v4.content.ContextCompat;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;

/* renamed from: com.slzhibo.library.ui.view.emptyview.RecyclerWearCenterEmptyView */
/* loaded from: classes2.dex */
public class RecyclerWearCenterEmptyView extends LinearLayout {

    /* renamed from: b */
    public TextView f7755b;

    /* renamed from: c */
    public int f7756c;

    /* renamed from: d */
    public Context f7757d;

    public RecyclerWearCenterEmptyView(Context context) {
        this(context, null, 0);
    }

    private String getEmptyText() {
        int i = this.f7756c;
        if (i != 47) {
            return i != 48 ? "" : this.f7757d.getString(R$string.fq_achieve_no_speak_prefix);
        }
        return this.f7757d.getString(R$string.fq_achieve_no_speak_medal);
    }

    /* renamed from: a */
    public final void m14612a() {
        LinearLayout.inflate(getContext(), R$layout.fq_achieve_layout_empty_view_wear_center, this);
        this.f7755b = (TextView) findViewById(R$id.tv_empty_text);
        this.f7755b.setText(getEmptyText());
        this.f7755b.setTextColor(ContextCompat.getColor(this.f7757d, R$color.fq_achieve_gray_878787));
        m14611b();
    }

    /* renamed from: b */
    public final void m14611b() {
        Drawable drawable;
        int i = this.f7756c;
        if (i != 47) {
            drawable = i != 48 ? null : ContextCompat.getDrawable(this.f7757d, R$drawable.fq_ic_achieve_empty_speak_prefix);
        } else {
            drawable = ContextCompat.getDrawable(this.f7757d, R$drawable.fq_ic_achieve_empty_speak_icon);
        }
        this.f7755b.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, drawable, (Drawable) null, (Drawable) null);
    }

    public RecyclerWearCenterEmptyView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0);
    }

    public RecyclerWearCenterEmptyView(Context context, int i) {
        this(context, null, i);
    }

    public RecyclerWearCenterEmptyView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, 0, i);
    }

    public RecyclerWearCenterEmptyView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        this.f7757d = context;
        this.f7756c = i2;
        m14612a();
    }
}
