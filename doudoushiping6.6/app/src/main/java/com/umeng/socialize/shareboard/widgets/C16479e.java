package com.umeng.socialize.shareboard.widgets;

import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;

/* renamed from: com.umeng.socialize.shareboard.widgets.e */
/* loaded from: classes5.dex */
class C16479e {

    /* renamed from: a */
    private static final long f51691a = 10;

    /* renamed from: b */
    private static final AbstractC16496n f51692b;

    /* renamed from: com.umeng.socialize.shareboard.widgets.e$l */
    /* loaded from: classes5.dex */
    interface AbstractC16494l {
        /* renamed from: a */
        C16497f mo22645a(View view, C16497f fVar);
    }

    /* renamed from: com.umeng.socialize.shareboard.widgets.e$m */
    /* loaded from: classes5.dex */
    interface AbstractC16495m {
        /* renamed from: a */
        Object mo22644a(View view, Object obj);
    }

    /* renamed from: com.umeng.socialize.shareboard.widgets.e$n */
    /* loaded from: classes5.dex */
    interface AbstractC16496n {
        /* renamed from: a */
        C16497f mo22640a(View view, C16497f fVar);

        /* renamed from: a */
        void mo22643a(View view);

        /* renamed from: a */
        void mo22641a(View view, AbstractC16494l lVar);

        /* renamed from: a */
        void mo22639a(View view, Runnable runnable);

        /* renamed from: a */
        boolean mo22642a(View view, int i);

        /* renamed from: b */
        C16497f mo22638b(View view, C16497f fVar);
    }

