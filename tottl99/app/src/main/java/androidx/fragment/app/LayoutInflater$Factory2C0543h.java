package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import p006b.p049l.C1206c;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.fragment.app.h */
/* loaded from: classes.dex */
public class LayoutInflater$Factory2C0543h implements LayoutInflater.Factory2 {

    /* renamed from: a */
    private final AbstractC0546j f3087a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public LayoutInflater$Factory2C0543h(AbstractC0546j abstractC0546j) {
        this.f3087a = abstractC0546j;
    }

    @Override // android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        if (FragmentContainerView.class.getName().equals(str)) {
            return new FragmentContainerView(context, attributeSet, this.f3087a);
        }
        Fragment fragment = null;
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1206c.f6019d);
        if (attributeValue == null) {
            attributeValue = obtainStyledAttributes.getString(C1206c.f6020e);
        }
        int resourceId = obtainStyledAttributes.getResourceId(C1206c.f6021f, -1);
        String string = obtainStyledAttributes.getString(C1206c.f6022g);
        obtainStyledAttributes.recycle();
        if (attributeValue == null || !C0541f.m2901b(context.getClassLoader(), attributeValue)) {
            return null;
        }
        int id = view != null ? view.getId() : 0;
        if (id == -1 && resourceId == -1 && string == null) {
            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
        }
        if (resourceId != -1) {
            fragment = this.f3087a.mo3343X(resourceId);
        }
        if (fragment == null && string != null) {
            fragment = this.f3087a.mo3345Y(string);
        }
        if (fragment == null && id != -1) {
            fragment = this.f3087a.mo3343X(id);
        }
        if (AbstractC0546j.m2962r0(2)) {
            Log.v("FragmentManager", "onCreateView: id=0x" + Integer.toHexString(resourceId) + " fname=" + attributeValue + " existing=" + fragment);
        }
        if (fragment == null) {
            fragment = this.f3087a.mo3356g0().mo3290a(context.getClassLoader(), attributeValue);
            fragment.mFromLayout = true;
            fragment.mFragmentId = resourceId != 0 ? resourceId : id;
            fragment.mContainerId = id;
            fragment.mTag = string;
            fragment.mInLayout = true;
            AbstractC0546j abstractC0546j = this.f3087a;
            fragment.mFragmentManager = abstractC0546j;
            AbstractC0542g<?> abstractC0542g = abstractC0546j.f3113p;
            fragment.mHost = abstractC0542g;
            fragment.onInflate(abstractC0542g.mo3292f(), attributeSet, fragment.mSavedFragmentState);
            this.f3087a.mo3351d(fragment);
            this.f3087a.mo3313B0(fragment);
        } else if (fragment.mInLayout) {
            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
        } else {
            fragment.mInLayout = true;
            AbstractC0542g<?> abstractC0542g2 = this.f3087a.f3113p;
            fragment.mHost = abstractC0542g2;
            fragment.onInflate(abstractC0542g2.mo3292f(), attributeSet, fragment.mSavedFragmentState);
        }
        AbstractC0546j abstractC0546j2 = this.f3087a;
        if (abstractC0546j2.f3112o >= 1 || !fragment.mFromLayout) {
            abstractC0546j2.mo3313B0(fragment);
        } else {
            abstractC0546j2.mo3314C0(fragment, 1);
        }
        View view2 = fragment.mView;
        if (view2 != null) {
            if (resourceId != 0) {
                view2.setId(resourceId);
            }
            if (fragment.mView.getTag() == null) {
                fragment.mView.setTag(string);
            }
            return fragment.mView;
        }
        throw new IllegalStateException("Fragment " + attributeValue + " did not create a view.");
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
