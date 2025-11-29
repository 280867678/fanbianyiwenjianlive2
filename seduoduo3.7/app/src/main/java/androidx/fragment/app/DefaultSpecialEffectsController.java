package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import androidx.core.app.SharedElementCallback;
import androidx.core.p007os.CancellationSignal;
import androidx.core.util.Preconditions;
import androidx.core.view.OneShotPreDrawListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewGroupCompat;
import androidx.fragment.app.FragmentAnim;
import androidx.fragment.app.SpecialEffectsController;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class DefaultSpecialEffectsController extends SpecialEffectsController {

    /* renamed from: androidx.fragment.app.DefaultSpecialEffectsController$10 */
    /* loaded from: classes.dex */
    static /* synthetic */ class C036010 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f4139a = new int[SpecialEffectsController.Operation.State.values().length];

        static {
            try {
                f4139a[SpecialEffectsController.Operation.State.GONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4139a[SpecialEffectsController.Operation.State.INVISIBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4139a[SpecialEffectsController.Operation.State.REMOVED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4139a[SpecialEffectsController.Operation.State.VISIBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class AnimationInfo extends SpecialEffectsInfo {

        /* renamed from: c */
        public boolean f4161c;

        /* renamed from: d */
        public boolean f4162d = false;
        @Nullable

        /* renamed from: e */
        public FragmentAnim.AnimationOrAnimator f4163e;

        public AnimationInfo(@NonNull SpecialEffectsController.Operation operation, @NonNull CancellationSignal cancellationSignal, boolean z) {
            super(operation, cancellationSignal);
            this.f4161c = z;
        }

        @Nullable
        /* renamed from: a */
        public FragmentAnim.AnimationOrAnimator m38845a(@NonNull Context context) {
            if (this.f4162d) {
                return this.f4163e;
            }
            this.f4163e = FragmentAnim.m38667a(context, m38843b().m38285d(), m38843b().m38286c() == SpecialEffectsController.Operation.State.VISIBLE, this.f4161c);
            this.f4162d = true;
            return this.f4163e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class SpecialEffectsInfo {
        @NonNull

        /* renamed from: a */
        public final SpecialEffectsController.Operation f4164a;
        @NonNull

        /* renamed from: b */
        public final CancellationSignal f4165b;

        public SpecialEffectsInfo(@NonNull SpecialEffectsController.Operation operation, @NonNull CancellationSignal cancellationSignal) {
            this.f4164a = operation;
            this.f4165b = cancellationSignal;
        }

        /* renamed from: a */
        public void m38844a() {
            this.f4164a.m38291a(this.f4165b);
        }

        @NonNull
        /* renamed from: b */
        public SpecialEffectsController.Operation m38843b() {
            return this.f4164a;
        }

        @NonNull
        /* renamed from: c */
        public CancellationSignal m38842c() {
            return this.f4165b;
        }

        /* renamed from: d */
        public boolean m38841d() {
            SpecialEffectsController.Operation.State state;
            SpecialEffectsController.Operation.State b = SpecialEffectsController.Operation.State.m38278b(this.f4164a.m38285d().f4195I);
            SpecialEffectsController.Operation.State c = this.f4164a.m38286c();
            return b == c || !(b == (state = SpecialEffectsController.Operation.State.VISIBLE) || c == state);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class TransitionInfo extends SpecialEffectsInfo {
        @Nullable

        /* renamed from: c */
        public final Object f4166c;

        /* renamed from: d */
        public final boolean f4167d;
        @Nullable

        /* renamed from: e */
        public final Object f4168e;

        public TransitionInfo(@NonNull SpecialEffectsController.Operation operation, @NonNull CancellationSignal cancellationSignal, boolean z, boolean z2) {
            super(operation, cancellationSignal);
            Object obj;
            Object obj2;
            boolean z3;
            if (operation.m38286c() == SpecialEffectsController.Operation.State.VISIBLE) {
                if (z) {
                    obj2 = operation.m38285d().m38809F();
                } else {
                    obj2 = operation.m38285d().m38702n();
                }
                this.f4166c = obj2;
                if (z) {
                    z3 = operation.m38285d().m38726g();
                } else {
                    z3 = operation.m38285d().m38730f();
                }
                this.f4167d = z3;
            } else {
                if (z) {
                    obj = operation.m38285d().m38803I();
                } else {
                    obj = operation.m38285d().m38699q();
                }
                this.f4166c = obj;
                this.f4167d = true;
            }
            if (!z2) {
                this.f4168e = null;
            } else if (z) {
                this.f4168e = operation.m38285d().m38801K();
            } else {
                this.f4168e = operation.m38285d().m38802J();
            }
        }

        @Nullable
        /* renamed from: a */
        public final FragmentTransitionImpl m38840a(Object obj) {
            if (obj == null) {
                return null;
            }
            FragmentTransitionImpl fragmentTransitionImpl = FragmentTransition.f4461b;
            if (fragmentTransitionImpl != null && fragmentTransitionImpl.mo36587a(obj)) {
                return FragmentTransition.f4461b;
            }
            FragmentTransitionImpl fragmentTransitionImpl2 = FragmentTransition.f4462c;
            if (fragmentTransitionImpl2 != null && fragmentTransitionImpl2.mo36587a(obj)) {
                return FragmentTransition.f4462c;
            }
            throw new IllegalArgumentException("Transition " + obj + " for fragment " + m38843b().m38285d() + " is not a valid framework Transition or AndroidX Transition");
        }

        @Nullable
        /* renamed from: e */
        public FragmentTransitionImpl m38839e() {
            FragmentTransitionImpl a = m38840a(this.f4166c);
            FragmentTransitionImpl a2 = m38840a(this.f4168e);
            if (a == null || a2 == null || a == a2) {
                return a != null ? a : a2;
            }
            throw new IllegalArgumentException("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + m38843b().m38285d() + " returned Transition " + this.f4166c + " which uses a different Transition  type than its shared element transition " + this.f4168e);
        }

        @Nullable
        /* renamed from: f */
        public Object m38838f() {
            return this.f4168e;
        }

        @Nullable
        /* renamed from: g */
        public Object m38837g() {
            return this.f4166c;
        }

        /* renamed from: h */
        public boolean m38836h() {
            return this.f4168e != null;
        }

        /* renamed from: i */
        public boolean m38835i() {
            return this.f4167d;
        }
    }

    public DefaultSpecialEffectsController(@NonNull ViewGroup viewGroup) {
        super(viewGroup);
    }

    @Override // androidx.fragment.app.SpecialEffectsController
    /* renamed from: a */
    public void mo38303a(@NonNull List<SpecialEffectsController.Operation> list, boolean z) {
        SpecialEffectsController.Operation operation = null;
        SpecialEffectsController.Operation operation2 = null;
        for (SpecialEffectsController.Operation operation3 : list) {
            SpecialEffectsController.Operation.State b = SpecialEffectsController.Operation.State.m38278b(operation3.m38285d().f4195I);
            int i = C036010.f4139a[operation3.m38286c().ordinal()];
            if (i == 1 || i == 2 || i == 3) {
                if (b == SpecialEffectsController.Operation.State.VISIBLE && operation == null) {
                    operation = operation3;
                }
            } else if (i == 4 && b != SpecialEffectsController.Operation.State.VISIBLE) {
                operation2 = operation3;
            }
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        final ArrayList<SpecialEffectsController.Operation> arrayList3 = new ArrayList(list);
        for (final SpecialEffectsController.Operation operation4 : list) {
            CancellationSignal cancellationSignal = new CancellationSignal();
            operation4.m38287b(cancellationSignal);
            arrayList.add(new AnimationInfo(operation4, cancellationSignal, z));
            CancellationSignal cancellationSignal2 = new CancellationSignal();
            operation4.m38287b(cancellationSignal2);
            boolean z2 = false;
            if (z) {
                if (operation4 != operation) {
                    arrayList2.add(new TransitionInfo(operation4, cancellationSignal2, z, z2));
                    operation4.m38289a(new Runnable() { // from class: androidx.fragment.app.DefaultSpecialEffectsController.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (arrayList3.contains(operation4)) {
                                arrayList3.remove(operation4);
                                DefaultSpecialEffectsController.this.m38850a(operation4);
                            }
                        }
                    });
                }
                z2 = true;
                arrayList2.add(new TransitionInfo(operation4, cancellationSignal2, z, z2));
                operation4.m38289a(new Runnable() { // from class: androidx.fragment.app.DefaultSpecialEffectsController.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (arrayList3.contains(operation4)) {
                            arrayList3.remove(operation4);
                            DefaultSpecialEffectsController.this.m38850a(operation4);
                        }
                    }
                });
            } else {
                if (operation4 != operation2) {
                    arrayList2.add(new TransitionInfo(operation4, cancellationSignal2, z, z2));
                    operation4.m38289a(new Runnable() { // from class: androidx.fragment.app.DefaultSpecialEffectsController.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (arrayList3.contains(operation4)) {
                                arrayList3.remove(operation4);
                                DefaultSpecialEffectsController.this.m38850a(operation4);
                            }
                        }
                    });
                }
                z2 = true;
                arrayList2.add(new TransitionInfo(operation4, cancellationSignal2, z, z2));
                operation4.m38289a(new Runnable() { // from class: androidx.fragment.app.DefaultSpecialEffectsController.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (arrayList3.contains(operation4)) {
                            arrayList3.remove(operation4);
                            DefaultSpecialEffectsController.this.m38850a(operation4);
                        }
                    }
                });
            }
        }
        Map<SpecialEffectsController.Operation, Boolean> a = m38848a(arrayList2, arrayList3, z, operation, operation2);
        m38847a(arrayList, arrayList3, a.containsValue(true), a);
        for (SpecialEffectsController.Operation operation5 : arrayList3) {
            m38850a(operation5);
        }
        arrayList3.clear();
    }

    /* renamed from: a */
    public final void m38847a(@NonNull List<AnimationInfo> list, @NonNull List<SpecialEffectsController.Operation> list2, boolean z, @NonNull Map<SpecialEffectsController.Operation, Boolean> map) {
        final ViewGroup d = m38296d();
        Context context = d.getContext();
        ArrayList arrayList = new ArrayList();
        boolean z2 = false;
        for (final AnimationInfo animationInfo : list) {
            if (animationInfo.m38841d()) {
                animationInfo.m38844a();
            } else {
                FragmentAnim.AnimationOrAnimator a = animationInfo.m38845a(context);
                if (a == null) {
                    animationInfo.m38844a();
                } else {
                    final Animator animator = a.f4288b;
                    if (animator == null) {
                        arrayList.add(animationInfo);
                    } else {
                        final SpecialEffectsController.Operation b = animationInfo.m38843b();
                        Fragment d2 = b.m38285d();
                        if (Boolean.TRUE.equals(map.get(b))) {
                            if (FragmentManager.m38535c(2)) {
                                Log.v("FragmentManager", "Ignoring Animator set on " + d2 + " as this Fragment was involved in a Transition.");
                            }
                            animationInfo.m38844a();
                        } else {
                            final boolean z3 = b.m38286c() == SpecialEffectsController.Operation.State.GONE;
                            if (z3) {
                                list2.remove(b);
                            }
                            final View view = d2.f4195I;
                            d.startViewTransition(view);
                            animator.addListener(new AnimatorListenerAdapter() { // from class: androidx.fragment.app.DefaultSpecialEffectsController.2
                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public void onAnimationEnd(Animator animator2) {
                                    d.endViewTransition(view);
                                    if (z3) {
                                        b.m38286c().m38279a(view);
                                    }
                                    animationInfo.m38844a();
                                }
                            });
                            animator.setTarget(view);
                            animator.start();
                            animationInfo.m38842c().m39897a(new CancellationSignal.OnCancelListener() { // from class: androidx.fragment.app.DefaultSpecialEffectsController.3
                                @Override // androidx.core.p007os.CancellationSignal.OnCancelListener
                                public void onCancel() {
                                    animator.end();
                                }
                            });
                            z2 = true;
                        }
                    }
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            final AnimationInfo animationInfo2 = (AnimationInfo) it.next();
            SpecialEffectsController.Operation b2 = animationInfo2.m38843b();
            Fragment d3 = b2.m38285d();
            if (z) {
                if (FragmentManager.m38535c(2)) {
                    Log.v("FragmentManager", "Ignoring Animation set on " + d3 + " as Animations cannot run alongside Transitions.");
                }
                animationInfo2.m38844a();
            } else if (z2) {
                if (FragmentManager.m38535c(2)) {
                    Log.v("FragmentManager", "Ignoring Animation set on " + d3 + " as Animations cannot run alongside Animators.");
                }
                animationInfo2.m38844a();
            } else {
                final View view2 = d3.f4195I;
                FragmentAnim.AnimationOrAnimator a2 = animationInfo2.m38845a(context);
                Preconditions.m39784a(a2);
                Animation animation = a2.f4287a;
                Preconditions.m39784a(animation);
                Animation animation2 = animation;
                if (b2.m38286c() != SpecialEffectsController.Operation.State.REMOVED) {
                    view2.startAnimation(animation2);
                    animationInfo2.m38844a();
                } else {
                    d.startViewTransition(view2);
                    FragmentAnim.EndViewTransitionAnimation endViewTransitionAnimation = new FragmentAnim.EndViewTransitionAnimation(animation2, d, view2);
                    endViewTransitionAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: androidx.fragment.app.DefaultSpecialEffectsController.4
                        @Override // android.view.animation.Animation.AnimationListener
                        public void onAnimationEnd(Animation animation3) {
                            d.post(new Runnable() { // from class: androidx.fragment.app.DefaultSpecialEffectsController.4.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    animationAnimation$AnimationListenerC03634 r0 = animationAnimation$AnimationListenerC03634.this;
                                    d.endViewTransition(view2);
                                    animationInfo2.m38844a();
                                }
                            });
                        }

                        @Override // android.view.animation.Animation.AnimationListener
                        public void onAnimationRepeat(Animation animation3) {
                        }

                        @Override // android.view.animation.Animation.AnimationListener
                        public void onAnimationStart(Animation animation3) {
                        }
                    });
                    view2.startAnimation(endViewTransitionAnimation);
                }
                animationInfo2.m38842c().m39897a(new CancellationSignal.OnCancelListener() { // from class: androidx.fragment.app.DefaultSpecialEffectsController.5
                    @Override // androidx.core.p007os.CancellationSignal.OnCancelListener
                    public void onCancel() {
                        view2.clearAnimation();
                        d.endViewTransition(view2);
                        animationInfo2.m38844a();
                    }
                });
            }
        }
    }

    @NonNull
    /* renamed from: a */
    public final Map<SpecialEffectsController.Operation, Boolean> m38848a(@NonNull List<TransitionInfo> list, @NonNull List<SpecialEffectsController.Operation> list2, final boolean z, @Nullable final SpecialEffectsController.Operation operation, @Nullable final SpecialEffectsController.Operation operation2) {
        Iterator<TransitionInfo> it;
        ArrayList<View> arrayList;
        ArrayList<View> arrayList2;
        View view;
        HashMap hashMap;
        Object obj;
        Object obj2;
        View view2;
        SpecialEffectsController.Operation operation3;
        Object obj3;
        ArrayMap arrayMap;
        HashMap hashMap2;
        FragmentTransitionImpl fragmentTransitionImpl;
        SpecialEffectsController.Operation operation4;
        ArrayList<View> arrayList3;
        View view3;
        ArrayList<View> arrayList4;
        DefaultSpecialEffectsController defaultSpecialEffectsController;
        Rect rect;
        SpecialEffectsController.Operation operation5;
        SharedElementCallback sharedElementCallback;
        SharedElementCallback sharedElementCallback2;
        ArrayList<String> arrayList5;
        int i;
        View view4;
        final View view5;
        String a;
        ArrayList<String> arrayList6;
        DefaultSpecialEffectsController defaultSpecialEffectsController2 = this;
        boolean z2 = z;
        SpecialEffectsController.Operation operation6 = operation;
        SpecialEffectsController.Operation operation7 = operation2;
        HashMap hashMap3 = new HashMap();
        final FragmentTransitionImpl fragmentTransitionImpl2 = null;
        for (TransitionInfo transitionInfo : list) {
            if (!transitionInfo.m38841d()) {
                FragmentTransitionImpl e = transitionInfo.m38839e();
                if (fragmentTransitionImpl2 == null) {
                    fragmentTransitionImpl2 = e;
                } else if (!(e == null || fragmentTransitionImpl2 == e)) {
                    throw new IllegalArgumentException("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + transitionInfo.m38843b().m38285d() + " returned Transition " + transitionInfo.m38837g() + " which uses a different Transition  type than other Fragments.");
                }
            }
        }
        if (fragmentTransitionImpl2 == null) {
            for (TransitionInfo transitionInfo2 : list) {
                hashMap3.put(transitionInfo2.m38843b(), false);
                transitionInfo2.m38844a();
            }
            return hashMap3;
        }
        View view6 = new View(m38296d().getContext());
        final Rect rect2 = new Rect();
        ArrayList<View> arrayList7 = new ArrayList<>();
        ArrayList<View> arrayList8 = new ArrayList<>();
        ArrayMap arrayMap2 = new ArrayMap();
        Object obj4 = null;
        View view7 = null;
        boolean z3 = false;
        for (TransitionInfo transitionInfo3 : list) {
            if (!transitionInfo3.m38836h() || operation6 == null || operation7 == null) {
                view7 = view7;
                arrayMap = arrayMap2;
                operation5 = operation7;
                fragmentTransitionImpl = fragmentTransitionImpl2;
                arrayList3 = arrayList8;
                hashMap2 = hashMap3;
                rect = rect2;
                operation4 = operation6;
                view3 = view6;
                defaultSpecialEffectsController = defaultSpecialEffectsController2;
                arrayList4 = arrayList7;
            } else {
                Object c = fragmentTransitionImpl2.mo36574c(fragmentTransitionImpl2.mo36579b(transitionInfo3.m38838f()));
                ArrayList<String> L = operation2.m38285d().m38800L();
                ArrayList<String> L2 = operation.m38285d().m38800L();
                ArrayList<String> M = operation.m38285d().m38799M();
                View view8 = view7;
                for (int i2 = 0; i2 < M.size(); i2++) {
                    int indexOf = L.indexOf(M.get(i2));
                    M = M;
                    if (indexOf != -1) {
                        L.set(indexOf, L2.get(i2));
                    }
                }
                ArrayList<String> M2 = operation2.m38285d().m38799M();
                if (!z2) {
                    sharedElementCallback2 = operation.m38285d().m38698r();
                    sharedElementCallback = operation2.m38285d().m38701o();
                } else {
                    sharedElementCallback2 = operation.m38285d().m38701o();
                    sharedElementCallback = operation2.m38285d().m38698r();
                }
                int size = L.size();
                for (int i3 = 0; i3 < size; i3++) {
                    size = size;
                    arrayMap2.put(L.get(i3), M2.get(i3));
                }
                ArrayMap arrayMap3 = new ArrayMap();
                defaultSpecialEffectsController2.m38846a(arrayMap3, operation.m38285d().f4195I);
                arrayMap3.m41486a((Collection<?>) L);
                if (sharedElementCallback2 != null) {
                    sharedElementCallback2.m40159a(L, arrayMap3);
                    int size2 = L.size() - 1;
                    while (size2 >= 0) {
                        String str = L.get(size2);
                        View view9 = (View) arrayMap3.get(str);
                        if (view9 == null) {
                            arrayMap2.remove(str);
                            arrayList6 = L;
                        } else {
                            arrayList6 = L;
                            if (!str.equals(ViewCompat.m39675B(view9))) {
                                arrayMap2.put(ViewCompat.m39675B(view9), (String) arrayMap2.remove(str));
                            }
                        }
                        size2--;
                        L = arrayList6;
                    }
                    arrayList5 = L;
                } else {
                    arrayList5 = L;
                    arrayMap2.m41486a((Collection<?>) arrayMap3.keySet());
                }
                final ArrayMap arrayMap4 = new ArrayMap();
                defaultSpecialEffectsController2.m38846a(arrayMap4, operation2.m38285d().f4195I);
                arrayMap4.m41486a((Collection<?>) M2);
                arrayMap4.m41486a(arrayMap2.values());
                if (sharedElementCallback != null) {
                    sharedElementCallback.m40159a(M2, arrayMap4);
                    for (int size3 = M2.size() - 1; size3 >= 0; size3--) {
                        String str2 = M2.get(size3);
                        View view10 = (View) arrayMap4.get(str2);
                        if (view10 == null) {
                            String a2 = FragmentTransition.m38359a(arrayMap2, str2);
                            if (a2 != null) {
                                arrayMap2.remove(a2);
                            }
                        } else if (!str2.equals(ViewCompat.m39675B(view10)) && (a = FragmentTransition.m38359a(arrayMap2, str2)) != null) {
                            arrayMap2.put(a, ViewCompat.m39675B(view10));
                        }
                    }
                } else {
                    FragmentTransition.m38361a(arrayMap2, arrayMap4);
                }
                defaultSpecialEffectsController2.m38851a(arrayMap3, arrayMap2.keySet());
                defaultSpecialEffectsController2.m38851a(arrayMap4, arrayMap2.values());
                if (arrayMap2.isEmpty()) {
                    arrayList7.clear();
                    arrayList8.clear();
                    arrayMap = arrayMap2;
                    arrayList3 = arrayList8;
                    rect = rect2;
                    view3 = view6;
                    fragmentTransitionImpl = fragmentTransitionImpl2;
                    view7 = view8;
                    obj4 = null;
                    operation5 = operation2;
                    hashMap2 = hashMap3;
                    operation4 = operation;
                    defaultSpecialEffectsController = defaultSpecialEffectsController2;
                    arrayList4 = arrayList7;
                } else {
                    FragmentTransition.m38355a(operation2.m38285d(), operation.m38285d(), z2, (ArrayMap<String, View>) arrayMap3, true);
                    hashMap2 = hashMap3;
                    arrayMap = arrayMap2;
                    View view11 = view6;
                    ArrayList<View> arrayList9 = arrayList8;
                    arrayList4 = arrayList7;
                    OneShotPreDrawListener.m39681a(m38296d(), new Runnable() { // from class: androidx.fragment.app.DefaultSpecialEffectsController.6
                        @Override // java.lang.Runnable
                        public void run() {
                            FragmentTransition.m38355a(operation2.m38285d(), operation.m38285d(), z, (ArrayMap<String, View>) arrayMap4, false);
                        }
                    });
                    arrayList4.addAll(arrayMap3.values());
                    if (!arrayList5.isEmpty()) {
                        i = 0;
                        view7 = (View) arrayMap3.get(arrayList5.get(0));
                        fragmentTransitionImpl2.mo36573c(c, view7);
                    } else {
                        i = 0;
                        view7 = view8;
                    }
                    arrayList9.addAll(arrayMap4.values());
                    if (M2.isEmpty() || (view5 = (View) arrayMap4.get(M2.get(i))) == null) {
                        defaultSpecialEffectsController = this;
                        view4 = view11;
                    } else {
                        defaultSpecialEffectsController = this;
                        OneShotPreDrawListener.m39681a(m38296d(), new Runnable() { // from class: androidx.fragment.app.DefaultSpecialEffectsController.7
                            @Override // java.lang.Runnable
                            public void run() {
                                fragmentTransitionImpl2.m38333a(view5, rect2);
                            }
                        });
                        view4 = view11;
                        z3 = true;
                    }
                    fragmentTransitionImpl2.mo36577b(c, view4, arrayList4);
                    rect = rect2;
                    view3 = view4;
                    arrayList3 = arrayList9;
                    fragmentTransitionImpl = fragmentTransitionImpl2;
                    fragmentTransitionImpl2.mo36582a(c, null, null, null, null, c, arrayList3);
                    operation4 = operation;
                    hashMap2.put(operation4, true);
                    operation5 = operation2;
                    hashMap2.put(operation5, true);
                    obj4 = c;
                }
            }
            z2 = z;
            rect2 = rect;
            view6 = view3;
            arrayList8 = arrayList3;
            operation6 = operation4;
            hashMap3 = hashMap2;
            operation7 = operation5;
            fragmentTransitionImpl2 = fragmentTransitionImpl;
            arrayMap2 = arrayMap;
            arrayList7 = arrayList4;
            defaultSpecialEffectsController2 = defaultSpecialEffectsController;
        }
        View view12 = view7;
        ArrayMap arrayMap5 = arrayMap2;
        SpecialEffectsController.Operation operation8 = operation7;
        FragmentTransitionImpl fragmentTransitionImpl3 = fragmentTransitionImpl2;
        boolean z4 = false;
        ArrayList<View> arrayList10 = arrayList8;
        HashMap hashMap4 = hashMap3;
        Rect rect3 = rect2;
        SpecialEffectsController.Operation operation9 = operation6;
        View view13 = view6;
        DefaultSpecialEffectsController defaultSpecialEffectsController3 = defaultSpecialEffectsController2;
        ArrayList<View> arrayList11 = arrayList7;
        ArrayList arrayList12 = new ArrayList();
        Iterator<TransitionInfo> it2 = list.iterator();
        Object obj5 = null;
        Object obj6 = null;
        while (it2.hasNext()) {
            TransitionInfo next = it2.next();
            if (next.m38841d()) {
                it = it2;
                hashMap4.put(next.m38843b(), Boolean.valueOf(z4));
                next.m38844a();
            } else {
                it = it2;
                Object b = fragmentTransitionImpl3.mo36579b(next.m38837g());
                SpecialEffectsController.Operation b2 = next.m38843b();
                boolean z5 = obj4 != null && (b2 == operation9 || b2 == operation8);
                if (b == null) {
                    if (!z5) {
                        hashMap4.put(b2, Boolean.valueOf(z4));
                        next.m38844a();
                    }
                    arrayList2 = arrayList11;
                    view = view13;
                    arrayList = arrayList10;
                    obj = obj5;
                    obj2 = obj6;
                    hashMap = hashMap4;
                    view2 = view12;
                } else {
                    final ArrayList<View> arrayList13 = new ArrayList<>();
                    Object obj7 = obj5;
                    defaultSpecialEffectsController3.m38849a(arrayList13, b2.m38285d().f4195I);
                    if (z5) {
                        if (b2 == operation9) {
                            arrayList13.removeAll(arrayList11);
                        } else {
                            arrayList13.removeAll(arrayList10);
                        }
                    }
                    if (arrayList13.isEmpty()) {
                        fragmentTransitionImpl3.mo36585a(b, view13);
                        arrayList2 = arrayList11;
                        view = view13;
                        arrayList = arrayList10;
                        operation3 = b2;
                        obj2 = obj6;
                        hashMap = hashMap4;
                        obj3 = obj7;
                    } else {
                        fragmentTransitionImpl3.mo36581a(b, arrayList13);
                        view = view13;
                        obj3 = obj7;
                        arrayList2 = arrayList11;
                        obj2 = obj6;
                        arrayList = arrayList10;
                        hashMap = hashMap4;
                        fragmentTransitionImpl3.mo36582a(b, b, arrayList13, null, null, null, null);
                        if (b2.m38286c() == SpecialEffectsController.Operation.State.GONE) {
                            operation3 = b2;
                            list2.remove(operation3);
                            ArrayList<View> arrayList14 = new ArrayList<>(arrayList13);
                            arrayList14.remove(operation3.m38285d().f4195I);
                            fragmentTransitionImpl3.mo36584a(b, operation3.m38285d().f4195I, arrayList14);
                            OneShotPreDrawListener.m39681a(m38296d(), new Runnable() { // from class: androidx.fragment.app.DefaultSpecialEffectsController.8
                                @Override // java.lang.Runnable
                                public void run() {
                                    FragmentTransition.m38343a(arrayList13, 4);
                                }
                            });
                        } else {
                            operation3 = b2;
                        }
                    }
                    if (operation3.m38286c() == SpecialEffectsController.Operation.State.VISIBLE) {
                        arrayList12.addAll(arrayList13);
                        if (z3) {
                            fragmentTransitionImpl3.mo36586a(b, rect3);
                        }
                        view2 = view12;
                    } else {
                        view2 = view12;
                        fragmentTransitionImpl3.mo36573c(b, view2);
                    }
                    hashMap.put(operation3, true);
                    if (next.m38835i()) {
                        obj2 = fragmentTransitionImpl3.mo36576b(obj2, b, (Object) null);
                        obj = obj3;
                    } else {
                        obj = fragmentTransitionImpl3.mo36576b(obj3, b, (Object) null);
                    }
                }
                view12 = view2;
                obj6 = obj2;
                obj5 = obj;
                hashMap4 = hashMap;
                view13 = view;
                arrayList11 = arrayList2;
                arrayList10 = arrayList;
                z4 = false;
            }
            it2 = it;
        }
        ArrayList<View> arrayList15 = arrayList11;
        ArrayList<View> arrayList16 = arrayList10;
        HashMap hashMap5 = hashMap4;
        Object a3 = fragmentTransitionImpl3.mo36583a(obj6, obj5, obj4);
        for (final TransitionInfo transitionInfo4 : list) {
            if (!transitionInfo4.m38841d()) {
                Object g = transitionInfo4.m38837g();
                SpecialEffectsController.Operation b3 = transitionInfo4.m38843b();
                boolean z6 = obj4 != null && (b3 == operation9 || b3 == operation8);
                if (g != null || z6) {
                    if (!ViewCompat.m39666K(m38296d())) {
                        if (FragmentManager.m38535c(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Container " + m38296d() + " has not been laid out. Completing operation " + b3);
                        }
                        transitionInfo4.m38844a();
                    } else {
                        fragmentTransitionImpl3.mo38329a(transitionInfo4.m38843b().m38285d(), a3, transitionInfo4.m38842c(), new Runnable() { // from class: androidx.fragment.app.DefaultSpecialEffectsController.9
                            @Override // java.lang.Runnable
                            public void run() {
                                transitionInfo4.m38844a();
                            }
                        });
                    }
                }
            }
        }
        if (!ViewCompat.m39666K(m38296d())) {
            return hashMap5;
        }
        FragmentTransition.m38343a(arrayList12, 4);
        ArrayList<String> a4 = fragmentTransitionImpl3.m38328a(arrayList16);
        fragmentTransitionImpl3.mo36589a(m38296d(), a3);
        fragmentTransitionImpl3.m38332a(m38296d(), arrayList15, arrayList16, a4, arrayMap5);
        FragmentTransition.m38343a(arrayList12, 0);
        fragmentTransitionImpl3.mo36575b(obj4, arrayList15, arrayList16);
        return hashMap5;
    }

    /* renamed from: a */
    public void m38851a(@NonNull ArrayMap<String, View> arrayMap, @NonNull Collection<String> collection) {
        Iterator<Map.Entry<String, View>> it = arrayMap.entrySet().iterator();
        while (it.hasNext()) {
            if (!collection.contains(ViewCompat.m39675B(it.next().getValue()))) {
                it.remove();
            }
        }
    }

    /* renamed from: a */
    public void m38849a(ArrayList<View> arrayList, View view) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (!ViewGroupCompat.m39545a(viewGroup)) {
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        m38849a(arrayList, childAt);
                    }
                }
            } else if (!arrayList.contains(view)) {
                arrayList.add(viewGroup);
            }
        } else if (!arrayList.contains(view)) {
            arrayList.add(view);
        }
    }

    /* renamed from: a */
    public void m38846a(Map<String, View> map, @NonNull View view) {
        String B = ViewCompat.m39675B(view);
        if (B != null) {
            map.put(B, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt.getVisibility() == 0) {
                    m38846a(map, childAt);
                }
            }
        }
    }

    /* renamed from: a */
    public void m38850a(@NonNull SpecialEffectsController.Operation operation) {
        operation.m38286c().m38279a(operation.m38285d().f4195I);
    }
}
