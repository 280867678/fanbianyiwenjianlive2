package com.scwang.smart.refresh.footer;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.scwang.smart.refresh.classics.C6130a;
import com.scwang.smart.refresh.classics.ClassicsAbstract;
import com.scwang.smart.refresh.footer.p350a.C6132a;
import com.scwang.smart.refresh.footer.p350a.C6133b;
import com.scwang.smart.refresh.footer.p350a.C6134c;
import com.scwang.smart.refresh.footer.p350a.C6135d;
import com.scwang.smart.refresh.layout.p352a.AbstractC6160c;
import com.scwang.smart.refresh.layout.p352a.AbstractC6163f;
import com.scwang.smart.refresh.layout.p353b.C6166c;
import com.scwang.smart.refresh.layout.p353b.EnumC6165b;
import com.scwang.smart.refresh.layout.p356e.animationInterpolatorC6182b;
import p063c.p247m.p248a.p249a.C3151b;

/* loaded from: classes.dex */
public class ClassicsFooter extends ClassicsAbstract<ClassicsFooter> implements AbstractC6160c {

    /* renamed from: t */
    public static String f22646t;

    /* renamed from: u */
    public static String f22647u;

    /* renamed from: v */
    public static String f22648v;

    /* renamed from: w */
    public static String f22649w;

    /* renamed from: x */
    public static String f22650x;

    /* renamed from: y */
    public static String f22651y;

    /* renamed from: z */
    public static String f22652z;

    /* renamed from: A */
    protected String f22653A;

    /* renamed from: B */
    protected String f22654B;

    /* renamed from: C */
    protected String f22655C;

    /* renamed from: D */
    protected String f22656D;

    /* renamed from: G */
    protected String f22657G;

    /* renamed from: H */
    protected String f22658H;

    /* renamed from: I */
    protected String f22659I;

    /* renamed from: J */
    protected boolean f22660J;

