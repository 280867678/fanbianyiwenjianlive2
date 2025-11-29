package com.scwang.smartrefresh.layout.header;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.scwang.smartrefresh.layout.C6668R;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.constant.SpinnerStyle;
import com.scwang.smartrefresh.layout.internal.ArrowDrawable;
import com.scwang.smartrefresh.layout.internal.InternalClassics;
import com.scwang.smartrefresh.layout.internal.ProgressDrawable;
import com.scwang.smartrefresh.layout.p317a.RefreshHeader;
import com.scwang.smartrefresh.layout.p317a.RefreshLayout;
import com.scwang.smartrefresh.layout.p319c.C6692b;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/* loaded from: classes2.dex */
public class ClassicsHeader extends InternalClassics<ClassicsHeader> implements RefreshHeader {

    /* renamed from: a */
    public static final byte f33518a = 4;

    /* renamed from: b */
    public static String f33519b;

    /* renamed from: c */
    public static String f33520c;

    /* renamed from: d */
    public static String f33521d;

    /* renamed from: e */
    public static String f33522e;

    /* renamed from: f */
    public static String f33523f;

    /* renamed from: g */
    public static String f33524g;

    /* renamed from: h */
    public static String f33525h;

    /* renamed from: i */
    public static String f33526i;

    /* renamed from: j */
    protected String f33527j;

    /* renamed from: k */
    protected Date f33528k;

    /* renamed from: l */
    protected TextView f33529l;

    /* renamed from: m */
    protected SharedPreferences f33530m;

    /* renamed from: n */
    protected DateFormat f33531n;

    /* renamed from: o */
    protected boolean f33532o;

    /* renamed from: p */
    protected String f33533p;

    /* renamed from: q */
    protected String f33534q;

    /* renamed from: r */
    protected String f33535r;

    /* renamed from: s */
    protected String f33536s;

    /* renamed from: t */
    protected String f33537t;

    /* renamed from: u */
    protected String f33538u;

    /* renamed from: v */
    protected String f33539v;

    /* renamed from: w */
    protected String f33540w;

    public ClassicsHeader(Context context) {
        this(context, null);
    }

