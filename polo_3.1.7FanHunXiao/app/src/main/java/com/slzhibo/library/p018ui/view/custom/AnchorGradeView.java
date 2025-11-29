package com.slzhibo.library.p018ui.view.custom;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.NumberUtils;

/* renamed from: com.slzhibo.library.ui.view.custom.AnchorGradeView */
/* loaded from: classes2.dex */
public class AnchorGradeView extends RelativeLayout {

    /* renamed from: b */
    public final Context f5920b;

    /* renamed from: c */
    public TextView f5921c;

    /* renamed from: d */
    public ImageView f5922d;

    public AnchorGradeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5920b = context;
        m16617a();
    }

    /* renamed from: a */
    public final void m16617a() {
        RelativeLayout.inflate(this.f5920b, R$layout.fq_layout_anchor_grade, this);
        this.f5921c = (TextView) findViewById(R$id.tv_grade);
        this.f5922d = (ImageView) findViewById(R$id.iv_grade);
        AppUtils.formatTvNumTypeface(this.f5920b, this.f5921c, "");
    }

    /* renamed from: a */
    public void m16615a(String str) {
        m16616a(NumberUtils.string2int(AppUtils.formatExpGrade(str), 1));
    }

    /* renamed from: a */
    public void m16616a(int i) {
        switch (AppUtils.getAnchorGradeInterval(i)) {
            case 1:
                this.f5921c.setBackgroundResource(R$drawable.fq_shape_user_grade_bg_1);
                this.f5921c.setText(String.valueOf(i));
                this.f5922d.setImageResource(R$drawable.fq_ic_grade_anchor_1);
                return;
            case 2:
                this.f5921c.setBackgroundResource(R$drawable.fq_shape_user_grade_bg_2);
                this.f5921c.setText(String.valueOf(i));
                this.f5922d.setImageResource(R$drawable.fq_ic_grade_anchor_2);
                return;
            case 3:
                this.f5921c.setBackgroundResource(R$drawable.fq_shape_user_grade_bg_3);
                this.f5921c.setText(String.valueOf(i));
                this.f5922d.setImageResource(R$drawable.fq_ic_grade_anchor_3);
                return;
            case 4:
                this.f5921c.setBackgroundResource(R$drawable.fq_shape_user_grade_bg_4);
                this.f5921c.setText(String.valueOf(i));
                this.f5922d.setImageResource(R$drawable.fq_ic_grade_anchor_4);
                return;
            case 5:
                this.f5921c.setBackgroundResource(R$drawable.fq_shape_user_grade_bg_5);
                this.f5921c.setText(String.valueOf(i));
                this.f5922d.setImageResource(R$drawable.fq_ic_grade_anchor_5);
                return;
            case 6:
                this.f5921c.setBackgroundResource(R$drawable.fq_shape_user_grade_bg_6);
                this.f5921c.setText(String.valueOf(i));
                this.f5922d.setImageResource(R$drawable.fq_ic_grade_anchor_6);
                return;
            default:
                this.f5921c.setBackgroundResource(R$drawable.fq_shape_user_grade_bg_1);
                this.f5921c.setText(String.valueOf(i));
                this.f5922d.setImageResource(R$drawable.fq_ic_grade_anchor_1);
                return;
        }
    }
}
