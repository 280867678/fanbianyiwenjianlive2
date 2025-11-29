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
import com.scwang.smart.refresh.classics.C6499a;
import com.scwang.smart.refresh.classics.ClassicsAbstract;
import com.scwang.smart.refresh.header.p355a.C6506a;
import com.scwang.smart.refresh.header.p355a.C6507b;
import com.scwang.smart.refresh.header.p355a.C6508c;
import com.scwang.smart.refresh.header.p355a.C6509d;
import com.scwang.smart.refresh.layout.p356a.AbstractC6530d;
import com.scwang.smart.refresh.layout.p356a.AbstractC6532f;
import com.scwang.smart.refresh.layout.p357b.C6535c;
import com.scwang.smart.refresh.layout.p357b.EnumC6534b;
import com.scwang.smart.refresh.layout.p360e.animationInterpolatorC6551b;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import p063c.p251n.p252a.p253a.C3198b;

/* loaded from: classes.dex */
public class ClassicsHeader extends ClassicsAbstract<ClassicsHeader> implements AbstractC6530d {

    /* renamed from: C */
    protected String f25611C;

    /* renamed from: D */
    protected Date f25612D;

    /* renamed from: G */
    protected TextView f25613G;

    /* renamed from: H */
    protected SharedPreferences f25614H;

    /* renamed from: I */
    protected DateFormat f25615I;

    /* renamed from: J */
    protected boolean f25616J;

    /* renamed from: K */
    protected String f25617K;

    /* renamed from: L */
    protected String f25618L;

    /* renamed from: M */
    protected String f25619M;

    /* renamed from: N */
    protected String f25620N;

    /* renamed from: O */
    protected String f25621O;

    /* renamed from: P */
    protected String f25622P;

    /* renamed from: Q */
    protected String f25623Q;

    /* renamed from: R */
    protected String f25624R;

    /* renamed from: t */
    public static final int f25604t = C6506a.f25629d;

    /* renamed from: u */
    public static String f25605u = null;

    /* renamed from: v */
    public static String f25606v = null;

    /* renamed from: w */
    public static String f25607w = null;

    /* renamed from: x */
    public static String f25608x = null;

    /* renamed from: y */
    public static String f25609y = null;

    /* renamed from: z */
    public static String f25610z = null;

    /* renamed from: A */
    public static String f25602A = null;

    /* renamed from: B */
    public static String f25603B = null;

