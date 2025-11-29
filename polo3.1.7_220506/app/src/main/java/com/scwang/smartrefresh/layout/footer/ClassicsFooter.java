package com.scwang.smartrefresh.layout.footer;

import android.content.Context;
import android.content.res.TypedArray;
import android.support.annotation.ColorInt;
import android.support.annotation.NonNull;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.scwang.smartrefresh.layout.R$id;
import com.scwang.smartrefresh.layout.R$layout;
import com.scwang.smartrefresh.layout.R$string;
import com.scwang.smartrefresh.layout.R$styleable;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.internal.InternalClassics;
import p067e.p282r.p283a.p284a.p285a.RefreshFooter;
import p067e.p282r.p283a.p284a.p285a.RefreshLayout;
import p067e.p282r.p283a.p284a.p286b.SpinnerStyle;
import p067e.p282r.p283a.p284a.p288d.ArrowDrawable;
import p067e.p282r.p283a.p284a.p288d.ProgressDrawable;
import p067e.p282r.p283a.p284a.p290f.SmartUtil;

/* loaded from: classes.dex */
public class ClassicsFooter extends InternalClassics<ClassicsFooter> implements RefreshFooter {

    /* renamed from: A */
    public static String f4413A;

    /* renamed from: B */
    public static String f4414B;

    /* renamed from: C */
    public static String f4415C;

    /* renamed from: D */
    public static String f4416D;

    /* renamed from: E */
    public static String f4417E;

    /* renamed from: F */
    public static String f4418F;

    /* renamed from: z */
    public static String f4419z;

    /* renamed from: r */
    public String f4420r;

    /* renamed from: s */
    public String f4421s;

    /* renamed from: t */
    public String f4422t;

    /* renamed from: u */
    public String f4423u;

    /* renamed from: v */
    public String f4424v;

    /* renamed from: w */
    public String f4425w;

    /* renamed from: x */
    public String f4426x;

    /* renamed from: y */
    public boolean f4427y;

