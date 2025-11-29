package com.scwang.smart.refresh.footer;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.scwang.smart.refresh.classics.C6157a;
import com.scwang.smart.refresh.classics.ClassicsAbstract;
import com.scwang.smart.refresh.footer.p349a.C6159a;
import com.scwang.smart.refresh.footer.p349a.C6160b;
import com.scwang.smart.refresh.footer.p349a.C6161c;
import com.scwang.smart.refresh.footer.p349a.C6162d;
import com.scwang.smart.refresh.layout.p351a.AbstractC6187c;
import com.scwang.smart.refresh.layout.p351a.AbstractC6190f;
import com.scwang.smart.refresh.layout.p352b.C6193c;
import com.scwang.smart.refresh.layout.p352b.EnumC6192b;
import com.scwang.smart.refresh.layout.p355e.animationInterpolatorC6209b;
import p063c.p247m.p248a.p249a.C3169b;

/* loaded from: classes.dex */
public class ClassicsFooter extends ClassicsAbstract<ClassicsFooter> implements AbstractC6187c {

    /* renamed from: t */
    public static String f24798t;

    /* renamed from: u */
    public static String f24799u;

    /* renamed from: v */
    public static String f24800v;

    /* renamed from: w */
    public static String f24801w;

    /* renamed from: x */
    public static String f24802x;

    /* renamed from: y */
    public static String f24803y;

    /* renamed from: z */
    public static String f24804z;

    /* renamed from: A */
    protected String f24805A;

    /* renamed from: B */
    protected String f24806B;

    /* renamed from: C */
    protected String f24807C;

    /* renamed from: D */
    protected String f24808D;

    /* renamed from: G */
    protected String f24809G;

    /* renamed from: H */
    protected String f24810H;

    /* renamed from: I */
    protected String f24811I;

    /* renamed from: J */
    protected boolean f24812J;

