package com.stx.xhb.xbanner.p367i;

import android.view.View;
import androidx.viewpager.widget.ViewPager;

/* renamed from: com.stx.xhb.xbanner.i.c */
/* loaded from: classes.dex */
public abstract class AbstractC6329c implements ViewPager.AbstractC0829k {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.stx.xhb.xbanner.i.c$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C6330a {

        /* renamed from: a */
        static final /* synthetic */ int[] f25493a;

        static {
            int[] iArr = new int[EnumC6338k.values().length];
            f25493a = iArr;
            try {
                iArr[EnumC6338k.Default.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25493a[EnumC6338k.Alpha.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f25493a[EnumC6338k.Rotate.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f25493a[EnumC6338k.Cube.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f25493a[EnumC6338k.Flip.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f25493a[EnumC6338k.Accordion.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f25493a[EnumC6338k.ZoomFade.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f25493a[EnumC6338k.ZoomCenter.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f25493a[EnumC6338k.ZoomStack.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f25493a[EnumC6338k.Stack.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f25493a[EnumC6338k.Depth.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f25493a[EnumC6338k.Zoom.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f25493a[EnumC6338k.Scale.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    /* renamed from: b */
    public static AbstractC6329c m4834b(EnumC6338k enumC6338k) {
        switch (C6330a.f25493a[enumC6338k.ordinal()]) {
            case 1:
                return new C6332e();
            case 2:
                return new C6328b();
            case 3:
                return new C6335h();
            case 4:
                return new C6331d();
            case 5:
                return new C6334g();
            case 6:
                return new C6327a();
            case 7:
                return new C6340m();
            case 8:
                return new C6339l();
            case 9:
                return new C6342o();
            case 10:
                return new C6337j();
            case 11:
                return new C6333f();
            case 12:
                return new C6341n();
            case 13:
                return new C6336i();
            default:
                return new C6332e();
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.AbstractC0829k
    /* renamed from: a */
    public void mo4835a(View view, float f) {
        if (f >= -1.0f) {
            if (f <= 0.0f) {
                mo4832d(view, f);
                return;
            } else if (f <= 1.0f) {
                mo4831e(view, f);
                return;
            }
        }
        mo4833c(view, f);
    }

    /* renamed from: c */
    public abstract void mo4833c(View view, float f);

    /* renamed from: d */
    public abstract void mo4832d(View view, float f);

    /* renamed from: e */
    public abstract void mo4831e(View view, float f);
}
