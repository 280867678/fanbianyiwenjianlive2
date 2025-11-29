package p067e.p471v.p472g;

import android.annotation.TargetApi;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.ViewGroup;
import com.transitionseverywhere.utils.ViewOverlayPreJellybean;

/* renamed from: e.v.g.j */
/* loaded from: classes2.dex */
public class ViewOverlayUtils {

    /* renamed from: a */
    public static final C6095a f20459a;

    /* compiled from: ViewOverlayUtils.java */
    /* renamed from: e.v.g.j$a */
    /* loaded from: classes2.dex */
    public static class C6095a {
        /* renamed from: a */
        public void mo866a(ViewGroup viewGroup, Drawable drawable) {
            ViewOverlayPreJellybean.m11099a(viewGroup).m11101a(drawable);
        }

        /* renamed from: b */
        public void mo865b(ViewGroup viewGroup, Drawable drawable) {
            ViewOverlayPreJellybean.m11099a(viewGroup).m11098b(drawable);
        }
    }

    /* compiled from: ViewOverlayUtils.java */
    @TargetApi(18)
    /* renamed from: e.v.g.j$b */
    /* loaded from: classes2.dex */
    public static class C6096b extends C6095a {
        @Override // p067e.p471v.p472g.ViewOverlayUtils.C6095a
        /* renamed from: a */
        public void mo866a(ViewGroup viewGroup, Drawable drawable) {
            viewGroup.getOverlay().add(drawable);
        }

        @Override // p067e.p471v.p472g.ViewOverlayUtils.C6095a
        /* renamed from: b */
        public void mo865b(ViewGroup viewGroup, Drawable drawable) {
            viewGroup.getOverlay().remove(drawable);
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 18) {
            f20459a = new C6096b();
        } else {
            f20459a = new C6095a();
        }
    }

    /* renamed from: a */
    public static void m868a(ViewGroup viewGroup, Drawable drawable) {
        f20459a.mo866a(viewGroup, drawable);
    }

    /* renamed from: b */
    public static void m867b(ViewGroup viewGroup, Drawable drawable) {
        f20459a.mo865b(viewGroup, drawable);
    }
}
