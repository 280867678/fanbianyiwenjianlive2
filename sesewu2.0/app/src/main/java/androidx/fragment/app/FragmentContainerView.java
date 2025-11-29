package androidx.fragment.app;

import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.Iterator;
import tencent.p458o0.ViewCompat;
import tencent.p458o0.WindowInsetsCompat;
import tencent.p583s1.outline;
import tencent.p737x0.C6324a;
import tencent.p768y0.BackStackRecord;
import tencent.p768y0.Fragment;
import tencent.p768y0.FragmentManager;
import tencent.p768y0.FragmentStateManager;

/* loaded from: classes.dex */
public final class FragmentContainerView extends FrameLayout {

    /* renamed from: a */
    public ArrayList<View> f934a;

    /* renamed from: b */
    public ArrayList<View> f935b;

    /* renamed from: c */
    public View.OnApplyWindowInsetsListener f936c;

    /* renamed from: d */
    public boolean f937d;

    public FragmentContainerView(Context context) {
        super(context);
        this.f937d = true;
    }

    /* renamed from: a */
    public final void m12277a(View view) {
        ArrayList<View> arrayList = this.f935b;
        if (arrayList != null && arrayList.contains(view)) {
            if (this.f934a == null) {
                this.f934a = new ArrayList<>();
            }
            this.f934a.add(view);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        Object tag = view.getTag(R.id.fragment_container_view_tag);
        if ((tag instanceof Fragment ? (Fragment) tag : null) != null) {
            super.addView(view, i, layoutParams);
            return;
        }
        throw new IllegalStateException("Views added to a FragmentContainerView must be associated with a Fragment. View " + view + " is not associated with a Fragment.");
    }

    @Override // android.view.ViewGroup
    public boolean addViewInLayout(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        Object tag = view.getTag(R.id.fragment_container_view_tag);
        if ((tag instanceof Fragment ? (Fragment) tag : null) != null) {
            return super.addViewInLayout(view, i, layoutParams, z);
        }
        throw new IllegalStateException("Views added to a FragmentContainerView must be associated with a Fragment. View " + view + " is not associated with a Fragment.");
    }

    @Override // android.view.ViewGroup, android.view.View
    public WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        WindowInsetsCompat b0Var;
        WindowInsetsCompat k = WindowInsetsCompat.m6582k(windowInsets, null);
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.f936c;
        if (onApplyWindowInsetsListener != null) {
            b0Var = WindowInsetsCompat.m6583j(onApplyWindowInsetsListener.onApplyWindowInsets(this, windowInsets));
        } else {
            b0Var = ViewCompat.m6528k(this, k);
        }
        if (!b0Var.m6586g()) {
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                ViewCompat.m6536c(getChildAt(i), b0Var);
            }
        }
        return windowInsets;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (this.f937d && this.f934a != null) {
            for (int i = 0; i < this.f934a.size(); i++) {
                super.drawChild(canvas, this.f934a.get(i), getDrawingTime());
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        ArrayList<View> arrayList;
        if (!this.f937d || (arrayList = this.f934a) == null || arrayList.size() <= 0 || !this.f934a.contains(view)) {
            return super.drawChild(canvas, view, j);
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public void endViewTransition(View view) {
        ArrayList<View> arrayList = this.f935b;
        if (arrayList != null) {
            arrayList.remove(view);
            ArrayList<View> arrayList2 = this.f934a;
            if (arrayList2 != null && arrayList2.remove(view)) {
                this.f937d = true;
            }
        }
        super.endViewTransition(view);
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        return windowInsets;
    }

    @Override // android.view.ViewGroup
    public void removeAllViewsInLayout() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            m12277a(getChildAt(childCount));
        }
        super.removeAllViewsInLayout();
    }

    @Override // android.view.ViewGroup
    public void removeDetachedView(View view, boolean z) {
        if (z) {
            m12277a(view);
        }
        super.removeDetachedView(view, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        m12277a(view);
        super.removeView(view);
    }

    @Override // android.view.ViewGroup
    public void removeViewAt(int i) {
        m12277a(getChildAt(i));
        super.removeViewAt(i);
    }

    @Override // android.view.ViewGroup
    public void removeViewInLayout(View view) {
        m12277a(view);
        super.removeViewInLayout(view);
    }

    @Override // android.view.ViewGroup
    public void removeViews(int i, int i2) {
        for (int i3 = i; i3 < i + i2; i3++) {
            m12277a(getChildAt(i3));
        }
        super.removeViews(i, i2);
    }

    @Override // android.view.ViewGroup
    public void removeViewsInLayout(int i, int i2) {
        for (int i3 = i; i3 < i + i2; i3++) {
            m12277a(getChildAt(i3));
        }
        super.removeViewsInLayout(i, i2);
    }

    public void setDrawDisappearingViewsLast(boolean z) {
        this.f937d = z;
    }

    @Override // android.view.ViewGroup
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        throw new UnsupportedOperationException("FragmentContainerView does not support Layout Transitions or animateLayoutChanges=\"true\".");
    }

    @Override // android.view.View
    public void setOnApplyWindowInsetsListener(View.OnApplyWindowInsetsListener onApplyWindowInsetsListener) {
        this.f936c = onApplyWindowInsetsListener;
    }

    @Override // android.view.ViewGroup
    public void startViewTransition(View view) {
        if (view.getParent() == this) {
            if (this.f935b == null) {
                this.f935b = new ArrayList<>();
            }
            this.f935b.add(view);
        }
        super.startViewTransition(view);
    }

    public FragmentContainerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FragmentContainerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        String str;
        this.f937d = true;
        if (attributeSet != null) {
            String classAttribute = attributeSet.getClassAttribute();
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6324a.f24087b);
            if (classAttribute == null) {
                classAttribute = obtainStyledAttributes.getString(0);
                str = "android:name";
            } else {
                str = "class";
            }
            obtainStyledAttributes.recycle();
            if (classAttribute != null && !isInEditMode()) {
                throw new UnsupportedOperationException("FragmentContainerView must be within a FragmentActivity to use " + str + "=\"" + classAttribute + "\"");
            }
        }
    }

    public FragmentContainerView(Context context, AttributeSet attributeSet, FragmentManager b0Var) {
        super(context, attributeSet);
        View view;
        this.f937d = true;
        String classAttribute = attributeSet.getClassAttribute();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6324a.f24087b);
        classAttribute = classAttribute == null ? obtainStyledAttributes.getString(0) : classAttribute;
        String string = obtainStyledAttributes.getString(1);
        obtainStyledAttributes.recycle();
        int id = getId();
        Fragment H = b0Var.m1084H(id);
        if (classAttribute != null && H == null) {
            if (id <= 0) {
                throw new IllegalStateException(outline.m3661E("FragmentContainerView must have an android:id to add Fragment ", classAttribute, string != null ? outline.m3662D(" with tag ", string) : ""));
            }
            Fragment a = b0Var.m1080L().mo834a(context.getClassLoader(), classAttribute);
            a.m908q0(attributeSet, null);
            BackStackRecord aVar = new BackStackRecord(b0Var);
            aVar.f25957o = true;
            a.f25993O = this;
            aVar.m1113g(getId(), a, string, 1);
            if (!aVar.f25949g) {
                aVar.f25810p.m1088D(aVar, true);
            } else {
                throw new IllegalStateException("This transaction is already being added to the back stack");
            }
        }
        Iterator it = ((ArrayList) b0Var.f25844c.m985f()).iterator();
        while (it.hasNext()) {
            FragmentStateManager h0Var = (FragmentStateManager) it.next();
            Fragment mVar = h0Var.f25932c;
            if (mVar.f26030w == getId() && (view = mVar.f25994P) != null && view.getParent() == null) {
                mVar.f25993O = this;
                h0Var.m1007b();
            }
        }
    }
}
