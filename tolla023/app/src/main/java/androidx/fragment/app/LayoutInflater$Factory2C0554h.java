package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import p006b.p049l.C1232c;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.fragment.app.h */
/* loaded from: classes.dex */
public class LayoutInflater$Factory2C0554h implements LayoutInflater.Factory2 {

    /* renamed from: a */
    private final AbstractC0557j f3088a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public LayoutInflater$Factory2C0554h(AbstractC0557j abstractC0557j) {
        this.f3088a = abstractC0557j;
    }

    @Override // android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        if (FragmentContainerView.class.getName().equals(str)) {
            return new FragmentContainerView(context, attributeSet, this.f3088a);
        }
        Fragment fragment = null;
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1232c.f6010d);
        if (attributeValue == null) {
            attributeValue = obtainStyledAttributes.getString(C1232c.f6011e);
        }
        int resourceId = obtainStyledAttributes.getResourceId(C1232c.f6012f, -1);
        String string = obtainStyledAttributes.getString(C1232c.f6013g);
        obtainStyledAttributes.recycle();
        if (attributeValue == null || !C0552f.m25301b(context.getClassLoader(), attributeValue)) {
            return null;
        }
        int id = view != null ? view.getId() : 0;
        if (id == -1 && resourceId == -1 && string == null) {
            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
        }
        if (resourceId != -1) {
            fragment = this.f3088a.m25223X(resourceId);
        }
        if (fragment == null && string != null) {
            fragment = this.f3088a.m25221Y(string);
        }
        if (fragment == null && id != -1) {
            fragment = this.f3088a.m25223X(id);
        }
        if (AbstractC0557j.m25179r0(2)) {
            Log.v("FragmentManager", "onCreateView: id=0x" + Integer.toHexString(resourceId) + " fname=" + attributeValue + " existing=" + fragment);
        }
        if (fragment == null) {
            fragment = this.f3088a.m25201g0().mo25161a(context.getClassLoader(), attributeValue);
            fragment.mFromLayout = true;
            fragment.mFragmentId = resourceId != 0 ? resourceId : id;
            fragment.mContainerId = id;
            fragment.mTag = string;
            fragment.mInLayout = true;
            AbstractC0557j abstractC0557j = this.f3088a;
            fragment.mFragmentManager = abstractC0557j;
            AbstractC0553g<?> abstractC0553g = abstractC0557j.f3114p;
            fragment.mHost = abstractC0553g;
            fragment.onInflate(abstractC0553g.m25295f(), attributeSet, fragment.mSavedFragmentState);
            this.f3088a.m25208d(fragment);
            this.f3088a.m25266B0(fragment);
        } else if (fragment.mInLayout) {
            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
        } else {
            fragment.mInLayout = true;
            AbstractC0553g<?> abstractC0553g2 = this.f3088a.f3114p;
            fragment.mHost = abstractC0553g2;
            fragment.onInflate(abstractC0553g2.m25295f(), attributeSet, fragment.mSavedFragmentState);
        }
        AbstractC0557j abstractC0557j2 = this.f3088a;
        if (abstractC0557j2.f3113o >= 1 || !fragment.mFromLayout) {
            abstractC0557j2.m25266B0(fragment);
        } else {
            abstractC0557j2.m25264C0(fragment, 1);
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
