package com.limit.cache.p343ui.page.web;

import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import java.util.Objects;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.ui.page.web.c */
/* loaded from: classes.dex */
public final class C6087c {

    /* renamed from: a */
    public static final C6088a f22292a = new C6088a(null);

    /* renamed from: b */
    private final View f22293b;

    /* renamed from: c */
    private int f22294c;

    /* renamed from: d */
    private final FrameLayout.LayoutParams f22295d;

    /* renamed from: e */
    private int f22296e;

    /* renamed from: f */
    private boolean f22297f;

    /* renamed from: g */
    private final Activity f22298g;

    /* renamed from: h */
    private final int f22299h;

    /* renamed from: com.limit.cache.ui.page.web.c$a */
    /* loaded from: classes.dex */
    public static final class C6088a {
        private C6088a() {
        }

        public /* synthetic */ C6088a(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        public final void mo21766a(Activity activity) {
            C7234l.m30617e(activity, "activity");
            new C6087c(activity, null);
        }
    }

    private C6087c(Activity activity) {
        this.f22297f = true;
        this.f22299h = activity.getResources().getDimensionPixelSize(activity.getResources().getIdentifier("status_bar_height", "dimen", "android"));
        this.f22298g = activity;
        View findViewById = activity.findViewById(16908290);
        Objects.requireNonNull(findViewById, "null cannot be cast to non-null type android.widget.FrameLayout");
        View childAt = ((FrameLayout) findViewById).getChildAt(0);
        C7234l.m30616d(childAt, "content.getChildAt(0)");
        this.f22293b = childAt;
        childAt.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.limit.cache.ui.page.web.b
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                C6087c.m26597a(C6087c.this);
            }
        });
        ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
        Objects.requireNonNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        this.f22295d = (FrameLayout.LayoutParams) layoutParams;
    }

    public /* synthetic */ C6087c(Activity activity, C7229g c7229g) {
        this(activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m26597a(C6087c c6087c) {
        C7234l.m30617e(c6087c, "this$0");
        if (c6087c.f22297f) {
            c6087c.f22296e = c6087c.f22293b.getHeight();
            c6087c.f22297f = false;
        }
        c6087c.m26600d();
    }

    /* renamed from: b */
    private final int m26598b() {
        Rect rect = new Rect();
        this.f22293b.getWindowVisibleDisplayFrame(rect);
        return rect.bottom - rect.top;
    }

    /* renamed from: d */
    private final void m26600d() {
        int m26598b = m26598b();
        if (m26598b != this.f22294c) {
            int height = this.f22293b.getRootView().getHeight();
            int i = height - m26598b;
            if (i > height / 4) {
                this.f22295d.height = (height - i) + this.f22299h;
            } else {
                this.f22295d.height = this.f22296e;
            }
            this.f22293b.requestLayout();
            this.f22294c = m26598b;
        }
    }
}