    /* renamed from: com.scwang.smart.refresh.footer.ClassicsFooter$a */
    /* loaded from: classes.dex */
    static /* synthetic */ class C6158a {

        /* renamed from: a */
        static final /* synthetic */ int[] f24813a;

        static {
            int[] iArr = new int[EnumC6192b.values().length];
            f24813a = iArr;
            try {
                iArr[EnumC6192b.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24813a[EnumC6192b.PullUpToLoad.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f24813a[EnumC6192b.Loading.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f24813a[EnumC6192b.LoadReleased.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f24813a[EnumC6192b.ReleaseToLoad.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f24813a[EnumC6192b.Refreshing.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public ClassicsFooter(Context context) {
        this(context, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x020f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ClassicsFooter(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String string;
        this.f24812J = false;
        View.inflate(context, C6160b.f24817a, this);
        ImageView imageView = (ImageView) findViewById(C6159a.f24814a);
        this.f24783h = imageView;
        ImageView imageView2 = (ImageView) findViewById(C6159a.f24815b);
        this.f24784i = imageView2;
        this.f24782g = (TextView) findViewById(C6159a.f24816c);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6162d.f24825a);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) imageView2.getLayoutParams();
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(C6162d.f24830f, animationInterpolatorC6209b.m5084c(20.0f));
        layoutParams2.rightMargin = dimensionPixelSize;
        layoutParams.rightMargin = dimensionPixelSize;
        int i = C6162d.f24829e;
        layoutParams.width = obtainStyledAttributes.getLayoutDimension(i, layoutParams.width);
        layoutParams.height = obtainStyledAttributes.getLayoutDimension(i, layoutParams.height);
        int i2 = C6162d.f24832h;
        layoutParams2.width = obtainStyledAttributes.getLayoutDimension(i2, layoutParams2.width);
        layoutParams2.height = obtainStyledAttributes.getLayoutDimension(i2, layoutParams2.height);
        int i3 = C6162d.f24833i;
        layoutParams.width = obtainStyledAttributes.getLayoutDimension(i3, layoutParams.width);
        layoutParams.height = obtainStyledAttributes.getLayoutDimension(i3, layoutParams.height);
        layoutParams2.width = obtainStyledAttributes.getLayoutDimension(i3, layoutParams2.width);
        layoutParams2.height = obtainStyledAttributes.getLayoutDimension(i3, layoutParams2.height);
        this.f24791p = obtainStyledAttributes.getInt(C6162d.f24834j, this.f24791p);
        this.f25118b = C6193c.f25063f[obtainStyledAttributes.getInt(C6162d.f24827c, this.f25118b.f25064g)];
        int i4 = C6162d.f24828d;
        if (obtainStyledAttributes.hasValue(i4)) {
            this.f24783h.setImageDrawable(obtainStyledAttributes.getDrawable(i4));
        } else if (this.f24783h.getDrawable() == null) {
            C6157a c6157a = new C6157a();
            this.f24786k = c6157a;
            c6157a.m14905a(-10066330);
            this.f24783h.setImageDrawable(this.f24786k);
        }
        int i5 = C6162d.f24831g;
        if (obtainStyledAttributes.hasValue(i5)) {
            this.f24784i.setImageDrawable(obtainStyledAttributes.getDrawable(i5));
        } else if (this.f24784i.getDrawable() == null) {
            C3169b c3169b = new C3169b();
            this.f24787l = c3169b;
            c3169b.m14905a(-10066330);
            this.f24784i.setImageDrawable(this.f24787l);
        }
        int i6 = C6162d.f24843s;
        if (obtainStyledAttributes.hasValue(i6)) {
            this.f24782g.setTextSize(0, obtainStyledAttributes.getDimensionPixelSize(i6, animationInterpolatorC6209b.m5084c(16.0f)));
        }
        int i7 = C6162d.f24835k;
        if (obtainStyledAttributes.hasValue(i7)) {
            super.m5154r(obtainStyledAttributes.getColor(i7, 0));
        }
        int i8 = C6162d.f24826b;
        if (obtainStyledAttributes.hasValue(i8)) {
            super.mo5153q(obtainStyledAttributes.getColor(i8, 0));
        }
        int i9 = C6162d.f24840p;
        if (obtainStyledAttributes.hasValue(i9)) {
            str = obtainStyledAttributes.getString(i9);
        } else {
            str = f24798t;
            if (str == null) {
                str = context.getString(C6161c.f24822e);
            }
        }
        this.f24805A = str;
        int i10 = C6162d.f24842r;
        if (obtainStyledAttributes.hasValue(i10)) {
            str2 = obtainStyledAttributes.getString(i10);
        } else {
            str2 = f24799u;
            if (str2 == null) {
                str2 = context.getString(C6161c.f24824g);
            }
        }
        this.f24806B = str2;
        int i11 = C6162d.f24838n;
        if (obtainStyledAttributes.hasValue(i11)) {
            str3 = obtainStyledAttributes.getString(i11);
        } else {
            str3 = f24800v;
            if (str3 == null) {
                str3 = context.getString(C6161c.f24820c);
            }
        }
        this.f24807C = str3;
        int i12 = C6162d.f24841q;
        if (obtainStyledAttributes.hasValue(i12)) {
            str4 = obtainStyledAttributes.getString(i12);
        } else {
            str4 = f24801w;
            if (str4 == null) {
                str4 = context.getString(C6161c.f24823f);
            }
        }
        this.f24808D = str4;
        int i13 = C6162d.f24837m;
        if (obtainStyledAttributes.hasValue(i13)) {
            str5 = obtainStyledAttributes.getString(i13);
        } else {
            str5 = f24802x;
            if (str5 == null) {
                str5 = context.getString(C6161c.f24819b);
            }
        }
        this.f24809G = str5;
        int i14 = C6162d.f24836l;
        if (obtainStyledAttributes.hasValue(i14)) {
            str6 = obtainStyledAttributes.getString(i14);
        } else {
            str6 = f24803y;
            if (str6 == null) {
                str6 = context.getString(C6161c.f24818a);
            }
        }
        this.f24810H = str6;
        int i15 = C6162d.f24839o;
        if (obtainStyledAttributes.hasValue(i15)) {
            string = obtainStyledAttributes.getString(i15);
        } else {
            String str7 = f24804z;
            if (str7 != null) {
                this.f24811I = str7;
                obtainStyledAttributes.recycle();
                imageView2.animate().setInterpolator(null);
                this.f24782g.setText(!isInEditMode() ? this.f24807C : this.f24805A);
                if (!isInEditMode()) {
                    imageView.setVisibility(8);
                    return;
                } else {
                    imageView2.setVisibility(8);
                    return;
                }
            }
            string = context.getString(C6161c.f24821d);
        }
        this.f24811I = string;
        obtainStyledAttributes.recycle();
        imageView2.animate().setInterpolator(null);
        this.f24782g.setText(!isInEditMode() ? this.f24807C : this.f24805A);
        if (!isInEditMode()) {
        }
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.p351a.AbstractC6187c
    /* renamed from: b */
    public boolean mo5074b(boolean z) {
        int i;
        if (this.f24812J != z) {
            this.f24812J = z;
            ImageView imageView = this.f24783h;
            if (z) {
                this.f24782g.setText(this.f24811I);
                i = 8;
            } else {
                this.f24782g.setText(this.f24805A);
                i = 0;
            }
            imageView.setVisibility(i);
            return true;
        }
        return true;
    }

    @Override // com.scwang.smart.refresh.classics.ClassicsAbstract, com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.p351a.AbstractC6185a
    /* renamed from: g */
    public int mo5071g(AbstractC6190f abstractC6190f, boolean z) {
        super.mo5071g(abstractC6190f, z);
        if (!this.f24812J) {
            this.f24782g.setText(z ? this.f24809G : this.f24810H);
            return this.f24791p;
        }
        return 0;
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.p354d.AbstractC6205i
    /* renamed from: n */
    public void mo5068n(AbstractC6190f abstractC6190f, EnumC6192b enumC6192b, EnumC6192b enumC6192b2) {
        ViewPropertyAnimator animate;
        float f;
        ImageView imageView = this.f24783h;
        if (!this.f24812J) {
            switch (C6158a.f24813a[enumC6192b2.ordinal()]) {
                case 1:
                    imageView.setVisibility(0);
                case 2:
                    this.f24782g.setText(this.f24805A);
                    animate = imageView.animate();
                    f = 180.0f;
                    break;
                case 3:
                case 4:
                    imageView.setVisibility(8);
                    this.f24782g.setText(this.f24807C);
                    return;
                case 5:
                    this.f24782g.setText(this.f24806B);
                    animate = imageView.animate();
                    f = 0.0f;
                    break;
                case 6:
                    this.f24782g.setText(this.f24808D);
                    imageView.setVisibility(8);
                    return;
                default:
                    return;
            }
            animate.rotation(f);
        }
    }

    @Override // com.scwang.smart.refresh.classics.ClassicsAbstract, com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.p351a.AbstractC6185a
    @Deprecated
    public void setPrimaryColors(int... iArr) {
        if (this.f25118b == C6193c.f25060c) {
            super.setPrimaryColors(iArr);
        }
    }
}