    /* renamed from: com.scwang.smart.refresh.header.ClassicsHeader$a */
    /* loaded from: classes.dex */
    static /* synthetic */ class C6505a {

        /* renamed from: a */
        static final /* synthetic */ int[] f25625a;

        static {
            int[] iArr = new int[EnumC6534b.values().length];
            f25625a = iArr;
            try {
                iArr[EnumC6534b.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25625a[EnumC6534b.PullDownToRefresh.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f25625a[EnumC6534b.Refreshing.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f25625a[EnumC6534b.RefreshReleased.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f25625a[EnumC6534b.ReleaseToRefresh.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f25625a[EnumC6534b.ReleaseToTwoLevel.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f25625a[EnumC6534b.Loading.ordinal()] = 7;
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
        AbstractC0557j m25370m0;
        this.f25611C = "LAST_UPDATE_TIME";
        this.f25616J = true;
        View.inflate(context, C6507b.f25630a, this);
        ImageView imageView = (ImageView) findViewById(C6506a.f25626a);
        this.f25541h = imageView;
        TextView textView = (TextView) findViewById(C6506a.f25629d);
        this.f25613G = textView;
        ImageView imageView2 = (ImageView) findViewById(C6506a.f25627b);
        this.f25542i = imageView2;
        this.f25540g = (TextView) findViewById(C6506a.f25628c);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6509d.f25640b);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) imageView2.getLayoutParams();
        new LinearLayout.LayoutParams(-2, -2).topMargin = obtainStyledAttributes.getDimensionPixelSize(C6509d.f25661w, animationInterpolatorC6551b.m5211c(0.0f));
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(C6509d.f25645g, animationInterpolatorC6551b.m5211c(20.0f));
        layoutParams2.rightMargin = dimensionPixelSize;
        layoutParams.rightMargin = dimensionPixelSize;
        int i3 = C6509d.f25644f;
        layoutParams.width = obtainStyledAttributes.getLayoutDimension(i3, layoutParams.width);
        layoutParams.height = obtainStyledAttributes.getLayoutDimension(i3, layoutParams.height);
        int i4 = C6509d.f25647i;
        layoutParams2.width = obtainStyledAttributes.getLayoutDimension(i4, layoutParams2.width);
        layoutParams2.height = obtainStyledAttributes.getLayoutDimension(i4, layoutParams2.height);
        int i5 = C6509d.f25648j;
        layoutParams.width = obtainStyledAttributes.getLayoutDimension(i5, layoutParams.width);
        layoutParams.height = obtainStyledAttributes.getLayoutDimension(i5, layoutParams.height);
        layoutParams2.width = obtainStyledAttributes.getLayoutDimension(i5, layoutParams2.width);
        layoutParams2.height = obtainStyledAttributes.getLayoutDimension(i5, layoutParams2.height);
        this.f25549p = obtainStyledAttributes.getInt(C6509d.f25650l, this.f25549p);
        this.f25616J = obtainStyledAttributes.getBoolean(C6509d.f25649k, this.f25616J);
        this.f25876b = C6535c.f25821f[obtainStyledAttributes.getInt(C6509d.f25642d, this.f25876b.f25822g)];
        int i6 = C6509d.f25643e;
        if (obtainStyledAttributes.hasValue(i6)) {
            this.f25541h.setImageDrawable(obtainStyledAttributes.getDrawable(i6));
        } else if (this.f25541h.getDrawable() == null) {
            C6499a c6499a = new C6499a();
            this.f25544k = c6499a;
            c6499a.m15892a(-10066330);
            this.f25541h.setImageDrawable(this.f25544k);
        }
        int i7 = C6509d.f25646h;
        if (obtainStyledAttributes.hasValue(i7)) {
            this.f25542i.setImageDrawable(obtainStyledAttributes.getDrawable(i7));
        } else if (this.f25542i.getDrawable() == null) {
            C3198b c3198b = new C3198b();
            this.f25545l = c3198b;
            c3198b.m15892a(-10066330);
            this.f25542i.setImageDrawable(this.f25545l);
        }
        if (obtainStyledAttributes.hasValue(C6509d.f25660v)) {
            this.f25540g.setTextSize(0, obtainStyledAttributes.getDimensionPixelSize(i, animationInterpolatorC6551b.m5211c(16.0f)));
        }
        if (obtainStyledAttributes.hasValue(C6509d.f25659u)) {
            this.f25613G.setTextSize(0, obtainStyledAttributes.getDimensionPixelSize(i2, animationInterpolatorC6551b.m5211c(12.0f)));
        }
        int i8 = C6509d.f25651m;
        if (obtainStyledAttributes.hasValue(i8)) {
            super.m5281m(obtainStyledAttributes.getColor(i8, 0));
        }
        int i9 = C6509d.f25641c;
        if (obtainStyledAttributes.hasValue(i9)) {
            mo5280l(obtainStyledAttributes.getColor(i9, 0));
        }
        int i10 = C6509d.f25655q;
        if (obtainStyledAttributes.hasValue(i10)) {
            str = obtainStyledAttributes.getString(i10);
        } else {
            str = f25605u;
            if (str == null) {
                str = context.getString(C6508c.f25634d);
            }
        }
        this.f25617K = str;
        int i11 = C6509d.f25654p;
        if (obtainStyledAttributes.hasValue(i11)) {
            str2 = obtainStyledAttributes.getString(i11);
        } else {
            str2 = f25607w;
            if (str2 == null) {
                str2 = context.getString(C6508c.f25633c);
            }
        }
        this.f25619M = str2;
        int i12 = C6509d.f25657s;
        if (obtainStyledAttributes.hasValue(i12)) {
            str3 = obtainStyledAttributes.getString(i12);
        } else {
            str3 = f25608x;
            if (str3 == null) {
                str3 = context.getString(C6508c.f25636f);
            }
        }
        this.f25620N = str3;
        int i13 = C6509d.f25653o;
        if (obtainStyledAttributes.hasValue(i13)) {
            str4 = obtainStyledAttributes.getString(i13);
        } else {
            str4 = f25609y;
            if (str4 == null) {
                str4 = context.getString(C6508c.f25632b);
            }
        }
        this.f25621O = str4;
        int i14 = C6509d.f25652n;
        if (obtainStyledAttributes.hasValue(i14)) {
            str5 = obtainStyledAttributes.getString(i14);
        } else {
            str5 = f25610z;
            if (str5 == null) {
                str5 = context.getString(C6508c.f25631a);
            }
        }
        this.f25622P = str5;
        int i15 = C6509d.f25658t;
        if (obtainStyledAttributes.hasValue(i15)) {
            str6 = obtainStyledAttributes.getString(i15);
        } else {
            str6 = f25603B;
            if (str6 == null) {
                str6 = context.getString(C6508c.f25637g);
            }
        }
        this.f25624R = str6;
        int i16 = C6509d.f25656r;
        if (obtainStyledAttributes.hasValue(i16)) {
            str7 = obtainStyledAttributes.getString(i16);
        } else {
            str7 = f25606v;
            if (str7 == null) {
                str7 = context.getString(C6508c.f25635e);
            }
        }
        this.f25618L = str7;
        int i17 = C6509d.f25662x;
        if (obtainStyledAttributes.hasValue(i17)) {
            str8 = obtainStyledAttributes.getString(i17);
        } else {
            str8 = f25602A;
            if (str8 == null) {
                str8 = context.getString(C6508c.f25638h);
            }
        }
        this.f25623Q = str8;
        this.f25615I = new SimpleDateFormat(this.f25623Q, Locale.getDefault());
        obtainStyledAttributes.recycle();
        imageView2.animate().setInterpolator(null);
        textView.setVisibility(this.f25616J ? 0 : 8);
        this.f25540g.setText(isInEditMode() ? this.f25618L : this.f25617K);
        if (isInEditMode()) {
            imageView.setVisibility(8);
        } else {
            imageView2.setVisibility(8);
        }
        try {
            if ((context instanceof FragmentActivity) && (m25370m0 = ((FragmentActivity) context).m25370m0()) != null && m25370m0.m25199h0().size() > 0) {
                m5278p(new Date());
                return;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.f25611C += context.getClass().getName();
        this.f25614H = context.getSharedPreferences("ClassicsHeader", 0);
        m5278p(new Date(this.f25614H.getLong(this.f25611C, System.currentTimeMillis())));
    }

    @Override // com.scwang.smart.refresh.classics.ClassicsAbstract, com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.p356a.AbstractC6527a
    /* renamed from: e */
    public int mo5198e(AbstractC6532f abstractC6532f, boolean z) {
        TextView textView = this.f25540g;
        if (z) {
            textView.setText(this.f25621O);
            if (this.f25612D != null) {
                m5278p(new Date());
            }
        } else {
            textView.setText(this.f25622P);
        }
        return super.mo5198e(abstractC6532f, z);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.p359d.AbstractC6547i
    /* renamed from: i */
    public void mo5195i(AbstractC6532f abstractC6532f, EnumC6534b enumC6534b, EnumC6534b enumC6534b2) {
        ImageView imageView = this.f25541h;
        TextView textView = this.f25613G;
        int i = 8;
        switch (C6505a.f25625a[enumC6534b2.ordinal()]) {
            case 1:
                if (this.f25616J) {
                    i = 0;
                }
                textView.setVisibility(i);
            case 2:
                this.f25540g.setText(this.f25617K);
                imageView.setVisibility(0);
                break;
            case 3:
            case 4:
                this.f25540g.setText(this.f25618L);
                imageView.setVisibility(8);
                return;
            case 5:
                this.f25540g.setText(this.f25620N);
                imageView.animate().rotation(180.0f);
                return;
            case 6:
                this.f25540g.setText(this.f25624R);
                break;
            case 7:
                imageView.setVisibility(8);
                if (this.f25616J) {
                    i = 4;
                }
                textView.setVisibility(i);
                this.f25540g.setText(this.f25619M);
                return;
            default:
                return;
        }
        imageView.animate().rotation(0.0f);
    }

    @Override // com.scwang.smart.refresh.classics.ClassicsAbstract
    /* renamed from: o */
    public ClassicsHeader mo5280l(int i) {
        this.f25613G.setTextColor((16777215 & i) | (-872415232));
        return (ClassicsHeader) super.mo5280l(i);
    }

    /* renamed from: p */
    public ClassicsHeader m5278p(Date date) {
        this.f25612D = date;
        this.f25613G.setText(this.f25615I.format(date));
        if (this.f25614H != null && !isInEditMode()) {
            this.f25614H.edit().putLong(this.f25611C, date.getTime()).apply();
        }
        return this;
    }
}
