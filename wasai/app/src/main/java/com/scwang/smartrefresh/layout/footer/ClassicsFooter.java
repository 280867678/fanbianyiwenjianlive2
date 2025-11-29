package com.scwang.smartrefresh.layout.footer;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.scwang.smartrefresh.layout.C3788a;
import com.scwang.smartrefresh.layout.p392a.RefreshFooter;
import com.scwang.smartrefresh.layout.p392a.RefreshLayout;
import com.scwang.smartrefresh.layout.p393b.RefreshState;
import com.scwang.smartrefresh.layout.p393b.SpinnerStyle;
import com.scwang.smartrefresh.layout.p395d.ArrowDrawable;
import com.scwang.smartrefresh.layout.p395d.InternalClassics;
import com.scwang.smartrefresh.layout.p395d.ProgressDrawable;
import com.scwang.smartrefresh.layout.p397f.DensityUtil;

/* loaded from: classes.dex */
public class ClassicsFooter extends InternalClassics<ClassicsFooter> implements RefreshFooter {

    /* renamed from: a */
    public static String f17770a;

    /* renamed from: b */
    public static String f17771b;

    /* renamed from: c */
    public static String f17772c;

    /* renamed from: d */
    public static String f17773d;

    /* renamed from: e */
    public static String f17774e;

    /* renamed from: f */
    public static String f17775f;

    /* renamed from: g */
    public static String f17776g;

    /* renamed from: h */
    protected boolean f17777h;

