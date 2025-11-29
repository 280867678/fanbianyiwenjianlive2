package android.support.design.widget;

import android.support.design.widget.CoordinatorLayout;
import android.support.p025v4.view.ViewCompat;
import android.support.p025v4.widget.ViewDragHelper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

/* loaded from: classes.dex */
public class SwipeDismissBehavior<V extends View> extends CoordinatorLayout.AbstractC0176b<V> {

    /* renamed from: a */
    ViewDragHelper f1236a;

    /* renamed from: b */
    AbstractC0188a f1237b;

    /* renamed from: g */
    private boolean f1242g;

    /* renamed from: i */
    private boolean f1244i;

    /* renamed from: h */
    private float f1243h = 0.0f;

    /* renamed from: c */
    int f1238c = 2;

    /* renamed from: d */
    float f1239d = 0.5f;

    /* renamed from: e */
    float f1240e = 0.0f;

    /* renamed from: f */
    float f1241f = 0.5f;

    /* renamed from: j */
    private final ViewDragHelper.AbstractC0510a f1245j = new ViewDragHelper.AbstractC0510a() { // from class: android.support.design.widget.SwipeDismissBehavior.1

        /* renamed from: b */
        private int f1247b;

        /* renamed from: c */
        private int f1248c = -1;

        @Override // android.support.p025v4.widget.ViewDragHelper.AbstractC0510a
        /* renamed from: a */
        public boolean mo23401a(View view, int i) {
            return this.f1248c == -1 && SwipeDismissBehavior.this.mo25188a(view);
        }

        @Override // android.support.p025v4.widget.ViewDragHelper.AbstractC0510a
        /* renamed from: b */
        public void mo23395b(View view, int i) {
            this.f1248c = i;
            this.f1247b = view.getLeft();
            ViewParent parent = view.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }

        @Override // android.support.p025v4.widget.ViewDragHelper.AbstractC0510a
        /* renamed from: a */
        public void mo23405a(int i) {
            if (SwipeDismissBehavior.this.f1237b != null) {
                SwipeDismissBehavior.this.f1237b.mo25183a(i);
            }
        }

        @Override // android.support.p025v4.widget.ViewDragHelper.AbstractC0510a
        /* renamed from: a */
        public void mo23402a(View view, float f, float f2) {
            boolean z;
            int i;
            this.f1248c = -1;
            int width = view.getWidth();
            if (m25184a(view, f)) {
                int left = view.getLeft();
                int i2 = this.f1247b;
                i = left < i2 ? i2 - width : i2 + width;
                z = true;
            } else {
                i = this.f1247b;
                z = false;
            }
            if (SwipeDismissBehavior.this.f1236a.m23438a(i, view.getTop())) {
                ViewCompat.m23686a(view, new RunnableC0189b(view, z));
            } else if (z && SwipeDismissBehavior.this.f1237b != null) {
                SwipeDismissBehavior.this.f1237b.mo25182a(view);
            }
        }

        /* renamed from: a */
        private boolean m25184a(View view, float f) {
            int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i != 0) {
                boolean z = ViewCompat.m23671f(view) == 1;
                if (SwipeDismissBehavior.this.f1238c == 2) {
                    return true;
                }
                if (SwipeDismissBehavior.this.f1238c == 0) {
                    if (z) {
                        if (f >= 0.0f) {
                            return false;
                        }
                    } else if (i <= 0) {
                        return false;
                    }
                    return true;
                } else if (SwipeDismissBehavior.this.f1238c != 1) {
                    return false;
                } else {
                    if (z) {
                        if (i <= 0) {
                            return false;
                        }
                    } else if (f >= 0.0f) {
                        return false;
                    }
                    return true;
                }
            } else {
                return Math.abs(view.getLeft() - this.f1247b) >= Math.round(((float) view.getWidth()) * SwipeDismissBehavior.this.f1239d);
            }
        }

        @Override // android.support.p025v4.widget.ViewDragHelper.AbstractC0510a
        /* renamed from: b */
        public int mo23396b(View view) {
            return view.getWidth();
        }

        @Override // android.support.p025v4.widget.ViewDragHelper.AbstractC0510a
        /* renamed from: b */
        public int mo23394b(View view, int i, int i2) {
            int i3;
            int i4;
            boolean z = ViewCompat.m23671f(view) == 1;
            if (SwipeDismissBehavior.this.f1238c == 0) {
                if (z) {
                    i3 = this.f1247b - view.getWidth();
                    i4 = this.f1247b;
                } else {
                    i3 = this.f1247b;
                    i4 = view.getWidth() + i3;
                }
            } else if (SwipeDismissBehavior.this.f1238c != 1) {
                i3 = this.f1247b - view.getWidth();
                i4 = view.getWidth() + this.f1247b;
            } else if (z) {
                i3 = this.f1247b;
                i4 = view.getWidth() + i3;
            } else {
                i3 = this.f1247b - view.getWidth();
                i4 = this.f1247b;
            }
            return SwipeDismissBehavior.m25190a(i3, i, i4);
        }

