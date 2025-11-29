package androidx.transition;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.fragment.app.p;
import androidx.transition.Transition;
import java.util.ArrayList;
import java.util.List;

/* compiled from: FragmentTransitionSupport.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class d extends p {

    /* compiled from: FragmentTransitionSupport.java */
    /* loaded from: classes.dex */
    class a extends Transition.f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Rect f1989a;

        a(Rect rect) {
            this.f1989a = rect;
        }

        @Override // androidx.transition.Transition.f
        public Rect a(@NonNull Transition transition) {
            return this.f1989a;
        }
    }

    /* compiled from: FragmentTransitionSupport.java */
    /* loaded from: classes.dex */
    class b implements Transition.g {
        final /* synthetic */ View o0;
        final /* synthetic */ ArrayList p0;

        b(View view, ArrayList arrayList) {
            this.o0 = view;
            this.p0 = arrayList;
        }

        @Override // androidx.transition.Transition.g
        public void a(@NonNull Transition transition) {
        }

        @Override // androidx.transition.Transition.g
        public void b(@NonNull Transition transition) {
        }

        @Override // androidx.transition.Transition.g
        public void c(@NonNull Transition transition) {
            transition.b(this);
            this.o0.setVisibility(8);
            int size = this.p0.size();
            for (int i = 0; i < size; i++) {
                ((View) this.p0.get(i)).setVisibility(0);
            }
        }

        @Override // androidx.transition.Transition.g
        public void d(@NonNull Transition transition) {
        }

        @Override // androidx.transition.Transition.g
        public void e(@NonNull Transition transition) {
        }
    }

    /* compiled from: FragmentTransitionSupport.java */
    /* loaded from: classes.dex */
    class c implements Transition.g {
        final /* synthetic */ Object o0;
        final /* synthetic */ ArrayList p0;
        final /* synthetic */ Object q0;
        final /* synthetic */ ArrayList r0;
        final /* synthetic */ Object s0;
        final /* synthetic */ ArrayList t0;

        c(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.o0 = obj;
            this.p0 = arrayList;
            this.q0 = obj2;
            this.r0 = arrayList2;
            this.s0 = obj3;
            this.t0 = arrayList3;
        }

        @Override // androidx.transition.Transition.g
        public void a(@NonNull Transition transition) {
            Object obj = this.o0;
            if (obj != null) {
                d.this.a(obj, this.p0, (ArrayList<View>) null);
            }
            Object obj2 = this.q0;
            if (obj2 != null) {
                d.this.a(obj2, this.r0, (ArrayList<View>) null);
            }
            Object obj3 = this.s0;
            if (obj3 != null) {
                d.this.a(obj3, this.t0, (ArrayList<View>) null);
            }
        }

        @Override // androidx.transition.Transition.g
        public void b(@NonNull Transition transition) {
        }

        @Override // androidx.transition.Transition.g
        public void c(@NonNull Transition transition) {
        }

        @Override // androidx.transition.Transition.g
        public void d(@NonNull Transition transition) {
        }

        @Override // androidx.transition.Transition.g
        public void e(@NonNull Transition transition) {
        }
    }

    /* compiled from: FragmentTransitionSupport.java */
    /* renamed from: androidx.transition.d$d  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0059d extends Transition.f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Rect f1991a;

        C0059d(Rect rect) {
            this.f1991a = rect;
        }

        @Override // androidx.transition.Transition.f
        public Rect a(@NonNull Transition transition) {
            Rect rect = this.f1991a;
            if (rect == null || rect.isEmpty()) {
                return null;
            }
            return this.f1991a;
        }
    }

    @Override // androidx.fragment.app.p
    public boolean a(Object obj) {
        return obj instanceof Transition;
    }

    @Override // androidx.fragment.app.p
    public Object b(Object obj) {
        if (obj != null) {
            return ((Transition) obj).clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.p
    public Object c(Object obj) {
        if (obj == null) {
            return null;
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.a((Transition) obj);
        return transitionSet;
    }

    @Override // androidx.fragment.app.p
    public void a(Object obj, ArrayList<View> arrayList) {
        Transition transition = (Transition) obj;
        if (transition != null) {
            int i = 0;
            if (transition instanceof TransitionSet) {
                TransitionSet transitionSet = (TransitionSet) transition;
                int y = transitionSet.y();
                while (i < y) {
                    a(transitionSet.c(i), arrayList);
                    i++;
                }
            } else if (!a(transition) && p.a((List) transition.o())) {
                int size = arrayList.size();
                while (i < size) {
                    transition.a(arrayList.get(i));
                    i++;
                }
            }
        }
    }

    @Override // androidx.fragment.app.p
    public void b(Object obj, View view, ArrayList<View> arrayList) {
        TransitionSet transitionSet = (TransitionSet) obj;
        List<View> o = transitionSet.o();
        o.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            p.a(o, arrayList.get(i));
        }
        o.add(view);
        arrayList.add(view);
        a(transitionSet, arrayList);
    }

    @Override // androidx.fragment.app.p
    public void c(Object obj, View view) {
        if (view != null) {
            Rect rect = new Rect();
            a(view, rect);
            ((Transition) obj).a(new a(rect));
        }
    }

    @Override // androidx.fragment.app.p
    public Object b(Object obj, Object obj2, Object obj3) {
        TransitionSet transitionSet = new TransitionSet();
        if (obj != null) {
            transitionSet.a((Transition) obj);
        }
        if (obj2 != null) {
            transitionSet.a((Transition) obj2);
        }
        if (obj3 != null) {
            transitionSet.a((Transition) obj3);
        }
        return transitionSet;
    }

    private static boolean a(Transition transition) {
        return !p.a((List) transition.l()) || !p.a((List) transition.m()) || !p.a((List) transition.n());
    }

    @Override // androidx.fragment.app.p
    public void b(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        TransitionSet transitionSet = (TransitionSet) obj;
        if (transitionSet != null) {
            transitionSet.o().clear();
            transitionSet.o().addAll(arrayList2);
            a((Object) transitionSet, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.p
    public void a(Object obj, View view, ArrayList<View> arrayList) {
        ((Transition) obj).a(new b(view, arrayList));
    }

    @Override // androidx.fragment.app.p
    public Object a(Object obj, Object obj2, Object obj3) {
        Transition transition = (Transition) obj;
        Transition transition2 = (Transition) obj2;
        Transition transition3 = (Transition) obj3;
        if (transition != null && transition2 != null) {
            transition = new TransitionSet().a(transition).a(transition2).d(1);
        } else if (transition == null) {
            transition = transition2 != null ? transition2 : null;
        }
        if (transition3 == null) {
            return transition;
        }
        TransitionSet transitionSet = new TransitionSet();
        if (transition != null) {
            transitionSet.a(transition);
        }
        transitionSet.a(transition3);
        return transitionSet;
    }

    @Override // androidx.fragment.app.p
    public void b(Object obj, View view) {
        if (obj != null) {
            ((Transition) obj).d(view);
        }
    }

    @Override // androidx.fragment.app.p
    public void a(ViewGroup viewGroup, Object obj) {
        t.a(viewGroup, (Transition) obj);
    }

    @Override // androidx.fragment.app.p
    public void a(Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3) {
        ((Transition) obj).a(new c(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // androidx.fragment.app.p
    public void a(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        Transition transition = (Transition) obj;
        int i = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int y = transitionSet.y();
            while (i < y) {
                a((Object) transitionSet.c(i), arrayList, arrayList2);
                i++;
            }
        } else if (!a(transition)) {
            List<View> o = transition.o();
            if (o.size() == arrayList.size() && o.containsAll(arrayList)) {
                int size = arrayList2 == null ? 0 : arrayList2.size();
                while (i < size) {
                    transition.a(arrayList2.get(i));
                    i++;
                }
                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                    transition.d(arrayList.get(size2));
                }
            }
        }
    }

    @Override // androidx.fragment.app.p
    public void a(Object obj, View view) {
        if (obj != null) {
            ((Transition) obj).a(view);
        }
    }

    @Override // androidx.fragment.app.p
    public void a(Object obj, Rect rect) {
        if (obj != null) {
            ((Transition) obj).a(new C0059d(rect));
        }
    }
}
