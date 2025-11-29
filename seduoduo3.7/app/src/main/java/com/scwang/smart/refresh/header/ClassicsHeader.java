package com.scwang.smart.refresh.header;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.scwang.smart.drawable.ProgressDrawable;
import com.scwang.smart.refresh.classics.ArrowDrawable;
import com.scwang.smart.refresh.classics.ClassicsAbstract;
import com.scwang.smart.refresh.header.classics.C4604R;
import com.scwang.smart.refresh.layout.api.RefreshHeader;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import com.scwang.smart.refresh.layout.constant.SpinnerStyle;
import com.scwang.smart.refresh.layout.util.SmartUtil;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* loaded from: classes2.dex */
public class ClassicsHeader extends ClassicsAbstract<ClassicsHeader> implements RefreshHeader {

    /* renamed from: C */
    public String f32640C;

    /* renamed from: D */
    public Date f32641D;

    /* renamed from: E */
    public TextView f32642E;

    /* renamed from: F */
    public SharedPreferences f32643F;

    /* renamed from: G */
    public DateFormat f32644G;

    /* renamed from: H */
    public boolean f32645H;

    /* renamed from: I */
    public String f32646I;

    /* renamed from: J */
    public String f32647J;

    /* renamed from: K */
    public String f32648K;

    /* renamed from: L */
    public String f32649L;

    /* renamed from: M */
    public String f32650M;

    /* renamed from: N */
    public String f32651N;

    /* renamed from: O */
    public String f32652O;

    /* renamed from: P */
    public String f32653P;

    /* renamed from: t */
    public static final int f32633t = C4604R.C4605id.srl_classics_update;

    /* renamed from: u */
    public static String f32634u = null;

    /* renamed from: v */
    public static String f32635v = null;

    /* renamed from: w */
    public static String f32636w = null;

    /* renamed from: x */
    public static String f32637x = null;

    /* renamed from: y */
    public static String f32638y = null;

    /* renamed from: z */
    public static String f32639z = null;

    /* renamed from: A */
    public static String f32631A = null;

    /* renamed from: B */
    public static String f32632B = null;

    /* renamed from: com.scwang.smart.refresh.header.ClassicsHeader$1 */
    /* loaded from: classes2.dex */
    static /* synthetic */ class C46021 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f32654a = new int[RefreshState.values().length];

