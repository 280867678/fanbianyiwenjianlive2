package e.t.a.h.f.k.n.a.a.a.c.a;

import android.graphics.RectF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import e.t.a.h.f.k.n.a.a.a.a.f;
import e.t.a.h.f.k.n.a.a.a.b.a.d;
import e.t.a.h.f.k.n.a.a.a.b.a.l;
import e.t.a.h.f.k.n.a.a.a.b.a.r.e;

/* compiled from: DanmakuTouchHelper.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public final GestureDetector f13519a;

    /* renamed from: b  reason: collision with root package name */
    public f f13520b;

    /* renamed from: d  reason: collision with root package name */
    public float f13522d;

    /* renamed from: e  reason: collision with root package name */
    public float f13523e;

    /* renamed from: f  reason: collision with root package name */
    public final GestureDetector.OnGestureListener f13524f = new C0153a();

    /* renamed from: c  reason: collision with root package name */
    public RectF f13521c = new RectF();

    /* compiled from: DanmakuTouchHelper.java */
    /* renamed from: e.t.a.h.f.k.n.a.a.a.c.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class C0153a extends GestureDetector.SimpleOnGestureListener {
        public C0153a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            if (a.this.f13520b == null || a.this.f13520b.getOnDanmakuClickListener() == null) {
                return false;
            }
            a aVar = a.this;
            aVar.f13522d = aVar.f13520b.getXOff();
            a aVar2 = a.this;
            aVar2.f13523e = aVar2.f13520b.getYOff();
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            if (a.this.f13520b.getOnDanmakuClickListener() != null) {
                a aVar = a.this;
                aVar.f13522d = aVar.f13520b.getXOff();
                a aVar2 = a.this;
                aVar2.f13523e = aVar2.f13520b.getYOff();
                l a2 = a.this.a(motionEvent.getX(), motionEvent.getY());
                if (a2 != null && !a2.isEmpty()) {
                    a.this.a(a2, true);
                }
            }
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            l a2 = a.this.a(motionEvent.getX(), motionEvent.getY());
            boolean z = false;
            if (a2 != null && !a2.isEmpty()) {
                z = a.this.a(a2, false);
            }
            return !z ? a.this.a() : z;
        }
    }

    /* compiled from: DanmakuTouchHelper.java */
    /* loaded from: classes2.dex */
    public class b extends l.c<d> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ float f13526a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ float f13527b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ l f13528c;

        public b(float f2, float f3, l lVar) {
            this.f13526a = f2;
            this.f13527b = f3;
            this.f13528c = lVar;
        }

        public int a(d dVar) {
            if (dVar == null) {
                return 0;
            }
            a.this.f13521c.set(dVar.f(), dVar.j(), dVar.g(), dVar.c());
            if (!a.this.f13521c.intersect(this.f13526a - a.this.f13522d, this.f13527b - a.this.f13523e, this.f13526a + a.this.f13522d, this.f13527b + a.this.f13523e)) {
                return 0;
            }
            this.f13528c.c(dVar);
            return 0;
        }
    }

    public a(f fVar) {
        this.f13520b = fVar;
        this.f13519a = new GestureDetector(((View) fVar).getContext(), this.f13524f);
    }

    public static synchronized a a(f fVar) {
        a aVar;
        synchronized (a.class) {
            aVar = new a(fVar);
        }
        return aVar;
    }

    public boolean a(MotionEvent motionEvent) {
        return this.f13519a.onTouchEvent(motionEvent);
    }

    public final boolean a(l lVar, boolean z) {
        f.a onDanmakuClickListener = this.f13520b.getOnDanmakuClickListener();
        if (onDanmakuClickListener == null) {
            return false;
        }
        if (z) {
            return onDanmakuClickListener.a(lVar);
        }
        return onDanmakuClickListener.b(lVar);
    }

    public final boolean a() {
        f.a onDanmakuClickListener = this.f13520b.getOnDanmakuClickListener();
        if (onDanmakuClickListener != null) {
            return onDanmakuClickListener.a(this.f13520b);
        }
        return false;
    }

    public final l a(float f2, float f3) {
        e eVar = new e();
        this.f13521c.setEmpty();
        l currentVisibleDanmakus = this.f13520b.getCurrentVisibleDanmakus();
        if (currentVisibleDanmakus != null && !currentVisibleDanmakus.isEmpty()) {
            currentVisibleDanmakus.b(new b(f2, f3, eVar));
        }
        return eVar;
    }
}
