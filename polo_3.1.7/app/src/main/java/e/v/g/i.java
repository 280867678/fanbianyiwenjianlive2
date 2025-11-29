package e.v.g;

import android.animation.LayoutTransition;
import android.annotation.TargetApi;
import android.os.Build;
import android.view.ViewGroup;
import com.transitionseverywhere.R$id;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: ViewGroupUtils.java */
@TargetApi(14)
/* loaded from: classes2.dex */
public class i {

    /* renamed from: a  reason: collision with root package name */
    public static final a f14189a;

    /* compiled from: ViewGroupUtils.java */
    @TargetApi(18)
    /* loaded from: classes2.dex */
    public static class b extends a {

        /* renamed from: d  reason: collision with root package name */
        public static final Method f14195d = g.a(ViewGroup.class, "suppressLayout", Boolean.TYPE);

        @Override // e.v.g.i.a
        public void a(ViewGroup viewGroup, boolean z) {
            g.a(viewGroup, (Object) null, f14195d, Boolean.valueOf(z));
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 18) {
            f14189a = new b();
        } else {
            f14189a = new a();
        }
    }

    public static void a(ViewGroup viewGroup, boolean z) {
        if (viewGroup != null) {
            f14189a.a(viewGroup, z);
        }
    }

    public static boolean a(ViewGroup viewGroup) {
        return f14189a.a(viewGroup);
    }

    /* compiled from: ViewGroupUtils.java */
    @TargetApi(16)
    /* loaded from: classes2.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static Field f14190a;

        /* renamed from: b  reason: collision with root package name */
        public static LayoutTransition f14191b;

        /* renamed from: c  reason: collision with root package name */
        public static final Method f14192c = g.b(LayoutTransition.class, "cancel", new Class[0]);

        /* compiled from: ViewGroupUtils.java */
        /* renamed from: e.v.g.i$a$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public class C0169a extends LayoutTransition {
            public C0169a(a aVar) {
            }

            @Override // android.animation.LayoutTransition
            public boolean isChangingLayout() {
                return true;
            }
        }

        /* compiled from: ViewGroupUtils.java */
        /* loaded from: classes2.dex */
        public class b implements Runnable {

            /* renamed from: b  reason: collision with root package name */
            public final /* synthetic */ ViewGroup f14193b;

            /* renamed from: c  reason: collision with root package name */
            public final /* synthetic */ LayoutTransition f14194c;

            public b(a aVar, ViewGroup viewGroup, LayoutTransition layoutTransition) {
                this.f14193b = viewGroup;
                this.f14194c = layoutTransition;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f14193b.setLayoutTransition(this.f14194c);
            }
        }

        public void a(ViewGroup viewGroup, boolean z) {
            if (f14191b == null) {
                f14191b = new C0169a(this);
                f14191b.setAnimator(2, null);
                f14191b.setAnimator(0, null);
                f14191b.setAnimator(1, null);
                f14191b.setAnimator(3, null);
                f14191b.setAnimator(4, null);
            }
            if (z) {
                a(viewGroup);
                LayoutTransition layoutTransition = viewGroup.getLayoutTransition();
                if (!(layoutTransition == null || layoutTransition == f14191b)) {
                    viewGroup.setTag(R$id.group_layouttransition_backup, viewGroup.getLayoutTransition());
                }
                viewGroup.setLayoutTransition(f14191b);
                return;
            }
            viewGroup.setLayoutTransition(null);
            if (f14190a == null) {
                f14190a = g.a(ViewGroup.class, "mLayoutSuppressed");
            }
            if (!Boolean.FALSE.equals((Boolean) g.a(viewGroup, Boolean.FALSE, f14190a))) {
                g.a((Object) viewGroup, f14190a, (Object) false);
                viewGroup.requestLayout();
            }
            LayoutTransition layoutTransition2 = (LayoutTransition) viewGroup.getTag(R$id.group_layouttransition_backup);
            if (layoutTransition2 != null) {
                viewGroup.setTag(R$id.group_layouttransition_backup, null);
                viewGroup.post(new b(this, viewGroup, layoutTransition2));
            }
        }

        public boolean a(ViewGroup viewGroup) {
            LayoutTransition layoutTransition;
            if (viewGroup == null || (layoutTransition = viewGroup.getLayoutTransition()) == null || !layoutTransition.isRunning() || f14192c == null) {
                return false;
            }
            g.a(viewGroup.getLayoutTransition(), (Object) null, f14192c);
            return true;
        }
    }
}