        static {
            try {
                f32654a[RefreshState.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f32654a[RefreshState.PullDownToRefresh.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f32654a[RefreshState.Refreshing.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f32654a[RefreshState.RefreshReleased.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f32654a[RefreshState.ReleaseToRefresh.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f32654a[RefreshState.ReleaseToTwoLevel.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f32654a[RefreshState.Loading.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public ClassicsHeader(Context context) {
        this(context, null);
    }

    public ClassicsHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        FragmentManager supportFragmentManager;
        this.f32640C = "LAST_UPDATE_TIME";
        this.f32645H = true;
        View.inflate(context, C4604R.C4606layout.srl_classics_header, this);
        ImageView imageView = (ImageView) findViewById(C4604R.C4605id.srl_classics_arrow);
        this.f32603h = imageView;
        TextView textView = (TextView) findViewById(C4604R.C4605id.srl_classics_update);
        this.f32642E = textView;
        ImageView imageView2 = (ImageView) findViewById(C4604R.C4605id.srl_classics_progress);
        this.f32604i = imageView2;
        this.f32602g = (TextView) findViewById(C4604R.C4605id.srl_classics_title);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4604R.styleable.ClassicsHeader);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) imageView2.getLayoutParams();
        new LinearLayout.LayoutParams(-2, -2).topMargin = obtainStyledAttributes.getDimensionPixelSize(C4604R.styleable.ClassicsHeader_srlTextTimeMarginTop, SmartUtil.m8480a(0.0f));
        layoutParams2.rightMargin = obtainStyledAttributes.getDimensionPixelSize(C4604R.styleable.ClassicsHeader_srlDrawableMarginRight, SmartUtil.m8480a(20.0f));
        layoutParams.rightMargin = layoutParams2.rightMargin;
        layoutParams.width = obtainStyledAttributes.getLayoutDimension(C4604R.styleable.ClassicsHeader_srlDrawableArrowSize, layoutParams.width);
        layoutParams.height = obtainStyledAttributes.getLayoutDimension(C4604R.styleable.ClassicsHeader_srlDrawableArrowSize, layoutParams.height);
        layoutParams2.width = obtainStyledAttributes.getLayoutDimension(C4604R.styleable.ClassicsHeader_srlDrawableProgressSize, layoutParams2.width);
        layoutParams2.height = obtainStyledAttributes.getLayoutDimension(C4604R.styleable.ClassicsHeader_srlDrawableProgressSize, layoutParams2.height);
        layoutParams.width = obtainStyledAttributes.getLayoutDimension(C4604R.styleable.ClassicsHeader_srlDrawableSize, layoutParams.width);
        layoutParams.height = obtainStyledAttributes.getLayoutDimension(C4604R.styleable.ClassicsHeader_srlDrawableSize, layoutParams.height);
        layoutParams2.width = obtainStyledAttributes.getLayoutDimension(C4604R.styleable.ClassicsHeader_srlDrawableSize, layoutParams2.width);
        layoutParams2.height = obtainStyledAttributes.getLayoutDimension(C4604R.styleable.ClassicsHeader_srlDrawableSize, layoutParams2.height);
        this.f32611p = obtainStyledAttributes.getInt(C4604R.styleable.ClassicsHeader_srlFinishDuration, this.f32611p);
        this.f32645H = obtainStyledAttributes.getBoolean(C4604R.styleable.ClassicsHeader_srlEnableLastTime, this.f32645H);
        this.f32883b = SpinnerStyle.f32875f[obtainStyledAttributes.getInt(C4604R.styleable.ClassicsHeader_srlClassicsSpinnerStyle, this.f32883b.f32876g)];
        if (obtainStyledAttributes.hasValue(C4604R.styleable.ClassicsHeader_srlDrawableArrow)) {
            this.f32603h.setImageDrawable(obtainStyledAttributes.getDrawable(C4604R.styleable.ClassicsHeader_srlDrawableArrow));
        } else if (this.f32603h.getDrawable() == null) {
            this.f32606k = new ArrowDrawable();
            this.f32606k.m8584a(-10066330);
            this.f32603h.setImageDrawable(this.f32606k);
        }
        if (obtainStyledAttributes.hasValue(C4604R.styleable.ClassicsHeader_srlDrawableProgress)) {
            this.f32604i.setImageDrawable(obtainStyledAttributes.getDrawable(C4604R.styleable.ClassicsHeader_srlDrawableProgress));
        } else if (this.f32604i.getDrawable() == null) {
            this.f32607l = new ProgressDrawable();
            this.f32607l.m8584a(-10066330);
            this.f32604i.setImageDrawable(this.f32607l);
        }
        if (obtainStyledAttributes.hasValue(C4604R.styleable.ClassicsHeader_srlTextSizeTitle)) {
            this.f32602g.setTextSize(0, obtainStyledAttributes.getDimensionPixelSize(C4604R.styleable.ClassicsHeader_srlTextSizeTitle, SmartUtil.m8480a(16.0f)));
        }
        if (obtainStyledAttributes.hasValue(C4604R.styleable.ClassicsHeader_srlTextSizeTime)) {
            this.f32642E.setTextSize(0, obtainStyledAttributes.getDimensionPixelSize(C4604R.styleable.ClassicsHeader_srlTextSizeTime, SmartUtil.m8480a(12.0f)));
        }
        if (obtainStyledAttributes.hasValue(C4604R.styleable.ClassicsHeader_srlPrimaryColor)) {
            super.m8581c(obtainStyledAttributes.getColor(C4604R.styleable.ClassicsHeader_srlPrimaryColor, 0));
        }
        if (obtainStyledAttributes.hasValue(C4604R.styleable.ClassicsHeader_srlAccentColor)) {
            mo8579a(obtainStyledAttributes.getColor(C4604R.styleable.ClassicsHeader_srlAccentColor, 0));
        }
        if (obtainStyledAttributes.hasValue(C4604R.styleable.ClassicsHeader_srlTextPulling)) {
            this.f32646I = obtainStyledAttributes.getString(C4604R.styleable.ClassicsHeader_srlTextPulling);
        } else {
            String str = f32634u;
            if (str != null) {
                this.f32646I = str;
            } else {
                this.f32646I = context.getString(C4604R.string.srl_header_pulling);
            }
        }
        if (obtainStyledAttributes.hasValue(C4604R.styleable.ClassicsHeader_srlTextLoading)) {
            this.f32648K = obtainStyledAttributes.getString(C4604R.styleable.ClassicsHeader_srlTextLoading);
        } else {
            String str2 = f32636w;
            if (str2 != null) {
                this.f32648K = str2;
            } else {
                this.f32648K = context.getString(C4604R.string.srl_header_loading);
            }
        }
        if (obtainStyledAttributes.hasValue(C4604R.styleable.ClassicsHeader_srlTextRelease)) {
            this.f32649L = obtainStyledAttributes.getString(C4604R.styleable.ClassicsHeader_srlTextRelease);
        } else {
            String str3 = f32637x;
            if (str3 != null) {
                this.f32649L = str3;
            } else {
                this.f32649L = context.getString(C4604R.string.srl_header_release);
            }
        }
        if (obtainStyledAttributes.hasValue(C4604R.styleable.ClassicsHeader_srlTextFinish)) {
            this.f32650M = obtainStyledAttributes.getString(C4604R.styleable.ClassicsHeader_srlTextFinish);
        } else {
            String str4 = f32638y;
            if (str4 != null) {
                this.f32650M = str4;
            } else {
                this.f32650M = context.getString(C4604R.string.srl_header_finish);
            }
        }
        if (obtainStyledAttributes.hasValue(C4604R.styleable.ClassicsHeader_srlTextFailed)) {
            this.f32651N = obtainStyledAttributes.getString(C4604R.styleable.ClassicsHeader_srlTextFailed);
        } else {
            String str5 = f32639z;
            if (str5 != null) {
                this.f32651N = str5;
            } else {
                this.f32651N = context.getString(C4604R.string.srl_header_failed);
            }
        }
        if (obtainStyledAttributes.hasValue(C4604R.styleable.ClassicsHeader_srlTextSecondary)) {
            this.f32653P = obtainStyledAttributes.getString(C4604R.styleable.ClassicsHeader_srlTextSecondary);
        } else {
            String str6 = f32632B;
            if (str6 != null) {
                this.f32653P = str6;
            } else {
                this.f32653P = context.getString(C4604R.string.srl_header_secondary);
            }
        }
        if (obtainStyledAttributes.hasValue(C4604R.styleable.ClassicsHeader_srlTextRefreshing)) {
            this.f32647J = obtainStyledAttributes.getString(C4604R.styleable.ClassicsHeader_srlTextRefreshing);
        } else {
            String str7 = f32635v;
            if (str7 != null) {
                this.f32647J = str7;
            } else {
                this.f32647J = context.getString(C4604R.string.srl_header_refreshing);
            }
        }
        if (obtainStyledAttributes.hasValue(C4604R.styleable.ClassicsHeader_srlTextUpdate)) {
            this.f32652O = obtainStyledAttributes.getString(C4604R.styleable.ClassicsHeader_srlTextUpdate);
        } else {
            String str8 = f32631A;
            if (str8 != null) {
                this.f32652O = str8;
            } else {
                this.f32652O = context.getString(C4604R.string.srl_header_update);
            }
        }
        this.f32644G = new SimpleDateFormat(this.f32652O, Locale.getDefault());
        obtainStyledAttributes.recycle();
        imageView2.animate().setInterpolator(null);
        textView.setVisibility(this.f32645H ? 0 : 8);
        this.f32602g.setText(isInEditMode() ? this.f32647J : this.f32646I);
        if (isInEditMode()) {
            imageView.setVisibility(8);
        } else {
            imageView2.setVisibility(8);
        }
        try {
            if ((context instanceof FragmentActivity) && (supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager()) != null && supportFragmentManager.m38607A().size() > 0) {
                m8578a(new Date());
                return;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.f32640C += context.getClass().getName();
        this.f32643F = context.getSharedPreferences("ClassicsHeader", 0);
        m8578a(new Date(this.f32643F.getLong(this.f32640C, System.currentTimeMillis())));
    }

    @Override // com.scwang.smart.refresh.classics.ClassicsAbstract, com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.api.RefreshComponent
    /* renamed from: a */
    public int mo8497a(@NonNull RefreshLayout refreshLayout, boolean z) {
        if (z) {
            this.f32602g.setText(this.f32650M);
            if (this.f32641D != null) {
                m8578a(new Date());
            }
        } else {
            this.f32602g.setText(this.f32651N);
        }
        return super.mo8497a(refreshLayout, z);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.listener.OnStateChangedListener
    /* renamed from: a */
    public void mo8486a(@NonNull RefreshLayout refreshLayout, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        ImageView imageView = this.f32603h;
        TextView textView = this.f32642E;
        int i = 8;
        switch (C46021.f32654a[refreshState2.ordinal()]) {
            case 1:
                if (this.f32645H) {
                    i = 0;
                }
                textView.setVisibility(i);
                break;
            case 2:
                break;
            case 3:
            case 4:
                this.f32602g.setText(this.f32647J);
                imageView.setVisibility(8);
                return;
            case 5:
                this.f32602g.setText(this.f32649L);
                imageView.animate().rotation(180.0f);
                return;
            case 6:
                this.f32602g.setText(this.f32653P);
                imageView.animate().rotation(0.0f);
                return;
            case 7:
                imageView.setVisibility(8);
                if (this.f32645H) {
                    i = 4;
                }
                textView.setVisibility(i);
                this.f32602g.setText(this.f32648K);
                return;
            default:
                return;
        }
        this.f32602g.setText(this.f32646I);
        imageView.setVisibility(0);
        imageView.animate().rotation(0.0f);
    }

    /* renamed from: a */
    public ClassicsHeader m8578a(Date date) {
        this.f32641D = date;
        this.f32642E.setText(this.f32644G.format(date));
        if (this.f32643F != null && !isInEditMode()) {
            this.f32643F.edit().putLong(this.f32640C, date.getTime()).apply();
        }
        return this;
    }

    @Override // com.scwang.smart.refresh.classics.ClassicsAbstract
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ClassicsHeader mo8579a(@ColorInt int i) {
        this.f32642E.setTextColor((16777215 & i) | (-872415232));
        return (ClassicsHeader) super.mo8579a(i);
    }
}
