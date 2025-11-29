package com.scwang.smartrefresh.layout.footer;

import android.content.Context;
import android.content.res.TypedArray;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0237k;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.scwang.smartrefresh.layout.C11503R;
import com.scwang.smartrefresh.layout.constant.C11549b;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.internal.C11557a;
import com.scwang.smartrefresh.layout.internal.C11559c;
import com.scwang.smartrefresh.layout.internal.InternalClassics;
import com.scwang.smartrefresh.layout.p316a.AbstractC11532f;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.scwang.smartrefresh.layout.p318c.animationInterpolatorC11547b;

/* loaded from: classes4.dex */
public class ClassicsFooter extends InternalClassics<ClassicsFooter> implements AbstractC11532f {

    /* renamed from: a */
    public static String f39536a;

    /* renamed from: b */
    public static String f39537b;

    /* renamed from: c */
    public static String f39538c;

    /* renamed from: d */
    public static String f39539d;

    /* renamed from: e */
    public static String f39540e;

    /* renamed from: f */
    public static String f39541f;

    /* renamed from: g */
    public static String f39542g;

    /* renamed from: h */
    protected String f39543h;

    /* renamed from: i */
    protected String f39544i;

    /* renamed from: j */
    protected String f39545j;

    /* renamed from: k */
    protected String f39546k;

    /* renamed from: l */
    protected String f39547l;

    /* renamed from: m */
    protected String f39548m;

    /* renamed from: n */
    protected String f39549n;

    /* renamed from: o */
    protected boolean f39550o;

    public ClassicsFooter(Context context) {
        this(context, null);
    }