    public ClassicsHeader(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ClassicsHeader(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        FragmentManager supportFragmentManager;
        List<Fragment> g;
        this.f33527j = "LAST_UPDATE_TIME";
        this.f33532o = true;
        this.f33533p = null;
        this.f33534q = null;
        this.f33535r = null;
        this.f33536s = null;
        this.f33537t = null;
        this.f33538u = null;
        this.f33539v = null;
        this.f33540w = null;
        this.f33529l = new TextView(context);
        this.f33529l.setTextColor(-8618884);
        ImageView imageView = this.f33576E;
        TextView textView = this.f33529l;
        ImageView imageView2 = this.f33577F;
        LinearLayout linearLayout = this.f33578G;
        C6692b bVar = new C6692b();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6668R.styleable.ClassicsHeader);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) imageView2.getLayoutParams();
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.topMargin = obtainStyledAttributes.getDimensionPixelSize(C6668R.styleable.ClassicsHeader_srlTextTimeMarginTop, bVar.m5804b(0.0f));
        layoutParams2.rightMargin = obtainStyledAttributes.getDimensionPixelSize(C6668R.styleable.ClassicsFooter_srlDrawableMarginRight, bVar.m5804b(20.0f));
        layoutParams.rightMargin = layoutParams2.rightMargin;
        layoutParams.width = obtainStyledAttributes.getLayoutDimension(C6668R.styleable.ClassicsHeader_srlDrawableArrowSize, layoutParams.width);
        layoutParams.height = obtainStyledAttributes.getLayoutDimension(C6668R.styleable.ClassicsHeader_srlDrawableArrowSize, layoutParams.height);
        layoutParams2.width = obtainStyledAttributes.getLayoutDimension(C6668R.styleable.ClassicsHeader_srlDrawableProgressSize, layoutParams2.width);
        layoutParams2.height = obtainStyledAttributes.getLayoutDimension(C6668R.styleable.ClassicsHeader_srlDrawableProgressSize, layoutParams2.height);
        layoutParams.width = obtainStyledAttributes.getLayoutDimension(C6668R.styleable.ClassicsHeader_srlDrawableSize, layoutParams.width);
        layoutParams.height = obtainStyledAttributes.getLayoutDimension(C6668R.styleable.ClassicsHeader_srlDrawableSize, layoutParams.height);
        layoutParams2.width = obtainStyledAttributes.getLayoutDimension(C6668R.styleable.ClassicsHeader_srlDrawableSize, layoutParams2.width);
        layoutParams2.height = obtainStyledAttributes.getLayoutDimension(C6668R.styleable.ClassicsHeader_srlDrawableSize, layoutParams2.height);
        this.f33585N = obtainStyledAttributes.getInt(C6668R.styleable.ClassicsHeader_srlFinishDuration, this.f33585N);
        this.f33532o = obtainStyledAttributes.getBoolean(C6668R.styleable.ClassicsHeader_srlEnableLastTime, this.f33532o);
        this.f33570B = SpinnerStyle.values()[obtainStyledAttributes.getInt(C6668R.styleable.ClassicsHeader_srlClassicsSpinnerStyle, this.f33570B.ordinal())];
        if (obtainStyledAttributes.hasValue(C6668R.styleable.ClassicsHeader_srlDrawableArrow)) {
            this.f33576E.setImageDrawable(obtainStyledAttributes.getDrawable(C6668R.styleable.ClassicsHeader_srlDrawableArrow));
        } else {
            this.f33580I = new ArrowDrawable();
            this.f33580I.m5715a(-10066330);
            this.f33576E.setImageDrawable(this.f33580I);
        }
        if (obtainStyledAttributes.hasValue(C6668R.styleable.ClassicsHeader_srlDrawableProgress)) {
            this.f33577F.setImageDrawable(obtainStyledAttributes.getDrawable(C6668R.styleable.ClassicsHeader_srlDrawableProgress));
        } else {
            this.f33581J = new ProgressDrawable();
            this.f33581J.m5715a(-10066330);
            this.f33577F.setImageDrawable(this.f33581J);
        }
        if (obtainStyledAttributes.hasValue(C6668R.styleable.ClassicsHeader_srlTextSizeTitle)) {
            this.f33575D.setTextSize(0, obtainStyledAttributes.getDimensionPixelSize(C6668R.styleable.ClassicsHeader_srlTextSizeTitle, C6692b.m5806a(16.0f)));
        } else {
            this.f33575D.setTextSize(16.0f);
        }
        if (obtainStyledAttributes.hasValue(C6668R.styleable.ClassicsHeader_srlTextSizeTime)) {
            this.f33529l.setTextSize(0, obtainStyledAttributes.getDimensionPixelSize(C6668R.styleable.ClassicsHeader_srlTextSizeTime, C6692b.m5806a(12.0f)));
        } else {
            this.f33529l.setTextSize(12.0f);
        }
        if (obtainStyledAttributes.hasValue(C6668R.styleable.ClassicsHeader_srlPrimaryColor)) {
            super.m5721e(obtainStyledAttributes.getColor(C6668R.styleable.ClassicsHeader_srlPrimaryColor, 0));
        }
        if (obtainStyledAttributes.hasValue(C6668R.styleable.ClassicsHeader_srlAccentColor)) {
            mo5729b(obtainStyledAttributes.getColor(C6668R.styleable.ClassicsHeader_srlAccentColor, 0));
        }
        if (obtainStyledAttributes.hasValue(C6668R.styleable.ClassicsHeader_srlTextPulling)) {
            this.f33533p = obtainStyledAttributes.getString(C6668R.styleable.ClassicsHeader_srlTextPulling);
        } else {
            String str = f33519b;
            if (str != null) {
                this.f33533p = str;
            } else {
                this.f33533p = context.getString(C6668R.string.srl_header_pulling);
            }
        }
        if (obtainStyledAttributes.hasValue(C6668R.styleable.ClassicsHeader_srlTextLoading)) {
            this.f33535r = obtainStyledAttributes.getString(C6668R.styleable.ClassicsHeader_srlTextLoading);
        } else {
            String str2 = f33521d;
            if (str2 != null) {
                this.f33535r = str2;
            } else {
                this.f33535r = context.getString(C6668R.string.srl_header_loading);
            }
        }
        if (obtainStyledAttributes.hasValue(C6668R.styleable.ClassicsHeader_srlTextRelease)) {
            this.f33536s = obtainStyledAttributes.getString(C6668R.styleable.ClassicsHeader_srlTextRelease);
        } else {
            String str3 = f33522e;
            if (str3 != null) {
                this.f33536s = str3;
            } else {
                this.f33536s = context.getString(C6668R.string.srl_header_release);
            }
        }
        if (obtainStyledAttributes.hasValue(C6668R.styleable.ClassicsHeader_srlTextFinish)) {
            this.f33537t = obtainStyledAttributes.getString(C6668R.styleable.ClassicsHeader_srlTextFinish);
        } else {
            String str4 = f33523f;
            if (str4 != null) {
                this.f33537t = str4;
            } else {
                this.f33537t = context.getString(C6668R.string.srl_header_finish);
            }
        }
        if (obtainStyledAttributes.hasValue(C6668R.styleable.ClassicsHeader_srlTextFailed)) {
            this.f33538u = obtainStyledAttributes.getString(C6668R.styleable.ClassicsHeader_srlTextFailed);
        } else {
            String str5 = f33524g;
            if (str5 != null) {
                this.f33538u = str5;
            } else {
                this.f33538u = context.getString(C6668R.string.srl_header_failed);
            }
        }
        if (obtainStyledAttributes.hasValue(C6668R.styleable.ClassicsHeader_srlTextSecondary)) {
            this.f33540w = obtainStyledAttributes.getString(C6668R.styleable.ClassicsHeader_srlTextSecondary);
        } else {
            String str6 = f33526i;
            if (str6 != null) {
                this.f33540w = str6;
            } else {
                this.f33540w = context.getString(C6668R.string.srl_header_secondary);
            }
        }
        if (obtainStyledAttributes.hasValue(C6668R.styleable.ClassicsHeader_srlTextRefreshing)) {
            this.f33534q = obtainStyledAttributes.getString(C6668R.styleable.ClassicsHeader_srlTextRefreshing);
        } else {
            String str7 = f33520c;
            if (str7 != null) {
                this.f33534q = str7;
            } else {
                this.f33534q = context.getString(C6668R.string.srl_header_refreshing);
            }
        }
        if (obtainStyledAttributes.hasValue(C6668R.styleable.ClassicsHeader_srlTextUpdate)) {
            this.f33539v = obtainStyledAttributes.getString(C6668R.styleable.ClassicsHeader_srlTextUpdate);
        } else {
            String str8 = f33525h;
            if (str8 != null) {
                this.f33539v = str8;
            } else {
                this.f33539v = context.getString(C6668R.string.srl_header_update);
            }
        }
        this.f33531n = new SimpleDateFormat(this.f33539v, Locale.getDefault());
        obtainStyledAttributes.recycle();
        textView.setId(4);
        textView.setVisibility(this.f33532o ? 0 : 8);
        linearLayout.addView(textView, layoutParams3);
        this.f33575D.setText(isInEditMode() ? this.f33534q : this.f33533p);
        try {
            if ((context instanceof FragmentActivity) && (supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager()) != null && (g = supportFragmentManager.mo37597g()) != null && g.size() > 0) {
                m5771a(new Date());
                return;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.f33527j += context.getClass().getName();
        this.f33530m = context.getSharedPreferences("ClassicsHeader", 0);
        m5771a(new Date(this.f33530m.getLong(this.f33527j, System.currentTimeMillis())));
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalClassics, com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p317a.RefreshInternal
    /* renamed from: a */
    public int mo5732a(@NonNull RefreshLayout jVar, boolean z) {
        if (z) {
            this.f33575D.setText(this.f33537t);
            if (this.f33528k != null) {
                m5771a(new Date());
            }
        } else {
            this.f33575D.setText(this.f33538u);
        }
        return super.mo5732a(jVar, z);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p318b.OnStateChangedListener
    /* renamed from: a */
    public void mo5737a(@NonNull RefreshLayout jVar, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        ImageView imageView = this.f33576E;
        TextView textView = this.f33529l;
        int i = 8;
        switch (refreshState2) {
            case None:
                if (this.f33532o) {
                    i = 0;
                }
                textView.setVisibility(i);
                break;
            case PullDownToRefresh:
                break;
            case Refreshing:
            case RefreshReleased:
                this.f33575D.setText(this.f33534q);
                imageView.setVisibility(8);
                return;
            case ReleaseToRefresh:
                this.f33575D.setText(this.f33536s);
                imageView.animate().rotation(180.0f);
                return;
            case ReleaseToTwoLevel:
                this.f33575D.setText(this.f33540w);
                imageView.animate().rotation(0.0f);
                return;
            case Loading:
                imageView.setVisibility(8);
                if (this.f33532o) {
                    i = 4;
                }
                textView.setVisibility(i);
                this.f33575D.setText(this.f33535r);
                return;
            default:
                return;
        }
        this.f33575D.setText(this.f33533p);
        imageView.setVisibility(0);
        imageView.animate().rotation(0.0f);
    }

    /* renamed from: a */
    public ClassicsHeader m5771a(Date date) {
        this.f33528k = date;
        this.f33529l.setText(this.f33531n.format(date));
        if (this.f33530m != null && !isInEditMode()) {
            this.f33530m.edit().putLong(this.f33527j, date.getTime()).apply();
        }
        return this;
    }

    /* renamed from: a */
    public ClassicsHeader m5772a(DateFormat dateFormat) {
        this.f33531n = dateFormat;
        Date date = this.f33528k;
        if (date != null) {
            this.f33529l.setText(this.f33531n.format(date));
        }
        return this;
    }

    /* renamed from: a */
    public ClassicsHeader m5773a(CharSequence charSequence) {
        this.f33528k = null;
        this.f33529l.setText(charSequence);
        return this;
    }

    /* renamed from: a */
    public ClassicsHeader mo5729b(@ColorInt int i) {
        this.f33529l.setTextColor((16777215 & i) | (-872415232));
        return (ClassicsHeader) super.mo5729b(i);
    }

    /* renamed from: a */
    public ClassicsHeader m5770a(boolean z) {
        TextView textView = this.f33529l;
        this.f33532o = z;
        textView.setVisibility(z ? 0 : 8);
        if (this.f33579H != null) {
            this.f33579H.mo5887a(this);
        }
        return this;
    }

    /* renamed from: a */
    public ClassicsHeader m5775a(float f) {
        this.f33529l.setTextSize(f);
        if (this.f33579H != null) {
            this.f33579H.mo5887a(this);
        }
        return this;
    }

    /* renamed from: b */
    public ClassicsHeader m5769b(float f) {
        TextView textView = this.f33529l;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
        marginLayoutParams.topMargin = C6692b.m5806a(f);
        textView.setLayoutParams(marginLayoutParams);
        return this;
    }
}
