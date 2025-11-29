package com.scwang.smart.refresh.footer;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.scwang.smart.refresh.classics.C6499a;
import com.scwang.smart.refresh.classics.ClassicsAbstract;
import com.scwang.smart.refresh.footer.p354a.C6501a;
import com.scwang.smart.refresh.footer.p354a.C6502b;
import com.scwang.smart.refresh.footer.p354a.C6503c;
import com.scwang.smart.refresh.footer.p354a.C6504d;
import com.scwang.smart.refresh.layout.p356a.AbstractC6529c;
import com.scwang.smart.refresh.layout.p356a.AbstractC6532f;
import com.scwang.smart.refresh.layout.p357b.C6535c;
import com.scwang.smart.refresh.layout.p357b.EnumC6534b;
import com.scwang.smart.refresh.layout.p360e.animationInterpolatorC6551b;
import p063c.p251n.p252a.p253a.C3198b;

/* loaded from: classes.dex */
public class ClassicsFooter extends ClassicsAbstract<ClassicsFooter> implements AbstractC6529c {

    /* renamed from: t */
    public static String f25556t;

    /* renamed from: u */
    public static String f25557u;

    /* renamed from: v */
    public static String f25558v;

    /* renamed from: w */
    public static String f25559w;

    /* renamed from: x */
    public static String f25560x;

    /* renamed from: y */
    public static String f25561y;

    /* renamed from: z */
    public static String f25562z;

    /* renamed from: A */
    protected String f25563A;

    /* renamed from: B */
    protected String f25564B;

    /* renamed from: C */
    protected String f25565C;

    /* renamed from: D */
    protected String f25566D;

    /* renamed from: G */
    protected String f25567G;

    /* renamed from: H */
    protected String f25568H;

    /* renamed from: I */
    protected String f25569I;

    /* renamed from: J */
    protected boolean f25570J;

