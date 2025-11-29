package com.scwang.smart.refresh.footer;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import com.scwang.smart.drawable.ProgressDrawable;
import com.scwang.smart.refresh.classics.ArrowDrawable;
import com.scwang.smart.refresh.classics.ClassicsAbstract;
import com.scwang.smart.refresh.footer.classics.C4599R;
import com.scwang.smart.refresh.layout.api.RefreshFooter;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import com.scwang.smart.refresh.layout.constant.SpinnerStyle;
import com.scwang.smart.refresh.layout.util.SmartUtil;

/* loaded from: classes2.dex */
public class ClassicsFooter extends ClassicsAbstract<ClassicsFooter> implements RefreshFooter {

    /* renamed from: t */
    public static String f32615t;

    /* renamed from: u */
    public static String f32616u;

    /* renamed from: v */
    public static String f32617v;

    /* renamed from: w */
    public static String f32618w;

    /* renamed from: x */
    public static String f32619x;

    /* renamed from: y */
    public static String f32620y;

    /* renamed from: z */
    public static String f32621z;

    /* renamed from: A */
    public String f32622A;

    /* renamed from: B */
    public String f32623B;

    /* renamed from: C */
    public String f32624C;

    /* renamed from: D */
    public String f32625D;

    /* renamed from: E */
    public String f32626E;

    /* renamed from: F */
    public String f32627F;

    /* renamed from: G */
    public String f32628G;

    /* renamed from: H */
    public boolean f32629H;

    /* renamed from: com.scwang.smart.refresh.footer.ClassicsFooter$1 */
    /* loaded from: classes2.dex */
    static /* synthetic */ class C45981 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f32630a = new int[RefreshState.values().length];

