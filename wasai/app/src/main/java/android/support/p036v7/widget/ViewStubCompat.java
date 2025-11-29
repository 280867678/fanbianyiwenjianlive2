package android.support.p036v7.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.support.p036v7.p037a.C0512a;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.lang.ref.WeakReference;

/* renamed from: android.support.v7.widget.ViewStubCompat */
/* loaded from: classes.dex */
public final class ViewStubCompat extends View {

    /* renamed from: a */
    private int f3761a;

    /* renamed from: b */
    private int f3762b;

    /* renamed from: c */
    private WeakReference<View> f3763c;

    /* renamed from: d */
    private LayoutInflater f3764d;

    /* renamed from: e */
    private AbstractC0717a f3765e;

    /* renamed from: android.support.v7.widget.ViewStubCompat$a */
    /* loaded from: classes.dex */
    public interface AbstractC0717a {
        /* renamed from: a */
        void m22427a(ViewStubCompat viewStubCompat, View view);
    }

    @Override // android.view.View
    protected void dispatchDraw(Canvas canvas) {
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public void draw(Canvas canvas) {
    }

    public ViewStubCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ViewStubCompat(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f3761a = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0512a.C0522j.ViewStubCompat, i, 0);
        this.f3762b = obtainStyledAttributes.getResourceId(C0512a.C0522j.ViewStubCompat_android_inflatedId, -1);
        this.f3761a = obtainStyledAttributes.getResourceId(C0512a.C0522j.ViewStubCompat_android_layout, 0);
        setId(obtainStyledAttributes.getResourceId(C0512a.C0522j.ViewStubCompat_android_id, -1));
        obtainStyledAttributes.recycle();
        setVisibility(8);
        setWillNotDraw(true);
    }

    public int getInflatedId() {
        return this.f3762b;
    }

    public void setInflatedId(int i) {
        this.f3762b = i;
    }

    public int getLayoutResource() {
        return this.f3761a;
    }

    public void setLayoutResource(int i) {
        this.f3761a = i;
    }

    public void setLayoutInflater(LayoutInflater layoutInflater) {
        this.f3764d = layoutInflater;
    }

    public LayoutInflater getLayoutInflater() {
        return this.f3764d;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        WeakReference<View> weakReference = this.f3763c;
        if (weakReference != null) {
            View view = weakReference.get();
            if (view != null) {
                view.setVisibility(i);
                return;
            }
            throw new IllegalStateException("setVisibility called on un-referenced view");
        }
        super.setVisibility(i);
        if (i == 0 || i == 4) {
            m22428a();
        }
    }

    /* renamed from: a */
    public View m22428a() {
        ViewParent parent = getParent();
        if (parent == null || !(parent instanceof ViewGroup)) {
            throw new IllegalStateException("ViewStub must have a non-null ViewGroup viewParent");
        } else if (this.f3761a != 0) {
            ViewGroup viewGroup = (ViewGroup) parent;
            LayoutInflater layoutInflater = this.f3764d;
            if (layoutInflater == null) {
                layoutInflater = LayoutInflater.from(getContext());
            }
            View inflate = layoutInflater.inflate(this.f3761a, viewGroup, false);
            int i = this.f3762b;
            if (i != -1) {
                inflate.setId(i);
            }
            int indexOfChild = viewGroup.indexOfChild(this);
            viewGroup.removeViewInLayout(this);
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams != null) {
                viewGroup.addView(inflate, indexOfChild, layoutParams);
            } else {
                viewGroup.addView(inflate, indexOfChild);
            }
            this.f3763c = new WeakReference<>(inflate);
            AbstractC0717a aVar = this.f3765e;
            if (aVar != null) {
                aVar.m22427a(this, inflate);
            }
            return inflate;
        } else {
            throw new IllegalArgumentException("ViewStub must have a valid layoutResource");
        }
    }

    public void setOnInflateListener(AbstractC0717a aVar) {
        this.f3765e = aVar;
    }
}
