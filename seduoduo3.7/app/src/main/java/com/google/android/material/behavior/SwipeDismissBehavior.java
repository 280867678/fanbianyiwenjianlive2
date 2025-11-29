package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import androidx.customview.widget.ViewDragHelper;
import com.lody.virtual.helper.memory.SKWinNTUtils;

/* loaded from: classes.dex */
public class SwipeDismissBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {

    /* renamed from: a */
    public ViewDragHelper f22298a;

    /* renamed from: b */
    public OnDismissListener f22299b;

    /* renamed from: c */
    public boolean f22300c;

    /* renamed from: e */
    public boolean f22302e;

    /* renamed from: d */
    public float f22301d = 0.0f;

    /* renamed from: f */
    public int f22303f = 2;

    /* renamed from: g */
    public float f22304g = 0.5f;

    /* renamed from: h */
    public float f22305h = 0.0f;

    /* renamed from: i */
    public float f22306i = 0.5f;

    /* renamed from: j */
    public final ViewDragHelper.Callback f22307j = new ViewDragHelper.Callback() { // from class: com.google.android.material.behavior.SwipeDismissBehavior.1

        /* renamed from: a */
        public int f22308a;

        /* renamed from: b */
        public int f22309b = -1;

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* renamed from: a */
        public void mo21597a(@NonNull View view, int i) {
            this.f22309b = i;
            this.f22308a = view.getLeft();
            ViewParent parent = view.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* renamed from: b */
        public boolean mo21447b(View view, int i) {
            int i2 = this.f22309b;
            return (i2 == -1 || i2 == i) && SwipeDismissBehavior.this.mo19874a(view);
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* renamed from: c */
        public void mo21445c(int i) {
            OnDismissListener onDismissListener = SwipeDismissBehavior.this.f22299b;
            if (onDismissListener != null) {
                onDismissListener.mo19876a(i);
            }
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* renamed from: b */
        public int mo21446b(@NonNull View view, int i, int i2) {
            return view.getTop();
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* renamed from: a */
        public void mo21451a(@NonNull View view, float f, float f2) {
            boolean z;
            int i;
            OnDismissListener onDismissListener;
            this.f22309b = -1;
            int width = view.getWidth();
            if (m21598a(view, f)) {
                int left = view.getLeft();
                int i2 = this.f22308a;
                i = left < i2 ? i2 - width : i2 + width;
                z = true;
            } else {
                i = this.f22308a;
                z = false;
            }
            if (SwipeDismissBehavior.this.f22298a.m39057e(i, view.getTop())) {
                ViewCompat.m39631a(view, new SettleRunnable(view, z));
            } else if (z && (onDismissListener = SwipeDismissBehavior.this.f22299b) != null) {
                onDismissListener.mo19875a(view);
            }
        }

        /* renamed from: a */
        public final boolean m21598a(@NonNull View view, float f) {
            int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i != 0) {
                boolean z = ViewCompat.m39591r(view) == 1;
                int i2 = SwipeDismissBehavior.this.f22303f;
                if (i2 == 2) {
                    return true;
                }
                if (i2 == 0) {
                    if (z) {
                        if (f >= 0.0f) {
                            return false;
                        }
                    } else if (i <= 0) {
                        return false;
                    }
                    return true;
                } else if (i2 != 1) {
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
                return Math.abs(view.getLeft() - this.f22308a) >= Math.round(((float) view.getWidth()) * SwipeDismissBehavior.this.f22304g);
            }
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* renamed from: a */
        public int mo21599a(@NonNull View view) {
            return view.getWidth();
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* renamed from: a */
        public int mo21450a(@NonNull View view, int i, int i2) {
            int i3;
            int i4;
            int width;
            boolean z = ViewCompat.m39591r(view) == 1;
            int i5 = SwipeDismissBehavior.this.f22303f;
            if (i5 == 0) {
                if (z) {
                    i3 = this.f22308a - view.getWidth();
                    i4 = this.f22308a;
                } else {
                    i3 = this.f22308a;
                    width = view.getWidth();
                    i4 = width + i3;
                }
            } else if (i5 != 1) {
                i3 = this.f22308a - view.getWidth();
                i4 = view.getWidth() + this.f22308a;
            } else if (z) {
                i3 = this.f22308a;
                width = view.getWidth();
                i4 = width + i3;
            } else {
                i3 = this.f22308a - view.getWidth();
                i4 = this.f22308a;
            }
            return SwipeDismissBehavior.m21605a(i3, i, i4);
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* renamed from: a */
        public void mo21449a(@NonNull View view, int i, int i2, int i3, int i4) {
            float width = this.f22308a + (view.getWidth() * SwipeDismissBehavior.this.f22305h);
            float width2 = this.f22308a + (view.getWidth() * SwipeDismissBehavior.this.f22306i);
            float f = i;
            if (f <= width) {
                view.setAlpha(1.0f);
            } else if (f >= width2) {
                view.setAlpha(0.0f);
            } else {
                view.setAlpha(SwipeDismissBehavior.m21607a(0.0f, 1.0f - SwipeDismissBehavior.m21601b(width, width2, f), 1.0f));
            }
        }
    };

    /* loaded from: classes.dex */
    public interface OnDismissListener {
        /* renamed from: a */
        void mo19876a(int i);

        /* renamed from: a */
        void mo19875a(View view);
    }

    /* loaded from: classes.dex */
    private class SettleRunnable implements Runnable {

        /* renamed from: a */
        public final View f22310a;

        /* renamed from: b */
        public final boolean f22311b;

        public SettleRunnable(View view, boolean z) {
            this.f22310a = view;
            this.f22311b = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            OnDismissListener onDismissListener;
            ViewDragHelper viewDragHelper = SwipeDismissBehavior.this.f22298a;
            if (viewDragHelper != null && viewDragHelper.m39077a(true)) {
                ViewCompat.m39631a(this.f22310a, this);
            } else if (this.f22311b && (onDismissListener = SwipeDismissBehavior.this.f22299b) != null) {
                onDismissListener.mo19875a(this.f22310a);
            }
        }
    }

    /* renamed from: b */
    public static float m21601b(float f, float f2, float f3) {
        return (f3 - f) / (f2 - f);
    }

    /* renamed from: a */
    public void m21603a(@Nullable OnDismissListener onDismissListener) {
        this.f22299b = onDismissListener;
    }

    /* renamed from: a */
    public boolean mo19874a(@NonNull View view) {
        return true;
    }

    /* renamed from: b */
    public void m21602b(float f) {
        this.f22305h = m21607a(0.0f, f, 1.0f);
    }

    /* renamed from: a */
    public void m21606a(int i) {
        this.f22303f = i;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: b */
    public boolean mo19367b(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        ViewDragHelper viewDragHelper = this.f22298a;
        if (viewDragHelper == null) {
            return false;
        }
        viewDragHelper.m39084a(motionEvent);
        return true;
    }

    /* renamed from: a */
    public void m21608a(float f) {
        this.f22306i = m21607a(0.0f, f, 1.0f);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: a */
    public boolean mo19398a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, int i) {
        boolean a = super.mo19398a(coordinatorLayout, (CoordinatorLayout) v, i);
        if (ViewCompat.m39593p(v) == 0) {
            ViewCompat.m39602h(v, 1);
            m21600b(v);
        }
        return a;
    }

    /* renamed from: b */
    public final void m21600b(View view) {
        ViewCompat.m39606f(view, SKWinNTUtils.MEM_TOP_DOWN);
        if (mo19874a(view)) {
            ViewCompat.m39635a(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.f3738u, null, new AccessibilityViewCommand() { // from class: com.google.android.material.behavior.SwipeDismissBehavior.2
                @Override // androidx.core.view.accessibility.AccessibilityViewCommand
                /* renamed from: a */
                public boolean mo21443a(@NonNull View view2, @Nullable AccessibilityViewCommand.CommandArguments commandArguments) {
                    boolean z = false;
                    if (!SwipeDismissBehavior.this.mo19874a(view2)) {
                        return false;
                    }
                    boolean z2 = ViewCompat.m39591r(view2) == 1;
                    if ((SwipeDismissBehavior.this.f22303f == 0 && z2) || (SwipeDismissBehavior.this.f22303f == 1 && !z2)) {
                        z = true;
                    }
                    ViewCompat.m39612d(view2, z ? -view2.getWidth() : view2.getWidth());
                    view2.setAlpha(0.0f);
                    OnDismissListener onDismissListener = SwipeDismissBehavior.this.f22299b;
                    if (onDismissListener != null) {
                        onDismissListener.mo19875a(view2);
                    }
                    return true;
                }
            });
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: a */
    public boolean mo19873a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull MotionEvent motionEvent) {
        boolean z = this.f22300c;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f22300c = coordinatorLayout.m40433a(v, (int) motionEvent.getX(), (int) motionEvent.getY());
            z = this.f22300c;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f22300c = false;
        }
        if (!z) {
            return false;
        }
        m21604a((ViewGroup) coordinatorLayout);
        return this.f22298a.m39063c(motionEvent);
    }

    /* renamed from: a */
    public final void m21604a(ViewGroup viewGroup) {
        ViewDragHelper viewDragHelper;
        if (this.f22298a == null) {
            if (this.f22302e) {
                viewDragHelper = ViewDragHelper.m39079a(viewGroup, this.f22301d, this.f22307j);
            } else {
                viewDragHelper = ViewDragHelper.m39078a(viewGroup, this.f22307j);
            }
            this.f22298a = viewDragHelper;
        }
    }

    /* renamed from: a */
    public static float m21607a(float f, float f2, float f3) {
        return Math.min(Math.max(f, f2), f3);
    }

    /* renamed from: a */
    public static int m21605a(int i, int i2, int i3) {
        return Math.min(Math.max(i, i2), i3);
    }
}
