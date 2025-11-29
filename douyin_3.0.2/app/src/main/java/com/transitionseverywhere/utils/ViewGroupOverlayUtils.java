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
    private static final C5831a f31139a;

    /* compiled from: ViewGroupOverlayUtils.java */
    /* renamed from: com.transitionseverywhere.utils.k$a */
    /* loaded from: classes2.dex */
    static class C5831a {
        C5831a() {
        }

        /* renamed from: a */
        public void mo4510a(ViewGroup viewGroup, View view, int i, int i2) {
            ViewOverlayPreJellybean a = ViewOverlayPreJellybean.m4570a(viewGroup);
            if (a != null) {
                a.addView(view, i, i2);
            }
        }

        /* renamed from: a */
        public void mo4511a(ViewGroup viewGroup, View view) {
            ViewOverlayPreJellybean a = ViewOverlayPreJellybean.m4570a(viewGroup);
            if (a != null) {
                a.removeView(view);
            }
        }

        /* renamed from: b */
        public void mo4506b(ViewGroup viewGroup, View view, int i, int i2) {
            ViewOverlayPreJellybean a = ViewOverlayPreJellybean.m4570a(viewGroup);
            if (a != null) {
                a.m4571a(view, i, i2);
            }
        }

        /* renamed from: a */
        public void mo4512a(ViewGroup viewGroup) {
            ViewOverlayPreJellybean.m4570a(viewGroup);
        }

        /* renamed from: b */
        public int[] mo4507b(ViewGroup viewGroup, View view) {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            return iArr;
        }

        /* renamed from: a */
        public void mo4508a(boolean z, View view, int i, BitmapDrawable bitmapDrawable, BitmapDrawable bitmapDrawable2) {
            if (view.getParent() != null && (view.getParent() instanceof ViewGroup)) {
                ViewOverlayPreJellybean a = ViewOverlayPreJellybean.m4570a((ViewGroup) view.getParent());
                if (i == 1) {
                    a.m4572a(bitmapDrawable2);
                }
                a.m4572a(bitmapDrawable);
            }
        }

        /* renamed from: b */
        public void mo4505b(boolean z, View view, int i, BitmapDrawable bitmapDrawable, BitmapDrawable bitmapDrawable2) {
            if (view.getParent() != null && (view.getParent() instanceof ViewGroup)) {
                ViewOverlayPreJellybean a = ViewOverlayPreJellybean.m4570a((ViewGroup) view.getParent());
                a.m4569b(bitmapDrawable);
                if (i == 1) {
                    a.m4569b(bitmapDrawable2);
                }
            }
        }
    }

    /* compiled from: ViewGroupOverlayUtils.java */
    @TargetApi(18)
    /* renamed from: com.transitionseverywhere.utils.k$b */
    /* loaded from: classes2.dex */
    static class C5832b extends C5831a {
        @Override // com.transitionseverywhere.utils.ViewGroupOverlayUtils.C5831a
        /* renamed from: a */
        public void mo4512a(ViewGroup viewGroup) {
        }

        C5832b() {
        }

        @Override // com.transitionseverywhere.utils.ViewGroupOverlayUtils.C5831a
        /* renamed from: a */
        public void mo4510a(ViewGroup viewGroup, View view, int i, int i2) {
            mo4506b(viewGroup, view, i, i2);
            viewGroup.getOverlay().add(view);
        }

        @Override // com.transitionseverywhere.utils.ViewGroupOverlayUtils.C5831a
        /* renamed from: a */
        public void mo4511a(ViewGroup viewGroup, View view) {
            viewGroup.getOverlay().remove(view);
        }

        @Override // com.transitionseverywhere.utils.ViewGroupOverlayUtils.C5831a
        /* renamed from: b */
        public void mo4506b(ViewGroup viewGroup, View view, int i, int i2) {
            if (i != 0 || i2 != 0) {
                int[] iArr = new int[2];
                viewGroup.getLocationOnScreen(iArr);
                view.offsetLeftAndRight((i - iArr[0]) - view.getLeft());
                view.offsetTopAndBottom((i2 - iArr[1]) - view.getTop());
            }
        }

        @Override // com.transitionseverywhere.utils.ViewGroupOverlayUtils.C5831a
        /* renamed from: a */
        public void mo4508a(boolean z, View view, int i, BitmapDrawable bitmapDrawable, BitmapDrawable bitmapDrawable2) {
            ViewOverlay a = m4509a(z, view);
            if (i == 1) {
                a.add(bitmapDrawable2);
            }
            a.add(bitmapDrawable);
        }

        @Override // com.transitionseverywhere.utils.ViewGroupOverlayUtils.C5831a
        /* renamed from: b */
        public int[] mo4507b(ViewGroup viewGroup, View view) {
            viewGroup.getLocationOnScreen(r0);
            int[] iArr = {iArr[0] + view.getLeft(), iArr[1] + view.getTop()};
            return iArr;
        }

        @Override // com.transitionseverywhere.utils.ViewGroupOverlayUtils.C5831a
        /* renamed from: b */
        public void mo4505b(boolean z, View view, int i, BitmapDrawable bitmapDrawable, BitmapDrawable bitmapDrawable2) {
            ViewOverlay a = m4509a(z, view);
            a.remove(bitmapDrawable);
            if (i == 1) {
                a.remove(bitmapDrawable2);
            }
        }

        /* renamed from: a */
        private static ViewOverlay m4509a(boolean z, View view) {
            return z ? ((ViewGroup) view.getParent()).getOverlay() : view.getOverlay();
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 18) {
            f31139a = new C5832b();
        } else {
            f31139a = new C5831a();
        }
    }

    /* renamed from: a */
    public static void m4517a(ViewGroup viewGroup, View view, int i, int i2) {
        if (view != null) {
            f31139a.mo4510a(viewGroup, view, i, i2);
        }
    }

    /* renamed from: a */
    public static void m4519a(ViewGroup viewGroup) {
        f31139a.mo4512a(viewGroup);
    }

    /* renamed from: a */
    public static void m4518a(ViewGroup viewGroup, View view) {
        if (view != null) {
            f31139a.mo4511a(viewGroup, view);
        }
    }

    /* renamed from: b */
    public static void m4514b(ViewGroup viewGroup, View view, int i, int i2) {
        if (view != null) {
            f31139a.mo4506b(viewGroup, view, i, i2);
        }
    }

    /* renamed from: b */
    public static int[] m4515b(ViewGroup viewGroup, View view) {
        if (view != null) {
            return f31139a.mo4507b(viewGroup, view);
        }
        return new int[2];
    }

    /* renamed from: a */
    public static void m4516a(boolean z, View view, int i, BitmapDrawable bitmapDrawable, BitmapDrawable bitmapDrawable2) {
        if (view != null) {
            f31139a.mo4508a(z, view, i, bitmapDrawable, bitmapDrawable2);
        }
    }

    /* renamed from: b */
    public static void m4513b(boolean z, View view, int i, BitmapDrawable bitmapDrawable, BitmapDrawable bitmapDrawable2) {
        if (view != null) {
            f31139a.mo4505b(z, view, i, bitmapDrawable, bitmapDrawable2);
        }
    }
}
