package com.transitionseverywhere.utils;

import android.animation.LayoutTransition;
import android.annotation.TargetApi;
import android.os.Build;
import android.view.ViewGroup;
import com.transitionseverywhere.C6833R;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: ViewGroupUtils.java */
@TargetApi(14)
/* renamed from: com.transitionseverywhere.utils.l */
/* loaded from: classes2.dex */
public class C6905l {

    /* renamed from: a */
    private static final C6906a f34773a;

    /* compiled from: ViewGroupUtils.java */
    @TargetApi(16)
    /* renamed from: com.transitionseverywhere.utils.l$a */
    /* loaded from: classes2.dex */
    static class C6906a {

        /* renamed from: a */
        private static Field f34774a;

        /* renamed from: b */
        private static LayoutTransition f34775b;

        /* renamed from: c */
        private static final Method f34776c = ReflectionUtils.m4436b(LayoutTransition.class, "cancel", new Class[0]);

        C6906a() {
        }

        /* renamed from: a */
        public void mo4417a(final ViewGroup viewGroup, boolean z) {
            if (f34775b == null) {
                f34775b = new LayoutTransition() { // from class: com.transitionseverywhere.utils.l.a.1
                    @Override // android.animation.LayoutTransition
                    public boolean isChangingLayout() {
                        return true;
                    }
                };
                f34775b.setAnimator(2, null);
                f34775b.setAnimator(0, null);
                f34775b.setAnimator(1, null);
                f34775b.setAnimator(3, null);
                f34775b.setAnimator(4, null);
            }
            if (z) {
                m4418a(viewGroup);
                LayoutTransition layoutTransition = viewGroup.getLayoutTransition();
                if (!(layoutTransition == null || layoutTransition == f34775b)) {
                    viewGroup.setTag(C6833R.C6834id.group_layouttransition_backup, viewGroup.getLayoutTransition());
                }
                viewGroup.setLayoutTransition(f34775b);
                return;
            }
            viewGroup.setLayoutTransition(null);
            if (f34774a == null) {
                f34774a = ReflectionUtils.m4447a(ViewGroup.class, "mLayoutSuppressed");
            }
            if (!Boolean.FALSE.equals((Boolean) ReflectionUtils.m4445a(viewGroup, Boolean.FALSE, f34774a))) {
                ReflectionUtils.m4438a((Object) viewGroup, f34774a, (Object) false);
                viewGroup.requestLayout();
            }
            final LayoutTransition layoutTransition2 = (LayoutTransition) viewGroup.getTag(C6833R.C6834id.group_layouttransition_backup);
            if (layoutTransition2 != null) {
                viewGroup.setTag(C6833R.C6834id.group_layouttransition_backup, null);
                viewGroup.post(new Runnable() { // from class: com.transitionseverywhere.utils.l.a.2
                    @Override // java.lang.Runnable
                    public void run() {
                        viewGroup.setLayoutTransition(layoutTransition2);
                    }
                });
            }
        }

        /* renamed from: a */
        public boolean m4418a(ViewGroup viewGroup) {
            LayoutTransition layoutTransition;
            if (viewGroup == null || (layoutTransition = viewGroup.getLayoutTransition()) == null || !layoutTransition.isRunning() || f34776c == null) {
                return false;
            }
            ReflectionUtils.m4444a(viewGroup.getLayoutTransition(), (Object) null, f34776c);
            return true;
        }
    }

    /* compiled from: ViewGroupUtils.java */
    @TargetApi(18)
    /* renamed from: com.transitionseverywhere.utils.l$b */
    /* loaded from: classes2.dex */
    static class C6909b extends C6906a {

        /* renamed from: a */
        private static final Method f34781a = ReflectionUtils.m4446a(ViewGroup.class, "suppressLayout", Boolean.TYPE);

        C6909b() {
        }

        @Override // com.transitionseverywhere.utils.C6905l.C6906a
        /* renamed from: a */
        public void mo4417a(ViewGroup viewGroup, boolean z) {
            ReflectionUtils.m4443a(viewGroup, (Object) null, f34781a, Boolean.valueOf(z));
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 18) {
            f34773a = new C6909b();
        } else {
            f34773a = new C6906a();
        }
    }

    /* renamed from: a */
    public static void m4419a(ViewGroup viewGroup, boolean z) {
        if (viewGroup != null) {
            f34773a.mo4417a(viewGroup, z);
        }
    }

    /* renamed from: a */
    public static boolean m4420a(ViewGroup viewGroup) {
        return f34773a.m4418a(viewGroup);
    }
}
