package com.stx.xhb.xbanner.p372i;

import android.view.View;
import androidx.viewpager.widget.ViewPager;

/* renamed from: com.stx.xhb.xbanner.i.c */
/* loaded from: classes.dex */
public abstract class AbstractC6671c implements ViewPager.AbstractC0836k {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.stx.xhb.xbanner.i.c$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C6672a {

        /* renamed from: a */
        static final /* synthetic */ int[] f26251a;

        static {
            int[] iArr = new int[EnumC6680k.values().length];
            f26251a = iArr;
            try {
                iArr[EnumC6680k.Default.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f26251a[EnumC6680k.Alpha.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f26251a[EnumC6680k.Rotate.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f26251a[EnumC6680k.Cube.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f26251a[EnumC6680k.Flip.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f26251a[EnumC6680k.Accordion.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f26251a[EnumC6680k.ZoomFade.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f26251a[EnumC6680k.ZoomCenter.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f26251a[EnumC6680k.ZoomStack.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f26251a[EnumC6680k.Stack.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f26251a[EnumC6680k.Depth.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f26251a[EnumC6680k.Zoom.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f26251a[EnumC6680k.Scale.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    /* renamed from: b */
    public static AbstractC6671c m4963b(EnumC6680k enumC6680k) {
        switch (C6672a.f26251a[enumC6680k.ordinal()]) {
            case 1:
                return new C6674e();
            case 2:
                return new C6670b();
            case 3:
                return new C6677h();
            case 4:
                return new C6673d();
            case 5:
                return new C6676g();
            case 6:
                return new C6669a();
            case 7:
                return new C6682m();
            case 8:
                return new C6681l();
            case 9:
                return new C6684o();
            case 10:
                return new C6679j();
            case 11:
                return new C6675f();
            case 12:
                return new C6683n();
            case 13:
                return new C6678i();
            default:
                return new C6674e();
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.AbstractC0836k
    /* renamed from: a */
    public void mo4964a(View view, float f) {
        if (f >= -1.0f) {
            if (f <= 0.0f) {
                mo4961d(view, f);
                return;
            } else if (f <= 1.0f) {
                mo4960e(view, f);
                return;
            }
        }
        mo4962c(view, f);
    }

    /* renamed from: c */
    public abstract void mo4962c(View view, float f);

    /* renamed from: d */
    public abstract void mo4961d(View view, float f);

    /* renamed from: e */
    public abstract void mo4960e(View view, float f);
}
