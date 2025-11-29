package p063c.p118i.p119a.p166b.p168m;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.Log;
import android.util.Property;
import java.util.ArrayList;
import java.util.List;
import p006b.p020d.C0921g;

/* renamed from: c.i.a.b.m.h */
/* loaded from: classes.dex */
public class C2549h {

    /* renamed from: a */
    private final C0921g<String, C2550i> f11737a = new C0921g<>();

    /* renamed from: b */
    private final C0921g<String, PropertyValuesHolder[]> f11738b = new C0921g<>();

    /* renamed from: a */
    private static void m12654a(C2549h c2549h, Animator animator) {
        if (animator instanceof ObjectAnimator) {
            ObjectAnimator objectAnimator = (ObjectAnimator) animator;
            c2549h.mo9189l(objectAnimator.getPropertyName(), objectAnimator.getValues());
            c2549h.mo9190m(objectAnimator.getPropertyName(), C2550i.m12667b(objectAnimator));
            return;
        }
        throw new IllegalArgumentException("Animator must be an ObjectAnimator: " + animator);
    }

    /* renamed from: b */
    private PropertyValuesHolder[] m12655b(PropertyValuesHolder[] propertyValuesHolderArr) {
        PropertyValuesHolder[] propertyValuesHolderArr2 = new PropertyValuesHolder[propertyValuesHolderArr.length];
        for (int i = 0; i < propertyValuesHolderArr.length; i++) {
            propertyValuesHolderArr2[i] = propertyValuesHolderArr[i].clone();
        }
        return propertyValuesHolderArr2;
    }

    /* renamed from: c */
    public static C2549h m12656c(Context context, TypedArray typedArray, int i) {
        int resourceId;
        if (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0) {
            return null;
        }
        return m12657d(context, resourceId);
    }

    /* renamed from: d */
    public static C2549h m12657d(Context context, int i) {
        try {
            Animator loadAnimator = AnimatorInflater.loadAnimator(context, i);
            if (loadAnimator instanceof AnimatorSet) {
                return m12658e(((AnimatorSet) loadAnimator).getChildAnimations());
            }
            if (loadAnimator == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(loadAnimator);
            return m12658e(arrayList);
        } catch (Exception e) {
            Log.w("MotionSpec", "Can't load animation resource ID #0x" + Integer.toHexString(i), e);
            return null;
        }
    }

    /* renamed from: e */
    private static C2549h m12658e(List<Animator> list) {
        C2549h c2549h = new C2549h();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            m12654a(c2549h, list.get(i));
        }
        return c2549h;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2549h) {
            return this.f11737a.equals(((C2549h) obj).f11737a);
        }
        return false;
    }

    /* renamed from: f */
    public <T> ObjectAnimator mo9182f(String str, T t, Property<T, ?> property) {
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(t, mo9183g(str));
        ofPropertyValuesHolder.setProperty(property);
        mo9184h(str).mo9192a(ofPropertyValuesHolder);
        return ofPropertyValuesHolder;
    }

    /* renamed from: g */
    public PropertyValuesHolder[] mo9183g(String str) {
        if (mo9187j(str)) {
            return m12655b(this.f11738b.get(str));
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: h */
    public C2550i mo9184h(String str) {
        if (mo9188k(str)) {
            return this.f11737a.get(str);
        }
        throw new IllegalArgumentException();
    }

    public int hashCode() {
        return this.f11737a.hashCode();
    }

    /* renamed from: i */
    public long mo9186i() {
        int size = this.f11737a.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            C2550i mo5389m = this.f11737a.mo5389m(i);
            j = Math.max(j, mo5389m.mo9193c() + mo5389m.mo9194d());
        }
        return j;
    }

    /* renamed from: j */
    public boolean mo9187j(String str) {
        return this.f11738b.get(str) != null;
    }

    /* renamed from: k */
    public boolean mo9188k(String str) {
        return this.f11737a.get(str) != null;
    }

    /* renamed from: l */
    public void mo9189l(String str, PropertyValuesHolder[] propertyValuesHolderArr) {
        this.f11738b.put(str, propertyValuesHolderArr);
    }

    /* renamed from: m */
    public void mo9190m(String str, C2550i c2550i) {
        this.f11737a.put(str, c2550i);
    }

    public String toString() {
        return '\n' + C2549h.class.getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " timings: " + this.f11737a + "}\n";
    }
}
