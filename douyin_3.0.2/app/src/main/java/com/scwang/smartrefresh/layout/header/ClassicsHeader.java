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
import com.scwang.smartrefresh.layout.C5598R;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.constant.SpinnerStyle;
import com.scwang.smartrefresh.layout.internal.ArrowDrawable;
import com.scwang.smartrefresh.layout.internal.InternalClassics;
import com.scwang.smartrefresh.layout.internal.ProgressDrawable;
import com.scwang.smartrefresh.layout.p288a.RefreshHeader;
import com.scwang.smartrefresh.layout.p288a.RefreshLayout;
import com.scwang.smartrefresh.layout.p290c.DensityUtil;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/* loaded from: classes2.dex */
public class ClassicsHeader extends InternalClassics<ClassicsHeader> implements RefreshHeader {

    /* renamed from: a */
    public static final byte f29885a = 4;

    /* renamed from: b */
    public static String f29886b;

    /* renamed from: c */
    public static String f29887c;

    /* renamed from: d */
    public static String f29888d;

    /* renamed from: e */
    public static String f29889e;

    /* renamed from: f */
    public static String f29890f;

    /* renamed from: g */
    public static String f29891g;

    /* renamed from: h */
    public static String f29892h;

    /* renamed from: i */
    public static String f29893i;

    /* renamed from: j */
    protected String f29894j;

    /* renamed from: k */
    protected Date f29895k;

    /* renamed from: l */
    protected TextView f29896l;

    /* renamed from: m */
    protected SharedPreferences f29897m;

    /* renamed from: n */
    protected DateFormat f29898n;

    /* renamed from: o */
    protected boolean f29899o;

    /* renamed from: p */
    protected String f29900p;

    /* renamed from: q */
    protected String f29901q;

    /* renamed from: r */
    protected String f29902r;

    /* renamed from: s */
    protected String f29903s;

    /* renamed from: t */
    protected String f29904t;

    /* renamed from: u */
    protected String f29905u;

    /* renamed from: v */
    protected String f29906v;

