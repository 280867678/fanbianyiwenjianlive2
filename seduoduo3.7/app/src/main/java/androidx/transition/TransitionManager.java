package androidx.transition;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import androidx.core.view.ViewCompat;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class TransitionManager {

    /* renamed from: a */
    public static Transition f6114a = new AutoTransition();

    /* renamed from: b */
    public static ThreadLocal<WeakReference<ArrayMap<ViewGroup, ArrayList<Transition>>>> f6115b = new ThreadLocal<>();

    /* renamed from: c */
    public static ArrayList<ViewGroup> f6116c = new ArrayList<>();

    /* renamed from: d */
    public ArrayMap<Scene, Transition> f6117d = new ArrayMap<>();

    /* renamed from: e */
    public ArrayMap<Scene, ArrayMap<Scene, Transition>> f6118e = new ArrayMap<>();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class MultiListener implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

        /* renamed from: a */
        public Transition f6119a;

        /* renamed from: b */
        public ViewGroup f6120b;

        public MultiListener(Transition transition, ViewGroup viewGroup) {
            this.f6119a = transition;
            this.f6120b = viewGroup;
        }

        /* renamed from: a */
        public final void m36488a() {
            this.f6120b.getViewTreeObserver().removeOnPreDrawListener(this);
            this.f6120b.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            m36488a();
            if (!TransitionManager.f6116c.remove(this.f6120b)) {
                return true;
            }
            final ArrayMap<ViewGroup, ArrayList<Transition>> a = TransitionManager.m36493a();
            ArrayList<Transition> arrayList = a.get(this.f6120b);
            ArrayList arrayList2 = null;
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                a.put(this.f6120b, arrayList);
            } else if (arrayList.size() > 0) {
                arrayList2 = new ArrayList(arrayList);
            }
            arrayList.add(this.f6119a);
            this.f6119a.mo36481a(new TransitionListenerAdapter() { // from class: androidx.transition.TransitionManager.MultiListener.1
                @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
                /* renamed from: d */
                public void mo7452d(@NonNull Transition transition) {
                    ((ArrayList) a.get(MultiListener.this.f6120b)).remove(transition);
                    transition.mo36476b(this);
                }
            });
            this.f6119a.m36524a(this.f6120b, false);
            if (arrayList2 != null) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((Transition) it.next()).mo36469e(this.f6120b);
                }
            }
            this.f6119a.m36525a(this.f6120b);
            return true;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            m36488a();
            TransitionManager.f6116c.remove(this.f6120b);
            ArrayList<Transition> arrayList = TransitionManager.m36493a().get(this.f6120b);
            if (arrayList != null && arrayList.size() > 0) {
                Iterator<Transition> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().mo36469e(this.f6120b);
                }
            }
            this.f6119a.m36515a(true);
        }
    }

    /* renamed from: a */
    public static ArrayMap<ViewGroup, ArrayList<Transition>> m36493a() {
        ArrayMap<ViewGroup, ArrayList<Transition>> arrayMap;
        WeakReference<ArrayMap<ViewGroup, ArrayList<Transition>>> weakReference = f6115b.get();
        if (weakReference != null && (arrayMap = weakReference.get()) != null) {
            return arrayMap;
        }
        ArrayMap<ViewGroup, ArrayList<Transition>> arrayMap2 = new ArrayMap<>();
        f6115b.set(new WeakReference<>(arrayMap2));
        return arrayMap2;
    }

    /* renamed from: b */
    public static void m36490b(ViewGroup viewGroup, Transition transition) {
        if (transition != null && viewGroup != null) {
            MultiListener multiListener = new MultiListener(transition, viewGroup);
            viewGroup.addOnAttachStateChangeListener(multiListener);
            viewGroup.getViewTreeObserver().addOnPreDrawListener(multiListener);
        }
    }

    /* renamed from: c */
    public static void m36489c(ViewGroup viewGroup, Transition transition) {
        ArrayList<Transition> arrayList = m36493a().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            Iterator<Transition> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().mo36471c(viewGroup);
            }
        }
        if (transition != null) {
            transition.m36524a(viewGroup, true);
        }
        Scene a = Scene.m36539a(viewGroup);
        if (a != null) {
            a.m36540a();
        }
    }

    /* renamed from: a */
    public static void m36492a(@NonNull ViewGroup viewGroup) {
        m36491a(viewGroup, null);
    }

    /* renamed from: a */
    public static void m36491a(@NonNull ViewGroup viewGroup, @Nullable Transition transition) {
        if (!f6116c.contains(viewGroup) && ViewCompat.m39666K(viewGroup)) {
            f6116c.add(viewGroup);
            if (transition == null) {
                transition = f6114a;
            }
            Transition clone = transition.clone();
            m36489c(viewGroup, clone);
            Scene.m36538a(viewGroup, null);
            m36490b(viewGroup, clone);
        }
    }
}
