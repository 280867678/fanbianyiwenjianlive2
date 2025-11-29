package com.niming.weipa.widget.behavior;

import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.Scroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.lili.dwalulu.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class HeaderViewLayout extends RelativeLayout {

    /* renamed from: a */
    private static List<AbstractC5566a> f29457a;

    /* renamed from: com.niming.weipa.widget.behavior.HeaderViewLayout$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5566a {
        /* renamed from: a */
        void m6143a(boolean z);
    }

    /* renamed from: a */
    public void m6163a(AbstractC5566a aVar) {
        if (f29457a == null) {
            f29457a = new ArrayList();
        }
        if (aVar != null && !f29457a.contains(aVar)) {
            f29457a.add(aVar);
        }
    }

    /* renamed from: b */
    public void m6161b(AbstractC5566a aVar) {
        List<AbstractC5566a> list = f29457a;
        if (list != null && aVar != null) {
            list.remove(aVar);
        }
    }

    /* renamed from: a */
    static void m6162a(boolean z) {
        List<AbstractC5566a> list = f29457a;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                AbstractC5566a aVar = f29457a.get(i);
                if (aVar != null) {
                    aVar.m6143a(z);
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
        private WeakReference<View> f29460c;

        /* renamed from: d */
        private Scroller f29461d;

        /* renamed from: a */
        private boolean f29458a = false;

        /* renamed from: b */
        private boolean f29459b = false;

        /* renamed from: f */
        private Runnable f29463f = new Runnable() { // from class: com.niming.weipa.widget.behavior.HeaderViewLayout.HeaderScrollingBehavior.1
            @Override // java.lang.Runnable
            public void run() {
                if (HeaderScrollingBehavior.this.f29461d.computeScrollOffset()) {
                    HeaderScrollingBehavior.this.m6146c().setTranslationY(HeaderScrollingBehavior.this.f29461d.getCurrY());
                    HeaderScrollingBehavior.this.f29462e.post(this);
                    return;
                }
                HeaderScrollingBehavior headerScrollingBehavior = HeaderScrollingBehavior.this;
                headerScrollingBehavior.f29458a = headerScrollingBehavior.m6146c().getTranslationY() != 0.0f;
                HeaderScrollingBehavior.this.f29459b = false;
            }
        };

        /* renamed from: e */
        private Handler f29462e = new Handler();

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: a */
        public boolean mo6154a(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i) {
            return (i & 2) != 0;
        }

        public HeaderScrollingBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f29461d = new Scroller(context);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: a */
        public boolean mo6158a(CoordinatorLayout coordinatorLayout, View view, View view2) {
            if (view2 == null || view2.getId() != R.id.scrolling_header) {
                return false;
            }
            this.f29460c = new WeakReference<>(view2);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: a */
        public boolean mo6159a(CoordinatorLayout coordinatorLayout, View view, int i) {
            if (((CoordinatorLayout.C0324c) view.getLayoutParams()).height != -1) {
                return super.mo6159a(coordinatorLayout, (CoordinatorLayout) view, i);
            }
            view.layout(0, 0, coordinatorLayout.getWidth(), (int) (coordinatorLayout.getHeight() - m6151b()));
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: b */
        public boolean mo6150b(CoordinatorLayout coordinatorLayout, View view, View view2) {
            float abs = 1.0f - Math.abs(view2.getTranslationY() / (view2.getHeight() - m6146c().getResources().getDimension(R.dimen.collapsed_header_height)));
            view.setTranslationY(view2.getHeight() + view2.getTranslationY());
            view2.setAlpha(abs);
            HeaderViewLayout.m6162a(m6146c().getTranslationY() != 0.0f);
            return true;
        }

        /* renamed from: b */
        private float m6151b() {
            return m6146c().getResources().getDimension(R.dimen.collapsed_header_height);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public View m6146c() {
            return this.f29460c.get();
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: b */
        public void mo6149b(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i) {
            this.f29461d.abortAnimation();
            this.f29459b = false;
            super.mo6149b(coordinatorLayout, view, view2, view3, i);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: a */
        public void mo6155a(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int[] iArr) {
            if (i2 >= 0) {
                View c = m6146c();
                float translationY = c.getTranslationY() - i2;
                if (translationY > (-(c.getHeight() - m6151b()))) {
                    c.setTranslationY(translationY);
                    iArr[1] = i2;
                }
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: a */
        public void mo6156a(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int i3, int i4) {
            if (i4 <= 0) {
                View c = m6146c();
                float translationY = c.getTranslationY() - i4;
                if (translationY < 0.0f) {
                    c.setTranslationY(translationY);
                }
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: a */
        public boolean mo6157a(CoordinatorLayout coordinatorLayout, View view, View view2, float f, float f2) {
            return m6160a(f2);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: d */
        public void mo6144d(CoordinatorLayout coordinatorLayout, View view, View view2) {
            if (!this.f29459b) {
                m6160a(800.0f);
            }
        }

        /* renamed from: a */
        private boolean m6160a(float f) {
            View c = m6146c();
            float translationY = c.getTranslationY();
            float f2 = -(c.getHeight() - m6151b());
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
            this.f29461d.startScroll(0, (int) translationY, 0, (int) (f2 - translationY), (int) (1000000.0f / Math.abs(f)));
            this.f29462e.post(this.f29463f);
            this.f29459b = true;
            return true;
        }
    }
}