    /* renamed from: w */
    protected String f29907w;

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
        this.f29894j = "LAST_UPDATE_TIME";
        this.f29899o = true;
        this.f29900p = null;
        this.f29901q = null;
        this.f29902r = null;
        this.f29903s = null;
        this.f29904t = null;
        this.f29905u = null;
        this.f29906v = null;
        this.f29907w = null;
        this.f29896l = new TextView(context);
        this.f29896l.setTextColor(-8618884);
        ImageView imageView = this.f29943E;
        TextView textView = this.f29896l;
        ImageView imageView2 = this.f29944F;
        LinearLayout linearLayout = this.f29945G;
        DensityUtil bVar = new DensityUtil();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5598R.styleable.ClassicsHeader);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) imageView2.getLayoutParams();
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.topMargin = obtainStyledAttributes.getDimensionPixelSize(C5598R.styleable.ClassicsHeader_srlTextTimeMarginTop, bVar.m5883b(0.0f));
        layoutParams2.rightMargin = obtainStyledAttributes.getDimensionPixelSize(C5598R.styleable.ClassicsFooter_srlDrawableMarginRight, bVar.m5883b(20.0f));
        layoutParams.rightMargin = layoutParams2.rightMargin;
        layoutParams.width = obtainStyledAttributes.getLayoutDimension(C5598R.styleable.ClassicsHeader_srlDrawableArrowSize, layoutParams.width);
        layoutParams.height = obtainStyledAttributes.getLayoutDimension(C5598R.styleable.ClassicsHeader_srlDrawableArrowSize, layoutParams.height);
        layoutParams2.width = obtainStyledAttributes.getLayoutDimension(C5598R.styleable.ClassicsHeader_srlDrawableProgressSize, layoutParams2.width);
        layoutParams2.height = obtainStyledAttributes.getLayoutDimension(C5598R.styleable.ClassicsHeader_srlDrawableProgressSize, layoutParams2.height);
        layoutParams.width = obtainStyledAttributes.getLayoutDimension(C5598R.styleable.ClassicsHeader_srlDrawableSize, layoutParams.width);
        layoutParams.height = obtainStyledAttributes.getLayoutDimension(C5598R.styleable.ClassicsHeader_srlDrawableSize, layoutParams.height);
        layoutParams2.width = obtainStyledAttributes.getLayoutDimension(C5598R.styleable.ClassicsHeader_srlDrawableSize, layoutParams2.width);
        layoutParams2.height = obtainStyledAttributes.getLayoutDimension(C5598R.styleable.ClassicsHeader_srlDrawableSize, layoutParams2.height);
        this.f29952N = obtainStyledAttributes.getInt(C5598R.styleable.ClassicsHeader_srlFinishDuration, this.f29952N);
        this.f29899o = obtainStyledAttributes.getBoolean(C5598R.styleable.ClassicsHeader_srlEnableLastTime, this.f29899o);
        this.f29937B = SpinnerStyle.values()[obtainStyledAttributes.getInt(C5598R.styleable.ClassicsHeader_srlClassicsSpinnerStyle, this.f29937B.ordinal())];
        if (obtainStyledAttributes.hasValue(C5598R.styleable.ClassicsHeader_srlDrawableArrow)) {
            this.f29943E.setImageDrawable(obtainStyledAttributes.getDrawable(C5598R.styleable.ClassicsHeader_srlDrawableArrow));
        } else {
            this.f29947I = new ArrowDrawable();
            this.f29947I.m5794a(-10066330);
            this.f29943E.setImageDrawable(this.f29947I);
        }
        if (obtainStyledAttributes.hasValue(C5598R.styleable.ClassicsHeader_srlDrawableProgress)) {
            this.f29944F.setImageDrawable(obtainStyledAttributes.getDrawable(C5598R.styleable.ClassicsHeader_srlDrawableProgress));
        } else {
            this.f29948J = new ProgressDrawable();
            this.f29948J.m5794a(-10066330);
            this.f29944F.setImageDrawable(this.f29948J);
        }
        if (obtainStyledAttributes.hasValue(C5598R.styleable.ClassicsHeader_srlTextSizeTitle)) {
            this.f29942D.setTextSize(0, obtainStyledAttributes.getDimensionPixelSize(C5598R.styleable.ClassicsHeader_srlTextSizeTitle, DensityUtil.m5885a(16.0f)));
        } else {
            this.f29942D.setTextSize(16.0f);
        }
        if (obtainStyledAttributes.hasValue(C5598R.styleable.ClassicsHeader_srlTextSizeTime)) {
            this.f29896l.setTextSize(0, obtainStyledAttributes.getDimensionPixelSize(C5598R.styleable.ClassicsHeader_srlTextSizeTime, DensityUtil.m5885a(12.0f)));
        } else {
            this.f29896l.setTextSize(12.0f);
        }
        if (obtainStyledAttributes.hasValue(C5598R.styleable.ClassicsHeader_srlPrimaryColor)) {
            super.m5800e(obtainStyledAttributes.getColor(C5598R.styleable.ClassicsHeader_srlPrimaryColor, 0));
        }
        if (obtainStyledAttributes.hasValue(C5598R.styleable.ClassicsHeader_srlAccentColor)) {
            mo5808b(obtainStyledAttributes.getColor(C5598R.styleable.ClassicsHeader_srlAccentColor, 0));
        }
        if (obtainStyledAttributes.hasValue(C5598R.styleable.ClassicsHeader_srlTextPulling)) {
            this.f29900p = obtainStyledAttributes.getString(C5598R.styleable.ClassicsHeader_srlTextPulling);
        } else {
            String str = f29886b;
            if (str != null) {
                this.f29900p = str;
            } else {
                this.f29900p = context.getString(C5598R.string.srl_header_pulling);
            }
        }
        if (obtainStyledAttributes.hasValue(C5598R.styleable.ClassicsHeader_srlTextLoading)) {
            this.f29902r = obtainStyledAttributes.getString(C5598R.styleable.ClassicsHeader_srlTextLoading);
        } else {
            String str2 = f29888d;
            if (str2 != null) {
                this.f29902r = str2;
            } else {
                this.f29902r = context.getString(C5598R.string.srl_header_loading);
            }
        }
        if (obtainStyledAttributes.hasValue(C5598R.styleable.ClassicsHeader_srlTextRelease)) {
            this.f29903s = obtainStyledAttributes.getString(C5598R.styleable.ClassicsHeader_srlTextRelease);
        } else {
            String str3 = f29889e;
            if (str3 != null) {
                this.f29903s = str3;
            } else {
                this.f29903s = context.getString(C5598R.string.srl_header_release);
            }
        }
        if (obtainStyledAttributes.hasValue(C5598R.styleable.ClassicsHeader_srlTextFinish)) {
            this.f29904t = obtainStyledAttributes.getString(C5598R.styleable.ClassicsHeader_srlTextFinish);
        } else {
            String str4 = f29890f;
            if (str4 != null) {
                this.f29904t = str4;
            } else {
                this.f29904t = context.getString(C5598R.string.srl_header_finish);
            }
        }
        if (obtainStyledAttributes.hasValue(C5598R.styleable.ClassicsHeader_srlTextFailed)) {
            this.f29905u = obtainStyledAttributes.getString(C5598R.styleable.ClassicsHeader_srlTextFailed);
        } else {
            String str5 = f29891g;
            if (str5 != null) {
                this.f29905u = str5;
            } else {
                this.f29905u = context.getString(C5598R.string.srl_header_failed);
            }
        }
        if (obtainStyledAttributes.hasValue(C5598R.styleable.ClassicsHeader_srlTextSecondary)) {
            this.f29907w = obtainStyledAttributes.getString(C5598R.styleable.ClassicsHeader_srlTextSecondary);
        } else {
            String str6 = f29893i;
            if (str6 != null) {
                this.f29907w = str6;
            } else {
                this.f29907w = context.getString(C5598R.string.srl_header_secondary);
            }
        }
        if (obtainStyledAttributes.hasValue(C5598R.styleable.ClassicsHeader_srlTextRefreshing)) {
            this.f29901q = obtainStyledAttributes.getString(C5598R.styleable.ClassicsHeader_srlTextRefreshing);
        } else {
            String str7 = f29887c;
            if (str7 != null) {
                this.f29901q = str7;
            } else {
                this.f29901q = context.getString(C5598R.string.srl_header_refreshing);
            }
        }
        if (obtainStyledAttributes.hasValue(C5598R.styleable.ClassicsHeader_srlTextUpdate)) {
            this.f29906v = obtainStyledAttributes.getString(C5598R.styleable.ClassicsHeader_srlTextUpdate);
        } else {
            String str8 = f29892h;
            if (str8 != null) {
                this.f29906v = str8;
            } else {
                this.f29906v = context.getString(C5598R.string.srl_header_update);
            }
        }
        this.f29898n = new SimpleDateFormat(this.f29906v, Locale.getDefault());
        obtainStyledAttributes.recycle();
        textView.setId(4);
        textView.setVisibility(this.f29899o ? 0 : 8);
        linearLayout.addView(textView, layoutParams3);
        this.f29942D.setText(isInEditMode() ? this.f29901q : this.f29900p);
        try {
            if ((context instanceof FragmentActivity) && (supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager()) != null && (g = supportFragmentManager.mo33919g()) != null && g.size() > 0) {
                m5850a(new Date());
                return;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.f29894j += context.getClass().getName();
        this.f29897m = context.getSharedPreferences("ClassicsHeader", 0);
        m5850a(new Date(this.f29897m.getLong(this.f29894j, System.currentTimeMillis())));
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalClassics, com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p288a.RefreshInternal
    /* renamed from: a */
    public int mo5811a(@NonNull RefreshLayout jVar, boolean z) {
        if (z) {
            this.f29942D.setText(this.f29904t);
            if (this.f29895k != null) {
                m5850a(new Date());
            }
        } else {
            this.f29942D.setText(this.f29905u);
        }
        return super.mo5811a(jVar, z);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p289b.OnStateChangedListener
    /* renamed from: a */
    public void mo5816a(@NonNull RefreshLayout jVar, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        ImageView imageView = this.f29943E;
        TextView textView = this.f29896l;
        int i = 8;
        switch (refreshState2) {
            case None:
                if (this.f29899o) {
                    i = 0;
                }
                textView.setVisibility(i);
                break;
            case PullDownToRefresh:
                break;
            case Refreshing:
            case RefreshReleased:
                this.f29942D.setText(this.f29901q);
                imageView.setVisibility(8);
                return;
            case ReleaseToRefresh:
                this.f29942D.setText(this.f29903s);
                imageView.animate().rotation(180.0f);
                return;
            case ReleaseToTwoLevel:
                this.f29942D.setText(this.f29907w);
                imageView.animate().rotation(0.0f);
                return;
            case Loading:
                imageView.setVisibility(8);
                if (this.f29899o) {
                    i = 4;
                }
                textView.setVisibility(i);
                this.f29942D.setText(this.f29902r);
                return;
            default:
                return;
        }
        this.f29942D.setText(this.f29900p);
        imageView.setVisibility(0);
        imageView.animate().rotation(0.0f);
    }

    /* renamed from: a */
    public ClassicsHeader m5850a(Date date) {
        this.f29895k = date;
        this.f29896l.setText(this.f29898n.format(date));
        if (this.f29897m != null && !isInEditMode()) {
            this.f29897m.edit().putLong(this.f29894j, date.getTime()).apply();
        }
        return this;
    }

    /* renamed from: a */
    public ClassicsHeader m5851a(DateFormat dateFormat) {
        this.f29898n = dateFormat;
        Date date = this.f29895k;
        if (date != null) {
            this.f29896l.setText(this.f29898n.format(date));
        }
        return this;
    }

    /* renamed from: a */
    public ClassicsHeader m5852a(CharSequence charSequence) {
        this.f29895k = null;
        this.f29896l.setText(charSequence);
        return this;
    }

    /* renamed from: a */
    public ClassicsHeader mo5808b(@ColorInt int i) {
        this.f29896l.setTextColor((16777215 & i) | (-872415232));
        return (ClassicsHeader) super.mo5808b(i);
    }

    /* renamed from: a */
    public ClassicsHeader m5849a(boolean z) {
        TextView textView = this.f29896l;
        this.f29899o = z;
        textView.setVisibility(z ? 0 : 8);
        if (this.f29946H != null) {
            this.f29946H.mo5966a(this);
        }
        return this;
    }

    /* renamed from: a */
    public ClassicsHeader m5854a(float f) {
        this.f29896l.setTextSize(f);
        if (this.f29946H != null) {
            this.f29946H.mo5966a(this);
        }
        return this;
    }

    /* renamed from: b */
    public ClassicsHeader m5848b(float f) {
        TextView textView = this.f29896l;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
        marginLayoutParams.topMargin = DensityUtil.m5885a(f);
        textView.setLayoutParams(marginLayoutParams);
        return this;
    }
}