    /* renamed from: com.scwang.smart.refresh.footer.ClassicsFooter$a */
    /* loaded from: classes.dex */
    static /* synthetic */ class C6131a {

        /* renamed from: a */
        static final /* synthetic */ int[] f22661a;

        static {
            int[] iArr = new int[EnumC6165b.values().length];
            f22661a = iArr;
            try {
                iArr[EnumC6165b.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22661a[EnumC6165b.PullUpToLoad.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f22661a[EnumC6165b.Loading.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f22661a[EnumC6165b.LoadReleased.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f22661a[EnumC6165b.ReleaseToLoad.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f22661a[EnumC6165b.Refreshing.ordinal()] = 6;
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
        this.f22660J = false;
        View.inflate(context, C6133b.f22665a, this);
        ImageView imageView = (ImageView) findViewById(C6132a.f22662a);
        this.f22631h = imageView;
        ImageView imageView2 = (ImageView) findViewById(C6132a.f22663b);
        this.f22632i = imageView2;
        this.f22630g = (TextView) findViewById(C6132a.f22664c);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6135d.f22673a);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) imageView2.getLayoutParams();
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(C6135d.f22678f, animationInterpolatorC6182b.m26903c(20.0f));
        layoutParams2.rightMargin = dimensionPixelSize;
        layoutParams.rightMargin = dimensionPixelSize;
        int i = C6135d.f22677e;
        layoutParams.width = obtainStyledAttributes.getLayoutDimension(i, layoutParams.width);
        layoutParams.height = obtainStyledAttributes.getLayoutDimension(i, layoutParams.height);
        int i2 = C6135d.f22680h;
        layoutParams2.width = obtainStyledAttributes.getLayoutDimension(i2, layoutParams2.width);
        layoutParams2.height = obtainStyledAttributes.getLayoutDimension(i2, layoutParams2.height);
        int i3 = C6135d.f22681i;
        layoutParams.width = obtainStyledAttributes.getLayoutDimension(i3, layoutParams.width);
        layoutParams.height = obtainStyledAttributes.getLayoutDimension(i3, layoutParams.height);
        layoutParams2.width = obtainStyledAttributes.getLayoutDimension(i3, layoutParams2.width);
        layoutParams2.height = obtainStyledAttributes.getLayoutDimension(i3, layoutParams2.height);
        this.f22639p = obtainStyledAttributes.getInt(C6135d.f22682j, this.f22639p);
        this.f22966b = C6166c.f22911f[obtainStyledAttributes.getInt(C6135d.f22675c, this.f22966b.f22912g)];
        int i4 = C6135d.f22676d;
        if (obtainStyledAttributes.hasValue(i4)) {
            this.f22631h.setImageDrawable(obtainStyledAttributes.getDrawable(i4));
        } else if (this.f22631h.getDrawable() == null) {
            C6130a c6130a = new C6130a();
            this.f22634k = c6130a;
            c6130a.mo10622a(-10066330);
            this.f22631h.setImageDrawable(this.f22634k);
        }
        int i5 = C6135d.f22679g;
        if (obtainStyledAttributes.hasValue(i5)) {
            this.f22632i.setImageDrawable(obtainStyledAttributes.getDrawable(i5));
        } else if (this.f22632i.getDrawable() == null) {
            C3151b c3151b = new C3151b();
            this.f22635l = c3151b;
            c3151b.mo10622a(-10066330);
            this.f22632i.setImageDrawable(this.f22635l);
        }
        int i6 = C6135d.f22691s;
        if (obtainStyledAttributes.hasValue(i6)) {
            this.f22630g.setTextSize(0, obtainStyledAttributes.getDimensionPixelSize(i6, animationInterpolatorC6182b.m26903c(16.0f)));
        }
        int i7 = C6135d.f22683k;
        if (obtainStyledAttributes.hasValue(i7)) {
            super.mo22337r(obtainStyledAttributes.getColor(i7, 0));
        }
        int i8 = C6135d.f22674b;
        if (obtainStyledAttributes.hasValue(i8)) {
            super.mo22336q(obtainStyledAttributes.getColor(i8, 0));
        }
        int i9 = C6135d.f22688p;
        if (obtainStyledAttributes.hasValue(i9)) {
            str = obtainStyledAttributes.getString(i9);
        } else {
            str = f22646t;
            if (str == null) {
                str = context.getString(C6134c.f22670e);
            }
        }
        this.f22653A = str;
        int i10 = C6135d.f22690r;
        if (obtainStyledAttributes.hasValue(i10)) {
            str2 = obtainStyledAttributes.getString(i10);
        } else {
            str2 = f22647u;
            if (str2 == null) {
                str2 = context.getString(C6134c.f22672g);
            }
        }
        this.f22654B = str2;
        int i11 = C6135d.f22686n;
        if (obtainStyledAttributes.hasValue(i11)) {
            str3 = obtainStyledAttributes.getString(i11);
        } else {
            str3 = f22648v;
            if (str3 == null) {
                str3 = context.getString(C6134c.f22668c);
            }
        }
        this.f22655C = str3;
        int i12 = C6135d.f22689q;
        if (obtainStyledAttributes.hasValue(i12)) {
            str4 = obtainStyledAttributes.getString(i12);
        } else {
            str4 = f22649w;
            if (str4 == null) {
                str4 = context.getString(C6134c.f22671f);
            }
        }
        this.f22656D = str4;
        int i13 = C6135d.f22685m;
        if (obtainStyledAttributes.hasValue(i13)) {
            str5 = obtainStyledAttributes.getString(i13);
        } else {
            str5 = f22650x;
            if (str5 == null) {
                str5 = context.getString(C6134c.f22667b);
            }
        }
        this.f22657G = str5;
        int i14 = C6135d.f22684l;
        if (obtainStyledAttributes.hasValue(i14)) {
            str6 = obtainStyledAttributes.getString(i14);
        } else {
            str6 = f22651y;
            if (str6 == null) {
                str6 = context.getString(C6134c.f22666a);
            }
        }
        this.f22658H = str6;
        int i15 = C6135d.f22687o;
        if (obtainStyledAttributes.hasValue(i15)) {
            string = obtainStyledAttributes.getString(i15);
        } else {
            String str7 = f22652z;
            if (str7 != null) {
                this.f22659I = str7;
                obtainStyledAttributes.recycle();
                imageView2.animate().setInterpolator(null);
                this.f22630g.setText(!isInEditMode() ? this.f22655C : this.f22653A);
                if (!isInEditMode()) {
                    imageView.setVisibility(8);
                    return;
                } else {
                    imageView2.setVisibility(8);
                    return;
                }
            }
            string = context.getString(C6134c.f22669d);
        }
        this.f22659I = string;
        obtainStyledAttributes.recycle();
        imageView2.animate().setInterpolator(null);
        this.f22630g.setText(!isInEditMode() ? this.f22655C : this.f22653A);
        if (!isInEditMode()) {
        }
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.p352a.AbstractC6160c
    /* renamed from: b */
    public boolean mo22339b(boolean z) {
        int i;
        if (this.f22660J != z) {
            this.f22660J = z;
            ImageView imageView = this.f22631h;
            if (z) {
                this.f22630g.setText(this.f22659I);
                i = 8;
            } else {
                this.f22630g.setText(this.f22653A);
                i = 0;
            }
            imageView.setVisibility(i);
            return true;
        }
        return true;
    }

    @Override // com.scwang.smart.refresh.classics.ClassicsAbstract, com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.p352a.AbstractC6158a
    /* renamed from: g */
    public int mo12534g(AbstractC6163f abstractC6163f, boolean z) {
        super.mo12534g(abstractC6163f, z);
        if (!this.f22660J) {
            this.f22630g.setText(z ? this.f22657G : this.f22658H);
            return this.f22639p;
        }
        return 0;
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.p355d.AbstractC6178i
    /* renamed from: n */
    public void mo12539n(AbstractC6163f abstractC6163f, EnumC6165b enumC6165b, EnumC6165b enumC6165b2) {
        ViewPropertyAnimator animate;
        float f;
        ImageView imageView = this.f22631h;
        if (!this.f22660J) {
            switch (C6131a.f22661a[enumC6165b2.ordinal()]) {
                case 1:
                    imageView.setVisibility(0);
                case 2:
                    this.f22630g.setText(this.f22653A);
                    animate = imageView.animate();
                    f = 180.0f;
                    break;
                case 3:
                case 4:
                    imageView.setVisibility(8);
                    this.f22630g.setText(this.f22655C);
                    return;
                case 5:
                    this.f22630g.setText(this.f22654B);
                    animate = imageView.animate();
                    f = 0.0f;
                    break;
                case 6:
                    this.f22630g.setText(this.f22656D);
                    imageView.setVisibility(8);
                    return;
                default:
                    return;
            }
            animate.rotation(f);
        }
    }

    @Override // com.scwang.smart.refresh.classics.ClassicsAbstract, com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.p352a.AbstractC6158a
    @Deprecated
    public void setPrimaryColors(int... iArr) {
        if (this.f22966b == C6166c.f22908c) {
            super.setPrimaryColors(iArr);
        }
    }
}
