package com.limit.cache.p342ui.page.web;

import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import java.util.Objects;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.ui.page.web.c */
/* loaded from: classes.dex */
public final class C6114c {

    /* renamed from: a */
    public static final C6115a f24444a = new C6115a(null);

    /* renamed from: b */
    private final View f24445b;

    /* renamed from: c */
    private int f24446c;

    /* renamed from: d */
    private final FrameLayout.LayoutParams f24447d;

    /* renamed from: e */
    private int f24448e;

    /* renamed from: f */
    private boolean f24449f;

    /* renamed from: g */
    private final Activity f24450g;

    /* renamed from: h */
    private final int f24451h;

    /* renamed from: com.limit.cache.ui.page.web.c$a */
    /* loaded from: classes.dex */
    public static final class C6115a {
        private C6115a() {
        }

        public /* synthetic */ C6115a(C7256g c7256g) {
            this();
        }

        /* renamed from: a */
        public final void m5334a(Activity activity) {
            C7261l.m1863e(activity, "activity");
            new C6114c(activity, null);
        }
    }

    private C6114c(Activity activity) {
        this.f24449f = true;
        this.f24451h = activity.getResources().getDimensionPixelSize(activity.getResources().getIdentifier("status_bar_height", "dimen", "android"));
        this.f24450g = activity;
        View findViewById = activity.findViewById(16908290);
        Objects.requireNonNull(findViewById, "null cannot be cast to non-null type android.widget.FrameLayout");
        View childAt = ((FrameLayout) findViewById).getChildAt(0);
        C7261l.m1864d(childAt, "content.getChildAt(0)");
        this.f24445b = childAt;
        childAt.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.limit.cache.ui.page.web.b
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                C6114c.m5338a(C6114c.this);
            }
        });
        ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
        Objects.requireNonNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        this.f24447d = (FrameLayout.LayoutParams) layoutParams;
    }

    public /* synthetic */ C6114c(Activity activity, C7256g c7256g) {
        this(activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m5338a(C6114c c6114c) {
        C7261l.m1863e(c6114c, "this$0");
        if (c6114c.f24449f) {
            c6114c.f24448e = c6114c.f24445b.getHeight();
            c6114c.f24449f = false;
        }
        c6114c.m5335d();
    }

    /* renamed from: b */
    private final int m5337b() {
        Rect rect = new Rect();
        this.f24445b.getWindowVisibleDisplayFrame(rect);
        return rect.bottom - rect.top;
    }

    /* renamed from: d */
    private final void m5335d() {
        int m5337b = m5337b();
        if (m5337b != this.f24446c) {
            int height = this.f24445b.getRootView().getHeight();
            int i = height - m5337b;
            if (i > height / 4) {
                this.f24447d.height = (height - i) + this.f24451h;
            } else {
                this.f24447d.height = this.f24448e;
            }
            this.f24445b.requestLayout();
            this.f24446c = m5337b;
        }
    }
}
