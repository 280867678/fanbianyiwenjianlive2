package com.transitionseverywhere.utils;

import android.animation.LayoutTransition;
import android.annotation.TargetApi;
import android.os.Build;
import android.view.ViewGroup;
import com.transitionseverywhere.C15837R;
import com.umeng.socialize.net.dplus.C16398a;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

@TargetApi(14)
/* renamed from: com.transitionseverywhere.utils.l */
/* loaded from: classes5.dex */
public class C15919l {

    /* renamed from: a */
    private static final C15920a f49444a;

    @TargetApi(16)
    /* renamed from: com.transitionseverywhere.utils.l$a */
    /* loaded from: classes5.dex */
    static class C15920a {

        /* renamed from: a */
        private static Field f49445a;

        /* renamed from: b */
        private static LayoutTransition f49446b;

        /* renamed from: c */
        private static final Method f49447c = C15915j.m24838b(LayoutTransition.class, C16398a.f51289W, new Class[0]);

        C15920a() {
        }

        /* renamed from: a */
        public void mo24819a(final ViewGroup viewGroup, boolean z) {
            if (f49446b == null) {
                f49446b = new LayoutTransition() { // from class: com.transitionseverywhere.utils.l.a.1
                    @Override // android.animation.LayoutTransition
                    public boolean isChangingLayout() {
                        return true;
                    }
                };
                f49446b.setAnimator(2, null);
                f49446b.setAnimator(0, null);
                f49446b.setAnimator(1, null);
                f49446b.setAnimator(3, null);
                f49446b.setAnimator(4, null);
            }
            if (z) {
                m24820a(viewGroup);
                LayoutTransition layoutTransition = viewGroup.getLayoutTransition();
                if (!(layoutTransition == null || layoutTransition == f49446b)) {
                    viewGroup.setTag(C15837R.C15838id.group_layouttransition_backup, viewGroup.getLayoutTransition());
                }
                viewGroup.setLayoutTransition(f49446b);
                return;
            }
            viewGroup.setLayoutTransition(null);
            if (f49445a == null) {
                f49445a = C15915j.m24849a(ViewGroup.class, "mLayoutSuppressed");
            }
            if (!Boolean.FALSE.equals((Boolean) C15915j.m24847a(viewGroup, Boolean.FALSE, f49445a))) {
                C15915j.m24840a((Object) viewGroup, f49445a, (Object) false);
                viewGroup.requestLayout();
            }
            final LayoutTransition layoutTransition2 = (LayoutTransition) viewGroup.getTag(C15837R.C15838id.group_layouttransition_backup);
            if (layoutTransition2 != null) {
                viewGroup.setTag(C15837R.C15838id.group_layouttransition_backup, null);
                viewGroup.post(new Runnable() { // from class: com.transitionseverywhere.utils.l.a.2
                    @Override // java.lang.Runnable
                    public void run() {
                        viewGroup.setLayoutTransition(layoutTransition2);
                    }
                });
            }
        }

        /* renamed from: a */
        public boolean m24820a(ViewGroup viewGroup) {
            LayoutTransition layoutTransition;
            if (viewGroup == null || (layoutTransition = viewGroup.getLayoutTransition()) == null || !layoutTransition.isRunning() || f49447c == null) {
                return false;
            }
            C15915j.m24846a(viewGroup.getLayoutTransition(), (Object) null, f49447c);
            return true;
        }
    }

    @TargetApi(18)
    /* renamed from: com.transitionseverywhere.utils.l$b */
    /* loaded from: classes5.dex */
    static class C15923b extends C15920a {

        /* renamed from: a */
        private static final Method f49452a = C15915j.m24848a(ViewGroup.class, "suppressLayout", Boolean.TYPE);

        C15923b() {
        }

        @Override // com.transitionseverywhere.utils.C15919l.C15920a
        /* renamed from: a */
        public void mo24819a(ViewGroup viewGroup, boolean z) {
            C15915j.m24845a(viewGroup, (Object) null, f49452a, Boolean.valueOf(z));
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 18) {
            f49444a = new C15923b();
        } else {
            f49444a = new C15920a();
        }
    }

    /* renamed from: a */
    public static void m24821a(ViewGroup viewGroup, boolean z) {
        if (viewGroup != null) {
            f49444a.mo24819a(viewGroup, z);
        }
    }

    /* renamed from: a */
    public static boolean m24822a(ViewGroup viewGroup) {
        return f49444a.m24820a(viewGroup);
    }
}