    public ClassicsFooter(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ClassicsFooter(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f17777h = false;
        if (f17770a == null) {
            f17770a = context.getString(C3788a.C3789a.srl_footer_pulling);
        }
        if (f17771b == null) {
            f17771b = context.getString(C3788a.C3789a.srl_footer_release);
        }
        if (f17772c == null) {
            f17772c = context.getString(C3788a.C3789a.srl_footer_loading);
        }
        if (f17773d == null) {
            f17773d = context.getString(C3788a.C3789a.srl_footer_refreshing);
        }
        if (f17774e == null) {
            f17774e = context.getString(C3788a.C3789a.srl_footer_finish);
        }
        if (f17775f == null) {
            f17775f = context.getString(C3788a.C3789a.srl_footer_failed);
        }
        if (f17776g == null) {
            f17776g = context.getString(C3788a.C3789a.srl_footer_nothing);
        }
        ImageView imageView = this.f17749p;
        ImageView imageView2 = this.f17750q;
        DensityUtil bVar = new DensityUtil();
        this.f17748o.setTextColor(-10066330);
        this.f17748o.setText(isInEditMode() ? f17772c : f17770a);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3788a.C3790b.ClassicsFooter);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) imageView2.getLayoutParams();
        layoutParams2.rightMargin = obtainStyledAttributes.getDimensionPixelSize(C3788a.C3790b.ClassicsFooter_srlDrawableMarginRight, bVar.m6488b(20.0f));
        layoutParams.rightMargin = layoutParams2.rightMargin;
        layoutParams.width = obtainStyledAttributes.getLayoutDimension(C3788a.C3790b.ClassicsFooter_srlDrawableArrowSize, layoutParams.width);
        layoutParams.height = obtainStyledAttributes.getLayoutDimension(C3788a.C3790b.ClassicsFooter_srlDrawableArrowSize, layoutParams.height);
        layoutParams2.width = obtainStyledAttributes.getLayoutDimension(C3788a.C3790b.ClassicsFooter_srlDrawableProgressSize, layoutParams2.width);
        layoutParams2.height = obtainStyledAttributes.getLayoutDimension(C3788a.C3790b.ClassicsFooter_srlDrawableProgressSize, layoutParams2.height);
        layoutParams.width = obtainStyledAttributes.getLayoutDimension(C3788a.C3790b.ClassicsFooter_srlDrawableSize, layoutParams.width);
        layoutParams.height = obtainStyledAttributes.getLayoutDimension(C3788a.C3790b.ClassicsFooter_srlDrawableSize, layoutParams.height);
        layoutParams2.width = obtainStyledAttributes.getLayoutDimension(C3788a.C3790b.ClassicsFooter_srlDrawableSize, layoutParams2.width);
        layoutParams2.height = obtainStyledAttributes.getLayoutDimension(C3788a.C3790b.ClassicsFooter_srlDrawableSize, layoutParams2.height);
        this.f17745B = obtainStyledAttributes.getInt(C3788a.C3790b.ClassicsFooter_srlFinishDuration, this.f17745B);
        this.f17742w = SpinnerStyle.values()[obtainStyledAttributes.getInt(C3788a.C3790b.ClassicsFooter_srlClassicsSpinnerStyle, this.f17742w.ordinal())];
        if (obtainStyledAttributes.hasValue(C3788a.C3790b.ClassicsFooter_srlDrawableArrow)) {
            this.f17749p.setImageDrawable(obtainStyledAttributes.getDrawable(C3788a.C3790b.ClassicsFooter_srlDrawableArrow));
        } else {
            this.f17753t = new ArrowDrawable();
            this.f17753t.m6500a(-10066330);
            this.f17749p.setImageDrawable(this.f17753t);
        }
        if (obtainStyledAttributes.hasValue(C3788a.C3790b.ClassicsFooter_srlDrawableProgress)) {
            this.f17750q.setImageDrawable(obtainStyledAttributes.getDrawable(C3788a.C3790b.ClassicsFooter_srlDrawableProgress));
        } else {
            this.f17754u = new ProgressDrawable();
            this.f17754u.m6500a(-10066330);
            this.f17750q.setImageDrawable(this.f17754u);
        }
        if (obtainStyledAttributes.hasValue(C3788a.C3790b.ClassicsFooter_srlTextSizeTitle)) {
            this.f17748o.setTextSize(0, obtainStyledAttributes.getDimensionPixelSize(C3788a.C3790b.ClassicsFooter_srlTextSizeTitle, DensityUtil.m6490a(16.0f)));
        } else {
            this.f17748o.setTextSize(16.0f);
        }
        if (obtainStyledAttributes.hasValue(C3788a.C3790b.ClassicsFooter_srlPrimaryColor)) {
            m6501c(obtainStyledAttributes.getColor(C3788a.C3790b.ClassicsFooter_srlPrimaryColor, 0));
        }
        if (obtainStyledAttributes.hasValue(C3788a.C3790b.ClassicsFooter_srlAccentColor)) {
            mo6467b(obtainStyledAttributes.getColor(C3788a.C3790b.ClassicsFooter_srlAccentColor, 0));
        }
        obtainStyledAttributes.recycle();
    }

    @Override // com.scwang.smartrefresh.layout.p395d.InternalClassics, com.scwang.smartrefresh.layout.p395d.InternalAbstract, com.scwang.smartrefresh.layout.p392a.RefreshInternal
    /* renamed from: b */
    public void mo6470b(RefreshLayout iVar, int i, int i2) {
        if (!this.f17777h) {
            super.mo6470b(iVar, i, i2);
        }
    }

    @Override // com.scwang.smartrefresh.layout.p395d.InternalClassics, com.scwang.smartrefresh.layout.p395d.InternalAbstract, com.scwang.smartrefresh.layout.p392a.RefreshInternal
    /* renamed from: a */
    public int mo6459a(RefreshLayout iVar, boolean z) {
        if (this.f17777h) {
            return 0;
        }
        this.f17748o.setText(z ? f17774e : f17775f);
        return super.mo6459a(iVar, z);
    }

    @Override // com.scwang.smartrefresh.layout.p395d.InternalClassics, com.scwang.smartrefresh.layout.p395d.InternalAbstract, com.scwang.smartrefresh.layout.p392a.RefreshInternal
    @Deprecated
    public void setPrimaryColors(int... iArr) {
        if (this.f17742w == SpinnerStyle.FixedBehind) {
            super.setPrimaryColors(iArr);
        }
    }

    @Override // com.scwang.smartrefresh.layout.p392a.RefreshFooter
    /* renamed from: a */
    public boolean mo6472a(boolean z) {
        if (this.f17777h == z) {
            return true;
        }
        this.f17777h = z;
        ImageView imageView = this.f17749p;
        if (z) {
            this.f17748o.setText(f17776g);
            imageView.setVisibility(8);
            return true;
        }
        this.f17748o.setText(f17770a);
        imageView.setVisibility(0);
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.scwang.smartrefresh.layout.p395d.InternalAbstract, com.scwang.smartrefresh.layout.p396e.OnStateChangedListener
    /* renamed from: a */
    public void mo6460a(RefreshLayout iVar, RefreshState bVar, RefreshState bVar2) {
        ImageView imageView = this.f17749p;
        if (!this.f17777h) {
            switch (bVar2) {
                case None:
                    imageView.setVisibility(0);
                    break;
                case PullUpToLoad:
                    break;
                case Loading:
                case LoadReleased:
                    imageView.setVisibility(8);
                    this.f17748o.setText(f17772c);
                    return;
                case ReleaseToLoad:
                    this.f17748o.setText(f17771b);
                    imageView.animate().rotation(0.0f);
                    return;
                case Refreshing:
                    this.f17748o.setText(f17773d);
                    imageView.setVisibility(8);
                    return;
                default:
                    return;
            }
            this.f17748o.setText(f17770a);
            imageView.animate().rotation(180.0f);
        }
    }
}
