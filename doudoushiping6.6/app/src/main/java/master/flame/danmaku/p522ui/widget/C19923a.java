package master.flame.danmaku.p522ui.widget;

import android.graphics.RectF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import master.flame.danmaku.danmaku.model.AbstractC19894d;
import master.flame.danmaku.danmaku.model.AbstractC19903m;
import master.flame.danmaku.danmaku.model.android.C19884e;
import master.flame.danmaku.p514a.AbstractC19833f;

/* renamed from: master.flame.danmaku.ui.widget.a */
/* loaded from: classes.dex */
public class C19923a {

    /* renamed from: a */
    private final GestureDetector f61061a;

    /* renamed from: b */
    private AbstractC19833f f61062b;

    /* renamed from: d */
    private float f61064d;

    /* renamed from: e */
    private float f61065e;

    /* renamed from: f */
    private final GestureDetector.OnGestureListener f61066f = new GestureDetector.SimpleOnGestureListener() { // from class: master.flame.danmaku.ui.widget.a.1
        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            if (C19923a.this.f61062b == null || C19923a.this.f61062b.getOnDanmakuClickListener() == null) {
                return false;
            }
            C19923a aVar = C19923a.this;
            aVar.f61064d = aVar.f61062b.getXOff();
            C19923a aVar2 = C19923a.this;
            aVar2.f61065e = aVar2.f61062b.getYOff();
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            AbstractC19903m a = C19923a.this.m8734a(motionEvent.getX(), motionEvent.getY());
            boolean z = false;
            if (a != null && !a.mo8866e()) {
                z = C19923a.this.m8731a(a, false);
            }
            return !z ? C19923a.this.m8735a() : z;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            if (C19923a.this.f61062b.getOnDanmakuClickListener() != null) {
                C19923a aVar = C19923a.this;
                aVar.f61064d = aVar.f61062b.getXOff();
                C19923a aVar2 = C19923a.this;
                aVar2.f61065e = aVar2.f61062b.getYOff();
                AbstractC19903m a = C19923a.this.m8734a(motionEvent.getX(), motionEvent.getY());
                if (a != null && !a.mo8866e()) {
                    C19923a.this.m8731a(a, true);
                }
            }
        }
    };

    /* renamed from: c */
    private RectF f61063c = new RectF();

    private C19923a(AbstractC19833f fVar) {
        this.f61062b = fVar;
        this.f61061a = new GestureDetector(((View) fVar).getContext(), this.f61066f);
    }

    /* renamed from: a */
    public static synchronized C19923a m8732a(AbstractC19833f fVar) {
        C19923a aVar;
        synchronized (C19923a.class) {
            aVar = new C19923a(fVar);
        }
        return aVar;
    }

    /* renamed from: a */
    public boolean m8733a(MotionEvent motionEvent) {
        return this.f61061a.onTouchEvent(motionEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m8731a(AbstractC19903m mVar, boolean z) {
        AbstractC19833f.AbstractC19834a onDanmakuClickListener = this.f61062b.getOnDanmakuClickListener();
        if (onDanmakuClickListener == null) {
            return false;
        }
        if (z) {
            return onDanmakuClickListener.onDanmakuLongClick(mVar);
        }
        return onDanmakuClickListener.onDanmakuClick(mVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m8735a() {
        AbstractC19833f.AbstractC19834a onDanmakuClickListener = this.f61062b.getOnDanmakuClickListener();
        if (onDanmakuClickListener != null) {
            return onDanmakuClickListener.onViewClick(this.f61062b);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public AbstractC19903m m8734a(final float f, final float f2) {
        final C19884e eVar = new C19884e();
        this.f61063c.setEmpty();
        AbstractC19903m currentVisibleDanmakus = this.f61062b.getCurrentVisibleDanmakus();
        if (currentVisibleDanmakus != null && !currentVisibleDanmakus.mo8866e()) {
            currentVisibleDanmakus.mo8875a(new AbstractC19903m.AbstractC19906c<AbstractC19894d>() { // from class: master.flame.danmaku.ui.widget.a.2
                /* renamed from: a */
                public int mo8721a(AbstractC19894d dVar) {
                    if (dVar == null) {
                        return 0;
                    }
                    C19923a.this.f61063c.set(dVar.mo8816k(), dVar.mo8815l(), dVar.mo8814m(), dVar.mo8813n());
                    if (!C19923a.this.f61063c.intersect(f - C19923a.this.f61064d, f2 - C19923a.this.f61065e, f + C19923a.this.f61064d, f2 + C19923a.this.f61065e)) {
                        return 0;
                    }
                    eVar.mo8876a(dVar);
                    return 0;
                }
            });
        }
        return eVar;
    }
}
