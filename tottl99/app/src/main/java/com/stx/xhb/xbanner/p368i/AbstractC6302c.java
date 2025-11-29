package com.stx.xhb.xbanner.p368i;

import android.view.View;
import androidx.viewpager.widget.ViewPager;

/* renamed from: com.stx.xhb.xbanner.i.c */
/* loaded from: classes.dex */
public abstract class AbstractC6302c implements ViewPager.AbstractC0812k {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.stx.xhb.xbanner.i.c$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C6303a {

        /* renamed from: a */
        static final /* synthetic */ int[] f23336a;

        static {
            int[] iArr = new int[EnumC6311k.values().length];
            f23336a = iArr;
            try {
                iArr[EnumC6311k.Default.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f23336a[EnumC6311k.Alpha.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f23336a[EnumC6311k.Rotate.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f23336a[EnumC6311k.Cube.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f23336a[EnumC6311k.Flip.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f23336a[EnumC6311k.Accordion.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f23336a[EnumC6311k.ZoomFade.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f23336a[EnumC6311k.ZoomCenter.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f23336a[EnumC6311k.ZoomStack.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f23336a[EnumC6311k.Stack.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f23336a[EnumC6311k.Depth.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f23336a[EnumC6311k.Zoom.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f23336a[EnumC6311k.Scale.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    /* renamed from: b */
    public static AbstractC6302c m27216b(EnumC6311k enumC6311k) {
        switch (C6303a.f23336a[enumC6311k.ordinal()]) {
            case 1:
                return new C6305e();
            case 2:
                return new C6301b();
            case 3:
                return new C6308h();
            case 4:
                return new C6304d();
            case 5:
                return new C6307g();
            case 6:
                return new C6300a();
            case 7:
                return new C6313m();
            case 8:
                return new C6312l();
            case 9:
                return new C6315o();
            case 10:
                return new C6310j();
            case 11:
                return new C6306f();
            case 12:
                return new C6314n();
            case 13:
                return new C6309i();
            default:
                return new C6305e();
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.AbstractC0812k
    /* renamed from: a */
    public void mo4917a(View view, float f) {
        if (f >= -1.0f) {
            if (f <= 0.0f) {
                mo23237d(view, f);
                return;
            } else if (f <= 1.0f) {
                mo23238e(view, f);
                return;
            }
        }
        mo23236c(view, f);
    }

    /* renamed from: c */
    public abstract void mo23236c(View view, float f);

    /* renamed from: d */
    public abstract void mo23237d(View view, float f);

    /* renamed from: e */
    public abstract void mo23238e(View view, float f);
}
