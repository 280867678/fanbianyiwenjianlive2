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
import androidx.fragment.app.AbstractC0557j;
import androidx.fragment.app.FragmentActivity;
import com.scwang.smart.refresh.classics.C6157a;
import com.scwang.smart.refresh.classics.ClassicsAbstract;
import com.scwang.smart.refresh.header.p350a.C6164a;
import com.scwang.smart.refresh.header.p350a.C6165b;
import com.scwang.smart.refresh.header.p350a.C6166c;
import com.scwang.smart.refresh.header.p350a.C6167d;
import com.scwang.smart.refresh.layout.p351a.AbstractC6188d;
import com.scwang.smart.refresh.layout.p351a.AbstractC6190f;
import com.scwang.smart.refresh.layout.p352b.C6193c;
import com.scwang.smart.refresh.layout.p352b.EnumC6192b;
import com.scwang.smart.refresh.layout.p355e.animationInterpolatorC6209b;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import p063c.p247m.p248a.p249a.C3169b;

/* loaded from: classes.dex */
public class ClassicsHeader extends ClassicsAbstract<ClassicsHeader> implements AbstractC6188d {

    /* renamed from: C */
    protected String f24853C;

    /* renamed from: D */
    protected Date f24854D;

    /* renamed from: G */
    protected TextView f24855G;

    /* renamed from: H */
    protected SharedPreferences f24856H;

    /* renamed from: I */
    protected DateFormat f24857I;

    /* renamed from: J */
    protected boolean f24858J;

    /* renamed from: K */
    protected String f24859K;

    /* renamed from: L */
    protected String f24860L;

    /* renamed from: M */
    protected String f24861M;

    /* renamed from: N */
    protected String f24862N;

    /* renamed from: O */
    protected String f24863O;

    /* renamed from: P */
    protected String f24864P;

    /* renamed from: Q */
    protected String f24865Q;

    /* renamed from: R */
    protected String f24866R;

    /* renamed from: t */
    public static final int f24846t = C6164a.f24871d;

    /* renamed from: u */
    public static String f24847u = null;

    /* renamed from: v */
    public static String f24848v = null;

    /* renamed from: w */
    public static String f24849w = null;

    /* renamed from: x */
    public static String f24850x = null;

    /* renamed from: y */
    public static String f24851y = null;

    /* renamed from: z */
    public static String f24852z = null;

    /* renamed from: A */
    public static String f24844A = null;

    /* renamed from: B */
    public static String f24845B = null;

