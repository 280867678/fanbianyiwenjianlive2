package a.b.u.a;

import android.graphics.Point;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: DragStartHelper.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private final View f307a;

    /* renamed from: b  reason: collision with root package name */
    private final c f308b;

    /* renamed from: c  reason: collision with root package name */
    private int f309c;

    /* renamed from: d  reason: collision with root package name */
    private int f310d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f311e;

    /* renamed from: f  reason: collision with root package name */
    private final View.OnLongClickListener f312f = new a();

    /* renamed from: g  reason: collision with root package name */
    private final View.OnTouchListener f313g = new View$OnTouchListenerC0018b();

    /* compiled from: DragStartHelper.java */
    /* loaded from: classes.dex */
    class a implements View.OnLongClickListener {
        a() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            return b.this.a(view);
        }
    }

    /* compiled from: DragStartHelper.java */
    /* renamed from: a.b.u.a.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class View$OnTouchListenerC0018b implements View.OnTouchListener {
        View$OnTouchListenerC0018b() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return b.this.a(view, motionEvent);
        }
    }

    /* compiled from: DragStartHelper.java */
    /* loaded from: classes.dex */
    public interface c {
        boolean a(View view, b bVar);
    }

    public b(View view, c cVar) {
        this.f307a = view;
        this.f308b = cVar;
    }

    public void a() {
        this.f307a.setOnLongClickListener(this.f312f);
        this.f307a.setOnTouchListener(this.f313g);
    }

    public void b() {
        this.f307a.setOnLongClickListener(null);
        this.f307a.setOnTouchListener(null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0018, code lost:
        if (r2 != 3) goto L_0x004f;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(android.view.View r7, android.view.MotionEvent r8) {
        /*
            r6 = this;
            float r0 = r8.getX()
            int r0 = (int) r0
            float r1 = r8.getY()
            int r1 = (int) r1
            int r2 = r8.getAction()
            r3 = 0
            if (r2 == 0) goto L_0x004b
            r4 = 1
            if (r2 == r4) goto L_0x0048
            r5 = 2
            if (r2 == r5) goto L_0x001b
            r7 = 3
            if (r2 == r7) goto L_0x0048
            goto L_0x004f
        L_0x001b:
            r2 = 8194(0x2002, float:1.1482E-41)
            boolean r2 = android.support.v4.view.n.f(r8, r2)
            if (r2 == 0) goto L_0x004f
            int r8 = r8.getButtonState()
            r8 = r8 & r4
            if (r8 != 0) goto L_0x002b
            goto L_0x004f
        L_0x002b:
            boolean r8 = r6.f311e
            if (r8 == 0) goto L_0x0030
            goto L_0x004f
        L_0x0030:
            int r8 = r6.f309c
            if (r8 != r0) goto L_0x0039
            int r8 = r6.f310d
            if (r8 != r1) goto L_0x0039
            goto L_0x004f
        L_0x0039:
            r6.f309c = r0
            r6.f310d = r1
            a.b.u.a.b$c r8 = r6.f308b
            boolean r7 = r8.a(r7, r6)
            r6.f311e = r7
            boolean r7 = r6.f311e
            return r7
        L_0x0048:
            r6.f311e = r3
            goto L_0x004f
        L_0x004b:
            r6.f309c = r0
            r6.f310d = r1
        L_0x004f:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: a.b.u.a.b.a(android.view.View, android.view.MotionEvent):boolean");
    }

    public boolean a(View view) {
        return this.f308b.a(view, this);
    }

    public void a(Point point) {
        point.set(this.f309c, this.f310d);
    }
}
