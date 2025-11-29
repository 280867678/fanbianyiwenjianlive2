package p067e.p471v.p472g;

import android.animation.LayoutTransition;
import android.annotation.TargetApi;
import android.os.Build;
import android.view.ViewGroup;
import com.transitionseverywhere.R$id;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

@TargetApi(14)
/* renamed from: e.v.g.i */
/* loaded from: classes2.dex */
public class ViewGroupUtils {

    /* renamed from: a */
    public static final C6091a f20452a;

    /* compiled from: ViewGroupUtils.java */
    @TargetApi(18)
    /* renamed from: e.v.g.i$b */
    /* loaded from: classes2.dex */
    public static class C6094b extends C6091a {

        /* renamed from: d */
        public static final Method f20458d = ReflectionUtils.m888a(ViewGroup.class, "suppressLayout", Boolean.TYPE);

        @Override // p067e.p471v.p472g.ViewGroupUtils.C6091a
        /* renamed from: a */
        public void mo869a(ViewGroup viewGroup, boolean z) {
            ReflectionUtils.m885a(viewGroup, (Object) null, f20458d, Boolean.valueOf(z));
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 18) {
            f20452a = new C6094b();
        } else {
            f20452a = new C6091a();
        }
    }

    /* renamed from: a */
    public static void m871a(ViewGroup viewGroup, boolean z) {
        if (viewGroup != null) {
            f20452a.mo869a(viewGroup, z);
        }
    }

    /* renamed from: a */
    public static boolean m872a(ViewGroup viewGroup) {
        return f20452a.m870a(viewGroup);
    }

    /* compiled from: ViewGroupUtils.java */
    @TargetApi(16)
    /* renamed from: e.v.g.i$a */
    /* loaded from: classes2.dex */
    public static class C6091a {

        /* renamed from: a */
        public static Field f20453a;

        /* renamed from: b */
        public static LayoutTransition f20454b;

        /* renamed from: c */
        public static final Method f20455c = ReflectionUtils.m880b(LayoutTransition.class, "cancel", new Class[0]);

        /* compiled from: ViewGroupUtils.java */
        /* renamed from: e.v.g.i$a$a */
        /* loaded from: classes2.dex */
        public class C6092a extends LayoutTransition {
            public C6092a(C6091a aVar) {
            }

            @Override // android.animation.LayoutTransition
            public boolean isChangingLayout() {
                return true;
            }
        }

        /* compiled from: ViewGroupUtils.java */
        /* renamed from: e.v.g.i$a$b */
        /* loaded from: classes2.dex */
        public class RunnableC6093b implements Runnable {

            /* renamed from: b */
            public final /* synthetic */ ViewGroup f20456b;

            /* renamed from: c */
            public final /* synthetic */ LayoutTransition f20457c;

            public RunnableC6093b(C6091a aVar, ViewGroup viewGroup, LayoutTransition layoutTransition) {
                this.f20456b = viewGroup;
                this.f20457c = layoutTransition;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f20456b.setLayoutTransition(this.f20457c);
            }
        }

        /* renamed from: a */
        public void mo869a(ViewGroup viewGroup, boolean z) {
            if (f20454b == null) {
                f20454b = new C6092a(this);
                f20454b.setAnimator(2, null);
                f20454b.setAnimator(0, null);
                f20454b.setAnimator(1, null);
                f20454b.setAnimator(3, null);
                f20454b.setAnimator(4, null);
            }
            if (z) {
                m870a(viewGroup);
                LayoutTransition layoutTransition = viewGroup.getLayoutTransition();
                if (!(layoutTransition == null || layoutTransition == f20454b)) {
                    viewGroup.setTag(R$id.group_layouttransition_backup, viewGroup.getLayoutTransition());
                }
                viewGroup.setLayoutTransition(f20454b);
                return;
            }
            viewGroup.setLayoutTransition(null);
            if (f20453a == null) {
                f20453a = ReflectionUtils.m889a(ViewGroup.class, "mLayoutSuppressed");
            }
            if (!Boolean.FALSE.equals((Boolean) ReflectionUtils.m887a(viewGroup, Boolean.FALSE, f20453a))) {
                ReflectionUtils.m882a((Object) viewGroup, f20453a, (Object) false);
                viewGroup.requestLayout();
            }
            LayoutTransition layoutTransition2 = (LayoutTransition) viewGroup.getTag(R$id.group_layouttransition_backup);
            if (layoutTransition2 != null) {
                viewGroup.setTag(R$id.group_layouttransition_backup, null);
                viewGroup.post(new RunnableC6093b(this, viewGroup, layoutTransition2));
            }
        }

        /* renamed from: a */
        public boolean m870a(ViewGroup viewGroup) {
            LayoutTransition layoutTransition;
            if (viewGroup == null || (layoutTransition = viewGroup.getLayoutTransition()) == null || !layoutTransition.isRunning() || f20455c == null) {
                return false;
            }
            ReflectionUtils.m886a(viewGroup.getLayoutTransition(), (Object) null, f20455c);
            return true;
        }
    }
}
