package tencent.p682v7;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.Log;
import android.util.Property;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import java.util.ArrayList;
import java.util.List;
import tencent.p583s1.outline;
import tencent.p643u.SimpleArrayMap;

/* renamed from: tencent.v7.h */
/* loaded from: classes.dex */
public class MotionSpec {

    /* renamed from: a */
    public final SimpleArrayMap<String, MotionTiming> f22493a = new SimpleArrayMap<>();

    /* renamed from: b */
    public final SimpleArrayMap<String, PropertyValuesHolder[]> f22494b = new SimpleArrayMap<>();

    /* renamed from: a */
    public static MotionSpec m2302a(Context context, TypedArray typedArray, int i) {
        int resourceId;
        if (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0) {
            return null;
        }
        return m2301b(context, resourceId);
    }

    /* renamed from: b */
    public static MotionSpec m2301b(Context context, int i) {
        try {
            Animator loadAnimator = AnimatorInflater.loadAnimator(context, i);
            if (loadAnimator instanceof AnimatorSet) {
                return m2300c(((AnimatorSet) loadAnimator).getChildAnimations());
            }
            if (loadAnimator == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(loadAnimator);
            return m2300c(arrayList);
        } catch (Exception e) {
            StringBuilder T = outline.m3646T("Can't load animation resource ID #0x");
            T.append(Integer.toHexString(i));
            Log.w("MotionSpec", T.toString(), e);
            return null;
        }
    }

    /* renamed from: c */
    public static MotionSpec m2300c(List<Animator> list) {
        MotionSpec hVar = new MotionSpec();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Animator animator = list.get(i);
            if (animator instanceof ObjectAnimator) {
                ObjectAnimator objectAnimator = (ObjectAnimator) animator;
                hVar.f22494b.put(objectAnimator.getPropertyName(), objectAnimator.getValues());
                String propertyName = objectAnimator.getPropertyName();
                long startDelay = objectAnimator.getStartDelay();
                long duration = objectAnimator.getDuration();
                TimeInterpolator interpolator = objectAnimator.getInterpolator();
                if ((interpolator instanceof AccelerateDecelerateInterpolator) || interpolator == null) {
                    interpolator = AnimationUtils.f22476b;
                } else if (interpolator instanceof AccelerateInterpolator) {
                    interpolator = AnimationUtils.f22477c;
                } else if (interpolator instanceof DecelerateInterpolator) {
                    interpolator = AnimationUtils.f22478d;
                }
                MotionTiming iVar = new MotionTiming(startDelay, duration, interpolator);
                iVar.f22498d = objectAnimator.getRepeatCount();
                iVar.f22499e = objectAnimator.getRepeatMode();
                hVar.f22493a.put(propertyName, iVar);
            } else {
                throw new IllegalArgumentException("Animator must be an ObjectAnimator: " + animator);
            }
        }
        return hVar;
    }

    /* renamed from: d */
    public <T> ObjectAnimator m2299d(String str, T t, Property<T, ?> property) {
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(t, m2298e(str));
        ofPropertyValuesHolder.setProperty(property);
        m2297f(str).m2295a(ofPropertyValuesHolder);
        return ofPropertyValuesHolder;
    }

    /* renamed from: e */
    public PropertyValuesHolder[] m2298e(String str) {
        if (m2296g(str)) {
            PropertyValuesHolder[] orDefault = this.f22494b.getOrDefault(str, null);
            PropertyValuesHolder[] propertyValuesHolderArr = new PropertyValuesHolder[orDefault.length];
            for (int i = 0; i < orDefault.length; i++) {
                propertyValuesHolderArr[i] = orDefault[i].clone();
            }
            return propertyValuesHolderArr;
        }
        throw new IllegalArgumentException();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MotionSpec)) {
            return false;
        }
        return this.f22493a.equals(((MotionSpec) obj).f22493a);
    }

    /* renamed from: f */
    public MotionTiming m2297f(String str) {
        if (this.f22493a.getOrDefault(str, null) != null) {
            return this.f22493a.getOrDefault(str, null);
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: g */
    public boolean m2296g(String str) {
        return this.f22494b.getOrDefault(str, null) != null;
    }

    public int hashCode() {
        return this.f22493a.hashCode();
    }

    public String toString() {
        StringBuilder P = outline.m3650P('\n');
        P.append(MotionSpec.class.getName());
        P.append('{');
        P.append(Integer.toHexString(System.identityHashCode(this)));
        P.append(" timings: ");
        P.append(this.f22493a);
        P.append("}\n");
        return P.toString();
    }
}
