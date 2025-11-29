package com.transitionseverywhere.utils;

import android.annotation.TargetApi;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOverlay;

/* renamed from: com.transitionseverywhere.utils.k */
/* loaded from: classes5.dex */
public class C15916k {

    /* renamed from: a */
    private static final C15917a f49443a;

    /* renamed from: com.transitionseverywhere.utils.k$a */
    /* loaded from: classes5.dex */
    static class C15917a {
        C15917a() {
        }

        /* renamed from: a */
        public void mo24828a(ViewGroup viewGroup, View view, int i, int i2) {
            ViewOverlayPreJellybean a = ViewOverlayPreJellybean.m24888a(viewGroup);
            if (a != null) {
                a.addView(view, i, i2);
            }
        }

        /* renamed from: a */
        public void mo24829a(ViewGroup viewGroup, View view) {
            ViewOverlayPreJellybean a = ViewOverlayPreJellybean.m24888a(viewGroup);
            if (a != null) {
                a.removeView(view);
            }
        }

        /* renamed from: b */
        public void mo24824b(ViewGroup viewGroup, View view, int i, int i2) {
            ViewOverlayPreJellybean a = ViewOverlayPreJellybean.m24888a(viewGroup);
            if (a != null) {
                a.m24889a(view, i, i2);
            }
        }

        /* renamed from: a */
        public void mo24830a(ViewGroup viewGroup) {
            ViewOverlayPreJellybean.m24888a(viewGroup);
        }

        /* renamed from: b */
        public int[] mo24825b(ViewGroup viewGroup, View view) {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            return iArr;
        }

        /* renamed from: a */
        public void mo24826a(boolean z, View view, int i, BitmapDrawable bitmapDrawable, BitmapDrawable bitmapDrawable2) {
            if (view.getParent() != null && (view.getParent() instanceof ViewGroup)) {
                ViewOverlayPreJellybean a = ViewOverlayPreJellybean.m24888a((ViewGroup) view.getParent());
                if (i == 1) {
                    a.m24890a(bitmapDrawable2);
                }
                a.m24890a(bitmapDrawable);
            }
        }

        /* renamed from: b */
        public void mo24823b(boolean z, View view, int i, BitmapDrawable bitmapDrawable, BitmapDrawable bitmapDrawable2) {
            if (view.getParent() != null && (view.getParent() instanceof ViewGroup)) {
                ViewOverlayPreJellybean a = ViewOverlayPreJellybean.m24888a((ViewGroup) view.getParent());
                a.m24887b(bitmapDrawable);
                if (i == 1) {
                    a.m24887b(bitmapDrawable2);
                }
            }
        }
    }

    @TargetApi(18)
    /* renamed from: com.transitionseverywhere.utils.k$b */
    /* loaded from: classes5.dex */
    static class C15918b extends C15917a {
        @Override // com.transitionseverywhere.utils.C15916k.C15917a
        /* renamed from: a */
        public void mo24830a(ViewGroup viewGroup) {
        }

        C15918b() {
        }

        @Override // com.transitionseverywhere.utils.C15916k.C15917a
        /* renamed from: a */
        public void mo24828a(ViewGroup viewGroup, View view, int i, int i2) {
            mo24824b(viewGroup, view, i, i2);
            viewGroup.getOverlay().add(view);
        }

        @Override // com.transitionseverywhere.utils.C15916k.C15917a
        /* renamed from: a */
        public void mo24829a(ViewGroup viewGroup, View view) {
            viewGroup.getOverlay().remove(view);
        }

        @Override // com.transitionseverywhere.utils.C15916k.C15917a
        /* renamed from: b */
        public void mo24824b(ViewGroup viewGroup, View view, int i, int i2) {
            if (i != 0 || i2 != 0) {
                int[] iArr = new int[2];
                viewGroup.getLocationOnScreen(iArr);
                view.offsetLeftAndRight((i - iArr[0]) - view.getLeft());
                view.offsetTopAndBottom((i2 - iArr[1]) - view.getTop());
            }
        }

        @Override // com.transitionseverywhere.utils.C15916k.C15917a
        /* renamed from: a */
        public void mo24826a(boolean z, View view, int i, BitmapDrawable bitmapDrawable, BitmapDrawable bitmapDrawable2) {
            ViewOverlay a = m24827a(z, view);
            if (i == 1) {
                a.add(bitmapDrawable2);
            }
            a.add(bitmapDrawable);
        }

        @Override // com.transitionseverywhere.utils.C15916k.C15917a
        /* renamed from: b */
        public int[] mo24825b(ViewGroup viewGroup, View view) {
            viewGroup.getLocationOnScreen(r0);
            int[] iArr = {iArr[0] + view.getLeft(), iArr[1] + view.getTop()};
            return iArr;
        }

        @Override // com.transitionseverywhere.utils.C15916k.C15917a
        /* renamed from: b */
        public void mo24823b(boolean z, View view, int i, BitmapDrawable bitmapDrawable, BitmapDrawable bitmapDrawable2) {
            ViewOverlay a = m24827a(z, view);
            a.remove(bitmapDrawable);
            if (i == 1) {
                a.remove(bitmapDrawable2);
            }
        }

        /* renamed from: a */
        private static ViewOverlay m24827a(boolean z, View view) {
            return z ? ((ViewGroup) view.getParent()).getOverlay() : view.getOverlay();
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 18) {
            f49443a = new C15918b();
        } else {
            f49443a = new C15917a();
        }
    }

    /* renamed from: a */
    public static void m24835a(ViewGroup viewGroup, View view, int i, int i2) {
        if (view != null) {
            f49443a.mo24828a(viewGroup, view, i, i2);
        }
    }

    /* renamed from: a */
    public static void m24837a(ViewGroup viewGroup) {
        f49443a.mo24830a(viewGroup);
    }

    /* renamed from: a */
    public static void m24836a(ViewGroup viewGroup, View view) {
        if (view != null) {
            f49443a.mo24829a(viewGroup, view);
        }
    }

    /* renamed from: b */
    public static void m24832b(ViewGroup viewGroup, View view, int i, int i2) {
        if (view != null) {
            f49443a.mo24824b(viewGroup, view, i, i2);
        }
    }

    /* renamed from: b */
    public static int[] m24833b(ViewGroup viewGroup, View view) {
        if (view != null) {
            return f49443a.mo24825b(viewGroup, view);
        }
        return new int[2];
    }

    /* renamed from: a */
    public static void m24834a(boolean z, View view, int i, BitmapDrawable bitmapDrawable, BitmapDrawable bitmapDrawable2) {
        if (view != null) {
            f49443a.mo24826a(z, view, i, bitmapDrawable, bitmapDrawable2);
        }
    }

    /* renamed from: b */
    public static void m24831b(boolean z, View view, int i, BitmapDrawable bitmapDrawable, BitmapDrawable bitmapDrawable2) {
        if (view != null) {
            f49443a.mo24823b(z, view, i, bitmapDrawable, bitmapDrawable2);
        }
    }
}
