package android.support.p014d;

import android.support.p025v4.p033f.ArrayMap;
import android.support.p025v4.view.ViewCompat;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: android.support.d.o */
/* loaded from: classes.dex */
public class TransitionManager {

    /* renamed from: b */
    private static Transition f789b = new AutoTransition();

    /* renamed from: c */
    private static ThreadLocal<WeakReference<ArrayMap<ViewGroup, ArrayList<Transition>>>> f790c = new ThreadLocal<>();

    /* renamed from: a */
    static ArrayList<ViewGroup> f788a = new ArrayList<>();

    /* renamed from: a */
    static ArrayMap<ViewGroup, ArrayList<Transition>> m25707a() {
        ArrayMap<ViewGroup, ArrayList<Transition>> aVar;
        WeakReference<ArrayMap<ViewGroup, ArrayList<Transition>>> weakReference = f790c.get();
        if (weakReference != null && (aVar = weakReference.get()) != null) {
            return aVar;
        }
        ArrayMap<ViewGroup, ArrayList<Transition>> aVar2 = new ArrayMap<>();
        f790c.set(new WeakReference<>(aVar2));
        return aVar2;
    }

    /* renamed from: b */
    private static void m25705b(ViewGroup viewGroup, Transition mVar) {
        if (mVar != null && viewGroup != null) {
            View$OnAttachStateChangeListenerC0096a aVar = new View$OnAttachStateChangeListenerC0096a(mVar, viewGroup);
            viewGroup.addOnAttachStateChangeListener(aVar);
            viewGroup.getViewTreeObserver().addOnPreDrawListener(aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TransitionManager.java */
    /* renamed from: android.support.d.o$a */
    /* loaded from: classes.dex */
    public static class View$OnAttachStateChangeListenerC0096a implements View.OnAttachStateChangeListener, ViewTreeObserver.OnPreDrawListener {

        /* renamed from: a */
        Transition f791a;

        /* renamed from: b */
        ViewGroup f792b;

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        View$OnAttachStateChangeListenerC0096a(Transition mVar, ViewGroup viewGroup) {
            this.f791a = mVar;
            this.f792b = viewGroup;
        }

        /* renamed from: a */
        private void m25703a() {
            this.f792b.getViewTreeObserver().removeOnPreDrawListener(this);
            this.f792b.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            m25703a();
            TransitionManager.f788a.remove(this.f792b);
            ArrayList<Transition> arrayList = TransitionManager.m25707a().get(this.f792b);
            if (arrayList != null && arrayList.size() > 0) {
                Iterator<Transition> it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    it2.next().mo25674e(this.f792b);
                }
            }
            this.f791a.m25728a(true);
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            m25703a();
            if (!TransitionManager.f788a.remove(this.f792b)) {
                return true;
            }
            final ArrayMap<ViewGroup, ArrayList<Transition>> a = TransitionManager.m25707a();
            ArrayList<Transition> arrayList = a.get(this.f792b);
            ArrayList arrayList2 = null;
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                a.put(this.f792b, arrayList);
            } else if (arrayList.size() > 0) {
                arrayList2 = new ArrayList(arrayList);
            }
            arrayList.add(this.f791a);
            this.f791a.mo25694a(new TransitionListenerAdapter() { // from class: android.support.d.o.a.1
                @Override // android.support.p014d.TransitionListenerAdapter, android.support.p014d.Transition.AbstractC0095c
                /* renamed from: a */
                public void mo25668a(Transition mVar) {
                    ((ArrayList) a.get(View$OnAttachStateChangeListenerC0096a.this.f792b)).remove(mVar);
                }
            });
            this.f791a.m25729a(this.f792b, false);
            if (arrayList2 != null) {
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    ((Transition) it2.next()).mo25674e(this.f792b);
                }
            }
            this.f791a.m25731a(this.f792b);
            return true;
        }
    }

    /* renamed from: c */
    private static void m25704c(ViewGroup viewGroup, Transition mVar) {
        ArrayList<Transition> arrayList = m25707a().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            Iterator<Transition> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                it2.next().mo25676d(viewGroup);
            }
        }
        if (mVar != null) {
            mVar.m25729a(viewGroup, true);
        }
        Scene a = Scene.m25746a(viewGroup);
        if (a != null) {
            a.m25747a();
        }
    }

    /* renamed from: a */
    public static void m25706a(ViewGroup viewGroup, Transition mVar) {
        if (!f788a.contains(viewGroup) && ViewCompat.m23651w(viewGroup)) {
            f788a.add(viewGroup);
            if (mVar == null) {
                mVar = f789b;
            }
            Transition o = mVar.clone();
            m25704c(viewGroup, o);
            Scene.m25745a(viewGroup, null);
            m25705b(viewGroup, o);
        }
    }
}
