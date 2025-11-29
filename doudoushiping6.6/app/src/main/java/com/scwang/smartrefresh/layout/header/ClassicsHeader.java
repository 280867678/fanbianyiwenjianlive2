package com.scwang.smartrefresh.layout.header;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0237k;
import android.support.p019v4.app.FragmentActivity;
import android.support.p019v4.app.FragmentManager;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import co.tinode.tinodesdk.basic.PopupList;
import com.scwang.smartrefresh.layout.C11503R;
import com.scwang.smartrefresh.layout.constant.C11549b;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.internal.C11557a;
import com.scwang.smartrefresh.layout.internal.C11559c;
import com.scwang.smartrefresh.layout.internal.InternalClassics;
import com.scwang.smartrefresh.layout.p316a.AbstractC11533g;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.scwang.smartrefresh.layout.p318c.animationInterpolatorC11547b;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* loaded from: classes4.dex */
public class ClassicsHeader extends InternalClassics<ClassicsHeader> implements AbstractC11533g {

    /* renamed from: a */
    public static final int f39583a = C11503R.C11504id.srl_classics_update;

    /* renamed from: b */
    public static String f39584b = null;

    /* renamed from: c */
    public static String f39585c = null;

    /* renamed from: d */
    public static String f39586d = null;

    /* renamed from: e */
    public static String f39587e = null;

    /* renamed from: f */
    public static String f39588f = null;

    /* renamed from: g */
    public static String f39589g = null;

    /* renamed from: h */
    public static String f39590h = null;

    /* renamed from: i */
    public static String f39591i = null;

    /* renamed from: j */
    protected String f39592j;

    /* renamed from: k */
    protected Date f39593k;

    /* renamed from: l */
    protected TextView f39594l;

    /* renamed from: m */
    protected SharedPreferences f39595m;

    /* renamed from: n */
    protected DateFormat f39596n;

    /* renamed from: o */
    protected boolean f39597o;

    /* renamed from: p */
    protected String f39598p;

    /* renamed from: q */
    protected String f39599q;

    /* renamed from: r */
    protected String f39600r;

    /* renamed from: s */
    protected String f39601s;

    /* renamed from: t */
    protected String f39602t;

    /* renamed from: u */
    protected String f39603u;

    /* renamed from: v */
    protected String f39604v;

    /* renamed from: w */
    protected String f39605w;

    public ClassicsHeader(Context context) {
        this(context, null);
    }

