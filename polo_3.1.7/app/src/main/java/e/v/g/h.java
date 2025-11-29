package e.v.g;

import android.annotation.TargetApi;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import com.transitionseverywhere.utils.ViewOverlayPreJellybean;

/* compiled from: ViewGroupOverlayUtils.java */
/* loaded from: classes2.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    public static final a f14188a;

    static {
        if (Build.VERSION.SDK_INT >= 18) {
            f14188a = new b();
        } else {
            f14188a = new a();
        }
    }

    public static void a(ViewGroup viewGroup, View view, int i2, int i3) {
        if (view != null) {
            f14188a.a(viewGroup, view, i2, i3);
        }
    }

    /* compiled from: ViewGroupOverlayUtils.java */
    /* loaded from: classes2.dex */
    public static class a {
        public void a(ViewGroup viewGroup, View view, int i2, int i3) {
            ViewOverlayPreJellybean a2 = ViewOverlayPreJellybean.a(viewGroup);
            if (a2 != null) {
                a2.addView(view, i2, i3);
            }
        }

        public void a(ViewGroup viewGroup, View view) {
            ViewOverlayPreJellybean a2 = ViewOverlayPreJellybean.a(viewGroup);
            if (a2 != null) {
                a2.removeView(view);
            }
        }

        public void a(ViewGroup viewGroup) {
            ViewOverlayPreJellybean.a(viewGroup);
        }
    }

    /* compiled from: ViewGroupOverlayUtils.java */
    @TargetApi(18)
    /* loaded from: classes2.dex */
    public static class b extends a {
        @Override // e.v.g.h.a
        public void a(ViewGroup viewGroup) {
        }

        @Override // e.v.g.h.a
        public void a(ViewGroup viewGroup, View view, int i2, int i3) {
            b(viewGroup, view, i2, i3);
            viewGroup.getOverlay().add(view);
        }

        public void b(ViewGroup viewGroup, View view, int i2, int i3) {
            if (i2 != 0 || i3 != 0) {
                int[] iArr = new int[2];
                viewGroup.getLocationOnScreen(iArr);
                view.offsetLeftAndRight((i2 - iArr[0]) - view.getLeft());
                view.offsetTopAndBottom((i3 - iArr[1]) - view.getTop());
            }
        }

        @Override // e.v.g.h.a
        public void a(ViewGroup viewGroup, View view) {
            viewGroup.getOverlay().remove(view);
        }
    }

    public static void a(ViewGroup viewGroup) {
        f14188a.a(viewGroup);
    }

    public static void a(ViewGroup viewGroup, View view) {
        if (view != null) {
            f14188a.a(viewGroup, view);
        }
    }
}
