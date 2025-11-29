package com.niming.weipa.widget.behavior;

import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.Scroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.wechat.zeroone_twenty_five_0125.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class HeaderViewLayout extends RelativeLayout {
    private static List<a> o0;

    /* loaded from: classes2.dex */
    public static class HeaderScrollingBehavior extends CoordinatorLayout.Behavior<View> {

        /* renamed from: c  reason: collision with root package name */
        private WeakReference<View> f9381c;

        /* renamed from: d  reason: collision with root package name */
        private Scroller f9382d;

        /* renamed from: a  reason: collision with root package name */
        private boolean f9379a = false;

        /* renamed from: b  reason: collision with root package name */
        private boolean f9380b = false;
        private Runnable f = new a();
        private Handler e = new Handler();

        /* loaded from: classes2.dex */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (HeaderScrollingBehavior.this.f9382d.computeScrollOffset()) {
                    HeaderScrollingBehavior.this.b().setTranslationY(HeaderScrollingBehavior.this.f9382d.getCurrY());
                    HeaderScrollingBehavior.this.e.post(this);
                    return;
                }
                HeaderScrollingBehavior headerScrollingBehavior = HeaderScrollingBehavior.this;
                headerScrollingBehavior.f9379a = headerScrollingBehavior.b().getTranslationY() != 0.0f;
                HeaderScrollingBehavior.this.f9380b = false;
            }
        }

        public HeaderScrollingBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f9382d = new Scroller(context);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public boolean b(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i) {
            return (i & 2) != 0;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public void d(CoordinatorLayout coordinatorLayout, View view, View view2) {
            if (!this.f9380b) {
                a(800.0f);
            }
        }

        private float c() {
            return b().getResources().getDimension(R.dimen.collapsed_header_height);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public boolean a(CoordinatorLayout coordinatorLayout, View view, View view2) {
            if (view2 == null || view2.getId() != R.id.scrolling_header) {
                return false;
            }
            this.f9381c = new WeakReference<>(view2);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public boolean b(CoordinatorLayout coordinatorLayout, View view, View view2) {
            float abs = 1.0f - Math.abs(view2.getTranslationY() / (view2.getHeight() - b().getResources().getDimension(R.dimen.collapsed_header_height)));
            view.setTranslationY(view2.getHeight() + view2.getTranslationY());
            view2.setAlpha(abs);
            HeaderViewLayout.a(b().getTranslationY() != 0.0f);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public boolean a(CoordinatorLayout coordinatorLayout, View view, int i) {
            if (((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.d) view.getLayoutParams())).height != -1) {
                return super.a(coordinatorLayout, (CoordinatorLayout) view, i);
            }
            view.layout(0, 0, coordinatorLayout.getWidth(), (int) (coordinatorLayout.getHeight() - c()));
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public View b() {
            return this.f9381c.get();
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public void a(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i) {
            this.f9382d.abortAnimation();
            this.f9380b = false;
            super.a(coordinatorLayout, (CoordinatorLayout) view, view2, view3, i);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public void a(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int[] iArr) {
            if (i2 >= 0) {
                View b2 = b();
                float translationY = b2.getTranslationY() - i2;
                if (translationY > (-(b2.getHeight() - c()))) {
                    b2.setTranslationY(translationY);
                    iArr[1] = i2;
                }
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public void a(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int i3, int i4) {
            if (i4 <= 0) {
                View b2 = b();
                float translationY = b2.getTranslationY() - i4;
                if (translationY < 0.0f) {
                    b2.setTranslationY(translationY);
                }
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public boolean a(CoordinatorLayout coordinatorLayout, View view, View view2, float f, float f2) {
            return a(f2);
        }

        private boolean a(float f) {
            View b2 = b();
            float translationY = b2.getTranslationY();
            float f2 = -(b2.getHeight() - c());
            boolean z = false;
            if (translationY == 0.0f || translationY == f2) {
                return false;
            }
            if (Math.abs(f) <= 800.0f) {
                if (Math.abs(translationY) >= Math.abs(translationY - f2)) {
                    z = true;
                }
                f = 800.0f;
            } else if (f > 0.0f) {
                z = true;
            }
            if (!z) {
                f2 = 0.0f;
            }
            this.f9382d.startScroll(0, (int) translationY, 0, (int) (f2 - translationY), (int) (1000000.0f / Math.abs(f)));
            this.e.post(this.f);
            this.f9380b = true;
            return true;
        }
    }

    /* loaded from: classes2.dex */
    public interface a {
        void a(boolean z);
    }

    public HeaderViewLayout(Context context) {
        super(context);
    }

    public void a(a aVar) {
        if (o0 == null) {
            o0 = new ArrayList();
        }
        if (aVar != null && !o0.contains(aVar)) {
            o0.add(aVar);
        }
    }

    public void b(a aVar) {
        List<a> list = o0;
        if (list != null && aVar != null) {
            list.remove(aVar);
        }
    }

    public HeaderViewLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public HeaderViewLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    static void a(boolean z) {
        List<a> list = o0;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                a aVar = o0.get(i);
                if (aVar != null) {
                    aVar.a(z);
                }
            }
        }
    }
}
