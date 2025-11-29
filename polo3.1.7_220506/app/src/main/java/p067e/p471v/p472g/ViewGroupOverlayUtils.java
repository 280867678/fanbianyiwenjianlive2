package p067e.p471v.p472g;

import android.annotation.TargetApi;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import com.transitionseverywhere.utils.ViewOverlayPreJellybean;

/* renamed from: e.v.g.h */
/* loaded from: classes2.dex */
public class ViewGroupOverlayUtils {

    /* renamed from: a */
    public static final C6089a f20451a;

    static {
        if (Build.VERSION.SDK_INT >= 18) {
            f20451a = new C6090b();
        } else {
            f20451a = new C6089a();
        }
    }

    /* renamed from: a */
    public static void m877a(ViewGroup viewGroup, View view, int i, int i2) {
        if (view != null) {
            f20451a.mo874a(viewGroup, view, i, i2);
        }
    }

    /* compiled from: ViewGroupOverlayUtils.java */
    /* renamed from: e.v.g.h$a */
    /* loaded from: classes2.dex */
    public static class C6089a {
        /* renamed from: a */
        public void mo874a(ViewGroup viewGroup, View view, int i, int i2) {
            ViewOverlayPreJellybean a = ViewOverlayPreJellybean.m11099a(viewGroup);
            if (a != null) {
                a.addView(view, i, i2);
            }
        }

        /* renamed from: a */
        public void mo875a(ViewGroup viewGroup, View view) {
            ViewOverlayPreJellybean a = ViewOverlayPreJellybean.m11099a(viewGroup);
            if (a != null) {
                a.removeView(view);
            }
        }

        /* renamed from: a */
        public void mo876a(ViewGroup viewGroup) {
            ViewOverlayPreJellybean.m11099a(viewGroup);
        }
    }

    /* compiled from: ViewGroupOverlayUtils.java */
    @TargetApi(18)
    /* renamed from: e.v.g.h$b */
    /* loaded from: classes2.dex */
    public static class C6090b extends C6089a {
        @Override // p067e.p471v.p472g.ViewGroupOverlayUtils.C6089a
        /* renamed from: a */
        public void mo876a(ViewGroup viewGroup) {
        }

        @Override // p067e.p471v.p472g.ViewGroupOverlayUtils.C6089a
        /* renamed from: a */
        public void mo874a(ViewGroup viewGroup, View view, int i, int i2) {
            m873b(viewGroup, view, i, i2);
            viewGroup.getOverlay().add(view);
        }

        /* renamed from: b */
        public void m873b(ViewGroup viewGroup, View view, int i, int i2) {
            if (i != 0 || i2 != 0) {
                int[] iArr = new int[2];
                viewGroup.getLocationOnScreen(iArr);
                view.offsetLeftAndRight((i - iArr[0]) - view.getLeft());
                view.offsetTopAndBottom((i2 - iArr[1]) - view.getTop());
            }
        }

        @Override // p067e.p471v.p472g.ViewGroupOverlayUtils.C6089a
        /* renamed from: a */
        public void mo875a(ViewGroup viewGroup, View view) {
            viewGroup.getOverlay().remove(view);
        }
    }

    /* renamed from: a */
    public static void m879a(ViewGroup viewGroup) {
        f20451a.mo876a(viewGroup);
    }

    /* renamed from: a */
    public static void m878a(ViewGroup viewGroup, View view) {
        if (view != null) {
            f20451a.mo875a(viewGroup, view);
        }
    }
}
