package com.transitionseverywhere.utils;

import android.animation.LayoutTransition;
import android.annotation.TargetApi;
import android.os.Build;
import android.view.ViewGroup;
import com.transitionseverywhere.C5761R;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: ViewGroupUtils.java */
@TargetApi(14)
/* renamed from: com.transitionseverywhere.utils.l */
/* loaded from: classes2.dex */
public class C5833l {

    /* renamed from: a */
    private static final C5834a f31140a;

    /* compiled from: ViewGroupUtils.java */
    @TargetApi(16)
    /* renamed from: com.transitionseverywhere.utils.l$a */
    /* loaded from: classes2.dex */
    static class C5834a {

        /* renamed from: a */
        private static Field f31141a;

        /* renamed from: b */
        private static LayoutTransition f31142b;

        /* renamed from: c */
        private static final Method f31143c = ReflectionUtils.m4520b(LayoutTransition.class, "cancel", new Class[0]);

        C5834a() {
        }

        /* renamed from: a */
        public void mo4501a(final ViewGroup viewGroup, boolean z) {
            if (f31142b == null) {
                f31142b = new LayoutTransition() { // from class: com.transitionseverywhere.utils.l.a.1
                    @Override // android.animation.LayoutTransition
                    public boolean isChangingLayout() {
                        return true;
                    }
                };
                f31142b.setAnimator(2, null);
                f31142b.setAnimator(0, null);
                f31142b.setAnimator(1, null);
                f31142b.setAnimator(3, null);
                f31142b.setAnimator(4, null);
            }
            if (z) {
                m4502a(viewGroup);
                LayoutTransition layoutTransition = viewGroup.getLayoutTransition();
                if (!(layoutTransition == null || layoutTransition == f31142b)) {
                    viewGroup.setTag(C5761R.C5762id.group_layouttransition_backup, viewGroup.getLayoutTransition());
                }
                viewGroup.setLayoutTransition(f31142b);
                return;
            }
            viewGroup.setLayoutTransition(null);
            if (f31141a == null) {
                f31141a = ReflectionUtils.m4531a(ViewGroup.class, "mLayoutSuppressed");
            }
            if (!Boolean.FALSE.equals((Boolean) ReflectionUtils.m4529a(viewGroup, Boolean.FALSE, f31141a))) {
                ReflectionUtils.m4522a((Object) viewGroup, f31141a, (Object) false);
                viewGroup.requestLayout();
            }
            final LayoutTransition layoutTransition2 = (LayoutTransition) viewGroup.getTag(C5761R.C5762id.group_layouttransition_backup);
            if (layoutTransition2 != null) {
                viewGroup.setTag(C5761R.C5762id.group_layouttransition_backup, null);
                viewGroup.post(new Runnable() { // from class: com.transitionseverywhere.utils.l.a.2
                    @Override // java.lang.Runnable
                    public void run() {
                        viewGroup.setLayoutTransition(layoutTransition2);
                    }
                });
            }
        }

        /* renamed from: a */
        public boolean m4502a(ViewGroup viewGroup) {
            LayoutTransition layoutTransition;
            if (viewGroup == null || (layoutTransition = viewGroup.getLayoutTransition()) == null || !layoutTransition.isRunning() || f31143c == null) {
                return false;
            }
            ReflectionUtils.m4528a(viewGroup.getLayoutTransition(), (Object) null, f31143c);
            return true;
        }
    }

    /* compiled from: ViewGroupUtils.java */
    @TargetApi(18)
    /* renamed from: com.transitionseverywhere.utils.l$b */
    /* loaded from: classes2.dex */
    static class C5837b extends C5834a {

        /* renamed from: a */
        private static final Method f31148a = ReflectionUtils.m4530a(ViewGroup.class, "suppressLayout", Boolean.TYPE);

        C5837b() {
        }

        @Override // com.transitionseverywhere.utils.C5833l.C5834a
        /* renamed from: a */
        public void mo4501a(ViewGroup viewGroup, boolean z) {
            ReflectionUtils.m4527a(viewGroup, (Object) null, f31148a, Boolean.valueOf(z));
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 18) {
            f31140a = new C5837b();
        } else {
            f31140a = new C5834a();
        }
    }

    /* renamed from: a */
    public static void m4503a(ViewGroup viewGroup, boolean z) {
        if (viewGroup != null) {
            f31140a.mo4501a(viewGroup, z);
        }
    }

    /* renamed from: a */
    public static boolean m4504a(ViewGroup viewGroup) {
        return f31140a.m4502a(viewGroup);
    }
}
