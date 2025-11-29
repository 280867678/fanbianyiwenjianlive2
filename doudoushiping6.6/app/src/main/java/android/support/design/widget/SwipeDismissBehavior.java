package android.support.design.widget;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.RestrictTo;
import android.support.design.widget.CoordinatorLayout;
import android.support.p019v4.view.ViewCompat;
import android.support.p019v4.widget.ViewDragHelper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes3.dex */
public class SwipeDismissBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {

    /* renamed from: a */
    private static final float f1356a = 0.5f;

    /* renamed from: b */
    public static final int f1357b = 0;

    /* renamed from: c */
    public static final int f1358c = 1;

    /* renamed from: d */
    public static final int f1359d = 2;

    /* renamed from: e */
    public static final int f1360e = 0;

    /* renamed from: f */
    public static final int f1361f = 1;

    /* renamed from: g */
    public static final int f1362g = 2;

    /* renamed from: n */
    private static final float f1363n = 0.0f;

    /* renamed from: o */
    private static final float f1364o = 0.5f;

    /* renamed from: h */
    ViewDragHelper f1365h;

    /* renamed from: i */
    AbstractC0407a f1366i;

    /* renamed from: p */
    private boolean f1371p;

    /* renamed from: r */
    private boolean f1373r;

    /* renamed from: q */
    private float f1372q = 0.0f;

    /* renamed from: j */
    int f1367j = 2;

    /* renamed from: k */
    float f1368k = 0.5f;

    /* renamed from: l */
    float f1369l = 0.0f;

    /* renamed from: m */
    float f1370m = 0.5f;

    /* renamed from: s */
    private final ViewDragHelper.Callback f1374s = new ViewDragHelper.Callback() { // from class: android.support.design.widget.SwipeDismissBehavior.1

        /* renamed from: b */
        private static final int f1375b = -1;

        /* renamed from: c */
        private int f1377c;

        /* renamed from: d */
        private int f1378d = -1;

        @Override // android.support.p019v4.widget.ViewDragHelper.Callback
        public boolean tryCaptureView(View view, int i) {
            return this.f1378d == -1 && SwipeDismissBehavior.this.mo71341a(view);
        }

        @Override // android.support.p019v4.widget.ViewDragHelper.Callback
        public void onViewCaptured(View view, int i) {
            this.f1378d = i;
            this.f1377c = view.getLeft();
            ViewParent parent = view.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }

        @Override // android.support.p019v4.widget.ViewDragHelper.Callback
        public void onViewDragStateChanged(int i) {
            if (SwipeDismissBehavior.this.f1366i != null) {
                SwipeDismissBehavior.this.f1366i.mo71334a(i);
            }
        }

        @Override // android.support.p019v4.widget.ViewDragHelper.Callback
        public void onViewReleased(View view, float f, float f2) {
            boolean z;
            int i;
            this.f1378d = -1;
            int width = view.getWidth();
            if (m71335a(view, f)) {
                int left = view.getLeft();
                int i2 = this.f1377c;
                i = left < i2 ? i2 - width : i2 + width;
                z = true;
            } else {
                i = this.f1377c;
                z = false;
            }
            if (SwipeDismissBehavior.this.f1365h.settleCapturedViewAt(i, view.getTop())) {
                ViewCompat.postOnAnimation(view, new RunnableC0408b(view, z));
            } else if (z && SwipeDismissBehavior.this.f1366i != null) {
                SwipeDismissBehavior.this.f1366i.mo71333a(view);
            }
        }

        /* renamed from: a */
        private boolean m71335a(View view, float f) {
            if (f != 0.0f) {
                boolean z = ViewCompat.getLayoutDirection(view) == 1;
                if (SwipeDismissBehavior.this.f1367j == 2) {
                    return true;
                }
                if (SwipeDismissBehavior.this.f1367j == 0) {
                    if (z) {
                        if (f >= 0.0f) {
                            return false;
                        }
                    } else if (f <= 0.0f) {
                        return false;
                    }
                    return true;
                } else if (SwipeDismissBehavior.this.f1367j != 1) {
                    return false;
                } else {
                    if (z) {
                        if (f <= 0.0f) {
                            return false;
                        }
                    } else if (f >= 0.0f) {
                        return false;
                    }
                    return true;
                }
            } else {
                return Math.abs(view.getLeft() - this.f1377c) >= Math.round(((float) view.getWidth()) * SwipeDismissBehavior.this.f1368k);
            }
        }

        @Override // android.support.p019v4.widget.ViewDragHelper.Callback
        public int getViewHorizontalDragRange(View view) {
            return view.getWidth();
        }

        @Override // android.support.p019v4.widget.ViewDragHelper.Callback
        public int clampViewPositionHorizontal(View view, int i, int i2) {
            int i3;
            int i4;
            int width;
            boolean z = ViewCompat.getLayoutDirection(view) == 1;
            if (SwipeDismissBehavior.this.f1367j == 0) {
                if (z) {
                    i3 = this.f1377c - view.getWidth();
                    i4 = this.f1377c;
                } else {
                    i3 = this.f1377c;
                    width = view.getWidth();
                    i4 = width + i3;
                }
            } else if (SwipeDismissBehavior.this.f1367j != 1) {
                i3 = this.f1377c - view.getWidth();
                i4 = view.getWidth() + this.f1377c;
            } else if (z) {
                i3 = this.f1377c;
                width = view.getWidth();
                i4 = width + i3;
            } else {
                i3 = this.f1377c - view.getWidth();
                i4 = this.f1377c;
            }
            return SwipeDismissBehavior.m71343a(i3, i, i4);
        }

        @Override // android.support.p019v4.widget.ViewDragHelper.Callback
        public int clampViewPositionVertical(View view, int i, int i2) {
            return view.getTop();
        }

        @Override // android.support.p019v4.widget.ViewDragHelper.Callback
        public void onViewPositionChanged(View view, int i, int i2, int i3, int i4) {
            float width = this.f1377c + (view.getWidth() * SwipeDismissBehavior.this.f1369l);
            float width2 = this.f1377c + (view.getWidth() * SwipeDismissBehavior.this.f1370m);
            float f = i;
            if (f <= width) {
                view.setAlpha(1.0f);
            } else if (f >= width2) {
                view.setAlpha(0.0f);
            } else {
                view.setAlpha(SwipeDismissBehavior.m71345a(0.0f, 1.0f - SwipeDismissBehavior.m71338b(width, width2, f), 1.0f));
            }
        }
    };