    /* renamed from: com.scwang.smartrefresh.layout.footer.ClassicsFooter$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C1830a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f4428a = new int[RefreshState.values().length];

        static {
            try {
                f4428a[RefreshState.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4428a[RefreshState.PullUpToLoad.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4428a[RefreshState.Loading.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4428a[RefreshState.LoadReleased.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f4428a[RefreshState.ReleaseToLoad.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f4428a[RefreshState.Refreshing.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public ClassicsFooter(Context context) {
        this(context, null);
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalClassics, com.scwang.smartrefresh.layout.internal.InternalAbstract, p067e.p282r.p283a.p284a.p285a.RefreshInternal
    /* renamed from: a */
    public int mo4746a(@NonNull RefreshLayout jVar, boolean z) {
        super.mo4746a(jVar, z);
        if (this.f4427y) {
            return 0;
        }
        this.f4496e.setText(z ? this.f4424v : this.f4425w);
        return this.f4505n;
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, p067e.p282r.p283a.p284a.p285a.RefreshFooter
    public boolean setNoMoreData(boolean z) {
        if (this.f4427y == z) {
            return true;
        }
        this.f4427y = z;
        ImageView imageView = this.f4497f;
        if (z) {
            this.f4496e.setText(this.f4426x);
            imageView.setVisibility(8);
            return true;
        }
        this.f4496e.setText(this.f4420r);
        imageView.setVisibility(0);
        return true;
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalClassics, com.scwang.smartrefresh.layout.internal.InternalAbstract, p067e.p282r.p283a.p284a.p285a.RefreshInternal
    @Deprecated
    public void setPrimaryColors(@ColorInt int... iArr) {
        if (this.f4494c == SpinnerStyle.f17377f) {
            super.setPrimaryColors(iArr);
        }
    }

    public ClassicsFooter(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f4427y = false;
        View.inflate(context, R$layout.srl_classics_footer, this);
        ImageView imageView = (ImageView) findViewById(R$id.srl_classics_arrow);
        this.f4497f = imageView;
        ImageView imageView2 = (ImageView) findViewById(R$id.srl_classics_progress);
        this.f4498g = imageView2;
        this.f4496e = (TextView) findViewById(R$id.srl_classics_title);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ClassicsFooter);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) imageView2.getLayoutParams();
        layoutParams2.rightMargin = obtainStyledAttributes.getDimensionPixelSize(R$styleable.ClassicsFooter_srlDrawableMarginRight, SmartUtil.m4718a(20.0f));
        layoutParams.rightMargin = layoutParams2.rightMargin;
        layoutParams.width = obtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsFooter_srlDrawableArrowSize, layoutParams.width);
        layoutParams.height = obtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsFooter_srlDrawableArrowSize, layoutParams.height);
        layoutParams2.width = obtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsFooter_srlDrawableProgressSize, layoutParams2.width);
        layoutParams2.height = obtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsFooter_srlDrawableProgressSize, layoutParams2.height);
        layoutParams.width = obtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsFooter_srlDrawableSize, layoutParams.width);
        layoutParams.height = obtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsFooter_srlDrawableSize, layoutParams.height);
        layoutParams2.width = obtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsFooter_srlDrawableSize, layoutParams2.width);
        layoutParams2.height = obtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsFooter_srlDrawableSize, layoutParams2.height);
        this.f4505n = obtainStyledAttributes.getInt(R$styleable.ClassicsFooter_srlFinishDuration, this.f4505n);
        this.f4494c = SpinnerStyle.f17380i[obtainStyledAttributes.getInt(R$styleable.ClassicsFooter_srlClassicsSpinnerStyle, this.f4494c.f17381a)];
        if (obtainStyledAttributes.hasValue(R$styleable.ClassicsFooter_srlDrawableArrow)) {
            this.f4497f.setImageDrawable(obtainStyledAttributes.getDrawable(R$styleable.ClassicsFooter_srlDrawableArrow));
        } else if (this.f4497f.getDrawable() == null) {
            this.f4500i = new ArrowDrawable();
            this.f4500i.m4731a(-10066330);
            this.f4497f.setImageDrawable(this.f4500i);
        }
        if (obtainStyledAttributes.hasValue(R$styleable.ClassicsFooter_srlDrawableProgress)) {
            this.f4498g.setImageDrawable(obtainStyledAttributes.getDrawable(R$styleable.ClassicsFooter_srlDrawableProgress));
        } else if (this.f4498g.getDrawable() == null) {
            this.f4501j = new ProgressDrawable();
            this.f4501j.m4731a(-10066330);
            this.f4498g.setImageDrawable(this.f4501j);
        }
        if (obtainStyledAttributes.hasValue(R$styleable.ClassicsFooter_srlTextSizeTitle)) {
            this.f4496e.setTextSize(0, obtainStyledAttributes.getDimensionPixelSize(R$styleable.ClassicsFooter_srlTextSizeTitle, SmartUtil.m4718a(16.0f)));
        }
        if (obtainStyledAttributes.hasValue(R$styleable.ClassicsFooter_srlPrimaryColor)) {
            super.m18492c(obtainStyledAttributes.getColor(R$styleable.ClassicsFooter_srlPrimaryColor, 0));
        }
        if (obtainStyledAttributes.hasValue(R$styleable.ClassicsFooter_srlAccentColor)) {
            super.mo18496a(obtainStyledAttributes.getColor(R$styleable.ClassicsFooter_srlAccentColor, 0));
        }
        if (obtainStyledAttributes.hasValue(R$styleable.ClassicsFooter_srlTextPulling)) {
            this.f4420r = obtainStyledAttributes.getString(R$styleable.ClassicsFooter_srlTextPulling);
        } else {
            String str = f4419z;
            if (str != null) {
                this.f4420r = str;
            } else {
                this.f4420r = context.getString(R$string.srl_footer_pulling);
            }
        }
        if (obtainStyledAttributes.hasValue(R$styleable.ClassicsFooter_srlTextRelease)) {
            this.f4421s = obtainStyledAttributes.getString(R$styleable.ClassicsFooter_srlTextRelease);
        } else {
            String str2 = f4413A;
            if (str2 != null) {
                this.f4421s = str2;
            } else {
                this.f4421s = context.getString(R$string.srl_footer_release);
            }
        }
        if (obtainStyledAttributes.hasValue(R$styleable.ClassicsFooter_srlTextLoading)) {
            this.f4422t = obtainStyledAttributes.getString(R$styleable.ClassicsFooter_srlTextLoading);
        } else {
            String str3 = f4414B;
            if (str3 != null) {
                this.f4422t = str3;
            } else {
                this.f4422t = context.getString(R$string.srl_footer_loading);
            }
        }
        if (obtainStyledAttributes.hasValue(R$styleable.ClassicsFooter_srlTextRefreshing)) {
            this.f4423u = obtainStyledAttributes.getString(R$styleable.ClassicsFooter_srlTextRefreshing);
        } else {
            String str4 = f4415C;
            if (str4 != null) {
                this.f4423u = str4;
            } else {
                this.f4423u = context.getString(R$string.srl_footer_refreshing);
            }
        }
        if (obtainStyledAttributes.hasValue(R$styleable.ClassicsFooter_srlTextFinish)) {
            this.f4424v = obtainStyledAttributes.getString(R$styleable.ClassicsFooter_srlTextFinish);
        } else {
            String str5 = f4416D;
            if (str5 != null) {
                this.f4424v = str5;
            } else {
                this.f4424v = context.getString(R$string.srl_footer_finish);
            }
        }
        if (obtainStyledAttributes.hasValue(R$styleable.ClassicsFooter_srlTextFailed)) {
            this.f4425w = obtainStyledAttributes.getString(R$styleable.ClassicsFooter_srlTextFailed);
        } else {
            String str6 = f4417E;
            if (str6 != null) {
                this.f4425w = str6;
            } else {
                this.f4425w = context.getString(R$string.srl_footer_failed);
            }
        }
        if (obtainStyledAttributes.hasValue(R$styleable.ClassicsFooter_srlTextNothing)) {
            this.f4426x = obtainStyledAttributes.getString(R$styleable.ClassicsFooter_srlTextNothing);
        } else {
            String str7 = f4418F;
            if (str7 != null) {
                this.f4426x = str7;
            } else {
                this.f4426x = context.getString(R$string.srl_footer_nothing);
            }
        }
        obtainStyledAttributes.recycle();
        imageView2.animate().setInterpolator(null);
        this.f4496e.setText(isInEditMode() ? this.f4422t : this.f4420r);
        if (isInEditMode()) {
            imageView.setVisibility(8);
        } else {
            imageView2.setVisibility(8);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, p067e.p282r.p283a.p284a.p289e.OnStateChangedListener
    /* renamed from: a */
    public void mo4720a(@NonNull RefreshLayout jVar, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        ImageView imageView = this.f4497f;
        if (!this.f4427y) {
            switch (C1830a.f4428a[refreshState2.ordinal()]) {
                case 1:
                    imageView.setVisibility(0);
                    break;
                case 2:
                    break;
                case 3:
                case 4:
                    imageView.setVisibility(8);
                    this.f4496e.setText(this.f4422t);
                    return;
                case 5:
                    this.f4496e.setText(this.f4421s);
                    imageView.animate().rotation(0.0f);
                    return;
                case 6:
                    this.f4496e.setText(this.f4423u);
                    imageView.setVisibility(8);
                    return;
                default:
                    return;
            }
            this.f4496e.setText(this.f4420r);
            imageView.animate().rotation(180.0f);
        }
    }
}
