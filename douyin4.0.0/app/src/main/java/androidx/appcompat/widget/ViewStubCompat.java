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
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.appcompat.C0060R;
import java.lang.ref.WeakReference;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public final class ViewStubCompat extends View {

    /* renamed from: a */
    private int f1427a;

    /* renamed from: b */
    private int f1428b;

    /* renamed from: c */
    private WeakReference<View> f1429c;

    /* renamed from: d */
    private LayoutInflater f1430d;

    /* renamed from: e */
    private AbstractC0239a f1431e;

    /* renamed from: androidx.appcompat.widget.ViewStubCompat$a */
    /* loaded from: classes.dex */
    public interface AbstractC0239a {
        /* renamed from: a */
        void m42751a(ViewStubCompat viewStubCompat, View view);
    }

    @Override // android.view.View
    protected void dispatchDraw(Canvas canvas) {
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public void draw(Canvas canvas) {
    }

    public ViewStubCompat(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ViewStubCompat(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f1427a = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0060R.styleable.ViewStubCompat, i, 0);
        this.f1428b = obtainStyledAttributes.getResourceId(C0060R.styleable.ViewStubCompat_android_inflatedId, -1);
        this.f1427a = obtainStyledAttributes.getResourceId(C0060R.styleable.ViewStubCompat_android_layout, 0);
        setId(obtainStyledAttributes.getResourceId(C0060R.styleable.ViewStubCompat_android_id, -1));
        obtainStyledAttributes.recycle();
        setVisibility(8);
        setWillNotDraw(true);
    }

    public int getInflatedId() {
        return this.f1428b;
    }

    public void setInflatedId(int i) {
        this.f1428b = i;
    }

    public int getLayoutResource() {
        return this.f1427a;
    }

    public void setLayoutResource(int i) {
        this.f1427a = i;
    }

    public void setLayoutInflater(LayoutInflater layoutInflater) {
        this.f1430d = layoutInflater;
    }

    public LayoutInflater getLayoutInflater() {
        return this.f1430d;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        WeakReference<View> weakReference = this.f1429c;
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
            m42752a();
        }
    }

    /* renamed from: a */
    public View m42752a() {
        ViewParent parent = getParent();
        if (!(parent instanceof ViewGroup)) {
            throw new IllegalStateException("ViewStub must have a non-null ViewGroup viewParent");
        } else if (this.f1427a != 0) {
            ViewGroup viewGroup = (ViewGroup) parent;
            LayoutInflater layoutInflater = this.f1430d;
            if (layoutInflater == null) {
                layoutInflater = LayoutInflater.from(getContext());
            }
            View inflate = layoutInflater.inflate(this.f1427a, viewGroup, false);
            int i = this.f1428b;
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
            this.f1429c = new WeakReference<>(inflate);
            AbstractC0239a aVar = this.f1431e;
            if (aVar != null) {
                aVar.m42751a(this, inflate);
            }
            return inflate;
        } else {
            throw new IllegalArgumentException("ViewStub must have a valid layoutResource");
        }
    }

    public void setOnInflateListener(AbstractC0239a aVar) {
        this.f1431e = aVar;
    }
}
