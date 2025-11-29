package com.scwang.smartrefresh.layout.footer;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import com.scwang.smartrefresh.layout.C5598R;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.constant.SpinnerStyle;
import com.scwang.smartrefresh.layout.internal.ArrowDrawable;
import com.scwang.smartrefresh.layout.internal.InternalClassics;
import com.scwang.smartrefresh.layout.internal.ProgressDrawable;
import com.scwang.smartrefresh.layout.p288a.RefreshFooter;
import com.scwang.smartrefresh.layout.p288a.RefreshLayout;
import com.scwang.smartrefresh.layout.p290c.DensityUtil;

/* loaded from: classes2.dex */
public class ClassicsFooter extends InternalClassics<ClassicsFooter> implements RefreshFooter {

    /* renamed from: a */
    public static String f29839a;

    /* renamed from: b */
    public static String f29840b;

    /* renamed from: c */
    public static String f29841c;

    /* renamed from: d */
    public static String f29842d;

    /* renamed from: e */
    public static String f29843e;

    /* renamed from: f */
    public static String f29844f;

    /* renamed from: g */
    public static String f29845g;

    /* renamed from: h */
    protected String f29846h;

    /* renamed from: i */
    protected String f29847i;

    /* renamed from: j */
    protected String f29848j;

    /* renamed from: k */
    protected String f29849k;

    /* renamed from: l */
    protected String f29850l;

    /* renamed from: m */
    protected String f29851m;

    /* renamed from: n */
    protected String f29852n;

    /* renamed from: o */
    protected boolean f29853o;

    public ClassicsFooter(Context context) {
        this(context, null);
    }

