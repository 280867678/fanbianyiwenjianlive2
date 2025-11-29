package p063c.p120j.p121a.p168b.p170m;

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
import p006b.p020d.C0947g;

/* renamed from: c.j.a.b.m.h */
/* loaded from: classes.dex */
public class C2591h {

    /* renamed from: a */
    private final C0947g<String, C2592i> f11771a = new C0947g<>();

    /* renamed from: b */
    private final C0947g<String, PropertyValuesHolder[]> f11772b = new C0947g<>();

    /* renamed from: a */
    private static void m17766a(C2591h c2591h, Animator animator) {
        if (animator instanceof ObjectAnimator) {
            ObjectAnimator objectAnimator = (ObjectAnimator) animator;
            c2591h.m17755l(objectAnimator.getPropertyName(), objectAnimator.getValues());
            c2591h.m17754m(objectAnimator.getPropertyName(), C2592i.m17752b(objectAnimator));
            return;
        }
        throw new IllegalArgumentException("Animator must be an ObjectAnimator: " + animator);
    }

    /* renamed from: b */
    private PropertyValuesHolder[] m17765b(PropertyValuesHolder[] propertyValuesHolderArr) {
        PropertyValuesHolder[] propertyValuesHolderArr2 = new PropertyValuesHolder[propertyValuesHolderArr.length];
        for (int i = 0; i < propertyValuesHolderArr.length; i++) {
            propertyValuesHolderArr2[i] = propertyValuesHolderArr[i].clone();
        }
        return propertyValuesHolderArr2;
    }

    /* renamed from: c */
    public static C2591h m17764c(Context context, TypedArray typedArray, int i) {
        int resourceId;
        if (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0) {
            return null;
        }
        return m17763d(context, resourceId);
    }

    /* renamed from: d */
    public static C2591h m17763d(Context context, int i) {
        try {
            Animator loadAnimator = AnimatorInflater.loadAnimator(context, i);
            if (loadAnimator instanceof AnimatorSet) {
                return m17762e(((AnimatorSet) loadAnimator).getChildAnimations());
            }
            if (loadAnimator == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(loadAnimator);
            return m17762e(arrayList);
        } catch (Exception e) {
            Log.w("MotionSpec", "Can't load animation resource ID #0x" + Integer.toHexString(i), e);
            return null;
        }
    }

    /* renamed from: e */
    private static C2591h m17762e(List<Animator> list) {
        C2591h c2591h = new C2591h();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            m17766a(c2591h, list.get(i));
        }
        return c2591h;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2591h) {
            return this.f11771a.equals(((C2591h) obj).f11771a);
        }
        return false;
    }

    /* renamed from: f */
    public <T> ObjectAnimator m17761f(String str, T t, Property<T, ?> property) {
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(t, m17760g(str));
        ofPropertyValuesHolder.setProperty(property);
        m17759h(str).m17753a(ofPropertyValuesHolder);
        return ofPropertyValuesHolder;
    }

    /* renamed from: g */
    public PropertyValuesHolder[] m17760g(String str) {
        if (m17757j(str)) {
            return m17765b(this.f11772b.get(str));
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: h */
    public C2592i m17759h(String str) {
        if (m17756k(str)) {
            return this.f11771a.get(str);
        }
        throw new IllegalArgumentException();
    }

    public int hashCode() {
        return this.f11771a.hashCode();
    }

    /* renamed from: i */
    public long m17758i() {
        int size = this.f11771a.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            C2592i m23572m = this.f11771a.m23572m(i);
            j = Math.max(j, m23572m.m17751c() + m23572m.m17750d());
        }
        return j;
    }

    /* renamed from: j */
    public boolean m17757j(String str) {
        return this.f11772b.get(str) != null;
    }

    /* renamed from: k */
    public boolean m17756k(String str) {
        return this.f11771a.get(str) != null;
    }

    /* renamed from: l */
    public void m17755l(String str, PropertyValuesHolder[] propertyValuesHolderArr) {
        this.f11772b.put(str, propertyValuesHolderArr);
    }

    /* renamed from: m */
    public void m17754m(String str, C2592i c2592i) {
        this.f11771a.put(str, c2592i);
    }

    public String toString() {
        return '\n' + C2591h.class.getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " timings: " + this.f11771a + "}\n";
    }
}
