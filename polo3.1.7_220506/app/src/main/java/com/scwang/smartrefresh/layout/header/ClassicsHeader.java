package com.scwang.smartrefresh.layout.header;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.support.annotation.ColorInt;
import android.support.annotation.NonNull;
import android.support.p001v4.app.FragmentActivity;
import android.support.p001v4.app.FragmentManager;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.scwang.smartrefresh.layout.R$id;
import com.scwang.smartrefresh.layout.R$layout;
import com.scwang.smartrefresh.layout.R$string;
import com.scwang.smartrefresh.layout.R$styleable;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.internal.InternalClassics;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import p067e.p282r.p283a.p284a.p285a.RefreshHeader;
import p067e.p282r.p283a.p284a.p285a.RefreshKernel;
import p067e.p282r.p283a.p284a.p285a.RefreshLayout;
import p067e.p282r.p283a.p284a.p286b.SpinnerStyle;
import p067e.p282r.p283a.p284a.p288d.ArrowDrawable;
import p067e.p282r.p283a.p284a.p288d.ProgressDrawable;
import p067e.p282r.p283a.p284a.p290f.SmartUtil;

/* loaded from: classes.dex */
public class ClassicsHeader extends InternalClassics<ClassicsHeader> implements RefreshHeader {

    /* renamed from: F */
    public static String f4455F;

    /* renamed from: G */
    public static String f4456G;

    /* renamed from: H */
    public static String f4457H;

    /* renamed from: I */
    public static String f4458I;

    /* renamed from: J */
    public static String f4459J;

    /* renamed from: K */
    public static String f4460K;

    /* renamed from: L */
    public static String f4461L;

    /* renamed from: M */
    public static String f4462M;

    /* renamed from: A */
    public String f4463A;

    /* renamed from: B */
    public String f4464B;

    /* renamed from: C */
    public String f4465C;

    /* renamed from: D */
    public String f4466D;

    /* renamed from: E */
    public String f4467E;

    /* renamed from: r */
    public String f4468r;

    /* renamed from: s */
    public Date f4469s;

    /* renamed from: t */
    public TextView f4470t;

    /* renamed from: u */
    public SharedPreferences f4471u;

    /* renamed from: v */
    public DateFormat f4472v;

    /* renamed from: w */
    public boolean f4473w;

    /* renamed from: x */
    public String f4474x;

    /* renamed from: y */
    public String f4475y;

    /* renamed from: z */
    public String f4476z;

    /* renamed from: com.scwang.smartrefresh.layout.header.ClassicsHeader$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C1833a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f4477a = new int[RefreshState.values().length];

        static {
            try {
                f4477a[RefreshState.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4477a[RefreshState.PullDownToRefresh.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4477a[RefreshState.Refreshing.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4477a[RefreshState.RefreshReleased.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f4477a[RefreshState.ReleaseToRefresh.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f4477a[RefreshState.ReleaseToTwoLevel.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f4477a[RefreshState.Loading.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public ClassicsHeader(Context context) {
        this(context, null);
    }

    /* renamed from: d */
    public ClassicsHeader m18502d(float f) {
        this.f4470t.setTextSize(f);
        RefreshKernel iVar = this.f4499h;
        if (iVar != null) {
            iVar.mo4742a(this);
        }
        return this;
    }

