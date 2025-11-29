package com.transitionseverywhere.utils;

import android.annotation.TargetApi;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOverlay;

/* compiled from: ViewGroupOverlayUtils.java */
/* loaded from: classes2.dex */
public class k {

    /* renamed from: a  reason: collision with root package name */
    private static final a f9702a;

    /* compiled from: ViewGroupOverlayUtils.java */
    @TargetApi(18)
    /* loaded from: classes2.dex */
    static class b extends a {
        b() {
        }

        @Override // com.transitionseverywhere.utils.k.a
        public void a(ViewGroup viewGroup) {
        }

        @Override // com.transitionseverywhere.utils.k.a
        public void a(ViewGroup viewGroup, View view, int i, int i2) {
            b(viewGroup, view, i, i2);
            viewGroup.getOverlay().add(view);
        }

        @Override // com.transitionseverywhere.utils.k.a
        public void b(ViewGroup viewGroup, View view) {
            viewGroup.getOverlay().remove(view);
        }

        @Override // com.transitionseverywhere.utils.k.a
        public void b(ViewGroup viewGroup, View view, int i, int i2) {
            if (i != 0 || i2 != 0) {
                int[] iArr = new int[2];
                viewGroup.getLocationOnScreen(iArr);
                view.offsetLeftAndRight((i - iArr[0]) - view.getLeft());
                view.offsetTopAndBottom((i2 - iArr[1]) - view.getTop());
            }
        }

        @Override // com.transitionseverywhere.utils.k.a
        public void a(boolean z, View view, int i, BitmapDrawable bitmapDrawable, BitmapDrawable bitmapDrawable2) {
            ViewOverlay a2 = a(z, view);
            if (i == 1) {
                a2.add(bitmapDrawable2);
            }
            a2.add(bitmapDrawable);
        }

        @Override // com.transitionseverywhere.utils.k.a
        public void b(boolean z, View view, int i, BitmapDrawable bitmapDrawable, BitmapDrawable bitmapDrawable2) {
            ViewOverlay a2 = a(z, view);
            a2.remove(bitmapDrawable);
            if (i == 1) {
                a2.remove(bitmapDrawable2);
            }
        }

        @Override // com.transitionseverywhere.utils.k.a
        public int[] a(ViewGroup viewGroup, View view) {
            viewGroup.getLocationOnScreen(r0);
            int[] iArr = {iArr[0] + view.getLeft(), iArr[1] + view.getTop()};
            return iArr;
        }

        private static ViewOverlay a(boolean z, View view) {
            return z ? ((ViewGroup) view.getParent()).getOverlay() : view.getOverlay();
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 18) {
            f9702a = new b();
        } else {
            f9702a = new a();
        }
    }

    public static void a(ViewGroup viewGroup, View view, int i, int i2) {
        if (view != null) {
            f9702a.a(viewGroup, view, i, i2);
        }
    }

    public static void b(ViewGroup viewGroup, View view) {
        if (view != null) {
            f9702a.b(viewGroup, view);
        }
    }

    /* compiled from: ViewGroupOverlayUtils.java */
    /* loaded from: classes2.dex */
    static class a {
        a() {
        }

        public void a(ViewGroup viewGroup, View view, int i, int i2) {
            ViewOverlayPreJellybean a2 = ViewOverlayPreJellybean.a(viewGroup);
            if (a2 != null) {
                a2.addView(view, i, i2);
            }
        }

        public void b(ViewGroup viewGroup, View view) {
            ViewOverlayPreJellybean a2 = ViewOverlayPreJellybean.a(viewGroup);
            if (a2 != null) {
                a2.removeView(view);
            }
        }

        public void a(ViewGroup viewGroup) {
            ViewOverlayPreJellybean.a(viewGroup);
        }

        public void b(ViewGroup viewGroup, View view, int i, int i2) {
            ViewOverlayPreJellybean a2 = ViewOverlayPreJellybean.a(viewGroup);
            if (a2 != null) {
                a2.a(view, i, i2);
            }
        }

        public int[] a(ViewGroup viewGroup, View view) {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            return iArr;
        }

        public void a(boolean z, View view, int i, BitmapDrawable bitmapDrawable, BitmapDrawable bitmapDrawable2) {
            if (view.getParent() != null && (view.getParent() instanceof ViewGroup)) {
                ViewOverlayPreJellybean a2 = ViewOverlayPreJellybean.a((ViewGroup) view.getParent());
                if (i == 1) {
                    a2.a(bitmapDrawable2);
                }
                a2.a(bitmapDrawable);
            }
        }

        public void b(boolean z, View view, int i, BitmapDrawable bitmapDrawable, BitmapDrawable bitmapDrawable2) {
            if (view.getParent() != null && (view.getParent() instanceof ViewGroup)) {
                ViewOverlayPreJellybean a2 = ViewOverlayPreJellybean.a((ViewGroup) view.getParent());
                a2.b(bitmapDrawable);
                if (i == 1) {
                    a2.b(bitmapDrawable2);
                }
            }
        }
    }

    public static void a(ViewGroup viewGroup) {
        f9702a.a(viewGroup);
    }

    public static void b(ViewGroup viewGroup, View view, int i, int i2) {
        if (view != null) {
            f9702a.b(viewGroup, view, i, i2);
        }
    }

    public static int[] a(ViewGroup viewGroup, View view) {
        return view != null ? f9702a.a(viewGroup, view) : new int[2];
    }

    public static void b(boolean z, View view, int i, BitmapDrawable bitmapDrawable, BitmapDrawable bitmapDrawable2) {
        if (view != null) {
            f9702a.b(z, view, i, bitmapDrawable, bitmapDrawable2);
        }
    }

    public static void a(boolean z, View view, int i, BitmapDrawable bitmapDrawable, BitmapDrawable bitmapDrawable2) {
        if (view != null) {
            f9702a.a(z, view, i, bitmapDrawable, bitmapDrawable2);
        }
    }
}