    public ClassicsFooter(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ClassicsFooter(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f29846h = null;
        this.f29847i = null;
        this.f29848j = null;
        this.f29849k = null;
        this.f29850l = null;
        this.f29851m = null;
        this.f29852n = null;
        this.f29853o = false;
        ImageView imageView = this.f29943E;
        ImageView imageView2 = this.f29944F;
        DensityUtil bVar = new DensityUtil();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5598R.styleable.ClassicsFooter);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) imageView2.getLayoutParams();
        layoutParams2.rightMargin = obtainStyledAttributes.getDimensionPixelSize(C5598R.styleable.ClassicsFooter_srlDrawableMarginRight, bVar.m5883b(20.0f));
        layoutParams.rightMargin = layoutParams2.rightMargin;
        layoutParams.width = obtainStyledAttributes.getLayoutDimension(C5598R.styleable.ClassicsFooter_srlDrawableArrowSize, layoutParams.width);
        layoutParams.height = obtainStyledAttributes.getLayoutDimension(C5598R.styleable.ClassicsFooter_srlDrawableArrowSize, layoutParams.height);
        layoutParams2.width = obtainStyledAttributes.getLayoutDimension(C5598R.styleable.ClassicsFooter_srlDrawableProgressSize, layoutParams2.width);
        layoutParams2.height = obtainStyledAttributes.getLayoutDimension(C5598R.styleable.ClassicsFooter_srlDrawableProgressSize, layoutParams2.height);
        layoutParams.width = obtainStyledAttributes.getLayoutDimension(C5598R.styleable.ClassicsFooter_srlDrawableSize, layoutParams.width);
        layoutParams.height = obtainStyledAttributes.getLayoutDimension(C5598R.styleable.ClassicsFooter_srlDrawableSize, layoutParams.height);
        layoutParams2.width = obtainStyledAttributes.getLayoutDimension(C5598R.styleable.ClassicsFooter_srlDrawableSize, layoutParams2.width);
        layoutParams2.height = obtainStyledAttributes.getLayoutDimension(C5598R.styleable.ClassicsFooter_srlDrawableSize, layoutParams2.height);
        this.f29952N = obtainStyledAttributes.getInt(C5598R.styleable.ClassicsFooter_srlFinishDuration, this.f29952N);
        this.f29937B = SpinnerStyle.values()[obtainStyledAttributes.getInt(C5598R.styleable.ClassicsFooter_srlClassicsSpinnerStyle, this.f29937B.ordinal())];
        if (obtainStyledAttributes.hasValue(C5598R.styleable.ClassicsFooter_srlDrawableArrow)) {
            this.f29943E.setImageDrawable(obtainStyledAttributes.getDrawable(C5598R.styleable.ClassicsFooter_srlDrawableArrow));
        } else {
            this.f29947I = new ArrowDrawable();
            this.f29947I.m5794a(-10066330);
            this.f29943E.setImageDrawable(this.f29947I);
        }
        if (obtainStyledAttributes.hasValue(C5598R.styleable.ClassicsFooter_srlDrawableProgress)) {
            this.f29944F.setImageDrawable(obtainStyledAttributes.getDrawable(C5598R.styleable.ClassicsFooter_srlDrawableProgress));
        } else {
            this.f29948J = new ProgressDrawable();
            this.f29948J.m5794a(-10066330);
            this.f29944F.setImageDrawable(this.f29948J);
        }
        if (obtainStyledAttributes.hasValue(C5598R.styleable.ClassicsFooter_srlTextSizeTitle)) {
            this.f29942D.setTextSize(0, obtainStyledAttributes.getDimensionPixelSize(C5598R.styleable.ClassicsFooter_srlTextSizeTitle, DensityUtil.m5885a(16.0f)));
        } else {
            this.f29942D.setTextSize(16.0f);
        }
        if (obtainStyledAttributes.hasValue(C5598R.styleable.ClassicsFooter_srlPrimaryColor)) {
            super.m5800e(obtainStyledAttributes.getColor(C5598R.styleable.ClassicsFooter_srlPrimaryColor, 0));
        }
        if (obtainStyledAttributes.hasValue(C5598R.styleable.ClassicsFooter_srlAccentColor)) {
            super.mo5808b(obtainStyledAttributes.getColor(C5598R.styleable.ClassicsFooter_srlAccentColor, 0));
        }
        if (obtainStyledAttributes.hasValue(C5598R.styleable.ClassicsFooter_srlTextPulling)) {
            this.f29846h = obtainStyledAttributes.getString(C5598R.styleable.ClassicsFooter_srlTextPulling);
        } else {
            String str = f29839a;
            if (str != null) {
                this.f29846h = str;
            } else {
                this.f29846h = context.getString(C5598R.string.srl_footer_pulling);
            }
        }
        if (obtainStyledAttributes.hasValue(C5598R.styleable.ClassicsFooter_srlTextRelease)) {
            this.f29847i = obtainStyledAttributes.getString(C5598R.styleable.ClassicsFooter_srlTextRelease);
        } else {
            String str2 = f29840b;
            if (str2 != null) {
                this.f29847i = str2;
            } else {
                this.f29847i = context.getString(C5598R.string.srl_footer_release);
            }
        }
        if (obtainStyledAttributes.hasValue(C5598R.styleable.ClassicsFooter_srlTextLoading)) {
            this.f29848j = obtainStyledAttributes.getString(C5598R.styleable.ClassicsFooter_srlTextLoading);
        } else {
            String str3 = f29841c;
            if (str3 != null) {
                this.f29848j = str3;
            } else {
                this.f29848j = context.getString(C5598R.string.srl_footer_loading);
            }
        }
        if (obtainStyledAttributes.hasValue(C5598R.styleable.ClassicsFooter_srlTextRefreshing)) {
            this.f29849k = obtainStyledAttributes.getString(C5598R.styleable.ClassicsFooter_srlTextRefreshing);
        } else {
            String str4 = f29842d;
            if (str4 != null) {
                this.f29849k = str4;
            } else {
                this.f29849k = context.getString(C5598R.string.srl_footer_refreshing);
            }
        }
        if (obtainStyledAttributes.hasValue(C5598R.styleable.ClassicsFooter_srlTextFinish)) {
            this.f29850l = obtainStyledAttributes.getString(C5598R.styleable.ClassicsFooter_srlTextFinish);
        } else {
            String str5 = f29843e;
            if (str5 != null) {
                this.f29850l = str5;
            } else {
                this.f29850l = context.getString(C5598R.string.srl_footer_finish);
            }
        }
        if (obtainStyledAttributes.hasValue(C5598R.styleable.ClassicsFooter_srlTextFailed)) {
            this.f29851m = obtainStyledAttributes.getString(C5598R.styleable.ClassicsFooter_srlTextFailed);
        } else {
            String str6 = f29844f;
            if (str6 != null) {
                this.f29851m = str6;
            } else {
                this.f29851m = context.getString(C5598R.string.srl_footer_failed);
            }
        }
        if (obtainStyledAttributes.hasValue(C5598R.styleable.ClassicsFooter_srlTextNothing)) {
            this.f29852n = obtainStyledAttributes.getString(C5598R.styleable.ClassicsFooter_srlTextNothing);
        } else {
            String str7 = f29845g;
            if (str7 != null) {
                this.f29852n = str7;
            } else {
                this.f29852n = context.getString(C5598R.string.srl_footer_nothing);
            }
        }
        obtainStyledAttributes.recycle();
        this.f29942D.setTextColor(-10066330);
        this.f29942D.setText(isInEditMode() ? this.f29848j : this.f29846h);
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalClassics, com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p288a.RefreshInternal
    /* renamed from: b */
    public void mo5806b(@NonNull RefreshLayout jVar, int i, int i2) {
        if (!this.f29853o) {
            super.mo5806b(jVar, i, i2);
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalClassics, com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p288a.RefreshInternal
    /* renamed from: a */
    public int mo5811a(@NonNull RefreshLayout jVar, boolean z) {
        if (this.f29853o) {
            return 0;
        }
        this.f29942D.setText(z ? this.f29850l : this.f29851m);
        return super.mo5811a(jVar, z);
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalClassics, com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p288a.RefreshInternal
    @Deprecated
    public void setPrimaryColors(@ColorInt int... iArr) {
        if (this.f29937B == SpinnerStyle.FixedBehind) {
            super.setPrimaryColors(iArr);
        }
    }

    @Override // com.scwang.smartrefresh.layout.p288a.RefreshFooter
    /* renamed from: a */
    public boolean mo5835a(boolean z) {
        if (this.f29853o == z) {
            return true;
        }
        this.f29853o = z;
        ImageView imageView = this.f29943E;
        if (z) {
            this.f29942D.setText(this.f29852n);
            imageView.setVisibility(8);
            return true;
        }
        this.f29942D.setText(this.f29846h);
        imageView.setVisibility(0);
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p289b.OnStateChangedListener
    /* renamed from: a */
    public void mo5816a(@NonNull RefreshLayout jVar, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        ImageView imageView = this.f29943E;
        if (!this.f29853o) {
            switch (refreshState2) {
                case None:
                    imageView.setVisibility(0);
                    break;
                case PullUpToLoad:
                    break;
                case Loading:
                case LoadReleased:
                    imageView.setVisibility(8);
                    this.f29942D.setText(this.f29848j);
                    return;
                case ReleaseToLoad:
                    this.f29942D.setText(this.f29847i);
                    imageView.animate().rotation(0.0f);
                    return;
                case Refreshing:
                    this.f29942D.setText(this.f29849k);
                    imageView.setVisibility(8);
                    return;
                default:
                    return;
            }
            this.f29942D.setText(this.f29846h);
            imageView.animate().rotation(180.0f);
        }
    }
}
