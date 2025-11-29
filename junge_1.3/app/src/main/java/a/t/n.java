package a.t;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class n {

    /* renamed from: a  reason: collision with root package name */
    public static j f1441a = new b();

    /* renamed from: b  reason: collision with root package name */
    public static ThreadLocal<WeakReference<a.e.a<ViewGroup, ArrayList<j>>>> f1442b = new ThreadLocal<>();

    /* renamed from: c  reason: collision with root package name */
    public static ArrayList<ViewGroup> f1443c = new ArrayList<>();

    /* loaded from: classes.dex */
    public static class a implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

        /* renamed from: b  reason: collision with root package name */
        public j f1444b;

        /* renamed from: c  reason: collision with root package name */
        public ViewGroup f1445c;

        /* renamed from: a.t.n$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class C0031a extends m {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ a.e.a f1446a;

            public C0031a(a.e.a aVar) {
                this.f1446a = aVar;
            }

            @Override // a.t.j.d
            public void e(j jVar) {
                ((ArrayList) this.f1446a.get(a.this.f1445c)).remove(jVar);
                jVar.v(this);
            }
        }

        public a(j jVar, ViewGroup viewGroup) {
            this.f1444b = jVar;
            this.f1445c = viewGroup;
        }

        /* JADX WARN: Removed duplicated region for block: B:103:0x021a  */
        /* JADX WARN: Removed duplicated region for block: B:109:0x0244  */
        /* JADX WARN: Removed duplicated region for block: B:138:0x01f4 A[EDGE_INSN: B:138:0x01f4->B:93:0x01f4 ?: BREAK  , SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:14:0x005c  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x009f  */
        /* JADX WARN: Removed duplicated region for block: B:96:0x01f9  */
        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean onPreDraw() {
            /*
                Method dump skipped, instructions count: 694
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: a.t.n.a.onPreDraw():boolean");
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            this.f1445c.getViewTreeObserver().removeOnPreDrawListener(this);
            this.f1445c.removeOnAttachStateChangeListener(this);
            n.f1443c.remove(this.f1445c);
            ArrayList<j> arrayList = n.a().get(this.f1445c);
            if (arrayList != null && arrayList.size() > 0) {
                Iterator<j> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().x(this.f1445c);
                }
            }
            this.f1444b.i(true);
        }
    }

    public static a.e.a<ViewGroup, ArrayList<j>> a() {
        a.e.a<ViewGroup, ArrayList<j>> aVar;
        WeakReference<a.e.a<ViewGroup, ArrayList<j>>> weakReference = f1442b.get();
        if (weakReference != null && (aVar = weakReference.get()) != null) {
            return aVar;
        }
        a.e.a<ViewGroup, ArrayList<j>> aVar2 = new a.e.a<>();
        f1442b.set(new WeakReference<>(aVar2));
        return aVar2;
    }
}
