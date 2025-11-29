package com.scwang.smartrefresh.layout.footer;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import com.scwang.smartrefresh.layout.C6668R;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.constant.SpinnerStyle;
import com.scwang.smartrefresh.layout.internal.ArrowDrawable;
import com.scwang.smartrefresh.layout.internal.InternalClassics;
import com.scwang.smartrefresh.layout.internal.ProgressDrawable;
import com.scwang.smartrefresh.layout.p317a.RefreshFooter;
import com.scwang.smartrefresh.layout.p317a.RefreshLayout;
import com.scwang.smartrefresh.layout.p319c.C6692b;

/* loaded from: classes2.dex */
public class ClassicsFooter extends InternalClassics<ClassicsFooter> implements RefreshFooter {

    /* renamed from: a */
    public static String f33472a;

    /* renamed from: b */
    public static String f33473b;

    /* renamed from: c */
    public static String f33474c;

    /* renamed from: d */
    public static String f33475d;

    /* renamed from: e */
    public static String f33476e;

    /* renamed from: f */
    public static String f33477f;

    /* renamed from: g */
    public static String f33478g;

    /* renamed from: h */
    protected String f33479h;

    /* renamed from: i */
    protected String f33480i;

    /* renamed from: j */
    protected String f33481j;

    /* renamed from: k */
    protected String f33482k;

    /* renamed from: l */
    protected String f33483l;

    /* renamed from: m */
    protected String f33484m;

    /* renamed from: n */
    protected String f33485n;

    /* renamed from: o */
    protected boolean f33486o;

    public ClassicsFooter(Context context) {
        this(context, null);
    }

