package e.v.g;

import android.annotation.TargetApi;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.ViewGroup;
import com.transitionseverywhere.utils.ViewOverlayPreJellybean;

/* compiled from: ViewOverlayUtils.java */
/* loaded from: classes2.dex */
public class j {

    /* renamed from: a  reason: collision with root package name */
    public static final a f14196a;

    /* compiled from: ViewOverlayUtils.java */
    /* loaded from: classes2.dex */
    public static class a {
        public void a(ViewGroup viewGroup, Drawable drawable) {
            ViewOverlayPreJellybean.a(viewGroup).a(drawable);
        }

        public void b(ViewGroup viewGroup, Drawable drawable) {
            ViewOverlayPreJellybean.a(viewGroup).b(drawable);
        }
    }

    /* compiled from: ViewOverlayUtils.java */
    @TargetApi(18)
    /* loaded from: classes2.dex */
    public static class b extends a {
        @Override // e.v.g.j.a
        public void a(ViewGroup viewGroup, Drawable drawable) {
            viewGroup.getOverlay().add(drawable);
        }

        @Override // e.v.g.j.a
        public void b(ViewGroup viewGroup, Drawable drawable) {
            viewGroup.getOverlay().remove(drawable);
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 18) {
            f14196a = new b();
        } else {
            f14196a = new a();
        }
    }

    public static void a(ViewGroup viewGroup, Drawable drawable) {
        f14196a.a(viewGroup, drawable);
    }

    public static void b(ViewGroup viewGroup, Drawable drawable) {
        f14196a.b(viewGroup, drawable);
    }
}