        @Override // android.support.p025v4.widget.ViewDragHelper.AbstractC0510a
        /* renamed from: a */
        public int mo23400a(View view, int i, int i2) {
            return view.getTop();
        }

        @Override // android.support.p025v4.widget.ViewDragHelper.AbstractC0510a
        /* renamed from: a */
        public void mo23399a(View view, int i, int i2, int i3, int i4) {
            float width = this.f1247b + (view.getWidth() * SwipeDismissBehavior.this.f1240e);
            float width2 = this.f1247b + (view.getWidth() * SwipeDismissBehavior.this.f1241f);
            float f = i;
            if (f <= width) {
                view.setAlpha(1.0f);
            } else if (f >= width2) {
                view.setAlpha(0.0f);
            } else {
                view.setAlpha(SwipeDismissBehavior.m25192a(0.0f, 1.0f - SwipeDismissBehavior.m25185b(width, width2, f), 1.0f));
            }
        }
    };

    /* renamed from: android.support.design.widget.SwipeDismissBehavior$a */
    /* loaded from: classes.dex */
    public interface AbstractC0188a {
        /* renamed from: a */
        void mo25183a(int i);

        /* renamed from: a */
        void mo25182a(View view);
    }

    /* renamed from: b */
    static float m25185b(float f, float f2, float f3) {
        return (f3 - f) / (f2 - f);
    }

    /* renamed from: a */
    public boolean mo25188a(View view) {
        return true;
    }

    /* renamed from: a */
    public void m25189a(AbstractC0188a aVar) {
        this.f1237b = aVar;
    }

    /* renamed from: a */
    public void m25191a(int i) {
        this.f1238c = i;
    }

    /* renamed from: a */
    public void m25193a(float f) {
        this.f1240e = m25192a(0.0f, f, 1.0f);
    }

    /* renamed from: b */
    public void m25186b(float f) {
        this.f1241f = m25192a(0.0f, f, 1.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // android.support.design.widget.CoordinatorLayout.AbstractC0176b
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean mo24997b(android.support.design.widget.CoordinatorLayout r5, V r6, android.view.MotionEvent r7) {
        /*
            r4 = this;
            boolean r0 = r4.f1242g
            int r1 = r7.getActionMasked()
            r2 = 3
            r3 = 0
            if (r1 == r2) goto L_0x0021
            switch(r1) {
                case 0: goto L_0x000e;
                case 1: goto L_0x0021;
                default: goto L_0x000d;
            }
        L_0x000d:
            goto L_0x0023
        L_0x000e:
            float r0 = r7.getX()
            int r0 = (int) r0
            float r1 = r7.getY()
            int r1 = (int) r1
            boolean r6 = r5.m25306a(r6, r0, r1)
            r4.f1242g = r6
            boolean r0 = r4.f1242g
            goto L_0x0023
        L_0x0021:
            r4.f1242g = r3
        L_0x0023:
            if (r0 == 0) goto L_0x002f
            r4.m25187a(r5)
            android.support.v4.widget.r r5 = r4.f1236a
            boolean r5 = r5.m23435a(r7)
            return r5
        L_0x002f:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.design.widget.SwipeDismissBehavior.mo24997b(android.support.design.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }

    @Override // android.support.design.widget.CoordinatorLayout.AbstractC0176b
    /* renamed from: a */
    public boolean mo25001a(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        ViewDragHelper rVar = this.f1236a;
        if (rVar == null) {
            return false;
        }
        rVar.m23421b(motionEvent);
        return true;
    }

    /* renamed from: a */
    private void m25187a(ViewGroup viewGroup) {
        ViewDragHelper rVar;
        if (this.f1236a == null) {
            if (this.f1244i) {
                rVar = ViewDragHelper.m23430a(viewGroup, this.f1243h, this.f1245j);
            } else {
                rVar = ViewDragHelper.m23429a(viewGroup, this.f1245j);
            }
            this.f1236a = rVar;
        }
    }

    /* renamed from: android.support.design.widget.SwipeDismissBehavior$b */
    /* loaded from: classes.dex */
    private class RunnableC0189b implements Runnable {

        /* renamed from: b */
        private final View f1250b;

        /* renamed from: c */
        private final boolean f1251c;

        RunnableC0189b(View view, boolean z) {
            this.f1250b = view;
            this.f1251c = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SwipeDismissBehavior.this.f1236a != null && SwipeDismissBehavior.this.f1236a.m23428a(true)) {
                ViewCompat.m23686a(this.f1250b, this);
            } else if (this.f1251c && SwipeDismissBehavior.this.f1237b != null) {
                SwipeDismissBehavior.this.f1237b.mo25182a(this.f1250b);
            }
        }
    }

    /* renamed from: a */
    static float m25192a(float f, float f2, float f3) {
        return Math.min(Math.max(f, f2), f3);
    }

    /* renamed from: a */
    static int m25190a(int i, int i2, int i3) {
        return Math.min(Math.max(i, i2), i3);
    }
}
