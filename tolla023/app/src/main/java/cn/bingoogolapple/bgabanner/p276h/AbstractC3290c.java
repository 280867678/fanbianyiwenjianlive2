package cn.bingoogolapple.bgabanner.p276h;

import android.view.View;
import androidx.viewpager.widget.ViewPager;

/* renamed from: cn.bingoogolapple.bgabanner.h.c */
/* loaded from: classes.dex */
public abstract class AbstractC3290c implements ViewPager.AbstractC0836k {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: cn.bingoogolapple.bgabanner.h.c$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C3291a {

        /* renamed from: a */
        static final /* synthetic */ int[] f13429a;

        static {
            int[] iArr = new int[EnumC3299k.values().length];
            f13429a = iArr;
            try {
                iArr[EnumC3299k.Default.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13429a[EnumC3299k.Alpha.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13429a[EnumC3299k.Rotate.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13429a[EnumC3299k.Cube.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f13429a[EnumC3299k.Flip.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f13429a[EnumC3299k.Accordion.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f13429a[EnumC3299k.ZoomFade.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f13429a[EnumC3299k.Fade.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f13429a[EnumC3299k.ZoomCenter.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f13429a[EnumC3299k.ZoomStack.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f13429a[EnumC3299k.Stack.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f13429a[EnumC3299k.Depth.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f13429a[EnumC3299k.Zoom.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    /* renamed from: b */
    public static AbstractC3290c m15667b(EnumC3299k enumC3299k) {
        switch (C3291a.f13429a[enumC3299k.ordinal()]) {
            case 1:
                return new C3293e();
            case 2:
                return new C3289b();
            case 3:
                return new C3297i();
            case 4:
                return new C3292d();
            case 5:
                return new C3296h();
            case 6:
                return new C3288a();
            case 7:
                return new C3301m();
            case 8:
                return new C3295g();
            case 9:
                return new C3300l();
            case 10:
                return new C3303o();
            case 11:
                return new C3298j();
            case 12:
                return new C3294f();
            case 13:
                return new C3302n();
            default:
                return new C3293e();
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.AbstractC0836k
    /* renamed from: a */
    public void mo4964a(View view, float f) {
        if (f >= -1.0f) {
            if (f <= 0.0f) {
                mo15665d(view, f);
                return;
            } else if (f <= 1.0f) {
                mo15664e(view, f);
                return;
            }
        }
        mo15666c(view, f);
    }

    /* renamed from: c */
    public abstract void mo15666c(View view, float f);

    /* renamed from: d */
    public abstract void mo15665d(View view, float f);

    /* renamed from: e */
    public abstract void mo15664e(View view, float f);
}
