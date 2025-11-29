package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.C0351R;

/* loaded from: classes.dex */
public class FragmentLayoutInflaterFactory implements LayoutInflater.Factory2 {

    /* renamed from: a */
    public final FragmentManager f4305a;

    public FragmentLayoutInflaterFactory(FragmentManager fragmentManager) {
        this.f4305a = fragmentManager;
    }

    @Override // android.view.LayoutInflater.Factory
    @Nullable
    public View onCreateView(@NonNull String str, @NonNull Context context, @NonNull AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory2
    @Nullable
    public View onCreateView(@Nullable View view, @NonNull String str, @NonNull Context context, @NonNull AttributeSet attributeSet) {
        final FragmentStateManager fragmentStateManager;
        if (FragmentContainerView.class.getName().equals(str)) {
            return new FragmentContainerView(context, attributeSet, this.f4305a);
        }
        Fragment fragment = null;
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0351R.styleable.Fragment);
        if (attributeValue == null) {
            attributeValue = obtainStyledAttributes.getString(C0351R.styleable.Fragment_android_name);
        }
        int resourceId = obtainStyledAttributes.getResourceId(C0351R.styleable.Fragment_android_id, -1);
        String string = obtainStyledAttributes.getString(C0351R.styleable.Fragment_android_tag);
        obtainStyledAttributes.recycle();
        if (attributeValue == null || !FragmentFactory.m38638b(context.getClassLoader(), attributeValue)) {
            return null;
        }
        int id = view != null ? view.getId() : 0;
        if (id == -1 && resourceId == -1 && string == null) {
            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
        }
        if (resourceId != -1) {
            fragment = this.f4305a.m38548b(resourceId);
        }
        if (fragment == null && string != null) {
            fragment = this.f4305a.m38532c(string);
        }
        if (fragment == null && id != -1) {
            fragment = this.f4305a.m38548b(id);
        }
        if (fragment == null) {
            fragment = this.f4305a.m38483y().mo38476a(context.getClassLoader(), attributeValue);
            fragment.f4227o = true;
            fragment.f4236x = resourceId != 0 ? resourceId : id;
            fragment.f4237y = id;
            fragment.f4238z = string;
            fragment.f4228p = true;
            FragmentManager fragmentManager = this.f4305a;
            fragment.f4232t = fragmentManager;
            fragment.f4233u = fragmentManager.m38606B();
            fragment.m38779a(this.f4305a.m38606B().m38628c(), attributeSet, fragment.f4215c);
            fragmentStateManager = this.f4305a.m38574a(fragment);
            if (FragmentManager.m38535c(2)) {
                Log.v("FragmentManager", "Fragment " + fragment + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
            }
        } else if (!fragment.f4228p) {
            fragment.f4228p = true;
            FragmentManager fragmentManager2 = this.f4305a;
            fragment.f4232t = fragmentManager2;
            fragment.f4233u = fragmentManager2.m38606B();
            fragment.m38779a(this.f4305a.m38606B().m38628c(), attributeSet, fragment.f4215c);
            fragmentStateManager = this.f4305a.m38520f(fragment);
            if (FragmentManager.m38535c(2)) {
                Log.v("FragmentManager", "Retained Fragment " + fragment + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
            }
        } else {
            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
        }
        fragment.f4194H = (ViewGroup) view;
        fragmentStateManager.m38421l();
        fragmentStateManager.m38423j();
        View view2 = fragment.f4195I;
        if (view2 != null) {
            if (resourceId != 0) {
                view2.setId(resourceId);
            }
            if (fragment.f4195I.getTag() == null) {
                fragment.f4195I.setTag(string);
            }
            fragment.f4195I.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: androidx.fragment.app.FragmentLayoutInflaterFactory.1
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(View view3) {
                    Fragment k = fragmentStateManager.m38422k();
                    fragmentStateManager.m38421l();
                    SpecialEffectsController.m38309a((ViewGroup) k.f4195I.getParent(), FragmentLayoutInflaterFactory.this.f4305a).m38301b();
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View view3) {
                }
            });
            return fragment.f4195I;
        }
        throw new IllegalStateException("Fragment " + attributeValue + " did not create a view.");
    }
}