    /* renamed from: android.support.design.widget.SwipeDismissBehavior$a */
    /* loaded from: classes2.dex */
    public interface AbstractC0407a {
        /* renamed from: a */
        void mo71334a(int i);

        /* renamed from: a */
        void mo71333a(View view);
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: android.support.design.widget.SwipeDismissBehavior$c */
    /* loaded from: classes3.dex */
    private @interface AbstractC0409c {
    }

    /* renamed from: b */
    static float m71338b(float f, float f2, float f3) {
        return (f3 - f) / (f2 - f);
    }

    /* renamed from: a */
    public boolean mo71341a(@AbstractC0208af View view) {
        return true;
    }

    public void setListener(AbstractC0407a aVar) {
        this.f1366i = aVar;
    }

    /* renamed from: a */
    public void m71344a(int i) {
        this.f1367j = i;
    }

    /* renamed from: a */
    public void m71346a(float f) {
        this.f1368k = m71345a(0.0f, f, 1.0f);
    }

    /* renamed from: b */
    public void m71339b(float f) {
        this.f1369l = m71345a(0.0f, f, 1.0f);
    }

    /* renamed from: c */
    public void m71337c(float f) {
        this.f1370m = m71345a(0.0f, f, 1.0f);
    }

    /* renamed from: d */
    public void m71336d(float f) {
        this.f1372q = f;
        this.f1373r = true;
    }

    @Override // android.support.design.widget.CoordinatorLayout.Behavior
    /* renamed from: a */
    public boolean mo71342a(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        boolean z = this.f1371p;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f1371p = coordinatorLayout.m71494a(v, (int) motionEvent.getX(), (int) motionEvent.getY());
            z = this.f1371p;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f1371p = false;
        }
        if (!z) {
            return false;
        }
        m71340a((ViewGroup) coordinatorLayout);
        return this.f1365h.shouldInterceptTouchEvent(motionEvent);
    }

    @Override // android.support.design.widget.CoordinatorLayout.Behavior
    /* renamed from: b */
    public boolean mo42040b(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        ViewDragHelper viewDragHelper = this.f1365h;
        if (viewDragHelper == null) {
            return false;
        }
        viewDragHelper.processTouchEvent(motionEvent);
        return true;
    }

    /* renamed from: a */
    private void m71340a(ViewGroup viewGroup) {
        ViewDragHelper viewDragHelper;
        if (this.f1365h == null) {
            if (this.f1373r) {
                viewDragHelper = ViewDragHelper.create(viewGroup, this.f1372q, this.f1374s);
            } else {
                viewDragHelper = ViewDragHelper.create(viewGroup, this.f1374s);
            }
            this.f1365h = viewDragHelper;
        }
    }

    /* renamed from: android.support.design.widget.SwipeDismissBehavior$b */
    /* loaded from: classes2.dex */
    private class RunnableC0408b implements Runnable {

        /* renamed from: b */
        private final View f1380b;

        /* renamed from: c */
        private final boolean f1381c;

        RunnableC0408b(View view, boolean z) {
            this.f1380b = view;
            this.f1381c = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SwipeDismissBehavior.this.f1365h != null && SwipeDismissBehavior.this.f1365h.continueSettling(true)) {
                ViewCompat.postOnAnimation(this.f1380b, this);
            } else if (this.f1381c && SwipeDismissBehavior.this.f1366i != null) {
                SwipeDismissBehavior.this.f1366i.mo71333a(this.f1380b);
            }
        }
    }

    /* renamed from: a */
    static float m71345a(float f, float f2, float f3) {
        return Math.min(Math.max(f, f2), f3);
    }

    /* renamed from: a */
    static int m71343a(int i, int i2, int i3) {
        return Math.min(Math.max(i, i2), i3);
    }

    /* renamed from: a */
    public int m71347a() {
        ViewDragHelper viewDragHelper = this.f1365h;
        if (viewDragHelper != null) {
            return viewDragHelper.getViewDragState();
        }
        return 0;
    }
}
