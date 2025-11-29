package com.transitionseverywhere.utils;

import android.annotation.TargetApi;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOverlay;

/* renamed from: com.transitionseverywhere.utils.k */
/* loaded from: classes2.dex */
public class ViewGroupOverlayUtils {

    /* renamed from: a */
    private static final C6903a f34772a;

    /* compiled from: ViewGroupOverlayUtils.java */
    /* renamed from: com.transitionseverywhere.utils.k$a */
    /* loaded from: classes2.dex */
    static class C6903a {
        C6903a() {
        }

        /* renamed from: a */
        public void mo4426a(ViewGroup viewGroup, View view, int i, int i2) {
            ViewOverlayPreJellybean a = ViewOverlayPreJellybean.m4486a(viewGroup);
            if (a != null) {
                a.addView(view, i, i2);
            }
        }

        /* renamed from: a */
        public void mo4427a(ViewGroup viewGroup, View view) {
            ViewOverlayPreJellybean a = ViewOverlayPreJellybean.m4486a(viewGroup);
            if (a != null) {
                a.removeView(view);
            }
        }

        /* renamed from: b */
        public void mo4422b(ViewGroup viewGroup, View view, int i, int i2) {
            ViewOverlayPreJellybean a = ViewOverlayPreJellybean.m4486a(viewGroup);
            if (a != null) {
                a.m4487a(view, i, i2);
            }
        }

        /* renamed from: a */
        public void mo4428a(ViewGroup viewGroup) {
            ViewOverlayPreJellybean.m4486a(viewGroup);
        }

        /* renamed from: b */
        public int[] mo4423b(ViewGroup viewGroup, View view) {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            return iArr;
        }

        /* renamed from: a */
        public void mo4424a(boolean z, View view, int i, BitmapDrawable bitmapDrawable, BitmapDrawable bitmapDrawable2) {
            if (view.getParent() != null && (view.getParent() instanceof ViewGroup)) {
                ViewOverlayPreJellybean a = ViewOverlayPreJellybean.m4486a((ViewGroup) view.getParent());
                if (i == 1) {
                    a.m4488a(bitmapDrawable2);
                }
                a.m4488a(bitmapDrawable);
            }
        }

        /* renamed from: b */
        public void mo4421b(boolean z, View view, int i, BitmapDrawable bitmapDrawable, BitmapDrawable bitmapDrawable2) {
            if (view.getParent() != null && (view.getParent() instanceof ViewGroup)) {
                ViewOverlayPreJellybean a = ViewOverlayPreJellybean.m4486a((ViewGroup) view.getParent());
                a.m4485b(bitmapDrawable);
                if (i == 1) {
                    a.m4485b(bitmapDrawable2);
                }
            }
        }
    }

    /* compiled from: ViewGroupOverlayUtils.java */
    @TargetApi(18)
    /* renamed from: com.transitionseverywhere.utils.k$b */
    /* loaded from: classes2.dex */
    static class C6904b extends C6903a {
        @Override // com.transitionseverywhere.utils.ViewGroupOverlayUtils.C6903a
        /* renamed from: a */
        public void mo4428a(ViewGroup viewGroup) {
        }

        C6904b() {
        }

        @Override // com.transitionseverywhere.utils.ViewGroupOverlayUtils.C6903a
        /* renamed from: a */
        public void mo4426a(ViewGroup viewGroup, View view, int i, int i2) {
            mo4422b(viewGroup, view, i, i2);
            viewGroup.getOverlay().add(view);
        }

        @Override // com.transitionseverywhere.utils.ViewGroupOverlayUtils.C6903a
        /* renamed from: a */
        public void mo4427a(ViewGroup viewGroup, View view) {
            viewGroup.getOverlay().remove(view);
        }

        @Override // com.transitionseverywhere.utils.ViewGroupOverlayUtils.C6903a
        /* renamed from: b */
        public void mo4422b(ViewGroup viewGroup, View view, int i, int i2) {
            if (i != 0 || i2 != 0) {
                int[] iArr = new int[2];
                viewGroup.getLocationOnScreen(iArr);
                view.offsetLeftAndRight((i - iArr[0]) - view.getLeft());
                view.offsetTopAndBottom((i2 - iArr[1]) - view.getTop());
            }
        }

        @Override // com.transitionseverywhere.utils.ViewGroupOverlayUtils.C6903a
        /* renamed from: a */
        public void mo4424a(boolean z, View view, int i, BitmapDrawable bitmapDrawable, BitmapDrawable bitmapDrawable2) {
            ViewOverlay a = m4425a(z, view);
            if (i == 1) {
                a.add(bitmapDrawable2);
            }
            a.add(bitmapDrawable);
        }

        @Override // com.transitionseverywhere.utils.ViewGroupOverlayUtils.C6903a
        /* renamed from: b */
        public int[] mo4423b(ViewGroup viewGroup, View view) {
            viewGroup.getLocationOnScreen(r0);
            int[] iArr = {iArr[0] + view.getLeft(), iArr[1] + view.getTop()};
            return iArr;
        }

        @Override // com.transitionseverywhere.utils.ViewGroupOverlayUtils.C6903a
        /* renamed from: b */
        public void mo4421b(boolean z, View view, int i, BitmapDrawable bitmapDrawable, BitmapDrawable bitmapDrawable2) {
            ViewOverlay a = m4425a(z, view);
            a.remove(bitmapDrawable);
            if (i == 1) {
                a.remove(bitmapDrawable2);
            }
        }

        /* renamed from: a */
        private static ViewOverlay m4425a(boolean z, View view) {
            return z ? ((ViewGroup) view.getParent()).getOverlay() : view.getOverlay();
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 18) {
            f34772a = new C6904b();
        } else {
            f34772a = new C6903a();
        }
    }

    /* renamed from: a */
    public static void m4433a(ViewGroup viewGroup, View view, int i, int i2) {
        if (view != null) {
            f34772a.mo4426a(viewGroup, view, i, i2);
        }
    }

    /* renamed from: a */
    public static void m4435a(ViewGroup viewGroup) {
        f34772a.mo4428a(viewGroup);
    }

    /* renamed from: a */
    public static void m4434a(ViewGroup viewGroup, View view) {
        if (view != null) {
            f34772a.mo4427a(viewGroup, view);
        }
    }

    /* renamed from: b */
    public static void m4430b(ViewGroup viewGroup, View view, int i, int i2) {
        if (view != null) {
            f34772a.mo4422b(viewGroup, view, i, i2);
        }
    }

    /* renamed from: b */
    public static int[] m4431b(ViewGroup viewGroup, View view) {
        if (view != null) {
            return f34772a.mo4423b(viewGroup, view);
        }
        return new int[2];
    }

    /* renamed from: a */
    public static void m4432a(boolean z, View view, int i, BitmapDrawable bitmapDrawable, BitmapDrawable bitmapDrawable2) {
        if (view != null) {
            f34772a.mo4424a(z, view, i, bitmapDrawable, bitmapDrawable2);
        }
    }

    /* renamed from: b */
    public static void m4429b(boolean z, View view, int i, BitmapDrawable bitmapDrawable, BitmapDrawable bitmapDrawable2) {
        if (view != null) {
            f34772a.mo4421b(z, view, i, bitmapDrawable, bitmapDrawable2);
        }
    }
}