    public ClassicsFooter(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f39550o = false;
        View.inflate(context, C11503R.C11505layout.srl_classics_footer, this);
        ImageView imageView = (ImageView) findViewById(C11503R.C11504id.srl_classics_arrow);
        this.f39641E = imageView;
        ImageView imageView2 = (ImageView) findViewById(C11503R.C11504id.srl_classics_progress);
        this.f39642F = imageView2;
        this.f39640A = (TextView) findViewById(C11503R.C11504id.srl_classics_title);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C11503R.styleable.ClassicsFooter);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) imageView2.getLayoutParams();
        layoutParams2.rightMargin = obtainStyledAttributes.getDimensionPixelSize(C11503R.styleable.ClassicsFooter_srlDrawableMarginRight, animationInterpolatorC11547b.m33316a(20.0f));
        layoutParams.rightMargin = layoutParams2.rightMargin;
        layoutParams.width = obtainStyledAttributes.getLayoutDimension(C11503R.styleable.ClassicsFooter_srlDrawableArrowSize, layoutParams.width);
        layoutParams.height = obtainStyledAttributes.getLayoutDimension(C11503R.styleable.ClassicsFooter_srlDrawableArrowSize, layoutParams.height);
        layoutParams2.width = obtainStyledAttributes.getLayoutDimension(C11503R.styleable.ClassicsFooter_srlDrawableProgressSize, layoutParams2.width);
        layoutParams2.height = obtainStyledAttributes.getLayoutDimension(C11503R.styleable.ClassicsFooter_srlDrawableProgressSize, layoutParams2.height);
        layoutParams.width = obtainStyledAttributes.getLayoutDimension(C11503R.styleable.ClassicsFooter_srlDrawableSize, layoutParams.width);
        layoutParams.height = obtainStyledAttributes.getLayoutDimension(C11503R.styleable.ClassicsFooter_srlDrawableSize, layoutParams.height);
        layoutParams2.width = obtainStyledAttributes.getLayoutDimension(C11503R.styleable.ClassicsFooter_srlDrawableSize, layoutParams2.width);
        layoutParams2.height = obtainStyledAttributes.getLayoutDimension(C11503R.styleable.ClassicsFooter_srlDrawableSize, layoutParams2.height);
        this.f39649M = obtainStyledAttributes.getInt(C11503R.styleable.ClassicsFooter_srlFinishDuration, this.f39649M);
        this.f39635C = C11549b.f39523f[obtainStyledAttributes.getInt(C11503R.styleable.ClassicsFooter_srlClassicsSpinnerStyle, this.f39635C.f39524g)];
        if (obtainStyledAttributes.hasValue(C11503R.styleable.ClassicsFooter_srlDrawableArrow)) {
            this.f39641E.setImageDrawable(obtainStyledAttributes.getDrawable(C11503R.styleable.ClassicsFooter_srlDrawableArrow));
        } else if (this.f39641E.getDrawable() == null) {
            this.f39644H = new C11557a();
            this.f39644H.m33229a(-10066330);
            this.f39641E.setImageDrawable(this.f39644H);
        }
        if (obtainStyledAttributes.hasValue(C11503R.styleable.ClassicsFooter_srlDrawableProgress)) {
            this.f39642F.setImageDrawable(obtainStyledAttributes.getDrawable(C11503R.styleable.ClassicsFooter_srlDrawableProgress));
        } else if (this.f39642F.getDrawable() == null) {
            this.f39645I = new C11559c();
            this.f39645I.m33229a(-10066330);
            this.f39642F.setImageDrawable(this.f39645I);
        }
        if (obtainStyledAttributes.hasValue(C11503R.styleable.ClassicsFooter_srlTextSizeTitle)) {
            this.f39640A.setTextSize(0, obtainStyledAttributes.getDimensionPixelSize(C11503R.styleable.ClassicsFooter_srlTextSizeTitle, animationInterpolatorC11547b.m33316a(16.0f)));
        }
        if (obtainStyledAttributes.hasValue(C11503R.styleable.ClassicsFooter_srlPrimaryColor)) {
            super.m33235e(obtainStyledAttributes.getColor(C11503R.styleable.ClassicsFooter_srlPrimaryColor, 0));
        }
        if (obtainStyledAttributes.hasValue(C11503R.styleable.ClassicsFooter_srlAccentColor)) {
            super.mo33243b(obtainStyledAttributes.getColor(C11503R.styleable.ClassicsFooter_srlAccentColor, 0));
        }
        if (obtainStyledAttributes.hasValue(C11503R.styleable.ClassicsFooter_srlTextPulling)) {
            this.f39543h = obtainStyledAttributes.getString(C11503R.styleable.ClassicsFooter_srlTextPulling);
        } else {
            String str = f39536a;
            if (str != null) {
                this.f39543h = str;
            } else {
                this.f39543h = context.getString(C11503R.string.srl_footer_pulling);
            }
        }
        if (obtainStyledAttributes.hasValue(C11503R.styleable.ClassicsFooter_srlTextRelease)) {
            this.f39544i = obtainStyledAttributes.getString(C11503R.styleable.ClassicsFooter_srlTextRelease);
        } else {
            String str2 = f39537b;
            if (str2 != null) {
                this.f39544i = str2;
            } else {
                this.f39544i = context.getString(C11503R.string.srl_footer_release);
            }
        }
        if (obtainStyledAttributes.hasValue(C11503R.styleable.ClassicsFooter_srlTextLoading)) {
            this.f39545j = obtainStyledAttributes.getString(C11503R.styleable.ClassicsFooter_srlTextLoading);
        } else {
            String str3 = f39538c;
            if (str3 != null) {
                this.f39545j = str3;
            } else {
                this.f39545j = context.getString(C11503R.string.srl_footer_loading);
            }
        }
        if (obtainStyledAttributes.hasValue(C11503R.styleable.ClassicsFooter_srlTextRefreshing)) {
            this.f39546k = obtainStyledAttributes.getString(C11503R.styleable.ClassicsFooter_srlTextRefreshing);
        } else {
            String str4 = f39539d;
            if (str4 != null) {
                this.f39546k = str4;
            } else {
                this.f39546k = context.getString(C11503R.string.srl_footer_refreshing);
            }
        }
        if (obtainStyledAttributes.hasValue(C11503R.styleable.ClassicsFooter_srlTextFinish)) {
            this.f39547l = obtainStyledAttributes.getString(C11503R.styleable.ClassicsFooter_srlTextFinish);
        } else {
            String str5 = f39540e;
            if (str5 != null) {
                this.f39547l = str5;
            } else {
                this.f39547l = context.getString(C11503R.string.srl_footer_finish);
            }
        }
        if (obtainStyledAttributes.hasValue(C11503R.styleable.ClassicsFooter_srlTextFailed)) {
            this.f39548m = obtainStyledAttributes.getString(C11503R.styleable.ClassicsFooter_srlTextFailed);
        } else {
            String str6 = f39541f;
            if (str6 != null) {
                this.f39548m = str6;
            } else {
                this.f39548m = context.getString(C11503R.string.srl_footer_failed);
            }
        }
        if (obtainStyledAttributes.hasValue(C11503R.styleable.ClassicsFooter_srlTextNothing)) {
            this.f39549n = obtainStyledAttributes.getString(C11503R.styleable.ClassicsFooter_srlTextNothing);
        } else {
            String str7 = f39542g;
            if (str7 != null) {
                this.f39549n = str7;
            } else {
                this.f39549n = context.getString(C11503R.string.srl_footer_nothing);
            }
        }
        obtainStyledAttributes.recycle();
        imageView2.animate().setInterpolator(null);
        this.f39640A.setText(isInEditMode() ? this.f39545j : this.f39543h);
        if (isInEditMode()) {
            imageView.setVisibility(8);
        } else {
            imageView2.setVisibility(8);
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalClassics, com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p316a.AbstractC11534h
    /* renamed from: a */
    public int mo33246a(@AbstractC0208af AbstractC11536j jVar, boolean z) {
        super.mo33246a(jVar, z);
        if (this.f39550o) {
            return 0;
        }
        this.f39640A.setText(z ? this.f39547l : this.f39548m);
        return this.f39649M;
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalClassics, com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p316a.AbstractC11534h
    @Deprecated
    public void setPrimaryColors(@AbstractC0237k int... iArr) {
        if (this.f39635C == C11549b.f39520c) {
            super.setPrimaryColors(iArr);
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p316a.AbstractC11532f
    /* renamed from: a */
    public boolean mo33251a(boolean z) {
        if (this.f39550o == z) {
            return true;
        }
        this.f39550o = z;
        ImageView imageView = this.f39641E;
        if (z) {
            this.f39640A.setText(this.f39549n);
            imageView.setVisibility(8);
            return true;
        }
        this.f39640A.setText(this.f39543h);
        imageView.setVisibility(0);
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p317b.AbstractC11543f
    /* renamed from: a */
    public void mo33252a(@AbstractC0208af AbstractC11536j jVar, @AbstractC0208af RefreshState refreshState, @AbstractC0208af RefreshState refreshState2) {
        ImageView imageView = this.f39641E;
        if (!this.f39550o) {
            switch (refreshState2) {
                case None:
                    imageView.setVisibility(0);
                    break;
                case PullUpToLoad:
                    break;
                case Loading:
                case LoadReleased:
                    imageView.setVisibility(8);
                    this.f39640A.setText(this.f39545j);
                    return;
                case ReleaseToLoad:
                    this.f39640A.setText(this.f39544i);
                    imageView.animate().rotation(0.0f);
                    return;
                case Refreshing:
                    this.f39640A.setText(this.f39546k);
                    imageView.setVisibility(8);
                    return;
                default:
                    return;
            }
            this.f39640A.setText(this.f39543h);
            imageView.animate().rotation(180.0f);
        }
    }
}