    public ClassicsHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        FragmentManager supportFragmentManager;
        this.f39592j = "LAST_UPDATE_TIME";
        this.f39597o = true;
        View.inflate(context, C11503R.C11505layout.srl_classics_header, this);
        ImageView imageView = (ImageView) findViewById(C11503R.C11504id.srl_classics_arrow);
        this.f39641E = imageView;
        TextView textView = (TextView) findViewById(C11503R.C11504id.srl_classics_update);
        this.f39594l = textView;
        ImageView imageView2 = (ImageView) findViewById(C11503R.C11504id.srl_classics_progress);
        this.f39642F = imageView2;
        this.f39640A = (TextView) findViewById(C11503R.C11504id.srl_classics_title);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C11503R.styleable.ClassicsHeader);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) imageView2.getLayoutParams();
        new LinearLayout.LayoutParams(-2, -2).topMargin = obtainStyledAttributes.getDimensionPixelSize(C11503R.styleable.ClassicsHeader_srlTextTimeMarginTop, animationInterpolatorC11547b.m33316a(0.0f));
        layoutParams2.rightMargin = obtainStyledAttributes.getDimensionPixelSize(C11503R.styleable.ClassicsFooter_srlDrawableMarginRight, animationInterpolatorC11547b.m33316a(20.0f));
        layoutParams.rightMargin = layoutParams2.rightMargin;
        layoutParams.width = obtainStyledAttributes.getLayoutDimension(C11503R.styleable.ClassicsHeader_srlDrawableArrowSize, layoutParams.width);
        layoutParams.height = obtainStyledAttributes.getLayoutDimension(C11503R.styleable.ClassicsHeader_srlDrawableArrowSize, layoutParams.height);
        layoutParams2.width = obtainStyledAttributes.getLayoutDimension(C11503R.styleable.ClassicsHeader_srlDrawableProgressSize, layoutParams2.width);
        layoutParams2.height = obtainStyledAttributes.getLayoutDimension(C11503R.styleable.ClassicsHeader_srlDrawableProgressSize, layoutParams2.height);
        layoutParams.width = obtainStyledAttributes.getLayoutDimension(C11503R.styleable.ClassicsHeader_srlDrawableSize, layoutParams.width);
        layoutParams.height = obtainStyledAttributes.getLayoutDimension(C11503R.styleable.ClassicsHeader_srlDrawableSize, layoutParams.height);
        layoutParams2.width = obtainStyledAttributes.getLayoutDimension(C11503R.styleable.ClassicsHeader_srlDrawableSize, layoutParams2.width);
        layoutParams2.height = obtainStyledAttributes.getLayoutDimension(C11503R.styleable.ClassicsHeader_srlDrawableSize, layoutParams2.height);
        this.f39649M = obtainStyledAttributes.getInt(C11503R.styleable.ClassicsHeader_srlFinishDuration, this.f39649M);
        this.f39597o = obtainStyledAttributes.getBoolean(C11503R.styleable.ClassicsHeader_srlEnableLastTime, this.f39597o);
        this.f39635C = C11549b.f39523f[obtainStyledAttributes.getInt(C11503R.styleable.ClassicsHeader_srlClassicsSpinnerStyle, this.f39635C.f39524g)];
        if (obtainStyledAttributes.hasValue(C11503R.styleable.ClassicsHeader_srlDrawableArrow)) {
            this.f39641E.setImageDrawable(obtainStyledAttributes.getDrawable(C11503R.styleable.ClassicsHeader_srlDrawableArrow));
        } else if (this.f39641E.getDrawable() == null) {
            this.f39644H = new C11557a();
            this.f39644H.m33229a(-10066330);
            this.f39641E.setImageDrawable(this.f39644H);
        }
        if (obtainStyledAttributes.hasValue(C11503R.styleable.ClassicsHeader_srlDrawableProgress)) {
            this.f39642F.setImageDrawable(obtainStyledAttributes.getDrawable(C11503R.styleable.ClassicsHeader_srlDrawableProgress));
        } else if (this.f39642F.getDrawable() == null) {
            this.f39645I = new C11559c();
            this.f39645I.m33229a(-10066330);
            this.f39642F.setImageDrawable(this.f39645I);
        }
        if (obtainStyledAttributes.hasValue(C11503R.styleable.ClassicsHeader_srlTextSizeTitle)) {
            this.f39640A.setTextSize(0, obtainStyledAttributes.getDimensionPixelSize(C11503R.styleable.ClassicsHeader_srlTextSizeTitle, animationInterpolatorC11547b.m33316a(16.0f)));
        }
        if (obtainStyledAttributes.hasValue(C11503R.styleable.ClassicsHeader_srlTextSizeTime)) {
            this.f39594l.setTextSize(0, obtainStyledAttributes.getDimensionPixelSize(C11503R.styleable.ClassicsHeader_srlTextSizeTime, animationInterpolatorC11547b.m33316a(12.0f)));
        }
        if (obtainStyledAttributes.hasValue(C11503R.styleable.ClassicsHeader_srlPrimaryColor)) {
            super.m33235e(obtainStyledAttributes.getColor(C11503R.styleable.ClassicsHeader_srlPrimaryColor, 0));
        }
        if (obtainStyledAttributes.hasValue(C11503R.styleable.ClassicsHeader_srlAccentColor)) {
            mo33243b(obtainStyledAttributes.getColor(C11503R.styleable.ClassicsHeader_srlAccentColor, 0));
        }
        if (obtainStyledAttributes.hasValue(C11503R.styleable.ClassicsHeader_srlTextPulling)) {
            this.f39598p = obtainStyledAttributes.getString(C11503R.styleable.ClassicsHeader_srlTextPulling);
        } else {
            String str = f39584b;
            if (str != null) {
                this.f39598p = str;
            } else {
                this.f39598p = context.getString(C11503R.string.srl_header_pulling);
            }
        }
        if (obtainStyledAttributes.hasValue(C11503R.styleable.ClassicsHeader_srlTextLoading)) {
            this.f39600r = obtainStyledAttributes.getString(C11503R.styleable.ClassicsHeader_srlTextLoading);
        } else {
            String str2 = f39586d;
            if (str2 != null) {
                this.f39600r = str2;
            } else {
                this.f39600r = context.getString(C11503R.string.srl_header_loading);
            }
        }
        if (obtainStyledAttributes.hasValue(C11503R.styleable.ClassicsHeader_srlTextRelease)) {
            this.f39601s = obtainStyledAttributes.getString(C11503R.styleable.ClassicsHeader_srlTextRelease);
        } else {
            String str3 = f39587e;
            if (str3 != null) {
                this.f39601s = str3;
            } else {
                this.f39601s = context.getString(C11503R.string.srl_header_release);
            }
        }
        if (obtainStyledAttributes.hasValue(C11503R.styleable.ClassicsHeader_srlTextFinish)) {
            this.f39602t = obtainStyledAttributes.getString(C11503R.styleable.ClassicsHeader_srlTextFinish);
        } else {
            String str4 = f39588f;
            if (str4 != null) {
                this.f39602t = str4;
            } else {
                this.f39602t = context.getString(C11503R.string.srl_header_finish);
            }
        }
        if (obtainStyledAttributes.hasValue(C11503R.styleable.ClassicsHeader_srlTextFailed)) {
            this.f39603u = obtainStyledAttributes.getString(C11503R.styleable.ClassicsHeader_srlTextFailed);
        } else {
            String str5 = f39589g;
            if (str5 != null) {
                this.f39603u = str5;
            } else {
                this.f39603u = context.getString(C11503R.string.srl_header_failed);
            }
        }
        if (obtainStyledAttributes.hasValue(C11503R.styleable.ClassicsHeader_srlTextSecondary)) {
            this.f39605w = obtainStyledAttributes.getString(C11503R.styleable.ClassicsHeader_srlTextSecondary);
        } else {
            String str6 = f39591i;
            if (str6 != null) {
                this.f39605w = str6;
            } else {
                this.f39605w = context.getString(C11503R.string.srl_header_secondary);
            }
        }
        if (obtainStyledAttributes.hasValue(C11503R.styleable.ClassicsHeader_srlTextRefreshing)) {
            this.f39599q = obtainStyledAttributes.getString(C11503R.styleable.ClassicsHeader_srlTextRefreshing);
        } else {
            String str7 = f39585c;
            if (str7 != null) {
                this.f39599q = str7;
            } else {
                this.f39599q = context.getString(C11503R.string.srl_header_refreshing);
            }
        }
        if (obtainStyledAttributes.hasValue(C11503R.styleable.ClassicsHeader_srlTextUpdate)) {
            this.f39604v = obtainStyledAttributes.getString(C11503R.styleable.ClassicsHeader_srlTextUpdate);
        } else {
            String str8 = f39590h;
            if (str8 != null) {
                this.f39604v = str8;
            } else {
                this.f39604v = context.getString(C11503R.string.srl_header_update);
            }
        }
        this.f39596n = new SimpleDateFormat(this.f39604v, Locale.getDefault());
        obtainStyledAttributes.recycle();
        imageView2.animate().setInterpolator(null);
        textView.setVisibility(this.f39597o ? 0 : 8);
        this.f39640A.setText(isInEditMode() ? this.f39599q : this.f39598p);
        if (isInEditMode()) {
            imageView.setVisibility(8);
        } else {
            imageView2.setVisibility(8);
        }
        try {
            if ((context instanceof FragmentActivity) && (supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager()) != null && supportFragmentManager.getFragments().size() > 0) {
                m33285a(new Date());
                return;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.f39592j += context.getClass().getName();
        this.f39595m = context.getSharedPreferences("ClassicsHeader", 0);
        m33285a(new Date(this.f39595m.getLong(this.f39592j, System.currentTimeMillis())));
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalClassics, com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p316a.AbstractC11534h
    /* renamed from: a */
    public int mo33246a(@AbstractC0208af AbstractC11536j jVar, boolean z) {
        if (z) {
            this.f39640A.setText(this.f39602t);
            if (this.f39593k != null) {
                m33285a(new Date());
            }
        } else {
            this.f39640A.setText(this.f39603u);
        }
        return super.mo33246a(jVar, z);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p317b.AbstractC11543f
    /* renamed from: a */
    public void mo33252a(@AbstractC0208af AbstractC11536j jVar, @AbstractC0208af RefreshState refreshState, @AbstractC0208af RefreshState refreshState2) {
        ImageView imageView = this.f39641E;
        TextView textView = this.f39594l;
        int i = 8;
        switch (refreshState2) {
            case None:
                if (this.f39597o) {
                    i = 0;
                }
                textView.setVisibility(i);
                break;
            case PullDownToRefresh:
                break;
            case Refreshing:
            case RefreshReleased:
                this.f39640A.setText(this.f39599q);
                imageView.setVisibility(8);
                return;
            case ReleaseToRefresh:
                this.f39640A.setText(this.f39601s);
                imageView.animate().rotation(180.0f);
                return;
            case ReleaseToTwoLevel:
                this.f39640A.setText(this.f39605w);
                imageView.animate().rotation(0.0f);
                return;
            case Loading:
                imageView.setVisibility(8);
                if (this.f39597o) {
                    i = 4;
                }
                textView.setVisibility(i);
                this.f39640A.setText(this.f39600r);
                return;
            default:
                return;
        }
        this.f39640A.setText(this.f39598p);
        imageView.setVisibility(0);
        imageView.animate().rotation(0.0f);
    }

    /* renamed from: a */
    public ClassicsHeader m33285a(Date date) {
        this.f39593k = date;
        this.f39594l.setText(this.f39596n.format(date));
        if (this.f39595m != null && !isInEditMode()) {
            this.f39595m.edit().putLong(this.f39592j, date.getTime()).apply();
        }
        return this;
    }

    /* renamed from: a */
    public ClassicsHeader m33286a(DateFormat dateFormat) {
        this.f39596n = dateFormat;
        Date date = this.f39593k;
        if (date != null) {
            this.f39594l.setText(this.f39596n.format(date));
        }
        return this;
    }

    /* renamed from: a */
    public ClassicsHeader m33287a(CharSequence charSequence) {
        this.f39593k = null;
        this.f39594l.setText(charSequence);
        return this;
    }

    /* renamed from: a */
    public ClassicsHeader mo33243b(@AbstractC0237k int i) {
        this.f39594l.setTextColor((16777215 & i) | PopupList.DEFAULT_NORMAL_BACKGROUND_COLOR);
        return (ClassicsHeader) super.mo33243b(i);
    }

    /* renamed from: b */
    public ClassicsHeader m33283b(boolean z) {
        TextView textView = this.f39594l;
        this.f39597o = z;
        textView.setVisibility(z ? 0 : 8);
        if (this.f39643G != null) {
            this.f39643G.mo33396a(this);
        }
        return this;
    }

    /* renamed from: a */
    public ClassicsHeader m33289a(float f) {
        this.f39594l.setTextSize(f);
        if (this.f39643G != null) {
            this.f39643G.mo33396a(this);
        }
        return this;
    }

    /* renamed from: b */
    public ClassicsHeader m33284b(float f) {
        TextView textView = this.f39594l;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
        marginLayoutParams.topMargin = animationInterpolatorC11547b.m33316a(f);
        textView.setLayoutParams(marginLayoutParams);
        return this;
    }
}
