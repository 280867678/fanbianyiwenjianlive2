package com.limit.cache.p348ui.page.web;

import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import java.util.Objects;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.page.web.c */
/* loaded from: classes.dex */
public final class C6455c {

    /* renamed from: a */
    public static final C6456a f25190a = new C6456a(null);

    /* renamed from: b */
    private final View f25191b;

    /* renamed from: c */
    private int f25192c;

    /* renamed from: d */
    private final FrameLayout.LayoutParams f25193d;

    /* renamed from: e */
    private int f25194e;

    /* renamed from: f */
    private boolean f25195f;

    /* renamed from: g */
    private final Activity f25196g;

    /* renamed from: h */
    private final int f25197h;

    /* renamed from: com.limit.cache.ui.page.web.c$a */
    /* loaded from: classes.dex */
    public static final class C6456a {
        private C6456a() {
        }

        public /* synthetic */ C6456a(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final void m5465a(Activity activity) {
            C7603l.m1980e(activity, "activity");
            new C6455c(activity, null);
        }
    }

    private C6455c(Activity activity) {
        this.f25195f = true;
        this.f25197h = activity.getResources().getDimensionPixelSize(activity.getResources().getIdentifier("status_bar_height", "dimen", "android"));
        this.f25196g = activity;
        View findViewById = activity.findViewById(16908290);
        Objects.requireNonNull(findViewById, "null cannot be cast to non-null type android.widget.FrameLayout");
        View childAt = ((FrameLayout) findViewById).getChildAt(0);
        C7603l.m1981d(childAt, "content.getChildAt(0)");
        this.f25191b = childAt;
        childAt.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.limit.cache.ui.page.web.b
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                C6455c.m5469a(C6455c.this);
            }
        });
        ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
        Objects.requireNonNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        this.f25193d = (FrameLayout.LayoutParams) layoutParams;
    }

    public /* synthetic */ C6455c(Activity activity, C7598g c7598g) {
        this(activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m5469a(C6455c c6455c) {
        C7603l.m1980e(c6455c, "this$0");
        if (c6455c.f25195f) {
            c6455c.f25194e = c6455c.f25191b.getHeight();
            c6455c.f25195f = false;
        }
        c6455c.m5466d();
    }

    /* renamed from: b */
    private final int m5468b() {
        Rect rect = new Rect();
        this.f25191b.getWindowVisibleDisplayFrame(rect);
        return rect.bottom - rect.top;
    }

    /* renamed from: d */
    private final void m5466d() {
        int m5468b = m5468b();
        if (m5468b != this.f25192c) {
            int height = this.f25191b.getRootView().getHeight();
            int i = height - m5468b;
            if (i > height / 4) {
                this.f25193d.height = (height - i) + this.f25197h;
            } else {
                this.f25193d.height = this.f25194e;
            }
            this.f25191b.requestLayout();
            this.f25192c = m5468b;
        }
    }
}
