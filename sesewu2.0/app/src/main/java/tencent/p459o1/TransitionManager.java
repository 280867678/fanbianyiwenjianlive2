package tencent.p459o1;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.qq.ssw6.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p458o0.ViewCompat;
import tencent.p643u.ArrayMap;

/* renamed from: tencent.o1.l */
/* loaded from: classes.dex */
public class TransitionManager {

    /* renamed from: a */
    public static AbstractC3628h f15381a = new AutoTransition();

    /* renamed from: b */
    public static ThreadLocal<WeakReference<ArrayMap<ViewGroup, ArrayList<AbstractC3628h>>>> f15382b = new ThreadLocal<>();

    /* renamed from: c */
    public static ArrayList<ViewGroup> f15383c = new ArrayList<>();

    /* compiled from: TransitionManager.java */
    /* renamed from: tencent.o1.l$a */
    /* loaded from: classes.dex */
    public static class ViewTreeObserver$OnPreDrawListenerC3635a implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

        /* renamed from: a */
        public AbstractC3628h f15384a;

        /* renamed from: b */
        public ViewGroup f15385b;

        /* compiled from: TransitionManager.java */
        /* renamed from: tencent.o1.l$a$a */
        /* loaded from: classes.dex */
        public class C3636a extends TransitionListenerAdapter {

            /* renamed from: a */
            public final /* synthetic */ ArrayMap f15386a;

            public C3636a(ArrayMap aVar) {
                this.f15386a = aVar;
            }

            @Override // tencent.p459o1.AbstractC3628h.AbstractC3632d
            /* renamed from: e */
            public void mo6435e(AbstractC3628h hVar) {
                ((ArrayList) this.f15386a.get(ViewTreeObserver$OnPreDrawListenerC3635a.this.f15385b)).remove(hVar);
                hVar.mo6454v(this);
            }
        }

        public ViewTreeObserver$OnPreDrawListenerC3635a(AbstractC3628h hVar, ViewGroup viewGroup) {
            this.f15384a = hVar;
            this.f15385b = viewGroup;
        }

        /* JADX WARN: Removed duplicated region for block: B:100:0x0215  */
        /* JADX WARN: Removed duplicated region for block: B:106:0x0242  */
        /* JADX WARN: Removed duplicated region for block: B:135:0x01ef A[EDGE_INSN: B:135:0x01ef->B:90:0x01ef ?: BREAK  , SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:14:0x005c  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x009f  */
        /* JADX WARN: Removed duplicated region for block: B:93:0x01f4  */
        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean onPreDraw() {
            /*
                Method dump skipped, instructions count: 692
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: tencent.p459o1.TransitionManager.ViewTreeObserver$OnPreDrawListenerC3635a.onPreDraw():boolean");
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            this.f15385b.getViewTreeObserver().removeOnPreDrawListener(this);
            this.f15385b.removeOnAttachStateChangeListener(this);
            TransitionManager.f15383c.remove(this.f15385b);
            ArrayList<AbstractC3628h> arrayList = TransitionManager.m6474b().get(this.f15385b);
            if (arrayList != null && arrayList.size() > 0) {
                Iterator<AbstractC3628h> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().mo6452x(this.f15385b);
                }
            }
            this.f15384a.m6487i(true);
        }
    }

    /* renamed from: a */
    public static void m6475a(ViewGroup viewGroup, AbstractC3628h hVar) {
        if (!f15383c.contains(viewGroup)) {
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            if (viewGroup.isLaidOut()) {
                f15383c.add(viewGroup);
                if (hVar == null) {
                    hVar = f15381a;
                }
                AbstractC3628h j = hVar.clone();
                ArrayList<AbstractC3628h> orDefault = m6474b().getOrDefault(viewGroup, null);
                if (orDefault != null && orDefault.size() > 0) {
                    Iterator<AbstractC3628h> it = orDefault.iterator();
                    while (it.hasNext()) {
                        it.next().mo6455u(viewGroup);
                    }
                }
                if (j != null) {
                    j.m6488h(viewGroup, true);
                }
                if (((Scene) viewGroup.getTag(R.id.transition_current_scene)) == null) {
                    viewGroup.setTag(R.id.transition_current_scene, null);
                    if (j != null) {
                        ViewTreeObserver$OnPreDrawListenerC3635a aVar = new ViewTreeObserver$OnPreDrawListenerC3635a(j, viewGroup);
                        viewGroup.addOnAttachStateChangeListener(aVar);
                        viewGroup.getViewTreeObserver().addOnPreDrawListener(aVar);
                        return;
                    }
                    return;
                }
                throw null;
            }
        }
    }

    /* renamed from: b */
    public static ArrayMap<ViewGroup, ArrayList<AbstractC3628h>> m6474b() {
        ArrayMap<ViewGroup, ArrayList<AbstractC3628h>> aVar;
        WeakReference<ArrayMap<ViewGroup, ArrayList<AbstractC3628h>>> weakReference = f15382b.get();
        if (weakReference != null && (aVar = weakReference.get()) != null) {
            return aVar;
        }
        ArrayMap<ViewGroup, ArrayList<AbstractC3628h>> aVar2 = new ArrayMap<>();
        f15382b.set(new WeakReference<>(aVar2));
        return aVar2;
    }
}