    public ClassicsHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        FragmentManager supportFragmentManager;
        this.f4468r = "LAST_UPDATE_TIME";
        this.f4473w = true;
        View.inflate(context, R$layout.srl_classics_header, this);
        ImageView imageView = (ImageView) findViewById(R$id.srl_classics_arrow);
        this.f4497f = imageView;
        TextView textView = (TextView) findViewById(R$id.srl_classics_update);
        this.f4470t = textView;
        ImageView imageView2 = (ImageView) findViewById(R$id.srl_classics_progress);
        this.f4498g = imageView2;
        this.f4496e = (TextView) findViewById(R$id.srl_classics_title);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ClassicsHeader);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) imageView2.getLayoutParams();
        new LinearLayout.LayoutParams(-2, -2).topMargin = obtainStyledAttributes.getDimensionPixelSize(R$styleable.ClassicsHeader_srlTextTimeMarginTop, SmartUtil.m4718a(0.0f));
        layoutParams2.rightMargin = obtainStyledAttributes.getDimensionPixelSize(R$styleable.ClassicsFooter_srlDrawableMarginRight, SmartUtil.m4718a(20.0f));
        layoutParams.rightMargin = layoutParams2.rightMargin;
        layoutParams.width = obtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsHeader_srlDrawableArrowSize, layoutParams.width);
        layoutParams.height = obtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsHeader_srlDrawableArrowSize, layoutParams.height);
        layoutParams2.width = obtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsHeader_srlDrawableProgressSize, layoutParams2.width);
        layoutParams2.height = obtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsHeader_srlDrawableProgressSize, layoutParams2.height);
        layoutParams.width = obtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsHeader_srlDrawableSize, layoutParams.width);
        layoutParams.height = obtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsHeader_srlDrawableSize, layoutParams.height);
        layoutParams2.width = obtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsHeader_srlDrawableSize, layoutParams2.width);
        layoutParams2.height = obtainStyledAttributes.getLayoutDimension(R$styleable.ClassicsHeader_srlDrawableSize, layoutParams2.height);
        this.f4505n = obtainStyledAttributes.getInt(R$styleable.ClassicsHeader_srlFinishDuration, this.f4505n);
        this.f4473w = obtainStyledAttributes.getBoolean(R$styleable.ClassicsHeader_srlEnableLastTime, this.f4473w);
        this.f4494c = SpinnerStyle.f17380i[obtainStyledAttributes.getInt(R$styleable.ClassicsHeader_srlClassicsSpinnerStyle, this.f4494c.f17381a)];
        if (obtainStyledAttributes.hasValue(R$styleable.ClassicsHeader_srlDrawableArrow)) {
            this.f4497f.setImageDrawable(obtainStyledAttributes.getDrawable(R$styleable.ClassicsHeader_srlDrawableArrow));
        } else if (this.f4497f.getDrawable() == null) {
            this.f4500i = new ArrowDrawable();
            this.f4500i.m4731a(-10066330);
            this.f4497f.setImageDrawable(this.f4500i);
        }
        if (obtainStyledAttributes.hasValue(R$styleable.ClassicsHeader_srlDrawableProgress)) {
            this.f4498g.setImageDrawable(obtainStyledAttributes.getDrawable(R$styleable.ClassicsHeader_srlDrawableProgress));
        } else if (this.f4498g.getDrawable() == null) {
            this.f4501j = new ProgressDrawable();
            this.f4501j.m4731a(-10066330);
            this.f4498g.setImageDrawable(this.f4501j);
        }
        if (obtainStyledAttributes.hasValue(R$styleable.ClassicsHeader_srlTextSizeTitle)) {
            this.f4496e.setTextSize(0, obtainStyledAttributes.getDimensionPixelSize(R$styleable.ClassicsHeader_srlTextSizeTitle, SmartUtil.m4718a(16.0f)));
        }
        if (obtainStyledAttributes.hasValue(R$styleable.ClassicsHeader_srlTextSizeTime)) {
            this.f4470t.setTextSize(0, obtainStyledAttributes.getDimensionPixelSize(R$styleable.ClassicsHeader_srlTextSizeTime, SmartUtil.m4718a(12.0f)));
        }
        if (obtainStyledAttributes.hasValue(R$styleable.ClassicsHeader_srlPrimaryColor)) {
            super.m18492c(obtainStyledAttributes.getColor(R$styleable.ClassicsHeader_srlPrimaryColor, 0));
        }
        if (obtainStyledAttributes.hasValue(R$styleable.ClassicsHeader_srlAccentColor)) {
            mo18496a(obtainStyledAttributes.getColor(R$styleable.ClassicsHeader_srlAccentColor, 0));
        }
        if (obtainStyledAttributes.hasValue(R$styleable.ClassicsHeader_srlTextPulling)) {
            this.f4474x = obtainStyledAttributes.getString(R$styleable.ClassicsHeader_srlTextPulling);
        } else {
            String str = f4455F;
            if (str != null) {
                this.f4474x = str;
            } else {
                this.f4474x = context.getString(R$string.srl_header_pulling);
            }
        }
        if (obtainStyledAttributes.hasValue(R$styleable.ClassicsHeader_srlTextLoading)) {
            this.f4476z = obtainStyledAttributes.getString(R$styleable.ClassicsHeader_srlTextLoading);
        } else {
            String str2 = f4457H;
            if (str2 != null) {
                this.f4476z = str2;
            } else {
                this.f4476z = context.getString(R$string.srl_header_loading);
            }
        }
        if (obtainStyledAttributes.hasValue(R$styleable.ClassicsHeader_srlTextRelease)) {
            this.f4463A = obtainStyledAttributes.getString(R$styleable.ClassicsHeader_srlTextRelease);
        } else {
            String str3 = f4458I;
            if (str3 != null) {
                this.f4463A = str3;
            } else {
                this.f4463A = context.getString(R$string.srl_header_release);
            }
        }
        if (obtainStyledAttributes.hasValue(R$styleable.ClassicsHeader_srlTextFinish)) {
            this.f4464B = obtainStyledAttributes.getString(R$styleable.ClassicsHeader_srlTextFinish);
        } else {
            String str4 = f4459J;
            if (str4 != null) {
                this.f4464B = str4;
            } else {
                this.f4464B = context.getString(R$string.srl_header_finish);
            }
        }
        if (obtainStyledAttributes.hasValue(R$styleable.ClassicsHeader_srlTextFailed)) {
            this.f4465C = obtainStyledAttributes.getString(R$styleable.ClassicsHeader_srlTextFailed);
        } else {
            String str5 = f4460K;
            if (str5 != null) {
                this.f4465C = str5;
            } else {
                this.f4465C = context.getString(R$string.srl_header_failed);
            }
        }
        if (obtainStyledAttributes.hasValue(R$styleable.ClassicsHeader_srlTextSecondary)) {
            this.f4467E = obtainStyledAttributes.getString(R$styleable.ClassicsHeader_srlTextSecondary);
        } else {
            String str6 = f4462M;
            if (str6 != null) {
                this.f4467E = str6;
            } else {
                this.f4467E = context.getString(R$string.srl_header_secondary);
            }
        }
        if (obtainStyledAttributes.hasValue(R$styleable.ClassicsHeader_srlTextRefreshing)) {
            this.f4475y = obtainStyledAttributes.getString(R$styleable.ClassicsHeader_srlTextRefreshing);
        } else {
            String str7 = f4456G;
            if (str7 != null) {
                this.f4475y = str7;
            } else {
                this.f4475y = context.getString(R$string.srl_header_refreshing);
            }
        }
        if (obtainStyledAttributes.hasValue(R$styleable.ClassicsHeader_srlTextUpdate)) {
            this.f4466D = obtainStyledAttributes.getString(R$styleable.ClassicsHeader_srlTextUpdate);
        } else {
            String str8 = f4461L;
            if (str8 != null) {
                this.f4466D = str8;
            } else {
                this.f4466D = context.getString(R$string.srl_header_update);
            }
        }
        this.f4472v = new SimpleDateFormat(this.f4466D, Locale.getDefault());
        obtainStyledAttributes.recycle();
        imageView2.animate().setInterpolator(null);
        textView.setVisibility(this.f4473w ? 0 : 8);
        this.f4496e.setText(isInEditMode() ? this.f4475y : this.f4474x);
        if (isInEditMode()) {
            imageView.setVisibility(8);
        } else {
            imageView2.setVisibility(8);
        }
        try {
            if ((context instanceof FragmentActivity) && (supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager()) != null && supportFragmentManager.getFragments().size() > 0) {
                m18504a(new Date());
                return;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.f4468r += context.getClass().getName();
        this.f4471u = context.getSharedPreferences("ClassicsHeader", 0);
        m18504a(new Date(this.f4471u.getLong(this.f4468r, System.currentTimeMillis())));
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalClassics, com.scwang.smartrefresh.layout.internal.InternalAbstract, p067e.p282r.p283a.p284a.p285a.RefreshInternal
    /* renamed from: a */
    public int mo4746a(@NonNull RefreshLayout jVar, boolean z) {
        if (z) {
            this.f4496e.setText(this.f4464B);
            if (this.f4469s != null) {
                m18504a(new Date());
            }
        } else {
            this.f4496e.setText(this.f4465C);
        }
        return super.mo4746a(jVar, z);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, p067e.p282r.p283a.p284a.p289e.OnStateChangedListener
    /* renamed from: a */
    public void mo4720a(@NonNull RefreshLayout jVar, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        ImageView imageView = this.f4497f;
        TextView textView = this.f4470t;
        int i = 8;
        switch (C1833a.f4477a[refreshState2.ordinal()]) {
            case 1:
                if (this.f4473w) {
                    i = 0;
                }
                textView.setVisibility(i);
                break;
            case 2:
                break;
            case 3:
            case 4:
                this.f4496e.setText(this.f4475y);
                imageView.setVisibility(8);
                return;
            case 5:
                this.f4496e.setText(this.f4463A);
                imageView.animate().rotation(180.0f);
                return;
            case 6:
                this.f4496e.setText(this.f4467E);
                imageView.animate().rotation(0.0f);
                return;
            case 7:
                imageView.setVisibility(8);
                if (this.f4473w) {
                    i = 4;
                }
                textView.setVisibility(i);
                this.f4496e.setText(this.f4476z);
                return;
            default:
                return;
        }
        this.f4496e.setText(this.f4474x);
        imageView.setVisibility(0);
        imageView.animate().rotation(0.0f);
    }

    /* renamed from: a */
    public ClassicsHeader m18504a(Date date) {
        this.f4469s = date;
        this.f4470t.setText(this.f4472v.format(date));
        if (this.f4471u != null && !isInEditMode()) {
            this.f4471u.edit().putLong(this.f4468r, date.getTime()).apply();
        }
        return this;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.scwang.smartrefresh.layout.internal.InternalClassics
    /* renamed from: a */
    public ClassicsHeader mo18496a(@ColorInt int i) {
        this.f4470t.setTextColor((16777215 & i) | (-872415232));
        return (ClassicsHeader) super.mo18496a(i);
    }

    /* renamed from: a */
    public ClassicsHeader m18503a(boolean z) {
        TextView textView = this.f4470t;
        this.f4473w = z;
        textView.setVisibility(z ? 0 : 8);
        RefreshKernel iVar = this.f4499h;
        if (iVar != null) {
            iVar.mo4742a(this);
        }
        return this;
    }
}
