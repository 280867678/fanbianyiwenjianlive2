package android.databinding;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.view.View;
import android.view.ViewStub;

/* renamed from: android.databinding.y */
/* loaded from: classes3.dex */
public class C0199y {

    /* renamed from: a */
    private ViewStub f216a;

    /* renamed from: b */
    private ViewDataBinding f217b;

    /* renamed from: c */
    private View f218c;

    /* renamed from: d */
    private ViewStub.OnInflateListener f219d;

    /* renamed from: e */
    private ViewDataBinding f220e;

    /* renamed from: f */
    private ViewStub.OnInflateListener f221f = new ViewStub.OnInflateListener() { // from class: android.databinding.y.1
        @Override // android.view.ViewStub.OnInflateListener
        public void onInflate(ViewStub viewStub, View view) {
            C0199y.this.f218c = view;
            C0199y yVar = C0199y.this;
            yVar.f217b = C0178k.m72288a(yVar.f220e.mBindingComponent, view, viewStub.getLayoutResource());
            C0199y.this.f216a = null;
            if (C0199y.this.f219d != null) {
                C0199y.this.f219d.onInflate(viewStub, view);
                C0199y.this.f219d = null;
            }
            C0199y.this.f220e.invalidateAll();
            C0199y.this.f220e.forceExecuteBindings();
        }
    };

    public C0199y(@AbstractC0208af ViewStub viewStub) {
        this.f216a = viewStub;
        this.f216a.setOnInflateListener(this.f221f);
    }

    /* renamed from: a */
    public void m72242a(@AbstractC0208af ViewDataBinding viewDataBinding) {
        this.f220e = viewDataBinding;
    }

    /* renamed from: a */
    public boolean m72243a() {
        return this.f218c != null;
    }

    /* renamed from: b */
    public View m72236b() {
        return this.f218c;
    }

    @AbstractC0209ag
    /* renamed from: c */
    public ViewDataBinding m72234c() {
        return this.f217b;
    }

    @AbstractC0209ag
    /* renamed from: d */
    public ViewStub m72233d() {
        return this.f216a;
    }

    public void setOnInflateListener(@AbstractC0209ag ViewStub.OnInflateListener onInflateListener) {
        if (this.f216a != null) {
            this.f219d = onInflateListener;
        }
    }
}