        static {
            try {
                f32630a[RefreshState.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f32630a[RefreshState.PullUpToLoad.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f32630a[RefreshState.Loading.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f32630a[RefreshState.LoadReleased.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f32630a[RefreshState.ReleaseToLoad.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f32630a[RefreshState.Refreshing.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public ClassicsFooter(Context context) {
        this(context, null);
    }

    @Override // com.scwang.smart.refresh.classics.ClassicsAbstract, com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.api.RefreshComponent
    /* renamed from: a */
    public int mo8497a(@NonNull RefreshLayout refreshLayout, boolean z) {
        super.mo8497a(refreshLayout, z);
        if (this.f32629H) {
            return 0;
        }
        this.f32602g.setText(z ? this.f32626E : this.f32627F);
        return this.f32611p;
    }

    @Override // com.scwang.smart.refresh.classics.ClassicsAbstract, com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.api.RefreshComponent
    @Deprecated
    public void setPrimaryColors(@ColorInt int... iArr) {
        if (this.f32883b == SpinnerStyle.f32872c) {
            super.setPrimaryColors(iArr);
        }
    }

    public ClassicsFooter(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f32629H = false;
        View.inflate(context, C4599R.C4601layout.srl_classics_footer, this);
        ImageView imageView = (ImageView) findViewById(C4599R.C4600id.srl_classics_arrow);
        this.f32603h = imageView;
        ImageView imageView2 = (ImageView) findViewById(C4599R.C4600id.srl_classics_progress);
        this.f32604i = imageView2;
        this.f32602g = (TextView) findViewById(C4599R.C4600id.srl_classics_title);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4599R.styleable.ClassicsFooter);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) imageView2.getLayoutParams();
        layoutParams2.rightMargin = obtainStyledAttributes.getDimensionPixelSize(C4599R.styleable.ClassicsFooter_srlDrawableMarginRight, SmartUtil.m8480a(20.0f));
        layoutParams.rightMargin = layoutParams2.rightMargin;
        layoutParams.width = obtainStyledAttributes.getLayoutDimension(C4599R.styleable.ClassicsFooter_srlDrawableArrowSize, layoutParams.width);
        layoutParams.height = obtainStyledAttributes.getLayoutDimension(C4599R.styleable.ClassicsFooter_srlDrawableArrowSize, layoutParams.height);
        layoutParams2.width = obtainStyledAttributes.getLayoutDimension(C4599R.styleable.ClassicsFooter_srlDrawableProgressSize, layoutParams2.width);
        layoutParams2.height = obtainStyledAttributes.getLayoutDimension(C4599R.styleable.ClassicsFooter_srlDrawableProgressSize, layoutParams2.height);
        layoutParams.width = obtainStyledAttributes.getLayoutDimension(C4599R.styleable.ClassicsFooter_srlDrawableSize, layoutParams.width);
        layoutParams.height = obtainStyledAttributes.getLayoutDimension(C4599R.styleable.ClassicsFooter_srlDrawableSize, layoutParams.height);
        layoutParams2.width = obtainStyledAttributes.getLayoutDimension(C4599R.styleable.ClassicsFooter_srlDrawableSize, layoutParams2.width);
        layoutParams2.height = obtainStyledAttributes.getLayoutDimension(C4599R.styleable.ClassicsFooter_srlDrawableSize, layoutParams2.height);
        this.f32611p = obtainStyledAttributes.getInt(C4599R.styleable.ClassicsFooter_srlFinishDuration, this.f32611p);
        this.f32883b = SpinnerStyle.f32875f[obtainStyledAttributes.getInt(C4599R.styleable.ClassicsFooter_srlClassicsSpinnerStyle, this.f32883b.f32876g)];
        if (obtainStyledAttributes.hasValue(C4599R.styleable.ClassicsFooter_srlDrawableArrow)) {
            this.f32603h.setImageDrawable(obtainStyledAttributes.getDrawable(C4599R.styleable.ClassicsFooter_srlDrawableArrow));
        } else if (this.f32603h.getDrawable() == null) {
            this.f32606k = new ArrowDrawable();
            this.f32606k.m8584a(-10066330);
            this.f32603h.setImageDrawable(this.f32606k);
        }
        if (obtainStyledAttributes.hasValue(C4599R.styleable.ClassicsFooter_srlDrawableProgress)) {
            this.f32604i.setImageDrawable(obtainStyledAttributes.getDrawable(C4599R.styleable.ClassicsFooter_srlDrawableProgress));
        } else if (this.f32604i.getDrawable() == null) {
            this.f32607l = new ProgressDrawable();
            this.f32607l.m8584a(-10066330);
            this.f32604i.setImageDrawable(this.f32607l);
        }
        if (obtainStyledAttributes.hasValue(C4599R.styleable.ClassicsFooter_srlTextSizeTitle)) {
            this.f32602g.setTextSize(0, obtainStyledAttributes.getDimensionPixelSize(C4599R.styleable.ClassicsFooter_srlTextSizeTitle, SmartUtil.m8480a(16.0f)));
        }
        if (obtainStyledAttributes.hasValue(C4599R.styleable.ClassicsFooter_srlPrimaryColor)) {
            super.m8581c(obtainStyledAttributes.getColor(C4599R.styleable.ClassicsFooter_srlPrimaryColor, 0));
        }
        if (obtainStyledAttributes.hasValue(C4599R.styleable.ClassicsFooter_srlAccentColor)) {
            super.mo8579a(obtainStyledAttributes.getColor(C4599R.styleable.ClassicsFooter_srlAccentColor, 0));
        }
        if (obtainStyledAttributes.hasValue(C4599R.styleable.ClassicsFooter_srlTextPulling)) {
            this.f32622A = obtainStyledAttributes.getString(C4599R.styleable.ClassicsFooter_srlTextPulling);
        } else {
            String str = f32615t;
            if (str != null) {
                this.f32622A = str;
            } else {
                this.f32622A = context.getString(C4599R.string.srl_footer_pulling);
            }
        }
        if (obtainStyledAttributes.hasValue(C4599R.styleable.ClassicsFooter_srlTextRelease)) {
            this.f32623B = obtainStyledAttributes.getString(C4599R.styleable.ClassicsFooter_srlTextRelease);
        } else {
            String str2 = f32616u;
            if (str2 != null) {
                this.f32623B = str2;
            } else {
                this.f32623B = context.getString(C4599R.string.srl_footer_release);
            }
        }
        if (obtainStyledAttributes.hasValue(C4599R.styleable.ClassicsFooter_srlTextLoading)) {
            this.f32624C = obtainStyledAttributes.getString(C4599R.styleable.ClassicsFooter_srlTextLoading);
        } else {
            String str3 = f32617v;
            if (str3 != null) {
                this.f32624C = str3;
            } else {
                this.f32624C = context.getString(C4599R.string.srl_footer_loading);
            }
        }
        if (obtainStyledAttributes.hasValue(C4599R.styleable.ClassicsFooter_srlTextRefreshing)) {
            this.f32625D = obtainStyledAttributes.getString(C4599R.styleable.ClassicsFooter_srlTextRefreshing);
        } else {
            String str4 = f32618w;
            if (str4 != null) {
                this.f32625D = str4;
            } else {
                this.f32625D = context.getString(C4599R.string.srl_footer_refreshing);
            }
        }
        if (obtainStyledAttributes.hasValue(C4599R.styleable.ClassicsFooter_srlTextFinish)) {
            this.f32626E = obtainStyledAttributes.getString(C4599R.styleable.ClassicsFooter_srlTextFinish);
        } else {
            String str5 = f32619x;
            if (str5 != null) {
                this.f32626E = str5;
            } else {
                this.f32626E = context.getString(C4599R.string.srl_footer_finish);
            }
        }
        if (obtainStyledAttributes.hasValue(C4599R.styleable.ClassicsFooter_srlTextFailed)) {
            this.f32627F = obtainStyledAttributes.getString(C4599R.styleable.ClassicsFooter_srlTextFailed);
        } else {
            String str6 = f32620y;
            if (str6 != null) {
                this.f32627F = str6;
            } else {
                this.f32627F = context.getString(C4599R.string.srl_footer_failed);
            }
        }
        if (obtainStyledAttributes.hasValue(C4599R.styleable.ClassicsFooter_srlTextNothing)) {
            this.f32628G = obtainStyledAttributes.getString(C4599R.styleable.ClassicsFooter_srlTextNothing);
        } else {
            String str7 = f32621z;
            if (str7 != null) {
                this.f32628G = str7;
            } else {
                this.f32628G = context.getString(C4599R.string.srl_footer_nothing);
            }
        }
        obtainStyledAttributes.recycle();
        imageView2.animate().setInterpolator(null);
        this.f32602g.setText(isInEditMode() ? this.f32624C : this.f32622A);
        if (isInEditMode()) {
            imageView.setVisibility(8);
        } else {
            imageView2.setVisibility(8);
        }
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.api.RefreshFooter
    /* renamed from: a */
    public boolean mo8496a(boolean z) {
        if (this.f32629H == z) {
            return true;
        }
        this.f32629H = z;
        ImageView imageView = this.f32603h;
        if (z) {
            this.f32602g.setText(this.f32628G);
            imageView.setVisibility(8);
            return true;
        }
        this.f32602g.setText(this.f32622A);
        imageView.setVisibility(0);
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.listener.OnStateChangedListener
    /* renamed from: a */
    public void mo8486a(@NonNull RefreshLayout refreshLayout, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        ImageView imageView = this.f32603h;
        if (!this.f32629H) {
            switch (C45981.f32630a[refreshState2.ordinal()]) {
                case 1:
                    imageView.setVisibility(0);
                    break;
                case 2:
                    break;
                case 3:
                case 4:
                    imageView.setVisibility(8);
                    this.f32602g.setText(this.f32624C);
                    return;
                case 5:
                    this.f32602g.setText(this.f32623B);
                    imageView.animate().rotation(0.0f);
                    return;
                case 6:
                    this.f32602g.setText(this.f32625D);
                    imageView.setVisibility(8);
                    return;
                default:
                    return;
            }
            this.f32602g.setText(this.f32622A);
            imageView.animate().rotation(180.0f);
        }
    }
}
