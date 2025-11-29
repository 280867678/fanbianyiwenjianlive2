package com.slzhibo.library.p018ui.view.emptyview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.support.p001v4.content.ContextCompat;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;

/* renamed from: com.slzhibo.library.ui.view.emptyview.YYLinkEmptyView */
/* loaded from: classes2.dex */
public class YYLinkEmptyView extends FrameLayout {

    /* renamed from: b */
    public TextView f7758b;

    /* renamed from: c */
    public TextView f7759c;

    /* renamed from: d */
    public int f7760d;

    public YYLinkEmptyView(Context context, int i) {
        this(context, null, i);
    }

    /* renamed from: a */
    public final void m14609a() {
        FrameLayout.inflate(getContext(), R$layout.fq_layout_empty_view_yy_apply, this);
        this.f7758b = (TextView) findViewById(R$id.tv_empty_tips);
        this.f7759c = (TextView) findViewById(R$id.tv_tips);
        m14608a(this.f7760d);
    }

    public YYLinkEmptyView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, 0, i);
    }

    public YYLinkEmptyView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        this.f7760d = i2;
        m14609a();
    }

    /* renamed from: a */
    public void m14608a(int i) {
        Drawable drawable;
        this.f7760d = i;
        this.f7758b.setText(this.f7760d == 62 ? R$string.fq_yy_link_one_mode_empty_tips : R$string.fq_yy_link_empty_tips);
        TextView textView = this.f7759c;
        int i2 = this.f7760d;
        textView.setVisibility((i2 == 61 || i2 == 62) ? 4 : 0);
        switch (i) {
            case 60:
            case 61:
                drawable = ContextCompat.getDrawable(getContext(), R$drawable.fq_ic_yy_link_list_default);
                break;
            case 62:
                drawable = ContextCompat.getDrawable(getContext(), R$drawable.fq_ic_yy_link_list_default_one);
                break;
            default:
                drawable = null;
                break;
        }
        this.f7758b.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, drawable, (Drawable) null, (Drawable) null);
    }
}
