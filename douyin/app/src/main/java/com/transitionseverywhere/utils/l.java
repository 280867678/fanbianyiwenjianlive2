package com.transitionseverywhere.utils;

import android.animation.LayoutTransition;
import android.annotation.TargetApi;
import android.os.Build;
import android.view.ViewGroup;
import com.transitionseverywhere.R;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: ViewGroupUtils.java */
@TargetApi(14)
/* loaded from: classes2.dex */
public class l {

    /* renamed from: a  reason: collision with root package name */
    private static final a f9703a;

    /* compiled from: ViewGroupUtils.java */
    @TargetApi(18)
    /* loaded from: classes2.dex */
    static class b extends a {

        /* renamed from: d  reason: collision with root package name */
        private static final Method f9708d = j.a(ViewGroup.class, "suppressLayout", Boolean.TYPE);

        b() {
        }

        @Override // com.transitionseverywhere.utils.l.a
        public void a(ViewGroup viewGroup, boolean z) {
            j.a(viewGroup, (Object) null, f9708d, Boolean.valueOf(z));
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 18) {
            f9703a = new b();
        } else {
            f9703a = new a();
        }
    }

    public static void a(ViewGroup viewGroup, boolean z) {
        if (viewGroup != null) {
            f9703a.a(viewGroup, z);
        }
    }

    public static boolean a(ViewGroup viewGroup) {
        return f9703a.a(viewGroup);
    }

    /* compiled from: ViewGroupUtils.java */
    @TargetApi(16)
    /* loaded from: classes2.dex */
    static class a {

        /* renamed from: a  reason: collision with root package name */
        private static Field f9704a;

        /* renamed from: b  reason: collision with root package name */
        private static LayoutTransition f9705b;

        /* renamed from: c  reason: collision with root package name */
        private static final Method f9706c = j.b(LayoutTransition.class, "cancel", new Class[0]);

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: ViewGroupUtils.java */
        /* renamed from: com.transitionseverywhere.utils.l$a$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public class C0364a extends LayoutTransition {
            C0364a() {
            }

            @Override // android.animation.LayoutTransition
            public boolean isChangingLayout() {
                return true;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: ViewGroupUtils.java */
        /* loaded from: classes2.dex */
        public class b implements Runnable {
            final /* synthetic */ ViewGroup o0;
            final /* synthetic */ LayoutTransition p0;

            b(ViewGroup viewGroup, LayoutTransition layoutTransition) {
                this.o0 = viewGroup;
                this.p0 = layoutTransition;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.o0.setLayoutTransition(this.p0);
            }
        }

        a() {
        }

        public void a(ViewGroup viewGroup, boolean z) {
            if (f9705b == null) {
                f9705b = new C0364a();
                f9705b.setAnimator(2, null);
                f9705b.setAnimator(0, null);
                f9705b.setAnimator(1, null);
                f9705b.setAnimator(3, null);
                f9705b.setAnimator(4, null);
            }
            if (z) {
                a(viewGroup);
                LayoutTransition layoutTransition = viewGroup.getLayoutTransition();
                if (!(layoutTransition == null || layoutTransition == f9705b)) {
                    viewGroup.setTag(R.id.group_layouttransition_backup, viewGroup.getLayoutTransition());
                }
                viewGroup.setLayoutTransition(f9705b);
                return;
            }
            viewGroup.setLayoutTransition(null);
            if (f9704a == null) {
                f9704a = j.a(ViewGroup.class, "mLayoutSuppressed");
            }
            if (!Boolean.FALSE.equals((Boolean) j.a(viewGroup, Boolean.FALSE, f9704a))) {
                j.a((Object) viewGroup, f9704a, (Object) false);
                viewGroup.requestLayout();
            }
            LayoutTransition layoutTransition2 = (LayoutTransition) viewGroup.getTag(R.id.group_layouttransition_backup);
            if (layoutTransition2 != null) {
                viewGroup.setTag(R.id.group_layouttransition_backup, null);
                viewGroup.post(new b(viewGroup, layoutTransition2));
            }
        }

        public boolean a(ViewGroup viewGroup) {
            LayoutTransition layoutTransition;
            if (viewGroup == null || (layoutTransition = viewGroup.getLayoutTransition()) == null || !layoutTransition.isRunning() || f9706c == null) {
                return false;
            }
            j.a(viewGroup.getLayoutTransition(), (Object) null, f9706c);
            return true;
        }
    }
}
