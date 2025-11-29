package com.niming.weipa.widget.behavior;

import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.Scroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.wechat.gogogo_0423.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class HeaderViewLayout extends RelativeLayout {

    /* renamed from: a */
    private static List<AbstractC6632a> f33083a;

    /* renamed from: com.niming.weipa.widget.behavior.HeaderViewLayout$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6632a {
        /* renamed from: a */
        void m6072a(boolean z);
    }

    /* renamed from: a */
    public void m6092a(AbstractC6632a aVar) {
        if (f33083a == null) {
            f33083a = new ArrayList();
        }
        if (aVar != null && !f33083a.contains(aVar)) {
            f33083a.add(aVar);
        }
    }

    /* renamed from: b */
    public void m6090b(AbstractC6632a aVar) {
        List<AbstractC6632a> list = f33083a;
        if (list != null && aVar != null) {
            list.remove(aVar);
        }
    }

    /* renamed from: a */
    static void m6091a(boolean z) {
        List<AbstractC6632a> list = f33083a;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                AbstractC6632a aVar = f33083a.get(i);
                if (aVar != null) {
                    aVar.m6072a(z);
                }
            }
        }
    }

    public HeaderViewLayout(Context context) {
        super(context);
    }

    public HeaderViewLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public HeaderViewLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    /* loaded from: classes2.dex */
    public static class HeaderScrollingBehavior extends CoordinatorLayout.Behavior<View> {

        /* renamed from: c */
        private WeakReference<View> f33086c;

        /* renamed from: d */
        private Scroller f33087d;

        /* renamed from: a */
        private boolean f33084a = false;

        /* renamed from: b */
        private boolean f33085b = false;

        /* renamed from: f */
        private Runnable f33089f = new Runnable() { // from class: com.niming.weipa.widget.behavior.HeaderViewLayout.HeaderScrollingBehavior.1
            @Override // java.lang.Runnable
            public void run() {
                if (HeaderScrollingBehavior.this.f33087d.computeScrollOffset()) {
                    HeaderScrollingBehavior.this.m6075c().setTranslationY(HeaderScrollingBehavior.this.f33087d.getCurrY());
                    HeaderScrollingBehavior.this.f33088e.post(this);
                    return;
                }
                HeaderScrollingBehavior headerScrollingBehavior = HeaderScrollingBehavior.this;
                headerScrollingBehavior.f33084a = headerScrollingBehavior.m6075c().getTranslationY() != 0.0f;
                HeaderScrollingBehavior.this.f33085b = false;
            }
        };

        /* renamed from: e */
        private Handler f33088e = new Handler();

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: a */
        public boolean mo6083a(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i) {
            return (i & 2) != 0;
        }

        public HeaderScrollingBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f33087d = new Scroller(context);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: a */
        public boolean mo6087a(CoordinatorLayout coordinatorLayout, View view, View view2) {
            if (view2 == null || view2.getId() != R.id.scrolling_header) {
                return false;
            }
            this.f33086c = new WeakReference<>(view2);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: a */
        public boolean mo6088a(CoordinatorLayout coordinatorLayout, View view, int i) {
            if (((CoordinatorLayout.C0437c) view.getLayoutParams()).height != -1) {
                return super.mo6088a(coordinatorLayout, (CoordinatorLayout) view, i);
            }
            view.layout(0, 0, coordinatorLayout.getWidth(), (int) (coordinatorLayout.getHeight() - m6080b()));
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: b */
        public boolean mo6079b(CoordinatorLayout coordinatorLayout, View view, View view2) {
            float abs = 1.0f - Math.abs(view2.getTranslationY() / (view2.getHeight() - m6075c().getResources().getDimension(R.dimen.collapsed_header_height)));
            view.setTranslationY(view2.getHeight() + view2.getTranslationY());
            view2.setAlpha(abs);
            HeaderViewLayout.m6091a(m6075c().getTranslationY() != 0.0f);
            return true;
        }

        /* renamed from: b */
        private float m6080b() {
            return m6075c().getResources().getDimension(R.dimen.collapsed_header_height);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public View m6075c() {
            return this.f33086c.get();
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: b */
        public void mo6078b(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i) {
            this.f33087d.abortAnimation();
            this.f33085b = false;
            super.mo6078b(coordinatorLayout, view, view2, view3, i);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: a */
        public void mo6084a(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int[] iArr) {
            if (i2 >= 0) {
                View c = m6075c();
                float translationY = c.getTranslationY() - i2;
                if (translationY > (-(c.getHeight() - m6080b()))) {
                    c.setTranslationY(translationY);
                    iArr[1] = i2;
                }
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: a */
        public void mo6085a(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int i3, int i4) {
            if (i4 <= 0) {
                View c = m6075c();
                float translationY = c.getTranslationY() - i4;
                if (translationY < 0.0f) {
                    c.setTranslationY(translationY);
                }
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: a */
        public boolean mo6086a(CoordinatorLayout coordinatorLayout, View view, View view2, float f, float f2) {
            return m6089a(f2);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: d */
        public void mo6073d(CoordinatorLayout coordinatorLayout, View view, View view2) {
            if (!this.f33085b) {
                m6089a(800.0f);
            }
        }

        /* renamed from: a */
        private boolean m6089a(float f) {
            View c = m6075c();
            float translationY = c.getTranslationY();
            float f2 = -(c.getHeight() - m6080b());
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
            this.f33087d.startScroll(0, (int) translationY, 0, (int) (f2 - translationY), (int) (1000000.0f / Math.abs(f)));
            this.f33088e.post(this.f33089f);
            this.f33085b = true;
            return true;
        }
    }
}
