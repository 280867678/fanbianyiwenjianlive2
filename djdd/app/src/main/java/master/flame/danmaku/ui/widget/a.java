package master.flame.danmaku.ui.widget;

import android.graphics.RectF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import e.a.a.c.f;
import e.a.a.d.b.d;
import e.a.a.d.b.m;

/* compiled from: DanmakuTouchHelper.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private final GestureDetector f12909a;

    /* renamed from: b  reason: collision with root package name */
    private f f12910b;

    /* renamed from: d  reason: collision with root package name */
    private float f12912d;

    /* renamed from: e  reason: collision with root package name */
    private float f12913e;

    /* renamed from: f  reason: collision with root package name */
    private final GestureDetector.OnGestureListener f12914f = new C0348a();

    /* renamed from: c  reason: collision with root package name */
    private RectF f12911c = new RectF();

    /* compiled from: DanmakuTouchHelper.java */
    /* renamed from: master.flame.danmaku.ui.widget.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0348a extends GestureDetector.SimpleOnGestureListener {
        C0348a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            if (a.this.f12910b == null || a.this.f12910b.getOnDanmakuClickListener() == null) {
                return false;
            }
            a aVar = a.this;
            aVar.f12912d = aVar.f12910b.getXOff();
            a aVar2 = a.this;
            aVar2.f12913e = aVar2.f12910b.getYOff();
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            if (a.this.f12910b.getOnDanmakuClickListener() != null) {
                a aVar = a.this;
                aVar.f12912d = aVar.f12910b.getXOff();
                a aVar2 = a.this;
                aVar2.f12913e = aVar2.f12910b.getYOff();
                m a2 = a.this.a(motionEvent.getX(), motionEvent.getY());
                if (a2 != null && !a2.isEmpty()) {
                    a.this.a(a2, true);
                }
            }
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            m a2 = a.this.a(motionEvent.getX(), motionEvent.getY());
            boolean z = false;
            if (a2 != null && !a2.isEmpty()) {
                z = a.this.a(a2, false);
            }
            return !z ? a.this.a() : z;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DanmakuTouchHelper.java */
    /* loaded from: classes.dex */
    public class b extends m.c<d> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ float f12916a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ float f12917b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ m f12918c;

        b(float f2, float f3, m mVar) {
            this.f12916a = f2;
            this.f12917b = f3;
            this.f12918c = mVar;
        }

        public int a(d dVar) {
            if (dVar == null) {
                return 0;
            }
            a.this.f12911c.set(dVar.f(), dVar.j(), dVar.g(), dVar.c());
            if (!a.this.f12911c.intersect(this.f12916a - a.this.f12912d, this.f12917b - a.this.f12913e, this.f12916a + a.this.f12912d, this.f12917b + a.this.f12913e)) {
                return 0;
            }
            this.f12918c.b(dVar);
            return 0;
        }
    }

    private a(f fVar) {
        this.f12910b = fVar;
        this.f12909a = new GestureDetector(((View) fVar).getContext(), this.f12914f);
    }

    public static synchronized a a(f fVar) {
        a aVar;
        synchronized (a.class) {
            aVar = new a(fVar);
        }
        return aVar;
    }

    public boolean a(MotionEvent motionEvent) {
        return this.f12909a.onTouchEvent(motionEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(m mVar, boolean z) {
        f.a onDanmakuClickListener = this.f12910b.getOnDanmakuClickListener();
        if (onDanmakuClickListener == null) {
            return false;
        }
        if (z) {
            return onDanmakuClickListener.b(mVar);
        }
        return onDanmakuClickListener.a(mVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a() {
        f.a onDanmakuClickListener = this.f12910b.getOnDanmakuClickListener();
        if (onDanmakuClickListener != null) {
            return onDanmakuClickListener.a(this.f12910b);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public m a(float f2, float f3) {
        e.a.a.d.b.s.f fVar = new e.a.a.d.b.s.f();
        this.f12911c.setEmpty();
        m currentVisibleDanmakus = this.f12910b.getCurrentVisibleDanmakus();
        if (currentVisibleDanmakus != null && !currentVisibleDanmakus.isEmpty()) {
            currentVisibleDanmakus.b(new b(f2, f3, fVar));
        }
        return fVar;
    }
}
