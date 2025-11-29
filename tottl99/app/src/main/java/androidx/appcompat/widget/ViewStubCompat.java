package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.lang.ref.WeakReference;
import p006b.p007a.C0854j;

/* loaded from: classes.dex */
public final class ViewStubCompat extends View {

    /* renamed from: a */
    private int f1047a;

    /* renamed from: b */
    private int f1048b;

    /* renamed from: c */
    private WeakReference<View> f1049c;

    /* renamed from: d */
    private LayoutInflater f1050d;

    /* renamed from: e */
    private AbstractC0205a f1051e;

    /* renamed from: androidx.appcompat.widget.ViewStubCompat$a */
    /* loaded from: classes.dex */
    public interface AbstractC0205a {
        /* renamed from: a */
        void mo1619a(ViewStubCompat viewStubCompat, View view);
    }

    public ViewStubCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ViewStubCompat(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f1047a = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0854j.f4526X3, i, 0);
        this.f1048b = obtainStyledAttributes.getResourceId(C0854j.f4542a4, -1);
        this.f1047a = obtainStyledAttributes.getResourceId(C0854j.f4536Z3, 0);
        setId(obtainStyledAttributes.getResourceId(C0854j.f4531Y3, -1));
        obtainStyledAttributes.recycle();
        setVisibility(8);
        setWillNotDraw(true);
    }

    /* renamed from: a */
    public View mo1607a() {
        ViewParent parent = getParent();
        if (parent instanceof ViewGroup) {
            if (this.f1047a == 0) {
                throw new IllegalArgumentException("ViewStub must have a valid layoutResource");
            }
            ViewGroup viewGroup = (ViewGroup) parent;
            LayoutInflater layoutInflater = this.f1050d;
            if (layoutInflater == null) {
                layoutInflater = LayoutInflater.from(getContext());
            }
            View inflate = layoutInflater.inflate(this.f1047a, viewGroup, false);
            int i = this.f1048b;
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
            this.f1049c = new WeakReference<>(inflate);
            AbstractC0205a abstractC0205a = this.f1051e;
            if (abstractC0205a != null) {
                abstractC0205a.mo1619a(this, inflate);
            }
            return inflate;
        }
        throw new IllegalStateException("ViewStub must have a non-null ViewGroup viewParent");
    }

    @Override // android.view.View
    protected void dispatchDraw(Canvas canvas) {
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public void draw(Canvas canvas) {
    }

    public int getInflatedId() {
        return this.f1048b;
    }

    public LayoutInflater getLayoutInflater() {
        return this.f1050d;
    }

    public int getLayoutResource() {
        return this.f1047a;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    public void setInflatedId(int i) {
        this.f1048b = i;
    }

    public void setLayoutInflater(LayoutInflater layoutInflater) {
        this.f1050d = layoutInflater;
    }

    public void setLayoutResource(int i) {
        this.f1047a = i;
    }

    public void setOnInflateListener(AbstractC0205a abstractC0205a) {
        this.f1051e = abstractC0205a;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        WeakReference<View> weakReference = this.f1049c;
        if (weakReference != null) {
            View view = weakReference.get();
            if (view == null) {
                throw new IllegalStateException("setVisibility called on un-referenced view");
            }
            view.setVisibility(i);
            return;
        }
        super.setVisibility(i);
        if (i != 0 && i != 4) {
            return;
        }
        mo1607a();
    }
}
