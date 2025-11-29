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
import p006b.p020d.C0939g;

/* renamed from: c.i.a.b.m.h */
/* loaded from: classes.dex */
public class C2567h {

    /* renamed from: a */
    private final C0939g<String, C2568i> f11743a = new C0939g<>();

    /* renamed from: b */
    private final C0939g<String, PropertyValuesHolder[]> f11744b = new C0939g<>();

    /* renamed from: a */
    private static void m16759a(C2567h c2567h, Animator animator) {
        if (animator instanceof ObjectAnimator) {
            ObjectAnimator objectAnimator = (ObjectAnimator) animator;
            c2567h.m16748l(objectAnimator.getPropertyName(), objectAnimator.getValues());
            c2567h.m16747m(objectAnimator.getPropertyName(), C2568i.m16745b(objectAnimator));
            return;
        }
        throw new IllegalArgumentException("Animator must be an ObjectAnimator: " + animator);
    }

    /* renamed from: b */
    private PropertyValuesHolder[] m16758b(PropertyValuesHolder[] propertyValuesHolderArr) {
        PropertyValuesHolder[] propertyValuesHolderArr2 = new PropertyValuesHolder[propertyValuesHolderArr.length];
        for (int i = 0; i < propertyValuesHolderArr.length; i++) {
            propertyValuesHolderArr2[i] = propertyValuesHolderArr[i].clone();
        }
        return propertyValuesHolderArr2;
    }

    /* renamed from: c */
    public static C2567h m16757c(Context context, TypedArray typedArray, int i) {
        int resourceId;
        if (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0) {
            return null;
        }
        return m16756d(context, resourceId);
    }

    /* renamed from: d */
    public static C2567h m16756d(Context context, int i) {
        try {
            Animator loadAnimator = AnimatorInflater.loadAnimator(context, i);
            if (loadAnimator instanceof AnimatorSet) {
                return m16755e(((AnimatorSet) loadAnimator).getChildAnimations());
            }
            if (loadAnimator == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(loadAnimator);
            return m16755e(arrayList);
        } catch (Exception e) {
            Log.w("MotionSpec", "Can't load animation resource ID #0x" + Integer.toHexString(i), e);
            return null;
        }
    }

    /* renamed from: e */
    private static C2567h m16755e(List<Animator> list) {
        C2567h c2567h = new C2567h();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            m16759a(c2567h, list.get(i));
        }
        return c2567h;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2567h) {
            return this.f11743a.equals(((C2567h) obj).f11743a);
        }
        return false;
    }

    /* renamed from: f */
    public <T> ObjectAnimator m16754f(String str, T t, Property<T, ?> property) {
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(t, m16753g(str));
        ofPropertyValuesHolder.setProperty(property);
        m16752h(str).m16746a(ofPropertyValuesHolder);
        return ofPropertyValuesHolder;
    }

    /* renamed from: g */
    public PropertyValuesHolder[] m16753g(String str) {
        if (m16750j(str)) {
            return m16758b(this.f11744b.get(str));
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: h */
    public C2568i m16752h(String str) {
        if (m16749k(str)) {
            return this.f11743a.get(str);
        }
        throw new IllegalArgumentException();
    }

    public int hashCode() {
        return this.f11743a.hashCode();
    }

    /* renamed from: i */
    public long m16751i() {
        int size = this.f11743a.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            C2568i m22527m = this.f11743a.m22527m(i);
            j = Math.max(j, m22527m.m16744c() + m22527m.m16743d());
        }
        return j;
    }

    /* renamed from: j */
    public boolean m16750j(String str) {
        return this.f11744b.get(str) != null;
    }

    /* renamed from: k */
    public boolean m16749k(String str) {
        return this.f11743a.get(str) != null;
    }

    /* renamed from: l */
    public void m16748l(String str, PropertyValuesHolder[] propertyValuesHolderArr) {
        this.f11744b.put(str, propertyValuesHolderArr);
    }

    /* renamed from: m */
    public void m16747m(String str, C2568i c2568i) {
        this.f11743a.put(str, c2568i);
    }

    public String toString() {
        return '\n' + C2567h.class.getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " timings: " + this.f11743a + "}\n";
    }
}