    /* renamed from: com.scwang.smart.refresh.header.ClassicsHeader$a */
    /* loaded from: classes.dex */
    static /* synthetic */ class C6163a {

        /* renamed from: a */
        static final /* synthetic */ int[] f24867a;

        static {
            int[] iArr = new int[EnumC6192b.values().length];
            f24867a = iArr;
            try {
                iArr[EnumC6192b.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24867a[EnumC6192b.PullDownToRefresh.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f24867a[EnumC6192b.Refreshing.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f24867a[EnumC6192b.RefreshReleased.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f24867a[EnumC6192b.ReleaseToRefresh.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f24867a[EnumC6192b.ReleaseToTwoLevel.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f24867a[EnumC6192b.Loading.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public ClassicsHeader(Context context) {
        this(context, null);
    }

    public ClassicsHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        int i;
        int i2;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        AbstractC0557j m24335c0;
        this.f24853C = "LAST_UPDATE_TIME";
        this.f24858J = true;
        View.inflate(context, C6165b.f24872a, this);
        ImageView imageView = (ImageView) findViewById(C6164a.f24868a);
        this.f24783h = imageView;
        TextView textView = (TextView) findViewById(C6164a.f24871d);
        this.f24855G = textView;
        ImageView imageView2 = (ImageView) findViewById(C6164a.f24869b);
        this.f24784i = imageView2;
        this.f24782g = (TextView) findViewById(C6164a.f24870c);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6167d.f24882b);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) imageView2.getLayoutParams();
        new LinearLayout.LayoutParams(-2, -2).topMargin = obtainStyledAttributes.getDimensionPixelSize(C6167d.f24903w, animationInterpolatorC6209b.m5084c(0.0f));
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(C6167d.f24887g, animationInterpolatorC6209b.m5084c(20.0f));
        layoutParams2.rightMargin = dimensionPixelSize;
        layoutParams.rightMargin = dimensionPixelSize;
        int i3 = C6167d.f24886f;
        layoutParams.width = obtainStyledAttributes.getLayoutDimension(i3, layoutParams.width);
        layoutParams.height = obtainStyledAttributes.getLayoutDimension(i3, layoutParams.height);
        int i4 = C6167d.f24889i;
        layoutParams2.width = obtainStyledAttributes.getLayoutDimension(i4, layoutParams2.width);
        layoutParams2.height = obtainStyledAttributes.getLayoutDimension(i4, layoutParams2.height);
        int i5 = C6167d.f24890j;
        layoutParams.width = obtainStyledAttributes.getLayoutDimension(i5, layoutParams.width);
        layoutParams.height = obtainStyledAttributes.getLayoutDimension(i5, layoutParams.height);
        layoutParams2.width = obtainStyledAttributes.getLayoutDimension(i5, layoutParams2.width);
        layoutParams2.height = obtainStyledAttributes.getLayoutDimension(i5, layoutParams2.height);
        this.f24791p = obtainStyledAttributes.getInt(C6167d.f24892l, this.f24791p);
        this.f24858J = obtainStyledAttributes.getBoolean(C6167d.f24891k, this.f24858J);
        this.f25118b = C6193c.f25063f[obtainStyledAttributes.getInt(C6167d.f24884d, this.f25118b.f25064g)];
        int i6 = C6167d.f24885e;
        if (obtainStyledAttributes.hasValue(i6)) {
            this.f24783h.setImageDrawable(obtainStyledAttributes.getDrawable(i6));
        } else if (this.f24783h.getDrawable() == null) {
            C6157a c6157a = new C6157a();
            this.f24786k = c6157a;
            c6157a.m14905a(-10066330);
            this.f24783h.setImageDrawable(this.f24786k);
        }
        int i7 = C6167d.f24888h;
        if (obtainStyledAttributes.hasValue(i7)) {
            this.f24784i.setImageDrawable(obtainStyledAttributes.getDrawable(i7));
        } else if (this.f24784i.getDrawable() == null) {
            C3169b c3169b = new C3169b();
            this.f24787l = c3169b;
            c3169b.m14905a(-10066330);
            this.f24784i.setImageDrawable(this.f24787l);
        }
        if (obtainStyledAttributes.hasValue(C6167d.f24902v)) {
            this.f24782g.setTextSize(0, obtainStyledAttributes.getDimensionPixelSize(i, animationInterpolatorC6209b.m5084c(16.0f)));
        }
        if (obtainStyledAttributes.hasValue(C6167d.f24901u)) {
            this.f24855G.setTextSize(0, obtainStyledAttributes.getDimensionPixelSize(i2, animationInterpolatorC6209b.m5084c(12.0f)));
        }
        int i8 = C6167d.f24893m;
        if (obtainStyledAttributes.hasValue(i8)) {
            super.m5154r(obtainStyledAttributes.getColor(i8, 0));
        }
        int i9 = C6167d.f24883c;
        if (obtainStyledAttributes.hasValue(i9)) {
            mo5153q(obtainStyledAttributes.getColor(i9, 0));
        }
        int i10 = C6167d.f24897q;
        if (obtainStyledAttributes.hasValue(i10)) {
            str = obtainStyledAttributes.getString(i10);
        } else {
            str = f24847u;
            if (str == null) {
                str = context.getString(C6166c.f24876d);
            }
        }
        this.f24859K = str;
        int i11 = C6167d.f24896p;
        if (obtainStyledAttributes.hasValue(i11)) {
            str2 = obtainStyledAttributes.getString(i11);
        } else {
            str2 = f24849w;
            if (str2 == null) {
                str2 = context.getString(C6166c.f24875c);
            }
        }
        this.f24861M = str2;
        int i12 = C6167d.f24899s;
        if (obtainStyledAttributes.hasValue(i12)) {
            str3 = obtainStyledAttributes.getString(i12);
        } else {
            str3 = f24850x;
            if (str3 == null) {
                str3 = context.getString(C6166c.f24878f);
            }
        }
        this.f24862N = str3;
        int i13 = C6167d.f24895o;
        if (obtainStyledAttributes.hasValue(i13)) {
            str4 = obtainStyledAttributes.getString(i13);
        } else {
            str4 = f24851y;
            if (str4 == null) {
                str4 = context.getString(C6166c.f24874b);
            }
        }
        this.f24863O = str4;
        int i14 = C6167d.f24894n;
        if (obtainStyledAttributes.hasValue(i14)) {
            str5 = obtainStyledAttributes.getString(i14);
        } else {
            str5 = f24852z;
            if (str5 == null) {
                str5 = context.getString(C6166c.f24873a);
            }
        }
        this.f24864P = str5;
        int i15 = C6167d.f24900t;
        if (obtainStyledAttributes.hasValue(i15)) {
            str6 = obtainStyledAttributes.getString(i15);
        } else {
            str6 = f24845B;
            if (str6 == null) {
                str6 = context.getString(C6166c.f24879g);
            }
        }
        this.f24866R = str6;
        int i16 = C6167d.f24898r;
        if (obtainStyledAttributes.hasValue(i16)) {
            str7 = obtainStyledAttributes.getString(i16);
        } else {
            str7 = f24848v;
            if (str7 == null) {
                str7 = context.getString(C6166c.f24877e);
            }
        }
        this.f24860L = str7;
        int i17 = C6167d.f24904x;
        if (obtainStyledAttributes.hasValue(i17)) {
            str8 = obtainStyledAttributes.getString(i17);
        } else {
            str8 = f24844A;
            if (str8 == null) {
                str8 = context.getString(C6166c.f24880h);
            }
        }
        this.f24865Q = str8;
        this.f24857I = new SimpleDateFormat(this.f24865Q, Locale.getDefault());
        obtainStyledAttributes.recycle();
        imageView2.animate().setInterpolator(null);
        textView.setVisibility(this.f24858J ? 0 : 8);
        this.f24782g.setText(isInEditMode() ? this.f24860L : this.f24859K);
        if (isInEditMode()) {
            imageView.setVisibility(8);
        } else {
            imageView2.setVisibility(8);
        }
        try {
            if ((context instanceof FragmentActivity) && (m24335c0 = ((FragmentActivity) context).m24335c0()) != null && m24335c0.m24164h0().size() > 0) {
                m5151t(new Date());
                return;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.f24853C += context.getClass().getName();
        this.f24856H = context.getSharedPreferences("ClassicsHeader", 0);
        m5151t(new Date(this.f24856H.getLong(this.f24853C, System.currentTimeMillis())));
    }

    @Override // com.scwang.smart.refresh.classics.ClassicsAbstract, com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.p351a.AbstractC6185a
    /* renamed from: g */
    public int mo5071g(AbstractC6190f abstractC6190f, boolean z) {
        TextView textView = this.f24782g;
        if (z) {
            textView.setText(this.f24863O);
            if (this.f24854D != null) {
                m5151t(new Date());
            }
        } else {
            textView.setText(this.f24864P);
        }
        return super.mo5071g(abstractC6190f, z);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.p354d.AbstractC6205i
    /* renamed from: n */
    public void mo5068n(AbstractC6190f abstractC6190f, EnumC6192b enumC6192b, EnumC6192b enumC6192b2) {
        ImageView imageView = this.f24783h;
        TextView textView = this.f24855G;
        int i = 8;
        switch (C6163a.f24867a[enumC6192b2.ordinal()]) {
            case 1:
                if (this.f24858J) {
                    i = 0;
                }
                textView.setVisibility(i);
            case 2:
                this.f24782g.setText(this.f24859K);
                imageView.setVisibility(0);
                break;
            case 3:
            case 4:
                this.f24782g.setText(this.f24860L);
                imageView.setVisibility(8);
                return;
            case 5:
                this.f24782g.setText(this.f24862N);
                imageView.animate().rotation(180.0f);
                return;
            case 6:
                this.f24782g.setText(this.f24866R);
                break;
            case 7:
                imageView.setVisibility(8);
                if (this.f24858J) {
                    i = 4;
                }
                textView.setVisibility(i);
                this.f24782g.setText(this.f24861M);
                return;
            default:
                return;
        }
        imageView.animate().rotation(0.0f);
    }

    @Override // com.scwang.smart.refresh.classics.ClassicsAbstract
    /* renamed from: s */
    public ClassicsHeader mo5153q(int i) {
        this.f24855G.setTextColor((16777215 & i) | (-872415232));
        return (ClassicsHeader) super.mo5153q(i);
    }

    /* renamed from: t */
    public ClassicsHeader m5151t(Date date) {
        this.f24854D = date;
        this.f24855G.setText(this.f24857I.format(date));
        if (this.f24856H != null && !isInEditMode()) {
            this.f24856H.edit().putLong(this.f24853C, date.getTime()).apply();
        }
        return this;
    }
}
