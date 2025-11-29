package android.support.p016h.p017a;

import android.graphics.Point;
import android.view.MotionEvent;
import android.view.View;

/* renamed from: android.support.h.a.b */
/* loaded from: classes2.dex */
public class C0510b {

    /* renamed from: a */
    private final View f2296a;

    /* renamed from: b */
    private final AbstractC0513a f2297b;

    /* renamed from: c */
    private int f2298c;

    /* renamed from: d */
    private int f2299d;

    /* renamed from: e */
    private boolean f2300e;

    /* renamed from: f */
    private final View.OnLongClickListener f2301f = new View.OnLongClickListener() { // from class: android.support.h.a.b.1
        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            return C0510b.this.m70918a(view);
        }
    };

    /* renamed from: g */
    private final View.OnTouchListener f2302g = new View.OnTouchListener() { // from class: android.support.h.a.b.2
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return C0510b.this.m70917a(view, motionEvent);
        }
    };

    /* renamed from: android.support.h.a.b$a */
    /* loaded from: classes3.dex */
    public interface AbstractC0513a {
        /* renamed from: a */
        boolean m70915a(View view, C0510b bVar);
    }

    public C0510b(View view, AbstractC0513a aVar) {
        this.f2296a = view;
        this.f2297b = aVar;
    }

    /* renamed from: a */
    public void m70920a() {
        this.f2296a.setOnLongClickListener(this.f2301f);
        this.f2296a.setOnTouchListener(this.f2302g);
    }

    /* renamed from: b */
    public void m70916b() {
        this.f2296a.setOnLongClickListener(null);
        this.f2296a.setOnTouchListener(null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0018, code lost:
        if (r2 != 3) goto L24;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m70917a(android.view.View r7, android.view.MotionEvent r8) {
        /*
            r6 = this;
            float r0 = r8.getX()
            int r0 = (int) r0
            float r1 = r8.getY()
            int r1 = (int) r1
            int r2 = r8.getAction()
            r3 = 0
            if (r2 == 0) goto L4b
            r4 = 1
            if (r2 == r4) goto L48
            r5 = 2
            if (r2 == r5) goto L1b
            r7 = 3
            if (r2 == r7) goto L48
            goto L4f
        L1b:
            r2 = 8194(0x2002, float:1.1482E-41)
            boolean r2 = android.support.p019v4.view.MotionEventCompat.isFromSource(r8, r2)
            if (r2 == 0) goto L4f
            int r8 = r8.getButtonState()
            r8 = r8 & r4
            if (r8 != 0) goto L2b
            goto L4f
        L2b:
            boolean r8 = r6.f2300e
            if (r8 == 0) goto L30
            goto L4f
        L30:
            int r8 = r6.f2298c
            if (r8 != r0) goto L39
            int r8 = r6.f2299d
            if (r8 != r1) goto L39
            goto L4f
        L39:
            r6.f2298c = r0
            r6.f2299d = r1
            android.support.h.a.b$a r8 = r6.f2297b
            boolean r7 = r8.m70915a(r7, r6)
            r6.f2300e = r7
            boolean r7 = r6.f2300e
            return r7
        L48:
            r6.f2300e = r3
            goto L4f
        L4b:
            r6.f2298c = r0
            r6.f2299d = r1
        L4f:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.p016h.p017a.C0510b.m70917a(android.view.View, android.view.MotionEvent):boolean");
    }

    /* renamed from: a */
    public boolean m70918a(View view) {
        return this.f2297b.m70915a(view, this);
    }

    /* renamed from: a */
    public void m70919a(Point point) {
        point.set(this.f2298c, this.f2299d);
    }
}
