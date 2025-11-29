package p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.ui.widget;

import android.graphics.RectF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.IDanmakuView;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.IDanmakus;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.Danmakus;

/* renamed from: e.t.a.h.f.k.n.a.a.a.c.a.a */
/* loaded from: classes2.dex */
public class DanmakuTouchHelper {

    /* renamed from: a */
    public final GestureDetector f19579a;

    /* renamed from: b */
    public IDanmakuView f19580b;

    /* renamed from: d */
    public float f19582d;

    /* renamed from: e */
    public float f19583e;

    /* renamed from: f */
    public final GestureDetector.OnGestureListener f19584f = new C5886a();

    /* renamed from: c */
    public RectF f19581c = new RectF();

    /* compiled from: DanmakuTouchHelper.java */
    /* renamed from: e.t.a.h.f.k.n.a.a.a.c.a.a$a */
    /* loaded from: classes2.dex */
    public class C5886a extends GestureDetector.SimpleOnGestureListener {
        public C5886a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            if (DanmakuTouchHelper.this.f19580b == null || DanmakuTouchHelper.this.f19580b.getOnDanmakuClickListener() == null) {
                return false;
            }
            DanmakuTouchHelper aVar = DanmakuTouchHelper.this;
            aVar.f19582d = aVar.f19580b.getXOff();
            DanmakuTouchHelper aVar2 = DanmakuTouchHelper.this;
            aVar2.f19583e = aVar2.f19580b.getYOff();
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            if (DanmakuTouchHelper.this.f19580b.getOnDanmakuClickListener() != null) {
                DanmakuTouchHelper aVar = DanmakuTouchHelper.this;
                aVar.f19582d = aVar.f19580b.getXOff();
                DanmakuTouchHelper aVar2 = DanmakuTouchHelper.this;
                aVar2.f19583e = aVar2.f19580b.getYOff();
                IDanmakus a = DanmakuTouchHelper.this.m2233a(motionEvent.getX(), motionEvent.getY());
                if (a != null && !a.isEmpty()) {
                    DanmakuTouchHelper.this.m2230a(a, true);
                }
            }
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            IDanmakus a = DanmakuTouchHelper.this.m2233a(motionEvent.getX(), motionEvent.getY());
            boolean z = false;
            if (a != null && !a.isEmpty()) {
                z = DanmakuTouchHelper.this.m2230a(a, false);
            }
            return !z ? DanmakuTouchHelper.this.m2234a() : z;
        }
    }

    /* compiled from: DanmakuTouchHelper.java */
    /* renamed from: e.t.a.h.f.k.n.a.a.a.c.a.a$b */
    /* loaded from: classes2.dex */
    public class C5887b extends IDanmakus.AbstractC5860c<BaseDanmaku> {

        /* renamed from: a */
        public final /* synthetic */ float f19586a;

        /* renamed from: b */
        public final /* synthetic */ float f19587b;

        /* renamed from: c */
        public final /* synthetic */ IDanmakus f19588c;

        public C5887b(float f, float f2, IDanmakus lVar) {
            this.f19586a = f;
            this.f19587b = f2;
            this.f19588c = lVar;
        }

        /* renamed from: a */
        public int mo2219a(BaseDanmaku dVar) {
            if (dVar == null) {
                return 0;
            }
            DanmakuTouchHelper.this.f19581c.set(dVar.mo2423f(), dVar.mo2421j(), dVar.mo2422g(), dVar.mo2424c());
            if (!DanmakuTouchHelper.this.f19581c.intersect(this.f19586a - DanmakuTouchHelper.this.f19582d, this.f19587b - DanmakuTouchHelper.this.f19583e, this.f19586a + DanmakuTouchHelper.this.f19582d, this.f19587b + DanmakuTouchHelper.this.f19583e)) {
                return 0;
            }
            this.f19588c.mo2327c(dVar);
            return 0;
        }
    }

    public DanmakuTouchHelper(IDanmakuView fVar) {
        this.f19580b = fVar;
        this.f19579a = new GestureDetector(((View) fVar).getContext(), this.f19584f);
    }

    /* renamed from: a */
    public static synchronized DanmakuTouchHelper m2231a(IDanmakuView fVar) {
        DanmakuTouchHelper aVar;
        synchronized (DanmakuTouchHelper.class) {
            aVar = new DanmakuTouchHelper(fVar);
        }
        return aVar;
    }

    /* renamed from: a */
    public boolean m2232a(MotionEvent motionEvent) {
        return this.f19579a.onTouchEvent(motionEvent);
    }

    /* renamed from: a */
    public final boolean m2230a(IDanmakus lVar, boolean z) {
        IDanmakuView.AbstractC5855a onDanmakuClickListener = this.f19580b.getOnDanmakuClickListener();
        if (onDanmakuClickListener == null) {
            return false;
        }
        if (z) {
            return onDanmakuClickListener.mo2503a(lVar);
        }
        return onDanmakuClickListener.mo2502b(lVar);
    }

    /* renamed from: a */
    public final boolean m2234a() {
        IDanmakuView.AbstractC5855a onDanmakuClickListener = this.f19580b.getOnDanmakuClickListener();
        if (onDanmakuClickListener != null) {
            return onDanmakuClickListener.mo2504a(this.f19580b);
        }
        return false;
    }

    /* renamed from: a */
    public final IDanmakus m2233a(float f, float f2) {
        Danmakus eVar = new Danmakus();
        this.f19581c.setEmpty();
        IDanmakus currentVisibleDanmakus = this.f19580b.getCurrentVisibleDanmakus();
        if (currentVisibleDanmakus != null && !currentVisibleDanmakus.isEmpty()) {
            currentVisibleDanmakus.mo2330b(new C5887b(f, f2, eVar));
        }
        return eVar;
    }
}
