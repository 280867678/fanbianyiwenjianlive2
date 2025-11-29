package d.b.a.u.k;

import a.b.a.g0;
import a.b.a.h0;
import a.b.a.i;
import a.b.a.w0;
import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import d.b.a.u.c;
import d.b.a.w.j;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: ViewTarget.java */
/* loaded from: classes.dex */
public abstract class p<T extends View, Z> extends d.b.a.u.k.b<Z> {

    /* renamed from: g  reason: collision with root package name */
    private static final String f7212g = "ViewTarget";

    /* renamed from: h  reason: collision with root package name */
    private static boolean f7213h;
    @h0

    /* renamed from: i  reason: collision with root package name */
    private static Integer f7214i;

    /* renamed from: b  reason: collision with root package name */
    protected final T f7215b;

    /* renamed from: c  reason: collision with root package name */
    private final b f7216c;
    @h0

    /* renamed from: d  reason: collision with root package name */
    private View.OnAttachStateChangeListener f7217d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f7218e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f7219f;

    /* compiled from: ViewTarget.java */
    /* loaded from: classes.dex */
    class a implements View.OnAttachStateChangeListener {
        a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            p.this.g();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            p.this.f();
        }
    }

    public p(@g0 T t) {
        this.f7215b = (T) ((View) j.a(t));
        this.f7216c = new b(t);
    }

    @h0
    private Object i() {
        Integer num = f7214i;
        if (num == null) {
            return this.f7215b.getTag();
        }
        return this.f7215b.getTag(num.intValue());
    }

    private void j() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f7217d;
        if (onAttachStateChangeListener != null && !this.f7219f) {
            this.f7215b.addOnAttachStateChangeListener(onAttachStateChangeListener);
            this.f7219f = true;
        }
    }

    private void k() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f7217d;
        if (onAttachStateChangeListener != null && this.f7219f) {
            this.f7215b.removeOnAttachStateChangeListener(onAttachStateChangeListener);
            this.f7219f = false;
        }
    }

    @Override // d.b.a.u.k.n
    @i
    public void a(@g0 m mVar) {
        this.f7216c.b(mVar);
    }

    @Override // d.b.a.u.k.b, d.b.a.u.k.n
    @i
    public void b(@h0 Drawable drawable) {
        super.b(drawable);
        j();
    }

    @Override // d.b.a.u.k.b, d.b.a.u.k.n
    @i
    public void c(@h0 Drawable drawable) {
        super.c(drawable);
        this.f7216c.b();
        if (!this.f7218e) {
            k();
        }
    }

    @g0
    public final p<T, Z> e() {
        if (this.f7217d != null) {
            return this;
        }
        this.f7217d = new a();
        j();
        return this;
    }

    void f() {
        c c2 = c();
        if (c2 != null && !c2.isCancelled() && !c2.c()) {
            this.f7218e = true;
            c2.pause();
            this.f7218e = false;
        }
    }

    void g() {
        c c2 = c();
        if (c2 != null && c2.c()) {
            c2.g();
        }
    }

    @g0
    public T getView() {
        return this.f7215b;
    }

    @g0
    public final p<T, Z> h() {
        this.f7216c.f7225c = true;
        return this;
    }

    public String toString() {
        return "Target for: " + this.f7215b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ViewTarget.java */
    @w0
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: e  reason: collision with root package name */
        private static final int f7221e = 0;
        @h0
        @w0

        /* renamed from: f  reason: collision with root package name */
        static Integer f7222f;

        /* renamed from: a  reason: collision with root package name */
        private final View f7223a;

        /* renamed from: b  reason: collision with root package name */
        private final List<m> f7224b = new ArrayList();

        /* renamed from: c  reason: collision with root package name */
        boolean f7225c;
        @h0

        /* renamed from: d  reason: collision with root package name */
        private a f7226d;

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: ViewTarget.java */
        /* loaded from: classes.dex */
        public static final class a implements ViewTreeObserver.OnPreDrawListener {

            /* renamed from: a  reason: collision with root package name */
            private final WeakReference<b> f7227a;

            a(@g0 b bVar) {
                this.f7227a = new WeakReference<>(bVar);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (Log.isLoggable(p.f7212g, 2)) {
                    Log.v(p.f7212g, "OnGlobalLayoutListener called attachStateListener=" + this);
                }
                b bVar = this.f7227a.get();
                if (bVar == null) {
                    return true;
                }
                bVar.a();
                return true;
            }
        }

        b(@g0 View view) {
            this.f7223a = view;
        }

        private static int a(@g0 Context context) {
            if (f7222f == null) {
                Display defaultDisplay = ((WindowManager) j.a((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                f7222f = Integer.valueOf(Math.max(point.x, point.y));
            }
            return f7222f.intValue();
        }

        private boolean a(int i2) {
            return i2 > 0 || i2 == Integer.MIN_VALUE;
        }

        private void b(int i2, int i3) {
            Iterator it = new ArrayList(this.f7224b).iterator();
            while (it.hasNext()) {
                ((m) it.next()).a(i2, i3);
            }
        }

        private int c() {
            int paddingTop = this.f7223a.getPaddingTop() + this.f7223a.getPaddingBottom();
            ViewGroup.LayoutParams layoutParams = this.f7223a.getLayoutParams();
            return a(this.f7223a.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingTop);
        }

        private int d() {
            int paddingLeft = this.f7223a.getPaddingLeft() + this.f7223a.getPaddingRight();
            ViewGroup.LayoutParams layoutParams = this.f7223a.getLayoutParams();
            return a(this.f7223a.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingLeft);
        }

        void b(@g0 m mVar) {
            this.f7224b.remove(mVar);
        }

        void b() {
            ViewTreeObserver viewTreeObserver = this.f7223a.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.f7226d);
            }
            this.f7226d = null;
            this.f7224b.clear();
        }

        void a() {
            if (!this.f7224b.isEmpty()) {
                int d2 = d();
                int c2 = c();
                if (a(d2, c2)) {
                    b(d2, c2);
                    b();
                }
            }
        }

        void a(@g0 m mVar) {
            int d2 = d();
            int c2 = c();
            if (a(d2, c2)) {
                mVar.a(d2, c2);
                return;
            }
            if (!this.f7224b.contains(mVar)) {
                this.f7224b.add(mVar);
            }
            if (this.f7226d == null) {
                ViewTreeObserver viewTreeObserver = this.f7223a.getViewTreeObserver();
                this.f7226d = new a(this);
                viewTreeObserver.addOnPreDrawListener(this.f7226d);
            }
        }

        private boolean a(int i2, int i3) {
            return a(i2) && a(i3);
        }

        private int a(int i2, int i3, int i4) {
            int i5 = i3 - i4;
            if (i5 > 0) {
                return i5;
            }
            if (this.f7225c && this.f7223a.isLayoutRequested()) {
                return 0;
            }
            int i6 = i2 - i4;
            if (i6 > 0) {
                return i6;
            }
            if (this.f7223a.isLayoutRequested() || i3 != -2) {
                return 0;
            }
            if (Log.isLoggable(p.f7212g, 4)) {
                Log.i(p.f7212g, "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use .override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
            }
            return a(this.f7223a.getContext());
        }
    }

    @Override // d.b.a.u.k.b, d.b.a.u.k.n
    public void a(@h0 c cVar) {
        a((Object) cVar);
    }

    private void a(@h0 Object obj) {
        Integer num = f7214i;
        if (num == null) {
            f7213h = true;
            this.f7215b.setTag(obj);
            return;
        }
        this.f7215b.setTag(num.intValue(), obj);
    }

    @Override // d.b.a.u.k.n
    @i
    public void b(@g0 m mVar) {
        this.f7216c.a(mVar);
    }

    @Deprecated
    public p(@g0 T t, boolean z) {
        this(t);
        if (z) {
            h();
        }
    }

    @Override // d.b.a.u.k.b, d.b.a.u.k.n
    @h0
    public c c() {
        Object i2 = i();
        if (i2 == null) {
            return null;
        }
        if (i2 instanceof c) {
            return (c) i2;
        }
        throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
    }

    public static void a(int i2) {
        if (f7214i != null || f7213h) {
            throw new IllegalArgumentException("You cannot set the tag id more than once or change the tag id after the first request has been made");
        }
        f7214i = Integer.valueOf(i2);
    }
}
