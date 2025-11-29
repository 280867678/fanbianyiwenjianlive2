package com.scwang.smart.refresh.footer;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.qq.ssw6.R;
import com.scwang.smart.refresh.classics.ClassicsAbstract;
import tencent.p298iq.ProgressDrawable;
import tencent.p329jq.ArrowDrawable;
import tencent.p360kq.C2987a;
import tencent.p453nq.RefreshFooter;
import tencent.p453nq.RefreshLayout;
import tencent.p484oq.RefreshState;
import tencent.p484oq.SpinnerStyle;
import tencent.p608sq.SmartUtil;

/* loaded from: classes.dex */
public class ClassicsFooter extends ClassicsAbstract<ClassicsFooter> implements RefreshFooter {

    /* renamed from: q */
    public String f3228q;

    /* renamed from: r */
    public String f3229r;

    /* renamed from: s */
    public String f3230s;

    /* renamed from: t */
    public String f3231t;

    /* renamed from: u */
    public String f3232u;

    /* renamed from: v */
    public String f3233v;

    /* renamed from: w */
    public String f3234w;

    /* renamed from: x */
    public boolean f3235x;

    public ClassicsFooter(Context context) {
        this(context, null);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, tencent.p453nq.RefreshFooter
    /* renamed from: b */
    public boolean mo6704b(boolean z) {
        if (this.f3235x == z) {
            return true;
        }
        this.f3235x = z;
        ImageView imageView = this.f3216e;
        if (z) {
            this.f3215d.setText(this.f3234w);
            imageView.setVisibility(8);
            return true;
        }
        this.f3215d.setText(this.f3228q);
        imageView.setVisibility(0);
        return true;
    }

    @Override // com.scwang.smart.refresh.classics.ClassicsAbstract, com.scwang.smart.refresh.layout.simple.SimpleComponent, tencent.p453nq.RefreshComponent
    /* renamed from: d */
    public int mo6709d(RefreshLayout fVar, boolean z) {
        super.mo6709d(fVar, z);
        if (this.f3235x) {
            return 0;
        }
        this.f3215d.setText(z ? this.f3232u : this.f3233v);
        return this.f3224m;
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, tencent.p546qq.OnStateChangedListener
    /* renamed from: h */
    public void mo4476h(RefreshLayout fVar, RefreshState bVar, RefreshState bVar2) {
        ImageView imageView = this.f3216e;
        if (!this.f3235x) {
            int ordinal = bVar2.ordinal();
            if (ordinal == 0) {
                imageView.setVisibility(0);
            } else if (ordinal != 2) {
                if (ordinal != 6) {
                    switch (ordinal) {
                        case 10:
                        case 12:
                            imageView.setVisibility(8);
                            this.f3215d.setText(this.f3230s);
                            return;
                        case 11:
                            this.f3215d.setText(this.f3231t);
                            imageView.setVisibility(8);
                            return;
                        default:
                            return;
                    }
                } else {
                    this.f3215d.setText(this.f3229r);
                    imageView.animate().rotation(0.0f);
                    return;
                }
            }
            this.f3215d.setText(this.f3228q);
            imageView.animate().rotation(180.0f);
        }
    }

    @Override // com.scwang.smart.refresh.classics.ClassicsAbstract, com.scwang.smart.refresh.layout.simple.SimpleComponent, tencent.p453nq.RefreshComponent
    @Deprecated
    public void setPrimaryColors(int... iArr) {
        if (this.f3376b == SpinnerStyle.f16582f) {
            super.setPrimaryColors(iArr);
        }
    }

    public ClassicsFooter(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f3235x = false;
        View.inflate(context, R.layout.srl_classics_footer, this);
        ImageView imageView = (ImageView) findViewById(R.id.srl_classics_arrow);
        this.f3216e = imageView;
        ImageView imageView2 = (ImageView) findViewById(R.id.srl_classics_progress);
        this.f3217f = imageView2;
        this.f3215d = (TextView) findViewById(R.id.srl_classics_title);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2987a.f12959a);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) imageView2.getLayoutParams();
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(4, SmartUtil.m3442c(20.0f));
        layoutParams2.rightMargin = dimensionPixelSize;
        layoutParams.rightMargin = dimensionPixelSize;
        layoutParams.width = obtainStyledAttributes.getLayoutDimension(3, layoutParams.width);
        layoutParams.height = obtainStyledAttributes.getLayoutDimension(3, layoutParams.height);
        layoutParams2.width = obtainStyledAttributes.getLayoutDimension(6, layoutParams2.width);
        layoutParams2.height = obtainStyledAttributes.getLayoutDimension(6, layoutParams2.height);
        layoutParams.width = obtainStyledAttributes.getLayoutDimension(7, layoutParams.width);
        layoutParams.height = obtainStyledAttributes.getLayoutDimension(7, layoutParams.height);
        layoutParams2.width = obtainStyledAttributes.getLayoutDimension(7, layoutParams2.width);
        layoutParams2.height = obtainStyledAttributes.getLayoutDimension(7, layoutParams2.height);
        this.f3224m = obtainStyledAttributes.getInt(8, this.f3224m);
        this.f3376b = SpinnerStyle.f16585i[obtainStyledAttributes.getInt(1, this.f3376b.f16586a)];
        if (obtainStyledAttributes.hasValue(2)) {
            this.f3216e.setImageDrawable(obtainStyledAttributes.getDrawable(2));
        } else if (this.f3216e.getDrawable() == null) {
            ArrowDrawable aVar = new ArrowDrawable();
            this.f3219h = aVar;
            aVar.f10966a.setColor(-10066330);
            this.f3216e.setImageDrawable(this.f3219h);
        }
        if (obtainStyledAttributes.hasValue(5)) {
            this.f3217f.setImageDrawable(obtainStyledAttributes.getDrawable(5));
        } else if (this.f3217f.getDrawable() == null) {
            ProgressDrawable bVar = new ProgressDrawable();
            this.f3220i = bVar;
            bVar.f10966a.setColor(-10066330);
            this.f3217f.setImageDrawable(this.f3220i);
        }
        if (obtainStyledAttributes.hasValue(17)) {
            this.f3215d.setTextSize(0, obtainStyledAttributes.getDimensionPixelSize(17, SmartUtil.m3442c(16.0f)));
        }
        if (obtainStyledAttributes.hasValue(9)) {
            m11346l(obtainStyledAttributes.getColor(9, 0));
        }
        if (obtainStyledAttributes.hasValue(0)) {
            mo11344j(obtainStyledAttributes.getColor(0, 0));
        }
        if (obtainStyledAttributes.hasValue(14)) {
            this.f3228q = obtainStyledAttributes.getString(14);
        } else {
            this.f3228q = context.getString(R.string.srl_footer_pulling);
        }
        if (obtainStyledAttributes.hasValue(16)) {
            this.f3229r = obtainStyledAttributes.getString(16);
        } else {
            this.f3229r = context.getString(R.string.srl_footer_release);
        }
        if (obtainStyledAttributes.hasValue(12)) {
            this.f3230s = obtainStyledAttributes.getString(12);
        } else {
            this.f3230s = context.getString(R.string.srl_footer_loading);
        }
        if (obtainStyledAttributes.hasValue(15)) {
            this.f3231t = obtainStyledAttributes.getString(15);
        } else {
            this.f3231t = context.getString(R.string.srl_footer_refreshing);
        }
        if (obtainStyledAttributes.hasValue(11)) {
            this.f3232u = obtainStyledAttributes.getString(11);
        } else {
            this.f3232u = context.getString(R.string.srl_footer_finish);
        }
        if (obtainStyledAttributes.hasValue(10)) {
            this.f3233v = obtainStyledAttributes.getString(10);
        } else {
            this.f3233v = context.getString(R.string.srl_footer_failed);
        }
        if (obtainStyledAttributes.hasValue(13)) {
            this.f3234w = obtainStyledAttributes.getString(13);
        } else {
            this.f3234w = context.getString(R.string.srl_footer_nothing);
        }
        obtainStyledAttributes.recycle();
        imageView2.animate().setInterpolator(null);
        this.f3215d.setText(isInEditMode() ? this.f3230s : this.f3228q);
        if (isInEditMode()) {
            imageView.setVisibility(8);
        } else {
            imageView2.setVisibility(8);
        }
    }
}