    /* renamed from: com.scwang.smart.refresh.footer.ClassicsFooter$a */
    /* loaded from: classes.dex */
    static /* synthetic */ class C6500a {

        /* renamed from: a */
        static final /* synthetic */ int[] f25571a;

        static {
            int[] iArr = new int[EnumC6534b.values().length];
            f25571a = iArr;
            try {
                iArr[EnumC6534b.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25571a[EnumC6534b.PullUpToLoad.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f25571a[EnumC6534b.Loading.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f25571a[EnumC6534b.LoadReleased.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f25571a[EnumC6534b.ReleaseToLoad.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f25571a[EnumC6534b.Refreshing.ordinal()] = 6;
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
        this.f25570J = false;
        View.inflate(context, C6502b.f25575a, this);
        ImageView imageView = (ImageView) findViewById(C6501a.f25572a);
        this.f25541h = imageView;
        ImageView imageView2 = (ImageView) findViewById(C6501a.f25573b);
        this.f25542i = imageView2;
        this.f25540g = (TextView) findViewById(C6501a.f25574c);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6504d.f25583a);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) imageView2.getLayoutParams();
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(C6504d.f25588f, animationInterpolatorC6551b.m5211c(20.0f));
        layoutParams2.rightMargin = dimensionPixelSize;
        layoutParams.rightMargin = dimensionPixelSize;
        int i = C6504d.f25587e;
        layoutParams.width = obtainStyledAttributes.getLayoutDimension(i, layoutParams.width);
        layoutParams.height = obtainStyledAttributes.getLayoutDimension(i, layoutParams.height);
        int i2 = C6504d.f25590h;
        layoutParams2.width = obtainStyledAttributes.getLayoutDimension(i2, layoutParams2.width);
        layoutParams2.height = obtainStyledAttributes.getLayoutDimension(i2, layoutParams2.height);
        int i3 = C6504d.f25591i;
        layoutParams.width = obtainStyledAttributes.getLayoutDimension(i3, layoutParams.width);
        layoutParams.height = obtainStyledAttributes.getLayoutDimension(i3, layoutParams.height);
        layoutParams2.width = obtainStyledAttributes.getLayoutDimension(i3, layoutParams2.width);
        layoutParams2.height = obtainStyledAttributes.getLayoutDimension(i3, layoutParams2.height);
        this.f25549p = obtainStyledAttributes.getInt(C6504d.f25592j, this.f25549p);
        this.f25876b = C6535c.f25821f[obtainStyledAttributes.getInt(C6504d.f25585c, this.f25876b.f25822g)];
        int i4 = C6504d.f25586d;
        if (obtainStyledAttributes.hasValue(i4)) {
            this.f25541h.setImageDrawable(obtainStyledAttributes.getDrawable(i4));
        } else if (this.f25541h.getDrawable() == null) {
            C6499a c6499a = new C6499a();
            this.f25544k = c6499a;
            c6499a.m15892a(-10066330);
            this.f25541h.setImageDrawable(this.f25544k);
        }
        int i5 = C6504d.f25589g;
        if (obtainStyledAttributes.hasValue(i5)) {
            this.f25542i.setImageDrawable(obtainStyledAttributes.getDrawable(i5));
        } else if (this.f25542i.getDrawable() == null) {
            C3198b c3198b = new C3198b();
            this.f25545l = c3198b;
            c3198b.m15892a(-10066330);
            this.f25542i.setImageDrawable(this.f25545l);
        }
        int i6 = C6504d.f25601s;
        if (obtainStyledAttributes.hasValue(i6)) {
            this.f25540g.setTextSize(0, obtainStyledAttributes.getDimensionPixelSize(i6, animationInterpolatorC6551b.m5211c(16.0f)));
        }
        int i7 = C6504d.f25593k;
        if (obtainStyledAttributes.hasValue(i7)) {
            super.m5281m(obtainStyledAttributes.getColor(i7, 0));
        }
        int i8 = C6504d.f25584b;
        if (obtainStyledAttributes.hasValue(i8)) {
            super.mo5280l(obtainStyledAttributes.getColor(i8, 0));
        }
        int i9 = C6504d.f25598p;
        if (obtainStyledAttributes.hasValue(i9)) {
            str = obtainStyledAttributes.getString(i9);
        } else {
            str = f25556t;
            if (str == null) {
                str = context.getString(C6503c.f25580e);
            }
        }
        this.f25563A = str;
        int i10 = C6504d.f25600r;
        if (obtainStyledAttributes.hasValue(i10)) {
            str2 = obtainStyledAttributes.getString(i10);
        } else {
            str2 = f25557u;
            if (str2 == null) {
                str2 = context.getString(C6503c.f25582g);
            }
        }
        this.f25564B = str2;
        int i11 = C6504d.f25596n;
        if (obtainStyledAttributes.hasValue(i11)) {
            str3 = obtainStyledAttributes.getString(i11);
        } else {
            str3 = f25558v;
            if (str3 == null) {
                str3 = context.getString(C6503c.f25578c);
            }
        }
        this.f25565C = str3;
        int i12 = C6504d.f25599q;
        if (obtainStyledAttributes.hasValue(i12)) {
            str4 = obtainStyledAttributes.getString(i12);
        } else {
            str4 = f25559w;
            if (str4 == null) {
                str4 = context.getString(C6503c.f25581f);
            }
        }
        this.f25566D = str4;
        int i13 = C6504d.f25595m;
        if (obtainStyledAttributes.hasValue(i13)) {
            str5 = obtainStyledAttributes.getString(i13);
        } else {
            str5 = f25560x;
            if (str5 == null) {
                str5 = context.getString(C6503c.f25577b);
            }
        }
        this.f25567G = str5;
        int i14 = C6504d.f25594l;
        if (obtainStyledAttributes.hasValue(i14)) {
            str6 = obtainStyledAttributes.getString(i14);
        } else {
            str6 = f25561y;
            if (str6 == null) {
                str6 = context.getString(C6503c.f25576a);
            }
        }
        this.f25568H = str6;
        int i15 = C6504d.f25597o;
        if (obtainStyledAttributes.hasValue(i15)) {
            string = obtainStyledAttributes.getString(i15);
        } else {
            String str7 = f25562z;
            if (str7 != null) {
                this.f25569I = str7;
                obtainStyledAttributes.recycle();
                imageView2.animate().setInterpolator(null);
                this.f25540g.setText(!isInEditMode() ? this.f25565C : this.f25563A);
                if (!isInEditMode()) {
                    imageView.setVisibility(8);
                    return;
                } else {
                    imageView2.setVisibility(8);
                    return;
                }
            }
            string = context.getString(C6503c.f25579d);
        }
        this.f25569I = string;
        obtainStyledAttributes.recycle();
        imageView2.animate().setInterpolator(null);
        this.f25540g.setText(!isInEditMode() ? this.f25565C : this.f25563A);
        if (!isInEditMode()) {
        }
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.p356a.AbstractC6529c
    /* renamed from: b */
    public boolean mo5201b(boolean z) {
        int i;
        if (this.f25570J != z) {
            this.f25570J = z;
            ImageView imageView = this.f25541h;
            if (z) {
                this.f25540g.setText(this.f25569I);
                i = 8;
            } else {
                this.f25540g.setText(this.f25563A);
                i = 0;
            }
            imageView.setVisibility(i);
            return true;
        }
        return true;
    }

    @Override // com.scwang.smart.refresh.classics.ClassicsAbstract, com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.p356a.AbstractC6527a
    /* renamed from: e */
    public int mo5198e(AbstractC6532f abstractC6532f, boolean z) {
        super.mo5198e(abstractC6532f, z);
        if (!this.f25570J) {
            this.f25540g.setText(z ? this.f25567G : this.f25568H);
            return this.f25549p;
        }
        return 0;
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.p359d.AbstractC6547i
    /* renamed from: i */
    public void mo5195i(AbstractC6532f abstractC6532f, EnumC6534b enumC6534b, EnumC6534b enumC6534b2) {
        ViewPropertyAnimator animate;
        float f;
        ImageView imageView = this.f25541h;
        if (!this.f25570J) {
            switch (C6500a.f25571a[enumC6534b2.ordinal()]) {
                case 1:
                    imageView.setVisibility(0);
                case 2:
                    this.f25540g.setText(this.f25563A);
                    animate = imageView.animate();
                    f = 180.0f;
                    break;
                case 3:
                case 4:
                    imageView.setVisibility(8);
                    this.f25540g.setText(this.f25565C);
                    return;
                case 5:
                    this.f25540g.setText(this.f25564B);
                    animate = imageView.animate();
                    f = 0.0f;
                    break;
                case 6:
                    this.f25540g.setText(this.f25566D);
                    imageView.setVisibility(8);
                    return;
                default:
                    return;
            }
            animate.rotation(f);
        }
    }

    @Override // com.scwang.smart.refresh.classics.ClassicsAbstract, com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.p356a.AbstractC6527a
    @Deprecated
    public void setPrimaryColors(int... iArr) {
        if (this.f25876b == C6535c.f25818c) {
            super.setPrimaryColors(iArr);
        }
    }
}
