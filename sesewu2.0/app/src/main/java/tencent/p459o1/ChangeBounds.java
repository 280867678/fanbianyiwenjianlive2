package tencent.p459o1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p148e1.C1685a;
import tencent.p458o0.ViewCompat;

/* renamed from: tencent.o1.b */
/* loaded from: classes.dex */
public class ChangeBounds extends AbstractC3628h {

    /* renamed from: x */
    public int[] f15328x = new int[2];

    /* renamed from: y */
    public static final String[] f15326y = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};

    /* renamed from: z */
    public static final Property<Drawable, PointF> f15327z = new C3613a(PointF.class, "boundsOrigin");

    /* renamed from: A */
    public static final Property<C3621i, PointF> f15320A = new C3614b(PointF.class, "topLeft");

    /* renamed from: B */
    public static final Property<C3621i, PointF> f15321B = new C3615c(PointF.class, "bottomRight");

    /* renamed from: C */
    public static final Property<View, PointF> f15322C = new C3616d(PointF.class, "bottomRight");

    /* renamed from: D */
    public static final Property<View, PointF> f15323D = new C3617e(PointF.class, "topLeft");

    /* renamed from: O */
    public static final Property<View, PointF> f15324O = new C3618f(PointF.class, "position");

    /* renamed from: P */
    public static RectEvaluator f15325P = new RectEvaluator();

    /* compiled from: ChangeBounds.java */
    /* renamed from: tencent.o1.b$a */
    /* loaded from: classes.dex */
    public static class C3613a extends Property<Drawable, PointF> {

        /* renamed from: a */
        public Rect f15329a = new Rect();

        public C3613a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public PointF get(Drawable drawable) {
            drawable.copyBounds(this.f15329a);
            Rect rect = this.f15329a;
            return new PointF(rect.left, rect.top);
        }

        @Override // android.util.Property
        public void set(Drawable drawable, PointF pointF) {
            Drawable drawable2 = drawable;
            PointF pointF2 = pointF;
            drawable2.copyBounds(this.f15329a);
            this.f15329a.offsetTo(Math.round(pointF2.x), Math.round(pointF2.y));
            drawable2.setBounds(this.f15329a);
        }
    }

    /* compiled from: ChangeBounds.java */
    /* renamed from: tencent.o1.b$b */
    /* loaded from: classes.dex */
    public static class C3614b extends Property<C3621i, PointF> {
        public C3614b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ PointF get(C3621i iVar) {
            return null;
        }

        @Override // android.util.Property
        public void set(C3621i iVar, PointF pointF) {
            C3621i iVar2 = iVar;
            PointF pointF2 = pointF;
            Objects.requireNonNull(iVar2);
            iVar2.f15333a = Math.round(pointF2.x);
            int round = Math.round(pointF2.y);
            iVar2.f15334b = round;
            int i = iVar2.f15338f + 1;
            iVar2.f15338f = i;
            if (i == iVar2.f15339g) {
                C3640s.m6446b(iVar2.f15337e, iVar2.f15333a, round, iVar2.f15335c, iVar2.f15336d);
                iVar2.f15338f = 0;
                iVar2.f15339g = 0;
            }
        }
    }

    /* compiled from: ChangeBounds.java */
    /* renamed from: tencent.o1.b$c */
    /* loaded from: classes.dex */
    public static class C3615c extends Property<C3621i, PointF> {
        public C3615c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ PointF get(C3621i iVar) {
            return null;
        }

        @Override // android.util.Property
        public void set(C3621i iVar, PointF pointF) {
            C3621i iVar2 = iVar;
            PointF pointF2 = pointF;
            Objects.requireNonNull(iVar2);
            iVar2.f15335c = Math.round(pointF2.x);
            int round = Math.round(pointF2.y);
            iVar2.f15336d = round;
            int i = iVar2.f15339g + 1;
            iVar2.f15339g = i;
            if (iVar2.f15338f == i) {
                C3640s.m6446b(iVar2.f15337e, iVar2.f15333a, iVar2.f15334b, iVar2.f15335c, round);
                iVar2.f15338f = 0;
                iVar2.f15339g = 0;
            }
        }
    }

    /* compiled from: ChangeBounds.java */
    /* renamed from: tencent.o1.b$d */
    /* loaded from: classes.dex */
    public static class C3616d extends Property<View, PointF> {
        public C3616d(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        public void set(View view, PointF pointF) {
            View view2 = view;
            PointF pointF2 = pointF;
            C3640s.m6446b(view2, view2.getLeft(), view2.getTop(), Math.round(pointF2.x), Math.round(pointF2.y));
        }
    }

    /* compiled from: ChangeBounds.java */
    /* renamed from: tencent.o1.b$e */
    /* loaded from: classes.dex */
    public static class C3617e extends Property<View, PointF> {
        public C3617e(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        public void set(View view, PointF pointF) {
            View view2 = view;
            PointF pointF2 = pointF;
            C3640s.m6446b(view2, Math.round(pointF2.x), Math.round(pointF2.y), view2.getRight(), view2.getBottom());
        }
    }

    /* compiled from: ChangeBounds.java */
    /* renamed from: tencent.o1.b$f */
    /* loaded from: classes.dex */
    public static class C3618f extends Property<View, PointF> {
        public C3618f(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        public void set(View view, PointF pointF) {
            View view2 = view;
            PointF pointF2 = pointF;
            int round = Math.round(pointF2.x);
            int round2 = Math.round(pointF2.y);
            C3640s.m6446b(view2, round, round2, view2.getWidth() + round, view2.getHeight() + round2);
        }
    }

    /* compiled from: ChangeBounds.java */
    /* renamed from: tencent.o1.b$g */
    /* loaded from: classes.dex */
    public class C3619g extends AnimatorListenerAdapter {

        /* renamed from: a */
        public final /* synthetic */ C3621i f15330a;
        private C3621i mViewBounds;

        public C3619g(ChangeBounds bVar, C3621i iVar) {
            this.f15330a = iVar;
            this.mViewBounds = iVar;
        }
    }

    /* compiled from: ChangeBounds.java */
    /* renamed from: tencent.o1.b$h */
    /* loaded from: classes.dex */
    public class C3620h extends TransitionListenerAdapter {

        /* renamed from: a */
        public boolean f15331a = false;

        /* renamed from: b */
        public final /* synthetic */ ViewGroup f15332b;

        public C3620h(ChangeBounds bVar, ViewGroup viewGroup) {
            this.f15332b = viewGroup;
        }

        @Override // tencent.p459o1.TransitionListenerAdapter, tencent.p459o1.AbstractC3628h.AbstractC3632d
        /* renamed from: b */
        public void mo6476b(AbstractC3628h hVar) {
            C3639r.m6448a(this.f15332b, false);
            this.f15331a = true;
        }

        @Override // tencent.p459o1.TransitionListenerAdapter, tencent.p459o1.AbstractC3628h.AbstractC3632d
        /* renamed from: c */
        public void mo6437c(AbstractC3628h hVar) {
            C3639r.m6448a(this.f15332b, false);
        }

        @Override // tencent.p459o1.TransitionListenerAdapter, tencent.p459o1.AbstractC3628h.AbstractC3632d
        /* renamed from: d */
        public void mo6436d(AbstractC3628h hVar) {
            C3639r.m6448a(this.f15332b, true);
        }

        @Override // tencent.p459o1.AbstractC3628h.AbstractC3632d
        /* renamed from: e */
        public void mo6435e(AbstractC3628h hVar) {
            if (!this.f15331a) {
                C3639r.m6448a(this.f15332b, false);
            }
            hVar.mo6454v(this);
        }
    }

    /* compiled from: ChangeBounds.java */
    /* renamed from: tencent.o1.b$i */
    /* loaded from: classes.dex */
    public static class C3621i {

        /* renamed from: a */
        public int f15333a;

        /* renamed from: b */
        public int f15334b;

        /* renamed from: c */
        public int f15335c;

        /* renamed from: d */
        public int f15336d;

        /* renamed from: e */
        public View f15337e;

        /* renamed from: f */
        public int f15338f;

        /* renamed from: g */
        public int f15339g;

        public C3621i(View view) {
            this.f15337e = view;
        }
    }

    /* renamed from: H */
    public final void m6495H(TransitionValues pVar) {
        View view = pVar.f15398b;
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        if (view.isLaidOut() || view.getWidth() != 0 || view.getHeight() != 0) {
            pVar.f15397a.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
            pVar.f15397a.put("android:changeBounds:parent", pVar.f15398b.getParent());
        }
    }

    @Override // tencent.p459o1.AbstractC3628h
    /* renamed from: d */
    public void mo6460d(TransitionValues pVar) {
        m6495H(pVar);
    }

    @Override // tencent.p459o1.AbstractC3628h
    /* renamed from: g */
    public void mo6458g(TransitionValues pVar) {
        m6495H(pVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // tencent.p459o1.AbstractC3628h
    /* renamed from: k */
    public Animator mo6486k(ViewGroup viewGroup, TransitionValues pVar, TransitionValues pVar2) {
        int i;
        ObjectAnimator objectAnimator;
        ChangeBounds bVar;
        if (pVar == null || pVar2 == null) {
            return null;
        }
        Map<String, Object> map = pVar.f15397a;
        Map<String, Object> map2 = pVar2.f15397a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        View view = pVar2.f15398b;
        Rect rect = (Rect) pVar.f15397a.get("android:changeBounds:bounds");
        Rect rect2 = (Rect) pVar2.f15397a.get("android:changeBounds:bounds");
        int i2 = rect.left;
        int i3 = rect2.left;
        int i4 = rect.top;
        int i5 = rect2.top;
        int i6 = rect.right;
        int i7 = rect2.right;
        int i8 = rect.bottom;
        int i9 = rect2.bottom;
        int i10 = i6 - i2;
        int i11 = i8 - i4;
        int i12 = i7 - i3;
        int i13 = i9 - i5;
        Rect rect3 = (Rect) pVar.f15397a.get("android:changeBounds:clip");
        Rect rect4 = (Rect) pVar2.f15397a.get("android:changeBounds:clip");
        if ((i10 == 0 || i11 == 0) && (i12 == 0 || i13 == 0)) {
            i = 0;
        } else {
            i = (i2 == i3 && i4 == i5) ? 0 : 1;
            if (!(i6 == i7 && i8 == i9)) {
                i++;
            }
        }
        if ((rect3 != null && !rect3.equals(rect4)) || (rect3 == null && rect4 != null)) {
            i++;
        }
        int i14 = i;
        if (i14 <= 0) {
            return null;
        }
        C3640s.m6446b(view, i2, i4, i6, i8);
        if (i14 != 2) {
            bVar = this;
            if (i2 == i3 && i4 == i5) {
                objectAnimator = C1685a.m8970f(view, f15322C, bVar.f15374t.mo6477a(i6, i8, i7, i9));
            } else {
                objectAnimator = C1685a.m8970f(view, f15323D, bVar.f15374t.mo6477a(i2, i4, i3, i5));
            }
        } else if (i10 == i12 && i11 == i13) {
            bVar = this;
            objectAnimator = C1685a.m8970f(view, f15324O, bVar.f15374t.mo6477a(i2, i4, i3, i5));
        } else {
            bVar = this;
            C3621i iVar = new C3621i(view);
            ObjectAnimator f = C1685a.m8970f(iVar, f15320A, bVar.f15374t.mo6477a(i2, i4, i3, i5));
            ObjectAnimator f2 = C1685a.m8970f(iVar, f15321B, bVar.f15374t.mo6477a(i6, i8, i7, i9));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(f, f2);
            animatorSet.addListener(new C3619g(bVar, iVar));
            objectAnimator = animatorSet;
        }
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup4 = (ViewGroup) view.getParent();
            C3639r.m6448a(viewGroup4, true);
            bVar.mo6462a(new C3620h(bVar, viewGroup4));
        }
        return objectAnimator;
    }

    @Override // tencent.p459o1.AbstractC3628h
    /* renamed from: p */
    public String[] mo6482p() {
        return f15326y;
    }
}
