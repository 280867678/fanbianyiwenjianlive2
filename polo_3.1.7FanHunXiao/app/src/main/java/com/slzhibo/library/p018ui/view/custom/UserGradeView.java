package com.slzhibo.library.p018ui.view.custom;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.support.annotation.DrawableRes;
import android.support.p001v4.content.ContextCompat;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.NumberUtils;

/* renamed from: com.slzhibo.library.ui.view.custom.UserGradeView */
/* loaded from: classes2.dex */
public class UserGradeView extends RelativeLayout {

    /* renamed from: b */
    public Context f6433b;

    /* renamed from: c */
    public TextView f6434c;

    /* renamed from: d */
    public boolean f6435d;

    /* renamed from: e */
    public boolean f6436e;

    public UserGradeView(Context context) {
        this(context, null);
    }

    private void setTextViewDrawable(@DrawableRes int i) {
        this.f6434c.setCompoundDrawablesWithIntrinsicBounds(ContextCompat.getDrawable(this.f6433b, i), (Drawable) null, (Drawable) null, (Drawable) null);
    }

    /* renamed from: a */
    public final void m16063a() {
        RelativeLayout.inflate(this.f6433b, R$layout.fq_layout_user_grade, this);
        this.f6434c = (TextView) findViewById(R$id.tv_grade);
        AppUtils.formatTvNumTypeface(this.f6433b, this.f6434c, "");
    }

    public UserGradeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6435d = false;
        this.f6436e = false;
        this.f6433b = context;
        m16063a();
    }

    /* renamed from: a */
    public void m16061a(String str) {
        m16062a(NumberUtils.string2int(AppUtils.formatExpGrade(str), 1));
    }

    /* renamed from: a */
    public void m16060a(String str, boolean z) {
        this.f6435d = z;
        m16062a(NumberUtils.string2int(AppUtils.formatExpGrade(str), 1));
    }

    /* renamed from: a */
    public void m16062a(int i) {
        this.f6434c.setBackgroundResource(AppUtils.getUserGradeBackgroundResource(this.f6435d, i));
        setTextViewDrawable(AppUtils.getUserGradeIconResource(this.f6436e, i));
        this.f6434c.setText(String.valueOf(i));
    }
}
