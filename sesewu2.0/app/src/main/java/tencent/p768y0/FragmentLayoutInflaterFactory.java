package tencent.p768y0;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentContainerView;
import tencent.p583s1.outline;
import tencent.p643u.SimpleArrayMap;
import tencent.p737x0.C6324a;

/* renamed from: tencent.y0.z */
/* loaded from: classes.dex */
public class FragmentLayoutInflaterFactory implements LayoutInflater.Factory2 {

    /* renamed from: a */
    public final FragmentManager f26168a;

    /* compiled from: FragmentLayoutInflaterFactory.java */
    /* renamed from: tencent.y0.z$a */
    /* loaded from: classes.dex */
    public class View$OnAttachStateChangeListenerC6929a implements View.OnAttachStateChangeListener {

        /* renamed from: a */
        public final /* synthetic */ FragmentStateManager f26169a;

        public View$OnAttachStateChangeListenerC6929a(FragmentStateManager h0Var) {
            this.f26169a = h0Var;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            FragmentStateManager h0Var = this.f26169a;
            Fragment mVar = h0Var.f25932c;
            h0Var.m998k();
            SpecialEffectsController.m826f((ViewGroup) mVar.f25994P.getParent(), FragmentLayoutInflaterFactory.this.f26168a).m827e();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    public FragmentLayoutInflaterFactory(FragmentManager b0Var) {
        this.f26168a = b0Var;
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        FragmentStateManager h0Var;
        if (FragmentContainerView.class.getName().equals(str)) {
            return new FragmentContainerView(context, attributeSet, this.f26168a);
        }
        Fragment mVar = null;
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6324a.f24086a);
        int i = 0;
        if (attributeValue == null) {
            attributeValue = obtainStyledAttributes.getString(0);
        }
        int resourceId = obtainStyledAttributes.getResourceId(1, -1);
        String string = obtainStyledAttributes.getString(2);
        obtainStyledAttributes.recycle();
        if (attributeValue != null) {
            ClassLoader classLoader = context.getClassLoader();
            SimpleArrayMap<ClassLoader, SimpleArrayMap<String, Class<?>>> hVar = FragmentFactory.f26139a;
            try {
                z = Fragment.class.isAssignableFrom(FragmentFactory.m833b(classLoader, attributeValue));
            } catch (ClassNotFoundException unused) {
                z = false;
            }
            if (z) {
                if (view != null) {
                    i = view.getId();
                }
                if (i == -1 && resourceId == -1 && string == null) {
                    throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                }
                if (resourceId != -1) {
                    mVar = this.f26168a.m1084H(resourceId);
                }
                if (mVar == null && string != null) {
                    mVar = this.f26168a.m1083I(string);
                }
                if (mVar == null && i != -1) {
                    mVar = this.f26168a.m1084H(i);
                }
                if (mVar == null) {
                    mVar = this.f26168a.m1080L().mo834a(context.getClassLoader(), attributeValue);
                    mVar.f26020m = true;
                    mVar.f26029v = resourceId != 0 ? resourceId : i;
                    mVar.f26030w = i;
                    mVar.f26031x = string;
                    mVar.f26021n = true;
                    FragmentManager b0Var = this.f26168a;
                    mVar.f26025r = b0Var;
                    FragmentHostCallback<?> yVar = b0Var.f25858q;
                    mVar.f26026s = yVar;
                    Context context2 = yVar.f26165b;
                    mVar.m908q0(attributeSet, mVar.f26007b);
                    h0Var = this.f26168a.m1065a(mVar);
                    if (FragmentManager.m1076P(2)) {
                        Log.v("FragmentManager", "Fragment " + mVar + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                    }
                } else if (!mVar.f26021n) {
                    mVar.f26021n = true;
                    FragmentManager b0Var2 = this.f26168a;
                    mVar.f26025r = b0Var2;
                    FragmentHostCallback<?> yVar2 = b0Var2.f25858q;
                    mVar.f26026s = yVar2;
                    Context context3 = yVar2.f26165b;
                    mVar.m908q0(attributeSet, mVar.f26007b);
                    h0Var = this.f26168a.m1051h(mVar);
                    if (FragmentManager.m1076P(2)) {
                        Log.v("FragmentManager", "Retained Fragment " + mVar + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                    }
                } else {
                    throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(i) + " with another fragment for " + attributeValue);
                }
                mVar.f25993O = (ViewGroup) view;
                h0Var.m998k();
                h0Var.m999j();
                View view2 = mVar.f25994P;
                if (view2 != null) {
                    if (resourceId != 0) {
                        view2.setId(resourceId);
                    }
                    if (mVar.f25994P.getTag() == null) {
                        mVar.f25994P.setTag(string);
                    }
                    mVar.f25994P.addOnAttachStateChangeListener(new View$OnAttachStateChangeListenerC6929a(h0Var));
                    return mVar.f25994P;
                }
                throw new IllegalStateException(outline.m3661E("Fragment ", attributeValue, " did not create a view."));
            }
        }
        return null;
    }
}