    C16479e() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m22654a(View view) {
        f51692b.mo22643a(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m22650a(View view, Runnable runnable) {
        f51692b.mo22639a(view, runnable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m22653a(View view, int i) {
        return f51692b.mo22642a(view, i);
    }

    /* renamed from: a */
    public static void m22652a(View view, AbstractC16494l lVar) {
        f51692b.mo22641a(view, lVar);
    }

    /* renamed from: a */
    public static C16497f m22651a(View view, C16497f fVar) {
        return f51692b.mo22640a(view, fVar);
    }

    /* renamed from: b */
    public static C16497f m22649b(View view, C16497f fVar) {
        return f51692b.mo22638b(view, fVar);
    }

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 24) {
            f51692b = new C16481a();
        } else if (i >= 23) {
            f51692b = new C16493k();
        } else if (i >= 21) {
            f51692b = new C16490j();
        } else if (i >= 19) {
            f51692b = new C16489i();
        } else if (i >= 18) {
            f51692b = new C16488h();
        } else if (i >= 17) {
            f51692b = new C16487g();
        } else if (i >= 16) {
            f51692b = new C16486f();
        } else if (i >= 15) {
            f51692b = new C16484d();
        } else if (i >= 14) {
            f51692b = new C16485e();
        } else if (i >= 11) {
            f51692b = new C16483c();
        } else {
            f51692b = new C16482b();
        }
    }

    /* renamed from: com.umeng.socialize.shareboard.widgets.e$b */
    /* loaded from: classes5.dex */
    static class C16482b implements AbstractC16496n {
        /* renamed from: a */
        long mo22648a() {
            return 10L;
        }

        @Override // com.umeng.socialize.shareboard.widgets.C16479e.AbstractC16496n
        /* renamed from: a */
        public C16497f mo22640a(View view, C16497f fVar) {
            return fVar;
        }

        @Override // com.umeng.socialize.shareboard.widgets.C16479e.AbstractC16496n
        /* renamed from: a */
        public void mo22641a(View view, AbstractC16494l lVar) {
        }

        @Override // com.umeng.socialize.shareboard.widgets.C16479e.AbstractC16496n
        /* renamed from: a */
        public boolean mo22642a(View view, int i) {
            return false;
        }

        @Override // com.umeng.socialize.shareboard.widgets.C16479e.AbstractC16496n
        /* renamed from: b */
        public C16497f mo22638b(View view, C16497f fVar) {
            return fVar;
        }

        C16482b() {
        }

        @Override // com.umeng.socialize.shareboard.widgets.C16479e.AbstractC16496n
        /* renamed from: a */
        public void mo22643a(View view) {
            view.invalidate();
        }

        @Override // com.umeng.socialize.shareboard.widgets.C16479e.AbstractC16496n
        /* renamed from: a */
        public void mo22639a(View view, Runnable runnable) {
            view.postDelayed(runnable, mo22648a());
        }
    }

    @TargetApi(11)
    /* renamed from: com.umeng.socialize.shareboard.widgets.e$c */
    /* loaded from: classes5.dex */
    static class C16483c extends C16482b {
        C16483c() {
        }

        @Override // com.umeng.socialize.shareboard.widgets.C16479e.C16482b
        /* renamed from: a */
        long mo22648a() {
            return ValueAnimator.getFrameDelay();
        }
    }

    @TargetApi(14)
    /* renamed from: com.umeng.socialize.shareboard.widgets.e$e */
    /* loaded from: classes5.dex */
    static class C16485e extends C16483c {
        C16485e() {
        }

        @Override // com.umeng.socialize.shareboard.widgets.C16479e.C16482b, com.umeng.socialize.shareboard.widgets.C16479e.AbstractC16496n
        /* renamed from: a */
        public boolean mo22642a(View view, int i) {
            return view.canScrollHorizontally(i);
        }
    }

    /* renamed from: com.umeng.socialize.shareboard.widgets.e$d */
    /* loaded from: classes5.dex */
    static class C16484d extends C16485e {
        C16484d() {
        }
    }

    @TargetApi(16)
    /* renamed from: com.umeng.socialize.shareboard.widgets.e$f */
    /* loaded from: classes5.dex */
    static class C16486f extends C16484d {
        C16486f() {
        }

        @Override // com.umeng.socialize.shareboard.widgets.C16479e.C16482b, com.umeng.socialize.shareboard.widgets.C16479e.AbstractC16496n
        /* renamed from: a */
        public void mo22643a(View view) {
            view.postInvalidateOnAnimation();
        }

        @Override // com.umeng.socialize.shareboard.widgets.C16479e.C16482b, com.umeng.socialize.shareboard.widgets.C16479e.AbstractC16496n
        /* renamed from: a */
        public void mo22639a(View view, Runnable runnable) {
            view.postOnAnimation(runnable);
        }
    }

    /* renamed from: com.umeng.socialize.shareboard.widgets.e$g */
    /* loaded from: classes5.dex */
    private static class C16487g extends C16486f {
        private C16487g() {
        }
    }

    /* renamed from: com.umeng.socialize.shareboard.widgets.e$h */
    /* loaded from: classes5.dex */
    private static class C16488h extends C16487g {
        private C16488h() {
            super();
        }
    }

    /* renamed from: com.umeng.socialize.shareboard.widgets.e$i */
    /* loaded from: classes5.dex */
    private static class C16489i extends C16488h {
        private C16489i() {
            super();
        }
    }

    @TargetApi(20)
    /* renamed from: com.umeng.socialize.shareboard.widgets.e$j */
    /* loaded from: classes5.dex */
    private static class C16490j extends C16489i {
        private C16490j() {
            super();
        }

        @Override // com.umeng.socialize.shareboard.widgets.C16479e.C16482b, com.umeng.socialize.shareboard.widgets.C16479e.AbstractC16496n
        /* renamed from: a */
        public void mo22641a(View view, final AbstractC16494l lVar) {
            if (lVar == null) {
                view.setOnApplyWindowInsetsListener(null);
                return;
            }
            final AbstractC16495m mVar = new AbstractC16495m() { // from class: com.umeng.socialize.shareboard.widgets.e.j.1
                @Override // com.umeng.socialize.shareboard.widgets.C16479e.AbstractC16495m
                /* renamed from: a */
                public Object mo22644a(View view2, Object obj) {
                    return C16497f.m22634a(lVar.mo22645a(view2, C16497f.m22633a(obj)));
                }
            };
            view.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.umeng.socialize.shareboard.widgets.e.j.2
                @Override // android.view.View.OnApplyWindowInsetsListener
                public WindowInsets onApplyWindowInsets(View view2, WindowInsets windowInsets) {
                    return (WindowInsets) mVar.mo22644a(view2, windowInsets);
                }
            });
        }

        @Override // com.umeng.socialize.shareboard.widgets.C16479e.C16482b, com.umeng.socialize.shareboard.widgets.C16479e.AbstractC16496n
        /* renamed from: a */
        public C16497f mo22640a(View view, C16497f fVar) {
            return C16497f.m22633a(m22647a(view, C16497f.m22634a(fVar)));
        }

        /* renamed from: a */
        private static Object m22647a(View view, Object obj) {
            WindowInsets windowInsets = (WindowInsets) obj;
            WindowInsets onApplyWindowInsets = view.onApplyWindowInsets(windowInsets);
            return onApplyWindowInsets != windowInsets ? new WindowInsets(onApplyWindowInsets) : obj;
        }

        @Override // com.umeng.socialize.shareboard.widgets.C16479e.C16482b, com.umeng.socialize.shareboard.widgets.C16479e.AbstractC16496n
        /* renamed from: b */
        public C16497f mo22638b(View view, C16497f fVar) {
            return C16497f.m22633a(m22646b(view, C16497f.m22634a(fVar)));
        }

        /* renamed from: b */
        private static Object m22646b(View view, Object obj) {
            WindowInsets windowInsets = (WindowInsets) obj;
            WindowInsets dispatchApplyWindowInsets = view.dispatchApplyWindowInsets(windowInsets);
            return dispatchApplyWindowInsets != windowInsets ? new WindowInsets(dispatchApplyWindowInsets) : obj;
        }
    }

    /* renamed from: com.umeng.socialize.shareboard.widgets.e$k */
    /* loaded from: classes5.dex */
    private static class C16493k extends C16490j {
        private C16493k() {
            super();
        }
    }

    /* renamed from: com.umeng.socialize.shareboard.widgets.e$a */
    /* loaded from: classes5.dex */
    private static class C16481a extends C16493k {
        private C16481a() {
            super();
        }
    }
}
