package razerdp.basepopup;

import android.app.Activity;
import android.util.Log;
import android.view.View;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: razerdp.basepopup.g */
/* loaded from: classes.dex */
public final class C21655g {

    /* renamed from: a */
    private static final String f67270a = "PopupCompatManager";

    /* renamed from: b */
    private static final int f67271b = 5894;

    /* renamed from: c */
    private static final AbstractC21658c f67272c = new C21657b();

    /* renamed from: razerdp.basepopup.g$c */
    /* loaded from: classes.dex */
    interface AbstractC21658c {
        /* renamed from: a */
        void mo644a(AbstractC21654f fVar);

        /* renamed from: a */
        void mo643a(AbstractC21654f fVar, View view, int i, int i2, int i3);

        /* renamed from: b */
        void mo642b(AbstractC21654f fVar, View view, int i, int i2, int i3);
    }

    C21655g() {
    }

    /* renamed from: a */
    public static void m652a(AbstractC21654f fVar, View view, int i, int i2, int i3) {
        AbstractC21658c cVar = f67272c;
        if (cVar != null) {
            cVar.mo643a(fVar, view, i, i2, i3);
        }
    }

    /* renamed from: b */
    public static void m650b(AbstractC21654f fVar, View view, int i, int i2, int i3) {
        AbstractC21658c cVar = f67272c;
        if (cVar != null) {
            cVar.mo642b(fVar, view, i, i2, i3);
        }
    }

    /* renamed from: a */
    public static void m653a(AbstractC21654f fVar) {
        AbstractC21658c cVar = f67272c;
        if (cVar != null) {
            cVar.mo644a(fVar);
        }
    }

    /* renamed from: razerdp.basepopup.g$a */
    /* loaded from: classes.dex */
    static abstract class AbstractC21656a implements AbstractC21658c {
        /* renamed from: a */
        abstract void mo646a(Activity activity, AbstractC21654f fVar, View view, int i, int i2, int i3);

        @Override // razerdp.basepopup.C21655g.AbstractC21658c
        /* renamed from: a */
        public void mo644a(AbstractC21654f fVar) {
        }

        /* renamed from: b */
        abstract void mo645b(Activity activity, AbstractC21654f fVar, View view, int i, int i2, int i3);

        AbstractC21656a() {
        }

        @Override // razerdp.basepopup.C21655g.AbstractC21658c
        /* renamed from: a */
        public void mo643a(AbstractC21654f fVar, View view, int i, int i2, int i3) {
            if (!m648b(fVar)) {
                Activity a = fVar.m666a(view.getContext());
                if (a == null) {
                    Log.e(C21655g.f67270a, "please make sure that context is instance of activity");
                    return;
                }
                m649a(fVar, a);
                mo646a(a, fVar, view, i, i2, i3);
                m647b(fVar, a);
            }
        }

        @Override // razerdp.basepopup.C21655g.AbstractC21658c
        /* renamed from: b */
        public void mo642b(AbstractC21654f fVar, View view, int i, int i2, int i3) {
            if (!m648b(fVar)) {
                Activity a = fVar.m666a(view.getContext());
                if (a == null) {
                    Log.e(C21655g.f67270a, "please make sure that context is instance of activity");
                    return;
                }
                m649a(fVar, a);
                mo645b(a, fVar, view, i, i2, i3);
                m647b(fVar, a);
            }
        }

        /* renamed from: a */
        protected void m649a(AbstractC21654f fVar, Activity activity) {
            if (C21655g.m651b(activity)) {
                fVar.m658d();
            }
        }

        /* renamed from: b */
        protected void m647b(AbstractC21654f fVar, Activity activity) {
            if (fVar.m660c()) {
                fVar.getContentView().setSystemUiVisibility(C21655g.f67271b);
                fVar.m657e();
            }
        }

        /* renamed from: b */
        boolean m648b(AbstractC21654f fVar) {
            return fVar != null && fVar.mo632a();
        }
    }

    /* renamed from: razerdp.basepopup.g$b */
    /* loaded from: classes.dex */
    static class C21657b extends AbstractC21656a {

        /* renamed from: a */
        int[] f67273a = new int[2];

        C21657b() {
        }

        @Override // razerdp.basepopup.C21655g.AbstractC21656a
        /* renamed from: a */
        void mo646a(Activity activity, AbstractC21654f fVar, View view, int i, int i2, int i3) {
            if (view != null) {
                view.getLocationInWindow(this.f67273a);
                int[] iArr = this.f67273a;
                i = iArr[0];
                i2 = iArr[1] + view.getHeight();
            }
            fVar.mo629b(view, 0, i, i2);
        }

        @Override // razerdp.basepopup.C21655g.AbstractC21656a
        /* renamed from: b */
        void mo645b(Activity activity, AbstractC21654f fVar, View view, int i, int i2, int i3) {
            fVar.mo629b(view, i, i2, i3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static boolean m651b(Activity activity) {
        if (activity == null) {
            return false;
        }
        try {
            View decorView = activity.getWindow().getDecorView();
            int i = activity.getWindow().getAttributes().flags;
            int windowSystemUiVisibility = decorView.getWindowSystemUiVisibility();
            if ((i & 1024) != 0) {
                return ((windowSystemUiVisibility & 2) == 0 && (windowSystemUiVisibility & 512) == 0) ? false : true;
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }
}
