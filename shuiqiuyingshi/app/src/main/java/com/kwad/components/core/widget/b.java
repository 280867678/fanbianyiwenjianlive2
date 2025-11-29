package com.kwad.components.core.widget;

import android.content.Context;
import android.content.DialogInterface;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.kwad.components.core.widget.a;
import com.kwad.components.core.widget.c;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.widget.KSFrameLayout;

/* loaded from: classes6.dex */
public abstract class b<T extends AdTemplate> extends KSFrameLayout implements DialogInterface.OnDismissListener, DialogInterface.OnShowListener, com.kwad.sdk.core.g.b {

    /* renamed from: a */
    private com.kwad.components.core.widget.kwai.b f2992a;
    public T j;
    public AdInfo k;
    public AbstractC0299b l;
    public Context m;

    /* loaded from: classes6.dex */
    public static class a implements AbstractC0299b {
        @Override // com.kwad.components.core.widget.b.AbstractC0299b
        public void a() {
        }

        @Override // com.kwad.components.core.widget.b.AbstractC0299b
        public void b() {
        }

        @Override // com.kwad.components.core.widget.b.AbstractC0299b
        public final void c() {
        }

        @Override // com.kwad.components.core.widget.b.AbstractC0299b
        public final void d() {
        }

        @Override // com.kwad.components.core.widget.b.AbstractC0299b
        public final void e() {
        }
    }

    /* renamed from: com.kwad.components.core.widget.b$b */
    /* loaded from: classes6.dex */
    public interface AbstractC0299b {
        void a();

        void b();

        void c();

        void d();

        void e();
    }

    public b(Context context) {
        this(context, null);
    }

    private b(Context context, AttributeSet attributeSet) {
        this(context, null, 0);
    }

    private b(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        this.m = context;
        f();
    }

    private void a(ViewGroup viewGroup) {
        if (!com.kwad.sdk.core.config.d.Y() && com.kwad.sdk.core.config.d.X() >= 0.0f) {
            c(viewGroup);
            com.kwad.components.core.widget.a aVar = new com.kwad.components.core.widget.a(viewGroup.getContext(), viewGroup);
            viewGroup.addView(aVar);
            aVar.setViewCallback(new a.AbstractC0298a() { // from class: com.kwad.components.core.widget.b.1
                {
                    b.this = this;
                }

                @Override // com.kwad.components.core.widget.a.AbstractC0298a
                public final void a() {
                    b.this.e();
                }
            });
            aVar.c();
            return;
        }
        c b2 = b(viewGroup);
        if (b2 == null) {
            b2 = new c(viewGroup.getContext(), viewGroup);
            viewGroup.addView(b2);
        }
        b2.setViewCallback(new c.a() { // from class: com.kwad.components.core.widget.b.2
            {
                b.this = this;
            }

            @Override // com.kwad.components.core.widget.c.a
            public final void a() {
                b.this.e();
            }
        });
        b2.setNeedCheckingShow(true);
    }

    private static c b(ViewGroup viewGroup) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof c) {
                return (c) childAt;
            }
        }
        return null;
    }

    private static void c(ViewGroup viewGroup) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof com.kwad.components.core.widget.a) {
                viewGroup.removeView(childAt);
            }
        }
    }

    private void f() {
        inflate(this.m, getLayoutId(), this);
        setRatio(getHWRatio());
        c();
        this.f2992a = new com.kwad.components.core.widget.kwai.b(this, 70);
        a((ViewGroup) this);
    }

    public final void a(int i) {
        com.kwad.sdk.core.report.a.a(this.j, i, getTouchCoords());
        AbstractC0299b abstractC0299b = this.l;
        if (abstractC0299b != null) {
            abstractC0299b.a();
        }
    }

    public void a(T t) {
        this.j = t;
        this.k = com.kwad.sdk.core.response.a.d.i(t);
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout
    public void a_() {
        super.a_();
        this.f2992a.b(this);
        this.f2992a.c();
        d();
    }

    @Override // com.kwad.sdk.core.g.b
    public void b() {
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout
    public void b_() {
        super.b_();
        this.f2992a.a(this);
        this.f2992a.b();
    }

    protected abstract void c();

    public void d() {
    }

    protected void e() {
        AbstractC0299b abstractC0299b;
        if (!this.j.mPvReported && (abstractC0299b = this.l) != null) {
            abstractC0299b.b();
        }
        com.kwad.components.core.l.c.a().a(this.j, null, null);
    }

    public final void g() {
        AbstractC0299b abstractC0299b = this.l;
        if (abstractC0299b != null) {
            abstractC0299b.a();
        }
    }

    protected float getHWRatio() {
        return 0.0f;
    }

    protected abstract int getLayoutId();

    public final void h() {
        com.kwad.sdk.core.report.a.a(this.j);
        AbstractC0299b abstractC0299b = this.l;
        if (abstractC0299b != null) {
            abstractC0299b.c();
        }
    }

    public void m_() {
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        AbstractC0299b abstractC0299b = this.l;
        if (abstractC0299b != null) {
            abstractC0299b.e();
        }
    }

    @Override // android.content.DialogInterface.OnShowListener
    public void onShow(DialogInterface dialogInterface) {
        AbstractC0299b abstractC0299b = this.l;
        if (abstractC0299b != null) {
            abstractC0299b.d();
        }
    }

    public void setInnerAdInteractionListener(AbstractC0299b abstractC0299b) {
        this.l = abstractC0299b;
    }

    public void setMargin(int i) {
        setPadding(i, i, i, i);
        setBackgroundColor(-1);
    }
}