    public ClassicsFooter(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ClassicsFooter(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f33479h = null;
        this.f33480i = null;
        this.f33481j = null;
        this.f33482k = null;
        this.f33483l = null;
        this.f33484m = null;
        this.f33485n = null;
        this.f33486o = false;
        ImageView imageView = this.f33576E;
        ImageView imageView2 = this.f33577F;
        C6692b bVar = new C6692b();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6668R.styleable.ClassicsFooter);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) imageView2.getLayoutParams();
        layoutParams2.rightMargin = obtainStyledAttributes.getDimensionPixelSize(C6668R.styleable.ClassicsFooter_srlDrawableMarginRight, bVar.m5804b(20.0f));
        layoutParams.rightMargin = layoutParams2.rightMargin;
        layoutParams.width = obtainStyledAttributes.getLayoutDimension(C6668R.styleable.ClassicsFooter_srlDrawableArrowSize, layoutParams.width);
        layoutParams.height = obtainStyledAttributes.getLayoutDimension(C6668R.styleable.ClassicsFooter_srlDrawableArrowSize, layoutParams.height);
        layoutParams2.width = obtainStyledAttributes.getLayoutDimension(C6668R.styleable.ClassicsFooter_srlDrawableProgressSize, layoutParams2.width);
        layoutParams2.height = obtainStyledAttributes.getLayoutDimension(C6668R.styleable.ClassicsFooter_srlDrawableProgressSize, layoutParams2.height);
        layoutParams.width = obtainStyledAttributes.getLayoutDimension(C6668R.styleable.ClassicsFooter_srlDrawableSize, layoutParams.width);
        layoutParams.height = obtainStyledAttributes.getLayoutDimension(C6668R.styleable.ClassicsFooter_srlDrawableSize, layoutParams.height);
        layoutParams2.width = obtainStyledAttributes.getLayoutDimension(C6668R.styleable.ClassicsFooter_srlDrawableSize, layoutParams2.width);
        layoutParams2.height = obtainStyledAttributes.getLayoutDimension(C6668R.styleable.ClassicsFooter_srlDrawableSize, layoutParams2.height);
        this.f33585N = obtainStyledAttributes.getInt(C6668R.styleable.ClassicsFooter_srlFinishDuration, this.f33585N);
        this.f33570B = SpinnerStyle.values()[obtainStyledAttributes.getInt(C6668R.styleable.ClassicsFooter_srlClassicsSpinnerStyle, this.f33570B.ordinal())];
        if (obtainStyledAttributes.hasValue(C6668R.styleable.ClassicsFooter_srlDrawableArrow)) {
            this.f33576E.setImageDrawable(obtainStyledAttributes.getDrawable(C6668R.styleable.ClassicsFooter_srlDrawableArrow));
        } else {
            this.f33580I = new ArrowDrawable();
            this.f33580I.m5715a(-10066330);
            this.f33576E.setImageDrawable(this.f33580I);
        }
        if (obtainStyledAttributes.hasValue(C6668R.styleable.ClassicsFooter_srlDrawableProgress)) {
            this.f33577F.setImageDrawable(obtainStyledAttributes.getDrawable(C6668R.styleable.ClassicsFooter_srlDrawableProgress));
        } else {
            this.f33581J = new ProgressDrawable();
            this.f33581J.m5715a(-10066330);
            this.f33577F.setImageDrawable(this.f33581J);
        }
        if (obtainStyledAttributes.hasValue(C6668R.styleable.ClassicsFooter_srlTextSizeTitle)) {
            this.f33575D.setTextSize(0, obtainStyledAttributes.getDimensionPixelSize(C6668R.styleable.ClassicsFooter_srlTextSizeTitle, C6692b.m5806a(16.0f)));
        } else {
            this.f33575D.setTextSize(16.0f);
        }
        if (obtainStyledAttributes.hasValue(C6668R.styleable.ClassicsFooter_srlPrimaryColor)) {
            super.m5721e(obtainStyledAttributes.getColor(C6668R.styleable.ClassicsFooter_srlPrimaryColor, 0));
        }
        if (obtainStyledAttributes.hasValue(C6668R.styleable.ClassicsFooter_srlAccentColor)) {
            super.mo5729b(obtainStyledAttributes.getColor(C6668R.styleable.ClassicsFooter_srlAccentColor, 0));
        }
        if (obtainStyledAttributes.hasValue(C6668R.styleable.ClassicsFooter_srlTextPulling)) {
            this.f33479h = obtainStyledAttributes.getString(C6668R.styleable.ClassicsFooter_srlTextPulling);
        } else {
            String str = f33472a;
            if (str != null) {
                this.f33479h = str;
            } else {
                this.f33479h = context.getString(C6668R.string.srl_footer_pulling);
            }
        }
        if (obtainStyledAttributes.hasValue(C6668R.styleable.ClassicsFooter_srlTextRelease)) {
            this.f33480i = obtainStyledAttributes.getString(C6668R.styleable.ClassicsFooter_srlTextRelease);
        } else {
            String str2 = f33473b;
            if (str2 != null) {
                this.f33480i = str2;
            } else {
                this.f33480i = context.getString(C6668R.string.srl_footer_release);
            }
        }
        if (obtainStyledAttributes.hasValue(C6668R.styleable.ClassicsFooter_srlTextLoading)) {
            this.f33481j = obtainStyledAttributes.getString(C6668R.styleable.ClassicsFooter_srlTextLoading);
        } else {
            String str3 = f33474c;
            if (str3 != null) {
                this.f33481j = str3;
            } else {
                this.f33481j = context.getString(C6668R.string.srl_footer_loading);
            }
        }
        if (obtainStyledAttributes.hasValue(C6668R.styleable.ClassicsFooter_srlTextRefreshing)) {
            this.f33482k = obtainStyledAttributes.getString(C6668R.styleable.ClassicsFooter_srlTextRefreshing);
        } else {
            String str4 = f33475d;
            if (str4 != null) {
                this.f33482k = str4;
            } else {
                this.f33482k = context.getString(C6668R.string.srl_footer_refreshing);
            }
        }
        if (obtainStyledAttributes.hasValue(C6668R.styleable.ClassicsFooter_srlTextFinish)) {
            this.f33483l = obtainStyledAttributes.getString(C6668R.styleable.ClassicsFooter_srlTextFinish);
        } else {
            String str5 = f33476e;
            if (str5 != null) {
                this.f33483l = str5;
            } else {
                this.f33483l = context.getString(C6668R.string.srl_footer_finish);
            }
        }
        if (obtainStyledAttributes.hasValue(C6668R.styleable.ClassicsFooter_srlTextFailed)) {
            this.f33484m = obtainStyledAttributes.getString(C6668R.styleable.ClassicsFooter_srlTextFailed);
        } else {
            String str6 = f33477f;
            if (str6 != null) {
                this.f33484m = str6;
            } else {
                this.f33484m = context.getString(C6668R.string.srl_footer_failed);
            }
        }
        if (obtainStyledAttributes.hasValue(C6668R.styleable.ClassicsFooter_srlTextNothing)) {
            this.f33485n = obtainStyledAttributes.getString(C6668R.styleable.ClassicsFooter_srlTextNothing);
        } else {
            String str7 = f33478g;
            if (str7 != null) {
                this.f33485n = str7;
            } else {
                this.f33485n = context.getString(C6668R.string.srl_footer_nothing);
            }
        }
        obtainStyledAttributes.recycle();
        this.f33575D.setTextColor(-10066330);
        this.f33575D.setText(isInEditMode() ? this.f33481j : this.f33479h);
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalClassics, com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p317a.RefreshInternal
    /* renamed from: b */
    public void mo5727b(@NonNull RefreshLayout jVar, int i, int i2) {
        if (!this.f33486o) {
            super.mo5727b(jVar, i, i2);
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalClassics, com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p317a.RefreshInternal
    /* renamed from: a */
    public int mo5732a(@NonNull RefreshLayout jVar, boolean z) {
        if (this.f33486o) {
            return 0;
        }
        this.f33575D.setText(z ? this.f33483l : this.f33484m);
        return super.mo5732a(jVar, z);
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalClassics, com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p317a.RefreshInternal
    @Deprecated
    public void setPrimaryColors(@ColorInt int... iArr) {
        if (this.f33570B == SpinnerStyle.FixedBehind) {
            super.setPrimaryColors(iArr);
        }
    }

    @Override // com.scwang.smartrefresh.layout.p317a.RefreshFooter
    /* renamed from: a */
    public boolean mo5756a(boolean z) {
        if (this.f33486o == z) {
            return true;
        }
        this.f33486o = z;
        ImageView imageView = this.f33576E;
        if (z) {
            this.f33575D.setText(this.f33485n);
            imageView.setVisibility(8);
            return true;
        }
        this.f33575D.setText(this.f33479h);
        imageView.setVisibility(0);
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p318b.OnStateChangedListener
    /* renamed from: a */
    public void mo5737a(@NonNull RefreshLayout jVar, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        ImageView imageView = this.f33576E;
        if (!this.f33486o) {
            switch (refreshState2) {
                case None:
                    imageView.setVisibility(0);
                    break;
                case PullUpToLoad:
                    break;
                case Loading:
                case LoadReleased:
                    imageView.setVisibility(8);
                    this.f33575D.setText(this.f33481j);
                    return;
                case ReleaseToLoad:
                    this.f33575D.setText(this.f33480i);
                    imageView.animate().rotation(0.0f);
                    return;
                case Refreshing:
                    this.f33575D.setText(this.f33482k);
                    imageView.setVisibility(8);
                    return;
                default:
                    return;
            }
            this.f33575D.setText(this.f33479h);
            imageView.animate().rotation(180.0f);
        }
    }
}
